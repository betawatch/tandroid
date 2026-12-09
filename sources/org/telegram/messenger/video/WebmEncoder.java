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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class WebmEncoder {

    /* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
    public static class FrameDrawer {
        private final int H;
        private final int W;
        private final Paint bitmapPaint;
        private final Paint clearPaint;
        private final Path clipPath;
        private final int fps;
        private final ArrayList<enc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<enc> arrayList = new ArrayList<>();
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
                enc encVar = this.mediaEntities.get(i3);
                byte b = encVar.a;
                if (b == 0 || b == 2 || b == 5) {
                    initStickerEntity(encVar);
                } else if (b == 1) {
                    initTextEntity(encVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(enc encVar, Bitmap bitmap, int i) {
            if (bitmap == null || encVar == null) {
                return;
            }
            if (encVar.s == 0.0f && i == 0) {
                return;
            }
            if (encVar.M == null) {
                encVar.M = new Canvas(bitmap);
            }
            if (encVar.s != 0.0f) {
                if (this.path == null) {
                    this.path = new Path();
                }
                if (this.xRefPaint == null) {
                    Paint paint = new Paint(1);
                    this.xRefPaint = paint;
                    paint.setColor(-16777216);
                    this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                }
                float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * encVar.s;
                this.path.rewind();
                this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                this.path.toggleInverseFillType();
                encVar.M.drawPath(this.path, this.xRefPaint);
            }
            if (i != 0) {
                if (this.textColorPaint == null) {
                    Paint paint2 = new Paint(1);
                    this.textColorPaint = paint2;
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                }
                this.textColorPaint.setColor(i);
                encVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
            }
        }

        private void drawEntity(Canvas canvas, enc encVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            enc encVar2;
            fn fnVar;
            RLottieNative rLottieNative = encVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap = encVar.G;
                if (bitmap == null || encVar.Y <= 0 || encVar.Z <= 0) {
                    return;
                }
                rLottieNative.c((int) encVar.E, bitmap, true);
                Bitmap bitmap2 = encVar.G;
                if ((encVar.b & 8) == 0) {
                    i = 0;
                }
                applyRoundRadius(encVar, bitmap2, i);
                canvas.drawBitmap(encVar.G, encVar.H, this.bitmapPaint);
                float f = encVar.E + encVar.F;
                encVar.E = f;
                if (f >= encVar.D.a[0]) {
                    encVar.E = 0.0f;
                    return;
                }
                return;
            }
            if (encVar.K != null) {
                float f2 = encVar.E;
                int i3 = (int) f2;
                float f3 = f2 + encVar.F;
                encVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    fnVar = encVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    fnVar.r(true);
                    i4--;
                }
                cn cnVar = fnVar.w;
                Bitmap bitmap3 = cnVar != null ? cnVar.b : null;
                if (bitmap3 != null) {
                    canvas.drawBitmap(bitmap3, encVar.H, this.bitmapPaint);
                    return;
                }
                return;
            }
            canvas.drawBitmap(encVar.G, encVar.H, this.bitmapPaint);
            ArrayList arrayList = encVar.k;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            while (i2 < encVar.k.size()) {
                dnc dncVar = (dnc) encVar.k.get(i2);
                if (dncVar == null || (encVar2 = dncVar.b) == null) {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                } else {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                    frameDrawer.drawEntity(canvas2, encVar2, encVar.l, j2);
                }
                i2++;
                this = frameDrawer;
                canvas = canvas2;
                j = j2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void initStickerEntity(enc encVar) {
            int i = (int) (encVar.f * this.W);
            encVar.Y = i;
            int i2 = (int) (encVar.g * this.H);
            encVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                encVar.Z = i2;
                encVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                encVar.Y = i;
                encVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = encVar.b;
            if ((b & 1) != 0) {
                if (i <= 0 || i3 <= 0) {
                    return;
                }
                encVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                RLottieNative a = RLottieNative.a(encVar.j, null, null, null, 0, null);
                encVar.D = a;
                encVar.F = a != null ? a.a[1] / this.fps : 0.0f;
            } else if ((b & 4) != 0) {
                encVar.L = false;
                fn fnVar = new fn(new File(encVar.j), true, 0L, 0, null, null, null, 0L, njc.t0, true, 512, 512, null, 0, true);
                encVar.K = fnVar;
                encVar.F = fnVar.d[5] / this.fps;
                encVar.E = 1.0f;
                fnVar.r(true);
            } else {
                String str = encVar.j;
                if (!TextUtils.isEmpty(encVar.t) && (encVar.b & 16) != 0) {
                    str = encVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (encVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                encVar.G = decodeFile;
                if (encVar.a == 2 && decodeFile != null) {
                    encVar.s = bm.M(12.0f) / Math.min(encVar.q, encVar.r);
                    Pair O0 = bm.O0(encVar.j);
                    encVar.e = (float) (encVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f = encVar.c;
                        float f2 = encVar.f;
                        float f3 = (f2 / 2.0f) + f;
                        float f4 = encVar.d;
                        float f5 = encVar.g;
                        float f6 = (f5 / 2.0f) + f4;
                        float f7 = this.W;
                        float f8 = this.H;
                        float f9 = (f2 * f7) / f8;
                        float f10 = (f5 * f8) / f7;
                        encVar.f = f10;
                        encVar.g = f9;
                        encVar.c = f3 - (f10 / 2.0f);
                        encVar.d = f6 - (f9 / 2.0f);
                    }
                    applyRoundRadius(encVar, encVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / encVar.G.getHeight();
                    if (width > 1.0f) {
                        float f11 = encVar.g;
                        float f12 = f11 / width;
                        encVar.d = nq1.y(f11, f12, 2.0f, encVar.d);
                        encVar.g = f12;
                    } else if (width < 1.0f) {
                        float f13 = encVar.f;
                        float f14 = width * f13;
                        encVar.c = nq1.y(f13, f14, 2.0f, encVar.c);
                        encVar.f = f14;
                    }
                }
            }
            setupMatrix(encVar);
        }

        private void initTextEntity(final enc encVar) {
            int i;
            ay3[] ay3VarArr;
            Typeface b;
            final yw3 yw3Var = new yw3(org.telegram.messenger.a.b);
            yw3Var.getPaint().setAntiAlias(true);
            yw3Var.H = false;
            yw3Var.setBackgroundColor(0);
            yw3Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
            o38 o38Var = encVar.n;
            if (o38Var != null && (b = o38Var.b()) != null) {
                yw3Var.setTypeface(b);
            }
            yw3Var.setTextSize(0, encVar.m);
            SpannableString spannableString = new SpannableString(encVar.j);
            ArrayList arrayList = encVar.k;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                final dnc dncVar = (dnc) arrayList.get(i2);
                if (dncVar.a != null) {
                    enc encVar2 = new enc();
                    dncVar.b = encVar2;
                    encVar2.j = dncVar.a;
                    encVar2.b = dncVar.c;
                    bn bnVar = new bn(0L, 1.0f, yw3Var.getPaint().getFontMetricsInt()) { // from class: org.telegram.messenger.video.WebmEncoder.FrameDrawer.1
                        @Override // bn, android.text.style.ReplacementSpan
                        public void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
                            super.draw(canvas, charSequence, i4, i5, f, i6, i7, i8, paint);
                            enc encVar3 = encVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (yw3Var.getPaddingLeft() + f)) / encVar3.q) * encVar3.f) + encVar.c;
                            float f2 = encVar3.d;
                            enc encVar4 = encVar;
                            float paddingTop = (((i8 - i6) / 2.0f) + (yw3Var.getPaddingTop() + i6)) / encVar4.r;
                            float f3 = encVar4.g;
                            float f4 = (paddingTop * f3) + f2;
                            if (encVar4.e != 0.0f) {
                                float f5 = (encVar4.f / 2.0f) + encVar4.c;
                                float f6 = (f3 / 2.0f) + encVar4.d;
                                float f7 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f5;
                                double d2 = (f4 - f6) / f7;
                                paddingLeft = ((float) ((Math.cos(-encVar.e) * d) - (Math.sin(-encVar.e) * d2))) + f5;
                                f4 = (((float) js8.d(-encVar.e, d2, Math.sin(-encVar.e) * d)) * f7) + f6;
                            }
                            enc encVar5 = dncVar.b;
                            float f8 = this.measuredSize;
                            enc encVar6 = encVar;
                            float f9 = (f8 / encVar6.q) * encVar6.f;
                            encVar5.f = f9;
                            float f10 = (f8 / encVar6.r) * encVar6.g;
                            encVar5.g = f10;
                            encVar5.c = paddingLeft - (f9 / 2.0f);
                            encVar5.d = f4 - (f10 / 2.0f);
                            encVar5.e = encVar6.e;
                            if (encVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(encVar5);
                            }
                        }
                    };
                    int i4 = dncVar.offset;
                    spannableString.setSpan(bnVar, i4, dncVar.length + i4, 33);
                }
                i2 = i3;
            }
            CharSequence m = dy3.m(spannableString, yw3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (ay3VarArr = (ay3[]) ((Spanned) m).getSpans(0, m.length(), ay3.class)) != null) {
                for (ay3 ay3Var : ay3VarArr) {
                    ay3Var.b = 0.85f;
                }
            }
            yw3Var.setText(m);
            yw3Var.setTextColor(encVar.l);
            int i5 = encVar.p;
            yw3Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
            int i6 = encVar.p;
            if (i6 != 1) {
                boolean z = kh6.a0;
                i = (i6 == 2 ? !z : z) ? 3 : 2;
            } else {
                i = 4;
            }
            yw3Var.setTextAlignment(i);
            yw3Var.setHorizontallyScrolling(false);
            yw3Var.setImeOptions(TLObject.FLAG_28);
            yw3Var.setFocusableInTouchMode(true);
            yw3Var.setInputType(yw3Var.getInputType() | TLObject.FLAG_14);
            setBreakStrategy(yw3Var);
            byte b2 = encVar.b;
            if (b2 == 0) {
                yw3Var.setFrameColor(encVar.l);
                yw3Var.setTextColor(bm.B(encVar.l) >= 0.721f ? -16777216 : -1);
            } else if (b2 == 1) {
                yw3Var.setFrameColor(bm.B(encVar.l) >= 0.25f ? -1728053248 : -1711276033);
                yw3Var.setTextColor(encVar.l);
            } else if (b2 == 2) {
                yw3Var.setFrameColor(bm.B(encVar.l) >= 0.25f ? -16777216 : -1);
                yw3Var.setTextColor(encVar.l);
            } else if (b2 == 3) {
                yw3Var.setFrameColor(0);
                yw3Var.setTextColor(encVar.l);
            }
            yw3Var.measure(View.MeasureSpec.makeMeasureSpec(encVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(encVar.r, TLObject.FLAG_30));
            yw3Var.layout(0, 0, encVar.q, encVar.r);
            encVar.G = Bitmap.createBitmap(encVar.q, encVar.r, Bitmap.Config.ARGB_8888);
            yw3Var.draw(new Canvas(encVar.G));
            setupMatrix(encVar);
        }

        private void setupMatrix(enc encVar) {
            fn fnVar;
            Matrix matrix = new Matrix();
            encVar.H = matrix;
            Bitmap bitmap = encVar.G;
            if (bitmap == null && (fnVar = encVar.K) != null) {
                cn cnVar = fnVar.w;
                bitmap = cnVar != null ? cnVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (encVar.a != 1 && (encVar.b & 2) != 0) {
                encVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            encVar.H.postScale(encVar.f * this.W, encVar.g * this.H);
            encVar.H.postTranslate(encVar.c * this.W, encVar.d * this.H);
            encVar.H.postRotate((float) (((-encVar.e) / 3.141592653589793d) * 180.0d), ((encVar.f / 2.0f) + encVar.c) * this.W, ((encVar.g / 2.0f) + encVar.d) * this.H);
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
                enc encVar = this.mediaEntities.get(i2);
                drawEntity(canvas, encVar, encVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(yw3 yw3Var) {
            yw3Var.setBreakStrategy(0);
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
        nu6 nu6Var;
        int i2;
        int i3;
        nu6 nu6Var2;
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
                            mf4.b("webm writeFile error at " + i6 + "/" + ceil);
                            stop(createEncoder);
                            bitmap.recycle();
                            return z2;
                        } catch (Exception e) {
                            e = e;
                            j = createEncoder;
                            mf4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            nu6Var = convertVideoParams.callback;
                            if (nu6Var != null) {
                            }
                            mf4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    }
                    nu6 nu6Var3 = convertVideoParams.callback;
                    if (nu6Var3 != null) {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                        try {
                            try {
                                ((i80) nu6Var3).l(Math.min(261120L, convertVideoParams.cacheFile.length()), i6 / ceil);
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
                            mf4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            nu6Var = convertVideoParams.callback;
                            if (nu6Var != null) {
                            }
                            mf4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    } else {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                    }
                    if (i6 % 3 == 0 && (nu6Var2 = convertVideoParams.callback) != null) {
                        boolean z3 = ((gnc) ((i80) nu6Var2).b).V;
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
            nu6Var = convertVideoParams.callback;
            if (nu6Var != null) {
                ((i80) nu6Var).l(length, 1.0f);
            }
            mf4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
            return z;
        }
        int i7 = convertVideoParams.bitrate;
        convertVideoParams.bitrate = (int) ((261120.0f / length) * 0.9f * i7);
        convertVideoParams.cacheFile.delete();
        mf4.b("webm encoded too much, got " + length + ", old bitrate = " + i7 + " new bitrate = " + convertVideoParams.bitrate);
        return convert(convertVideoParams, i - 1);
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
