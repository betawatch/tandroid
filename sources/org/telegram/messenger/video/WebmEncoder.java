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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class WebmEncoder {

    /* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
    public static class FrameDrawer {
        private final int H;
        private final int W;
        private final Paint bitmapPaint;
        private final Paint clearPaint;
        private final Path clipPath;
        private final int fps;
        private final ArrayList<dsc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<dsc> arrayList = new ArrayList<>();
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
                dsc dscVar = this.mediaEntities.get(i3);
                byte b = dscVar.a;
                if (b == 0 || b == 2 || b == 5) {
                    initStickerEntity(dscVar);
                } else if (b == 1) {
                    initTextEntity(dscVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(dsc dscVar, Bitmap bitmap, int i) {
            if (bitmap == null || dscVar == null) {
                return;
            }
            if (dscVar.s == 0.0f && i == 0) {
                return;
            }
            if (dscVar.M == null) {
                dscVar.M = new Canvas(bitmap);
            }
            if (dscVar.s != 0.0f) {
                if (this.path == null) {
                    this.path = new Path();
                }
                if (this.xRefPaint == null) {
                    Paint paint = new Paint(1);
                    this.xRefPaint = paint;
                    paint.setColor(-16777216);
                    this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                }
                float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * dscVar.s;
                this.path.rewind();
                this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                this.path.toggleInverseFillType();
                dscVar.M.drawPath(this.path, this.xRefPaint);
            }
            if (i != 0) {
                if (this.textColorPaint == null) {
                    Paint paint2 = new Paint(1);
                    this.textColorPaint = paint2;
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                }
                this.textColorPaint.setColor(i);
                dscVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
            }
        }

        private void drawEntity(Canvas canvas, dsc dscVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            dsc dscVar2;
            fn fnVar;
            RLottieNative rLottieNative = dscVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap = dscVar.G;
                if (bitmap == null || dscVar.Y <= 0 || dscVar.Z <= 0) {
                    return;
                }
                rLottieNative.c((int) dscVar.E, bitmap, true);
                Bitmap bitmap2 = dscVar.G;
                if ((dscVar.b & 8) == 0) {
                    i = 0;
                }
                applyRoundRadius(dscVar, bitmap2, i);
                canvas.drawBitmap(dscVar.G, dscVar.H, this.bitmapPaint);
                float f = dscVar.E + dscVar.F;
                dscVar.E = f;
                if (f >= dscVar.D.a[0]) {
                    dscVar.E = 0.0f;
                    return;
                }
                return;
            }
            if (dscVar.K != null) {
                float f2 = dscVar.E;
                int i3 = (int) f2;
                float f3 = f2 + dscVar.F;
                dscVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    fnVar = dscVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    fnVar.r(true);
                    i4--;
                }
                cn cnVar = fnVar.w;
                Bitmap bitmap3 = cnVar != null ? cnVar.b : null;
                if (bitmap3 != null) {
                    canvas.drawBitmap(bitmap3, dscVar.H, this.bitmapPaint);
                    return;
                }
                return;
            }
            canvas.drawBitmap(dscVar.G, dscVar.H, this.bitmapPaint);
            ArrayList arrayList = dscVar.k;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            while (i2 < dscVar.k.size()) {
                csc cscVar = (csc) dscVar.k.get(i2);
                if (cscVar == null || (dscVar2 = cscVar.b) == null) {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                } else {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                    frameDrawer.drawEntity(canvas2, dscVar2, dscVar.l, j2);
                }
                i2++;
                this = frameDrawer;
                canvas = canvas2;
                j = j2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void initStickerEntity(dsc dscVar) {
            int i = (int) (dscVar.f * this.W);
            dscVar.Y = i;
            int i2 = (int) (dscVar.g * this.H);
            dscVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                dscVar.Z = i2;
                dscVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                dscVar.Y = i;
                dscVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = dscVar.b;
            if ((b & 1) != 0) {
                if (i <= 0 || i3 <= 0) {
                    return;
                }
                dscVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                RLottieNative a = RLottieNative.a(dscVar.j, null, null, null, 0, null);
                dscVar.D = a;
                dscVar.F = a != null ? a.a[1] / this.fps : 0.0f;
            } else if ((b & 4) != 0) {
                dscVar.L = false;
                fn fnVar = new fn(new File(dscVar.j), true, 0L, 0, null, null, null, 0L, znc.t0, true, 512, 512, null, 0, true);
                dscVar.K = fnVar;
                dscVar.F = fnVar.d[5] / this.fps;
                dscVar.E = 1.0f;
                fnVar.r(true);
            } else {
                String str = dscVar.j;
                if (!TextUtils.isEmpty(dscVar.t) && (dscVar.b & 16) != 0) {
                    str = dscVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (dscVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                dscVar.G = decodeFile;
                if (dscVar.a == 2 && decodeFile != null) {
                    dscVar.s = bm.M(12.0f) / Math.min(dscVar.q, dscVar.r);
                    Pair P0 = bm.P0(dscVar.j);
                    dscVar.e = (float) (dscVar.e - Math.toRadians(((Integer) P0.first).intValue()));
                    if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
                        float f = dscVar.c;
                        float f2 = dscVar.f;
                        float f3 = (f2 / 2.0f) + f;
                        float f4 = dscVar.d;
                        float f5 = dscVar.g;
                        float f6 = (f5 / 2.0f) + f4;
                        float f7 = this.W;
                        float f8 = this.H;
                        float f9 = (f2 * f7) / f8;
                        float f10 = (f5 * f8) / f7;
                        dscVar.f = f10;
                        dscVar.g = f9;
                        dscVar.c = f3 - (f10 / 2.0f);
                        dscVar.d = f6 - (f9 / 2.0f);
                    }
                    applyRoundRadius(dscVar, dscVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / dscVar.G.getHeight();
                    if (width > 1.0f) {
                        float f11 = dscVar.g;
                        float f12 = f11 / width;
                        dscVar.d = xr1.y(f11, f12, 2.0f, dscVar.d);
                        dscVar.g = f12;
                    } else if (width < 1.0f) {
                        float f13 = dscVar.f;
                        float f14 = width * f13;
                        dscVar.c = xr1.y(f13, f14, 2.0f, dscVar.c);
                        dscVar.f = f14;
                    }
                }
            }
            setupMatrix(dscVar);
        }

        private void initTextEntity(final dsc dscVar) {
            int i;
            py3[] py3VarArr;
            Typeface b;
            final ox3 ox3Var = new ox3(org.telegram.messenger.a.b);
            ox3Var.getPaint().setAntiAlias(true);
            ox3Var.H = false;
            ox3Var.setBackgroundColor(0);
            ox3Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
            b68 b68Var = dscVar.n;
            if (b68Var != null && (b = b68Var.b()) != null) {
                ox3Var.setTypeface(b);
            }
            ox3Var.setTextSize(0, dscVar.m);
            SpannableString spannableString = new SpannableString(dscVar.j);
            ArrayList arrayList = dscVar.k;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                final csc cscVar = (csc) arrayList.get(i2);
                if (cscVar.a != null) {
                    dsc dscVar2 = new dsc();
                    cscVar.b = dscVar2;
                    dscVar2.j = cscVar.a;
                    dscVar2.b = cscVar.c;
                    bn bnVar = new bn(0L, 1.0f, ox3Var.getPaint().getFontMetricsInt()) { // from class: org.telegram.messenger.video.WebmEncoder.FrameDrawer.1
                        @Override // bn, android.text.style.ReplacementSpan
                        public void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
                            super.draw(canvas, charSequence, i4, i5, f, i6, i7, i8, paint);
                            dsc dscVar3 = dscVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (ox3Var.getPaddingLeft() + f)) / dscVar3.q) * dscVar3.f) + dscVar.c;
                            float f2 = dscVar3.d;
                            dsc dscVar4 = dscVar;
                            float paddingTop = (((i8 - i6) / 2.0f) + (ox3Var.getPaddingTop() + i6)) / dscVar4.r;
                            float f3 = dscVar4.g;
                            float f4 = (paddingTop * f3) + f2;
                            if (dscVar4.e != 0.0f) {
                                float f5 = (dscVar4.f / 2.0f) + dscVar4.c;
                                float f6 = (f3 / 2.0f) + dscVar4.d;
                                float f7 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f5;
                                double d2 = (f4 - f6) / f7;
                                paddingLeft = ((float) ((Math.cos(-dscVar.e) * d) - (Math.sin(-dscVar.e) * d2))) + f5;
                                f4 = (((float) vu8.d(-dscVar.e, d2, Math.sin(-dscVar.e) * d)) * f7) + f6;
                            }
                            dsc dscVar5 = cscVar.b;
                            float f8 = this.measuredSize;
                            dsc dscVar6 = dscVar;
                            float f9 = (f8 / dscVar6.q) * dscVar6.f;
                            dscVar5.f = f9;
                            float f10 = (f8 / dscVar6.r) * dscVar6.g;
                            dscVar5.g = f10;
                            dscVar5.c = paddingLeft - (f9 / 2.0f);
                            dscVar5.d = f4 - (f10 / 2.0f);
                            dscVar5.e = dscVar6.e;
                            if (dscVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(dscVar5);
                            }
                        }
                    };
                    int i4 = cscVar.offset;
                    spannableString.setSpan(bnVar, i4, cscVar.length + i4, 33);
                }
                i2 = i3;
            }
            CharSequence m = sy3.m(spannableString, ox3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (py3VarArr = (py3[]) ((Spanned) m).getSpans(0, m.length(), py3.class)) != null) {
                for (py3 py3Var : py3VarArr) {
                    py3Var.b = 0.85f;
                }
            }
            ox3Var.setText(m);
            ox3Var.setTextColor(dscVar.l);
            int i5 = dscVar.p;
            ox3Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
            int i6 = dscVar.p;
            if (i6 != 1) {
                boolean z = wi6.a0;
                i = (i6 == 2 ? !z : z) ? 3 : 2;
            } else {
                i = 4;
            }
            ox3Var.setTextAlignment(i);
            ox3Var.setHorizontallyScrolling(false);
            ox3Var.setImeOptions(TLObject.FLAG_28);
            ox3Var.setFocusableInTouchMode(true);
            ox3Var.setInputType(ox3Var.getInputType() | TLObject.FLAG_14);
            setBreakStrategy(ox3Var);
            byte b2 = dscVar.b;
            if (b2 == 0) {
                ox3Var.setFrameColor(dscVar.l);
                ox3Var.setTextColor(bm.B(dscVar.l) >= 0.721f ? -16777216 : -1);
            } else if (b2 == 1) {
                ox3Var.setFrameColor(bm.B(dscVar.l) >= 0.25f ? -1728053248 : -1711276033);
                ox3Var.setTextColor(dscVar.l);
            } else if (b2 == 2) {
                ox3Var.setFrameColor(bm.B(dscVar.l) >= 0.25f ? -16777216 : -1);
                ox3Var.setTextColor(dscVar.l);
            } else if (b2 == 3) {
                ox3Var.setFrameColor(0);
                ox3Var.setTextColor(dscVar.l);
            }
            ox3Var.measure(View.MeasureSpec.makeMeasureSpec(dscVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(dscVar.r, TLObject.FLAG_30));
            ox3Var.layout(0, 0, dscVar.q, dscVar.r);
            dscVar.G = Bitmap.createBitmap(dscVar.q, dscVar.r, Bitmap.Config.ARGB_8888);
            ox3Var.draw(new Canvas(dscVar.G));
            setupMatrix(dscVar);
        }

        private void setupMatrix(dsc dscVar) {
            fn fnVar;
            Matrix matrix = new Matrix();
            dscVar.H = matrix;
            Bitmap bitmap = dscVar.G;
            if (bitmap == null && (fnVar = dscVar.K) != null) {
                cn cnVar = fnVar.w;
                bitmap = cnVar != null ? cnVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (dscVar.a != 1 && (dscVar.b & 2) != 0) {
                dscVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            dscVar.H.postScale(dscVar.f * this.W, dscVar.g * this.H);
            dscVar.H.postTranslate(dscVar.c * this.W, dscVar.d * this.H);
            dscVar.H.postRotate((float) (((-dscVar.e) / 3.141592653589793d) * 180.0d), ((dscVar.f / 2.0f) + dscVar.c) * this.W, ((dscVar.g / 2.0f) + dscVar.d) * this.H);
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
                dsc dscVar = this.mediaEntities.get(i2);
                drawEntity(canvas, dscVar, dscVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(ox3 ox3Var) {
            ox3Var.setBreakStrategy(0);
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
        dw6 dw6Var;
        int i2;
        int i3;
        dw6 dw6Var2;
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
                            zf4.b("webm writeFile error at " + i6 + "/" + ceil);
                            stop(createEncoder);
                            bitmap.recycle();
                            return z2;
                        } catch (Exception e) {
                            e = e;
                            j = createEncoder;
                            zf4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            dw6Var = convertVideoParams.callback;
                            if (dw6Var != null) {
                            }
                            zf4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    }
                    dw6 dw6Var3 = convertVideoParams.callback;
                    if (dw6Var3 != null) {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                        try {
                            try {
                                ((j80) dw6Var3).k(Math.min(261120L, convertVideoParams.cacheFile.length()), i6 / ceil);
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
                            zf4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            dw6Var = convertVideoParams.callback;
                            if (dw6Var != null) {
                            }
                            zf4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    } else {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                    }
                    if (i6 % 3 == 0 && (dw6Var2 = convertVideoParams.callback) != null) {
                        boolean z3 = ((fsc) ((j80) dw6Var2).b).V;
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
            dw6Var = convertVideoParams.callback;
            if (dw6Var != null) {
                ((j80) dw6Var).k(length, 1.0f);
            }
            zf4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
            return z;
        }
        int i7 = convertVideoParams.bitrate;
        convertVideoParams.bitrate = (int) ((261120.0f / length) * 0.9f * i7);
        convertVideoParams.cacheFile.delete();
        zf4.b("webm encoded too much, got " + length + ", old bitrate = " + i7 + " new bitrate = " + convertVideoParams.bitrate);
        return convert(convertVideoParams, i - 1);
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
