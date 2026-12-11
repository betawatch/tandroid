package org.telegram.messenger.video;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.messenger.video.MediaCodecVideoConvertor;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class WebmEncoder {

    /* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
    public static class FrameDrawer {
        private final int H;
        private final int W;
        private final Paint bitmapPaint;
        private final Paint clearPaint;
        private final Path clipPath;
        private final int fps;
        private final ArrayList<umc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<umc> arrayList = new ArrayList<>();
            this.mediaEntities = arrayList;
            this.clearPaint = new Paint(1);
            this.bitmapPaint = new Paint(5);
            int i = convertVideoParams.resultWidth;
            this.W = i;
            int i2 = convertVideoParams.resultHeight;
            this.H = i2;
            this.fps = convertVideoParams.framerate;
            Path path = new Path();
            this.clipPath = path;
            path.addRoundRect(new RectF(0.0f, 0.0f, i, i2), i * 0.125f, i2 * 0.125f, Path.Direction.CW);
            this.photo = BitmapFactory.decodeFile(convertVideoParams.videoPath);
            arrayList.addAll(convertVideoParams.mediaEntities);
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                umc umcVar = this.mediaEntities.get(i3);
                byte b = umcVar.a;
                if (b == 0 || b == 2 || b == 5) {
                    initStickerEntity(umcVar);
                } else if (b == 1) {
                    initTextEntity(umcVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(umc umcVar, Bitmap bitmap, int i) {
            if (bitmap == null || umcVar == null) {
                return;
            }
            if (umcVar.s == 0.0f && i == 0) {
                return;
            }
            if (umcVar.M == null) {
                umcVar.M = new Canvas(bitmap);
            }
            if (umcVar.s != 0.0f) {
                if (this.path == null) {
                    this.path = new Path();
                }
                if (this.xRefPaint == null) {
                    Paint paint = new Paint(1);
                    this.xRefPaint = paint;
                    paint.setColor(-16777216);
                    this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                }
                float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * umcVar.s;
                this.path.rewind();
                this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                this.path.toggleInverseFillType();
                umcVar.M.drawPath(this.path, this.xRefPaint);
            }
            if (i != 0) {
                if (this.textColorPaint == null) {
                    Paint paint2 = new Paint(1);
                    this.textColorPaint = paint2;
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                }
                this.textColorPaint.setColor(i);
                umcVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
            }
        }

        private void drawEntity(Canvas canvas, umc umcVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            umc umcVar2;
            en enVar;
            RLottieNative rLottieNative = umcVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap = umcVar.G;
                if (bitmap == null || umcVar.Y <= 0 || umcVar.Z <= 0) {
                    return;
                }
                rLottieNative.c((int) umcVar.E, bitmap, true);
                Bitmap bitmap2 = umcVar.G;
                if ((umcVar.b & 8) == 0) {
                    i = 0;
                }
                applyRoundRadius(umcVar, bitmap2, i);
                canvas.drawBitmap(umcVar.G, umcVar.H, this.bitmapPaint);
                float f = umcVar.E + umcVar.F;
                umcVar.E = f;
                if (f >= umcVar.D.a[0]) {
                    umcVar.E = 0.0f;
                    return;
                }
                return;
            }
            if (umcVar.K != null) {
                float f2 = umcVar.E;
                int i3 = (int) f2;
                float f3 = f2 + umcVar.F;
                umcVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    enVar = umcVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    enVar.r(true);
                    i4--;
                }
                bn bnVar = enVar.w;
                Bitmap bitmap3 = bnVar != null ? bnVar.b : null;
                if (bitmap3 != null) {
                    canvas.drawBitmap(bitmap3, umcVar.H, this.bitmapPaint);
                    return;
                }
                return;
            }
            canvas.drawBitmap(umcVar.G, umcVar.H, this.bitmapPaint);
            ArrayList arrayList = umcVar.k;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            while (i2 < umcVar.k.size()) {
                tmc tmcVar = (tmc) umcVar.k.get(i2);
                if (tmcVar == null || (umcVar2 = tmcVar.b) == null) {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                } else {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                    frameDrawer.drawEntity(canvas2, umcVar2, umcVar.l, j2);
                }
                i2++;
                this = frameDrawer;
                canvas = canvas2;
                j = j2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void initStickerEntity(umc umcVar) {
            int i = (int) (umcVar.f * this.W);
            umcVar.Y = i;
            int i2 = (int) (umcVar.g * this.H);
            umcVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                umcVar.Z = i2;
                umcVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                umcVar.Y = i;
                umcVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = umcVar.b;
            if ((b & 1) != 0) {
                if (i <= 0 || i3 <= 0) {
                    return;
                }
                umcVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                RLottieNative a = RLottieNative.a(umcVar.j, null, null, null, 0, null);
                umcVar.D = a;
                umcVar.F = a != null ? a.a[1] / this.fps : 0.0f;
            } else if ((b & 4) != 0) {
                umcVar.L = false;
                en enVar = new en(new File(umcVar.j), true, 0L, 0, null, null, null, 0L, djc.t0, true, 512, 512, null, 0, true);
                umcVar.K = enVar;
                umcVar.F = enVar.d[5] / this.fps;
                umcVar.E = 1.0f;
                enVar.r(true);
            } else {
                String str = umcVar.j;
                if (!TextUtils.isEmpty(umcVar.t) && (umcVar.b & 16) != 0) {
                    str = umcVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (umcVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                umcVar.G = decodeFile;
                if (umcVar.a == 2 && decodeFile != null) {
                    umcVar.s = am.M(12.0f) / Math.min(umcVar.q, umcVar.r);
                    Pair O0 = am.O0(umcVar.j);
                    umcVar.e = (float) (umcVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f = umcVar.c;
                        float f2 = umcVar.f;
                        float f3 = (f2 / 2.0f) + f;
                        float f4 = umcVar.d;
                        float f5 = umcVar.g;
                        float f6 = (f5 / 2.0f) + f4;
                        float f7 = this.W;
                        float f8 = this.H;
                        float f9 = (f2 * f7) / f8;
                        float f10 = (f5 * f8) / f7;
                        umcVar.f = f10;
                        umcVar.g = f9;
                        umcVar.c = f3 - (f10 / 2.0f);
                        umcVar.d = f6 - (f9 / 2.0f);
                    }
                    applyRoundRadius(umcVar, umcVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / umcVar.G.getHeight();
                    if (width > 1.0f) {
                        float f11 = umcVar.g;
                        float f12 = f11 / width;
                        umcVar.d = kq1.y(f11, f12, 2.0f, umcVar.d);
                        umcVar.g = f12;
                    } else if (width < 1.0f) {
                        float f13 = umcVar.f;
                        float f14 = width * f13;
                        umcVar.c = kq1.y(f13, f14, 2.0f, umcVar.c);
                        umcVar.f = f14;
                    }
                }
            }
            setupMatrix(umcVar);
        }

        private void initTextEntity(final umc umcVar) {
            int i;
            xx3[] xx3VarArr;
            Typeface b;
            final ww3 ww3Var = new ww3(org.telegram.messenger.a.b);
            ww3Var.getPaint().setAntiAlias(true);
            ww3Var.H = false;
            ww3Var.setBackgroundColor(0);
            ww3Var.setPadding(am.M(7.0f), am.M(7.0f), am.M(7.0f), am.M(7.0f));
            c38 c38Var = umcVar.n;
            if (c38Var != null && (b = c38Var.b()) != null) {
                ww3Var.setTypeface(b);
            }
            ww3Var.setTextSize(0, umcVar.m);
            SpannableString spannableString = new SpannableString(umcVar.j);
            ArrayList arrayList = umcVar.k;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                final tmc tmcVar = (tmc) arrayList.get(i2);
                if (tmcVar.a != null) {
                    umc umcVar2 = new umc();
                    tmcVar.b = umcVar2;
                    umcVar2.j = tmcVar.a;
                    umcVar2.b = tmcVar.c;
                    an anVar = new an(0L, 1.0f, ww3Var.getPaint().getFontMetricsInt()) { // from class: org.telegram.messenger.video.WebmEncoder.FrameDrawer.1
                        @Override // an, android.text.style.ReplacementSpan
                        public void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
                            super.draw(canvas, charSequence, i4, i5, f, i6, i7, i8, paint);
                            umc umcVar3 = umcVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (ww3Var.getPaddingLeft() + f)) / umcVar3.q) * umcVar3.f) + umcVar.c;
                            float f2 = umcVar3.d;
                            umc umcVar4 = umcVar;
                            float paddingTop = (((i8 - i6) / 2.0f) + (ww3Var.getPaddingTop() + i6)) / umcVar4.r;
                            float f3 = umcVar4.g;
                            float f4 = (paddingTop * f3) + f2;
                            if (umcVar4.e != 0.0f) {
                                float f5 = (umcVar4.f / 2.0f) + umcVar4.c;
                                float f6 = (f3 / 2.0f) + umcVar4.d;
                                float f7 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f5;
                                double d2 = (f4 - f6) / f7;
                                paddingLeft = ((float) ((Math.cos(-umcVar.e) * d) - (Math.sin(-umcVar.e) * d2))) + f5;
                                f4 = (((float) zr8.d(-umcVar.e, d2, Math.sin(-umcVar.e) * d)) * f7) + f6;
                            }
                            umc umcVar5 = tmcVar.b;
                            float f8 = this.measuredSize;
                            umc umcVar6 = umcVar;
                            float f9 = (f8 / umcVar6.q) * umcVar6.f;
                            umcVar5.f = f9;
                            float f10 = (f8 / umcVar6.r) * umcVar6.g;
                            umcVar5.g = f10;
                            umcVar5.c = paddingLeft - (f9 / 2.0f);
                            umcVar5.d = f4 - (f10 / 2.0f);
                            umcVar5.e = umcVar6.e;
                            if (umcVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(umcVar5);
                            }
                        }
                    };
                    int i4 = tmcVar.offset;
                    spannableString.setSpan(anVar, i4, tmcVar.length + i4, 33);
                }
                i2 = i3;
            }
            CharSequence m = ay3.m(spannableString, ww3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (xx3VarArr = (xx3[]) ((Spanned) m).getSpans(0, m.length(), xx3.class)) != null) {
                for (xx3 xx3Var : xx3VarArr) {
                    xx3Var.b = 0.85f;
                }
            }
            ww3Var.setText(m);
            ww3Var.setTextColor(umcVar.l);
            int i5 = umcVar.p;
            ww3Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
            int i6 = umcVar.p;
            if (i6 != 1) {
                boolean z = jh6.a0;
                i = (i6 == 2 ? !z : z) ? 3 : 2;
            } else {
                i = 4;
            }
            ww3Var.setTextAlignment(i);
            ww3Var.setHorizontallyScrolling(false);
            ww3Var.setImeOptions(TLObject.FLAG_28);
            ww3Var.setFocusableInTouchMode(true);
            ww3Var.setInputType(ww3Var.getInputType() | TLObject.FLAG_14);
            setBreakStrategy(ww3Var);
            byte b2 = umcVar.b;
            if (b2 == 0) {
                ww3Var.setFrameColor(umcVar.l);
                ww3Var.setTextColor(am.B(umcVar.l) >= 0.721f ? -16777216 : -1);
            } else if (b2 == 1) {
                ww3Var.setFrameColor(am.B(umcVar.l) >= 0.25f ? -1728053248 : -1711276033);
                ww3Var.setTextColor(umcVar.l);
            } else if (b2 == 2) {
                ww3Var.setFrameColor(am.B(umcVar.l) >= 0.25f ? -16777216 : -1);
                ww3Var.setTextColor(umcVar.l);
            } else if (b2 == 3) {
                ww3Var.setFrameColor(0);
                ww3Var.setTextColor(umcVar.l);
            }
            ww3Var.measure(View.MeasureSpec.makeMeasureSpec(umcVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(umcVar.r, TLObject.FLAG_30));
            ww3Var.layout(0, 0, umcVar.q, umcVar.r);
            umcVar.G = Bitmap.createBitmap(umcVar.q, umcVar.r, Bitmap.Config.ARGB_8888);
            ww3Var.draw(new Canvas(umcVar.G));
            setupMatrix(umcVar);
        }

        private void setupMatrix(umc umcVar) {
            en enVar;
            Matrix matrix = new Matrix();
            umcVar.H = matrix;
            Bitmap bitmap = umcVar.G;
            if (bitmap == null && (enVar = umcVar.K) != null) {
                bn bnVar = enVar.w;
                bitmap = bnVar != null ? bnVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (umcVar.a != 1 && (umcVar.b & 2) != 0) {
                umcVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            umcVar.H.postScale(umcVar.f * this.W, umcVar.g * this.H);
            umcVar.H.postTranslate(umcVar.c * this.W, umcVar.d * this.H);
            umcVar.H.postRotate((float) (((-umcVar.e) / 3.141592653589793d) * 180.0d), ((umcVar.f / 2.0f) + umcVar.c) * this.W, ((umcVar.g / 2.0f) + umcVar.d) * this.H);
        }

        public void draw(Canvas canvas, int i) {
            canvas.drawPaint(this.clearPaint);
            canvas.save();
            canvas.clipPath(this.clipPath);
            Bitmap bitmap = this.photo;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            }
            long j = (1000000000 / this.fps) * i;
            int size = this.mediaEntities.size();
            for (int i2 = 0; i2 < size; i2++) {
                umc umcVar = this.mediaEntities.get(i2);
                drawEntity(canvas, umcVar, umcVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(ww3 ww3Var) {
            ww3Var.setBreakStrategy(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean convert(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams, int i) {
        long j;
        boolean z;
        long length;
        bu6 bu6Var;
        int i2;
        int i3;
        bu6 bu6Var2;
        int i4 = convertVideoParams.resultWidth;
        int i5 = convertVideoParams.resultHeight;
        long createEncoder = createEncoder(convertVideoParams.cacheFile.getAbsolutePath(), i4, i5, convertVideoParams.framerate, convertVideoParams.bitrate);
        boolean z2 = true;
        if (createEncoder == 0) {
            return true;
        }
        Bitmap bitmap = null;
        try {
            try {
                bitmap = Bitmap.createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bitmap.getByteCount());
                Canvas canvas = new Canvas(bitmap);
                FrameDrawer frameDrawer = new FrameDrawer(convertVideoParams);
                int ceil = (int) Math.ceil((convertVideoParams.duration / 1000.0d) * convertVideoParams.framerate);
                int i6 = 0;
                while (i6 < ceil) {
                    frameDrawer.draw(canvas, i6);
                    bitmap.copyPixelsToBuffer(allocateDirect);
                    allocateDirect.flip();
                    if (!writeFrame(createEncoder, allocateDirect, i4, i5)) {
                        try {
                            lf4.b("webm writeFile error at " + i6 + "/" + ceil);
                            stop(createEncoder);
                            bitmap.recycle();
                            return z2;
                        } catch (Exception e) {
                            e = e;
                            j = createEncoder;
                            lf4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            bu6Var = convertVideoParams.callback;
                            if (bu6Var != null) {
                            }
                            lf4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    }
                    bu6 bu6Var3 = convertVideoParams.callback;
                    if (bu6Var3 != null) {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                        try {
                            try {
                                ((i80) bu6Var3).l(Math.min(261120L, convertVideoParams.cacheFile.length()), i6 / ceil);
                            } catch (Throwable th) {
                                th = th;
                                stop(j);
                                if (bitmap != null) {
                                }
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            lf4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            bu6Var = convertVideoParams.callback;
                            if (bu6Var != null) {
                            }
                            lf4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    } else {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                    }
                    if (i6 % 3 == 0 && (bu6Var2 = convertVideoParams.callback) != null) {
                        boolean z3 = ((wmc) ((i80) bu6Var2).b).V;
                    }
                    i6++;
                    i5 = i3;
                    i4 = i2;
                    createEncoder = j;
                    z2 = true;
                }
                stop(createEncoder);
                bitmap.recycle();
                z = false;
            } catch (Throwable th2) {
                th = th2;
                j = createEncoder;
                stop(j);
                if (bitmap != null) {
                    bitmap.recycle();
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            j = createEncoder;
        }
        length = convertVideoParams.cacheFile.length();
        if (i > 0 || length <= 261120) {
            bu6Var = convertVideoParams.callback;
            if (bu6Var != null) {
                ((i80) bu6Var).l(length, 1.0f);
            }
            lf4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
            return z;
        }
        int i7 = convertVideoParams.bitrate;
        convertVideoParams.bitrate = (int) ((261120.0f / length) * 0.9f * i7);
        convertVideoParams.cacheFile.delete();
        lf4.b("webm encoded too much, got " + length + ", old bitrate = " + i7 + " new bitrate = " + convertVideoParams.bitrate);
        return convert(convertVideoParams, i - 1);
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
