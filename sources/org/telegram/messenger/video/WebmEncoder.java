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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class WebmEncoder {

    /* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
    public static class FrameDrawer {
        private final int H;
        private final int W;
        private final Paint bitmapPaint;
        private final Paint clearPaint;
        private final Path clipPath;
        private final int fps;
        private final ArrayList<jmc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<jmc> arrayList = new ArrayList<>();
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
                jmc jmcVar = this.mediaEntities.get(i3);
                byte b = jmcVar.a;
                if (b == 0 || b == 2 || b == 5) {
                    initStickerEntity(jmcVar);
                } else if (b == 1) {
                    initTextEntity(jmcVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(jmc jmcVar, Bitmap bitmap, int i) {
            if (bitmap == null || jmcVar == null) {
                return;
            }
            if (jmcVar.s == 0.0f && i == 0) {
                return;
            }
            if (jmcVar.M == null) {
                jmcVar.M = new Canvas(bitmap);
            }
            if (jmcVar.s != 0.0f) {
                if (this.path == null) {
                    this.path = new Path();
                }
                if (this.xRefPaint == null) {
                    Paint paint = new Paint(1);
                    this.xRefPaint = paint;
                    paint.setColor(-16777216);
                    this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                }
                float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * jmcVar.s;
                this.path.rewind();
                this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                this.path.toggleInverseFillType();
                jmcVar.M.drawPath(this.path, this.xRefPaint);
            }
            if (i != 0) {
                if (this.textColorPaint == null) {
                    Paint paint2 = new Paint(1);
                    this.textColorPaint = paint2;
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                }
                this.textColorPaint.setColor(i);
                jmcVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
            }
        }

        private void drawEntity(Canvas canvas, jmc jmcVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            jmc jmcVar2;
            ym ymVar;
            RLottieNative rLottieNative = jmcVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap = jmcVar.G;
                if (bitmap == null || jmcVar.Y <= 0 || jmcVar.Z <= 0) {
                    return;
                }
                rLottieNative.c((int) jmcVar.E, bitmap, true);
                Bitmap bitmap2 = jmcVar.G;
                if ((jmcVar.b & 8) == 0) {
                    i = 0;
                }
                applyRoundRadius(jmcVar, bitmap2, i);
                canvas.drawBitmap(jmcVar.G, jmcVar.H, this.bitmapPaint);
                float f = jmcVar.E + jmcVar.F;
                jmcVar.E = f;
                if (f >= jmcVar.D.a[0]) {
                    jmcVar.E = 0.0f;
                    return;
                }
                return;
            }
            if (jmcVar.K != null) {
                float f2 = jmcVar.E;
                int i3 = (int) f2;
                float f3 = f2 + jmcVar.F;
                jmcVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    ymVar = jmcVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    ymVar.r(true);
                    i4--;
                }
                vm vmVar = ymVar.w;
                Bitmap bitmap3 = vmVar != null ? vmVar.b : null;
                if (bitmap3 != null) {
                    canvas.drawBitmap(bitmap3, jmcVar.H, this.bitmapPaint);
                    return;
                }
                return;
            }
            canvas.drawBitmap(jmcVar.G, jmcVar.H, this.bitmapPaint);
            ArrayList arrayList = jmcVar.k;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            while (i2 < jmcVar.k.size()) {
                imc imcVar = (imc) jmcVar.k.get(i2);
                if (imcVar == null || (jmcVar2 = imcVar.b) == null) {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                } else {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                    frameDrawer.drawEntity(canvas2, jmcVar2, jmcVar.l, j2);
                }
                i2++;
                this = frameDrawer;
                canvas = canvas2;
                j = j2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void initStickerEntity(jmc jmcVar) {
            int i = (int) (jmcVar.f * this.W);
            jmcVar.Y = i;
            int i2 = (int) (jmcVar.g * this.H);
            jmcVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                jmcVar.Z = i2;
                jmcVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                jmcVar.Y = i;
                jmcVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = jmcVar.b;
            if ((b & 1) != 0) {
                if (i <= 0 || i3 <= 0) {
                    return;
                }
                jmcVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                RLottieNative a = RLottieNative.a(jmcVar.j, null, null, null, 0, null);
                jmcVar.D = a;
                jmcVar.F = a != null ? a.a[1] / this.fps : 0.0f;
            } else if ((b & 4) != 0) {
                jmcVar.L = false;
                ym ymVar = new ym(new File(jmcVar.j), true, 0L, 0, null, null, null, 0L, uic.t0, true, 512, 512, null, 0, true);
                jmcVar.K = ymVar;
                jmcVar.F = ymVar.d[5] / this.fps;
                jmcVar.E = 1.0f;
                ymVar.r(true);
            } else {
                String str = jmcVar.j;
                if (!TextUtils.isEmpty(jmcVar.t) && (jmcVar.b & 16) != 0) {
                    str = jmcVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (jmcVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                jmcVar.G = decodeFile;
                if (jmcVar.a == 2 && decodeFile != null) {
                    jmcVar.s = ul.M(12.0f) / Math.min(jmcVar.q, jmcVar.r);
                    Pair O0 = ul.O0(jmcVar.j);
                    jmcVar.e = (float) (jmcVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f = jmcVar.c;
                        float f2 = jmcVar.f;
                        float f3 = (f2 / 2.0f) + f;
                        float f4 = jmcVar.d;
                        float f5 = jmcVar.g;
                        float f6 = (f5 / 2.0f) + f4;
                        float f7 = this.W;
                        float f8 = this.H;
                        float f9 = (f2 * f7) / f8;
                        float f10 = (f5 * f8) / f7;
                        jmcVar.f = f10;
                        jmcVar.g = f9;
                        jmcVar.c = f3 - (f10 / 2.0f);
                        jmcVar.d = f6 - (f9 / 2.0f);
                    }
                    applyRoundRadius(jmcVar, jmcVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / jmcVar.G.getHeight();
                    if (width > 1.0f) {
                        float f11 = jmcVar.g;
                        float f12 = f11 / width;
                        jmcVar.d = iq1.y(f11, f12, 2.0f, jmcVar.d);
                        jmcVar.g = f12;
                    } else if (width < 1.0f) {
                        float f13 = jmcVar.f;
                        float f14 = width * f13;
                        jmcVar.c = iq1.y(f13, f14, 2.0f, jmcVar.c);
                        jmcVar.f = f14;
                    }
                }
            }
            setupMatrix(jmcVar);
        }

        private void initTextEntity(final jmc jmcVar) {
            int i;
            vx3[] vx3VarArr;
            Typeface b;
            final uw3 uw3Var = new uw3(org.telegram.messenger.a.b);
            uw3Var.getPaint().setAntiAlias(true);
            uw3Var.H = false;
            uw3Var.setBackgroundColor(0);
            uw3Var.setPadding(ul.M(7.0f), ul.M(7.0f), ul.M(7.0f), ul.M(7.0f));
            i28 i28Var = jmcVar.n;
            if (i28Var != null && (b = i28Var.b()) != null) {
                uw3Var.setTypeface(b);
            }
            uw3Var.setTextSize(0, jmcVar.m);
            SpannableString spannableString = new SpannableString(jmcVar.j);
            ArrayList arrayList = jmcVar.k;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                final imc imcVar = (imc) arrayList.get(i2);
                if (imcVar.a != null) {
                    jmc jmcVar2 = new jmc();
                    imcVar.b = jmcVar2;
                    jmcVar2.j = imcVar.a;
                    jmcVar2.b = imcVar.c;
                    um umVar = new um(0L, 1.0f, uw3Var.getPaint().getFontMetricsInt()) { // from class: org.telegram.messenger.video.WebmEncoder.FrameDrawer.1
                        @Override // um, android.text.style.ReplacementSpan
                        public void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
                            super.draw(canvas, charSequence, i4, i5, f, i6, i7, i8, paint);
                            jmc jmcVar3 = jmcVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (uw3Var.getPaddingLeft() + f)) / jmcVar3.q) * jmcVar3.f) + jmcVar.c;
                            float f2 = jmcVar3.d;
                            jmc jmcVar4 = jmcVar;
                            float paddingTop = (((i8 - i6) / 2.0f) + (uw3Var.getPaddingTop() + i6)) / jmcVar4.r;
                            float f3 = jmcVar4.g;
                            float f4 = (paddingTop * f3) + f2;
                            if (jmcVar4.e != 0.0f) {
                                float f5 = (jmcVar4.f / 2.0f) + jmcVar4.c;
                                float f6 = (f3 / 2.0f) + jmcVar4.d;
                                float f7 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f5;
                                double d2 = (f4 - f6) / f7;
                                paddingLeft = ((float) ((Math.cos(-jmcVar.e) * d) - (Math.sin(-jmcVar.e) * d2))) + f5;
                                f4 = (((float) er8.d(-jmcVar.e, d2, Math.sin(-jmcVar.e) * d)) * f7) + f6;
                            }
                            jmc jmcVar5 = imcVar.b;
                            float f8 = this.measuredSize;
                            jmc jmcVar6 = jmcVar;
                            float f9 = (f8 / jmcVar6.q) * jmcVar6.f;
                            jmcVar5.f = f9;
                            float f10 = (f8 / jmcVar6.r) * jmcVar6.g;
                            jmcVar5.g = f10;
                            jmcVar5.c = paddingLeft - (f9 / 2.0f);
                            jmcVar5.d = f4 - (f10 / 2.0f);
                            jmcVar5.e = jmcVar6.e;
                            if (jmcVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(jmcVar5);
                            }
                        }
                    };
                    int i4 = imcVar.offset;
                    spannableString.setSpan(umVar, i4, imcVar.length + i4, 33);
                }
                i2 = i3;
            }
            CharSequence m = yx3.m(spannableString, uw3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (vx3VarArr = (vx3[]) ((Spanned) m).getSpans(0, m.length(), vx3.class)) != null) {
                for (vx3 vx3Var : vx3VarArr) {
                    vx3Var.b = 0.85f;
                }
            }
            uw3Var.setText(m);
            uw3Var.setTextColor(jmcVar.l);
            int i5 = jmcVar.p;
            uw3Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
            int i6 = jmcVar.p;
            if (i6 != 1) {
                boolean z = fg6.a0;
                i = (i6 == 2 ? !z : z) ? 3 : 2;
            } else {
                i = 4;
            }
            uw3Var.setTextAlignment(i);
            uw3Var.setHorizontallyScrolling(false);
            uw3Var.setImeOptions(TLObject.FLAG_28);
            uw3Var.setFocusableInTouchMode(true);
            uw3Var.setInputType(uw3Var.getInputType() | TLObject.FLAG_14);
            setBreakStrategy(uw3Var);
            byte b2 = jmcVar.b;
            if (b2 == 0) {
                uw3Var.setFrameColor(jmcVar.l);
                uw3Var.setTextColor(ul.B(jmcVar.l) >= 0.721f ? -16777216 : -1);
            } else if (b2 == 1) {
                uw3Var.setFrameColor(ul.B(jmcVar.l) >= 0.25f ? -1728053248 : -1711276033);
                uw3Var.setTextColor(jmcVar.l);
            } else if (b2 == 2) {
                uw3Var.setFrameColor(ul.B(jmcVar.l) >= 0.25f ? -16777216 : -1);
                uw3Var.setTextColor(jmcVar.l);
            } else if (b2 == 3) {
                uw3Var.setFrameColor(0);
                uw3Var.setTextColor(jmcVar.l);
            }
            uw3Var.measure(View.MeasureSpec.makeMeasureSpec(jmcVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(jmcVar.r, TLObject.FLAG_30));
            uw3Var.layout(0, 0, jmcVar.q, jmcVar.r);
            jmcVar.G = Bitmap.createBitmap(jmcVar.q, jmcVar.r, Bitmap.Config.ARGB_8888);
            uw3Var.draw(new Canvas(jmcVar.G));
            setupMatrix(jmcVar);
        }

        private void setupMatrix(jmc jmcVar) {
            ym ymVar;
            Matrix matrix = new Matrix();
            jmcVar.H = matrix;
            Bitmap bitmap = jmcVar.G;
            if (bitmap == null && (ymVar = jmcVar.K) != null) {
                vm vmVar = ymVar.w;
                bitmap = vmVar != null ? vmVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (jmcVar.a != 1 && (jmcVar.b & 2) != 0) {
                jmcVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            jmcVar.H.postScale(jmcVar.f * this.W, jmcVar.g * this.H);
            jmcVar.H.postTranslate(jmcVar.c * this.W, jmcVar.d * this.H);
            jmcVar.H.postRotate((float) (((-jmcVar.e) / 3.141592653589793d) * 180.0d), ((jmcVar.f / 2.0f) + jmcVar.c) * this.W, ((jmcVar.g / 2.0f) + jmcVar.d) * this.H);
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
                jmc jmcVar = this.mediaEntities.get(i2);
                drawEntity(canvas, jmcVar, jmcVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(uw3 uw3Var) {
            uw3Var.setBreakStrategy(0);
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
        it6 it6Var;
        int i2;
        int i3;
        it6 it6Var2;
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
                            if4.b("webm writeFile error at " + i6 + "/" + ceil);
                            stop(createEncoder);
                            bitmap.recycle();
                            return z2;
                        } catch (Exception e) {
                            e = e;
                            j = createEncoder;
                            if4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            it6Var = convertVideoParams.callback;
                            if (it6Var != null) {
                            }
                            if4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    }
                    it6 it6Var3 = convertVideoParams.callback;
                    if (it6Var3 != null) {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                        try {
                            try {
                                ((d80) it6Var3).l(Math.min(261120L, convertVideoParams.cacheFile.length()), i6 / ceil);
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
                            if4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            it6Var = convertVideoParams.callback;
                            if (it6Var != null) {
                            }
                            if4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    } else {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                    }
                    if (i6 % 3 == 0 && (it6Var2 = convertVideoParams.callback) != null) {
                        boolean z3 = ((lmc) ((d80) it6Var2).b).V;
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
            it6Var = convertVideoParams.callback;
            if (it6Var != null) {
                ((d80) it6Var).l(length, 1.0f);
            }
            if4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
            return z;
        }
        int i7 = convertVideoParams.bitrate;
        convertVideoParams.bitrate = (int) ((261120.0f / length) * 0.9f * i7);
        convertVideoParams.cacheFile.delete();
        if4.b("webm encoded too much, got " + length + ", old bitrate = " + i7 + " new bitrate = " + convertVideoParams.bitrate);
        return convert(convertVideoParams, i - 1);
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
