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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class WebmEncoder {

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class FrameDrawer {
        private final int H;
        private final int W;
        private final Paint bitmapPaint;
        private final Paint clearPaint;
        private final Path clipPath;
        private final int fps;
        private final ArrayList<zyc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<zyc> arrayList = new ArrayList<>();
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
                zyc zycVar = this.mediaEntities.get(i3);
                byte b = zycVar.a;
                if (b == 0 || b == 2 || b == 5) {
                    initStickerEntity(zycVar);
                } else if (b == 1) {
                    initTextEntity(zycVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(zyc zycVar, Bitmap bitmap, int i) {
            if (bitmap == null || zycVar == null) {
                return;
            }
            if (zycVar.s == 0.0f && i == 0) {
                return;
            }
            if (zycVar.M == null) {
                zycVar.M = new Canvas(bitmap);
            }
            if (zycVar.s != 0.0f) {
                if (this.path == null) {
                    this.path = new Path();
                }
                if (this.xRefPaint == null) {
                    Paint paint = new Paint(1);
                    this.xRefPaint = paint;
                    paint.setColor(-16777216);
                    this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                }
                float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * zycVar.s;
                this.path.rewind();
                this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                this.path.toggleInverseFillType();
                zycVar.M.drawPath(this.path, this.xRefPaint);
            }
            if (i != 0) {
                if (this.textColorPaint == null) {
                    Paint paint2 = new Paint(1);
                    this.textColorPaint = paint2;
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                }
                this.textColorPaint.setColor(i);
                zycVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
            }
        }

        private void drawEntity(Canvas canvas, zyc zycVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            zyc zycVar2;
            ho hoVar;
            RLottieNative rLottieNative = zycVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap = zycVar.G;
                if (bitmap == null || zycVar.Y <= 0 || zycVar.Z <= 0) {
                    return;
                }
                rLottieNative.c((int) zycVar.E, bitmap, true);
                Bitmap bitmap2 = zycVar.G;
                if ((zycVar.b & 8) == 0) {
                    i = 0;
                }
                applyRoundRadius(zycVar, bitmap2, i);
                canvas.drawBitmap(zycVar.G, zycVar.H, this.bitmapPaint);
                float f = zycVar.E + zycVar.F;
                zycVar.E = f;
                if (f >= zycVar.D.a[0]) {
                    zycVar.E = 0.0f;
                    return;
                }
                return;
            }
            if (zycVar.K != null) {
                float f2 = zycVar.E;
                int i3 = (int) f2;
                float f3 = f2 + zycVar.F;
                zycVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    hoVar = zycVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    hoVar.r(true);
                    i4--;
                }
                eo eoVar = hoVar.w;
                Bitmap bitmap3 = eoVar != null ? eoVar.b : null;
                if (bitmap3 != null) {
                    canvas.drawBitmap(bitmap3, zycVar.H, this.bitmapPaint);
                    return;
                }
                return;
            }
            canvas.drawBitmap(zycVar.G, zycVar.H, this.bitmapPaint);
            ArrayList arrayList = zycVar.k;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            while (i2 < zycVar.k.size()) {
                yyc yycVar = (yyc) zycVar.k.get(i2);
                if (yycVar == null || (zycVar2 = yycVar.b) == null) {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                } else {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                    frameDrawer.drawEntity(canvas2, zycVar2, zycVar.l, j2);
                }
                i2++;
                this = frameDrawer;
                canvas = canvas2;
                j = j2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void initStickerEntity(zyc zycVar) {
            int i = (int) (zycVar.f * this.W);
            zycVar.Y = i;
            int i2 = (int) (zycVar.g * this.H);
            zycVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                zycVar.Z = i2;
                zycVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                zycVar.Y = i;
                zycVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = zycVar.b;
            if ((b & 1) != 0) {
                if (i <= 0 || i3 <= 0) {
                    return;
                }
                zycVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                RLottieNative a = RLottieNative.a(zycVar.j, null, null, null, 0, null);
                zycVar.D = a;
                zycVar.F = a != null ? a.a[1] / this.fps : 0.0f;
            } else if ((b & 4) != 0) {
                zycVar.L = false;
                ho hoVar = new ho(new File(zycVar.j), true, 0L, 0, null, null, null, 0L, yuc.w0, true, 512, 512, null, 0, true);
                zycVar.K = hoVar;
                zycVar.F = hoVar.d[5] / this.fps;
                zycVar.E = 1.0f;
                hoVar.r(true);
            } else {
                String str = zycVar.j;
                if (!TextUtils.isEmpty(zycVar.t) && (zycVar.b & 16) != 0) {
                    str = zycVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (zycVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                zycVar.G = decodeFile;
                if (zycVar.a == 2 && decodeFile != null) {
                    zycVar.s = cn.M(12.0f) / Math.min(zycVar.q, zycVar.r);
                    Pair P0 = cn.P0(zycVar.j);
                    zycVar.e = (float) (zycVar.e - Math.toRadians(((Integer) P0.first).intValue()));
                    if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
                        float f = zycVar.c;
                        float f2 = zycVar.f;
                        float f3 = (f2 / 2.0f) + f;
                        float f4 = zycVar.d;
                        float f5 = zycVar.g;
                        float f6 = (f5 / 2.0f) + f4;
                        float f7 = this.W;
                        float f8 = this.H;
                        float f9 = (f2 * f7) / f8;
                        float f10 = (f5 * f8) / f7;
                        zycVar.f = f10;
                        zycVar.g = f9;
                        zycVar.c = f3 - (f10 / 2.0f);
                        zycVar.d = f6 - (f9 / 2.0f);
                    }
                    applyRoundRadius(zycVar, zycVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / zycVar.G.getHeight();
                    if (width > 1.0f) {
                        float f11 = zycVar.g;
                        float f12 = f11 / width;
                        zycVar.d = bs1.x(f11, f12, 2.0f, zycVar.d);
                        zycVar.g = f12;
                    } else if (width < 1.0f) {
                        float f13 = zycVar.f;
                        float f14 = width * f13;
                        zycVar.c = bs1.x(f13, f14, 2.0f, zycVar.c);
                        zycVar.f = f14;
                    }
                }
            }
            setupMatrix(zycVar);
        }

        private void initTextEntity(final zyc zycVar) {
            int i;
            p24[] p24VarArr;
            Typeface b;
            final f14 f14Var = new f14(org.telegram.messenger.a.b);
            f14Var.getPaint().setAntiAlias(true);
            f14Var.K = false;
            f14Var.setBackgroundColor(0);
            f14Var.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
            ob8 ob8Var = zycVar.n;
            if (ob8Var != null && (b = ob8Var.b()) != null) {
                f14Var.setTypeface(b);
            }
            f14Var.setTextSize(0, zycVar.m);
            SpannableString spannableString = new SpannableString(zycVar.j);
            ArrayList arrayList = zycVar.k;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                final yyc yycVar = (yyc) arrayList.get(i2);
                if (yycVar.a != null) {
                    zyc zycVar2 = new zyc();
                    yycVar.b = zycVar2;
                    zycVar2.j = yycVar.a;
                    zycVar2.b = yycVar.c;
                    co coVar = new co(0L, 1.0f, f14Var.getPaint().getFontMetricsInt()) { // from class: org.telegram.messenger.video.WebmEncoder.FrameDrawer.1
                        @Override // co, android.text.style.ReplacementSpan
                        public void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
                            super.draw(canvas, charSequence, i4, i5, f, i6, i7, i8, paint);
                            zyc zycVar3 = zycVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (f14Var.getPaddingLeft() + f)) / zycVar3.q) * zycVar3.f) + zycVar.c;
                            float f2 = zycVar3.d;
                            zyc zycVar4 = zycVar;
                            float paddingTop = (((i8 - i6) / 2.0f) + (f14Var.getPaddingTop() + i6)) / zycVar4.r;
                            float f3 = zycVar4.g;
                            float f4 = (paddingTop * f3) + f2;
                            if (zycVar4.e != 0.0f) {
                                float f5 = (zycVar4.f / 2.0f) + zycVar4.c;
                                float f6 = (f3 / 2.0f) + zycVar4.d;
                                float f7 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f5;
                                double d2 = (f4 - f6) / f7;
                                paddingLeft = ((float) ((Math.cos(-zycVar.e) * d) - (Math.sin(-zycVar.e) * d2))) + f5;
                                f4 = (((float) k09.d(-zycVar.e, d2, Math.sin(-zycVar.e) * d)) * f7) + f6;
                            }
                            zyc zycVar5 = yycVar.b;
                            float f8 = this.measuredSize;
                            zyc zycVar6 = zycVar;
                            float f9 = (f8 / zycVar6.q) * zycVar6.f;
                            zycVar5.f = f9;
                            float f10 = (f8 / zycVar6.r) * zycVar6.g;
                            zycVar5.g = f10;
                            zycVar5.c = paddingLeft - (f9 / 2.0f);
                            zycVar5.d = f4 - (f10 / 2.0f);
                            zycVar5.e = zycVar6.e;
                            if (zycVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(zycVar5);
                            }
                        }
                    };
                    int i4 = yycVar.offset;
                    spannableString.setSpan(coVar, i4, yycVar.length + i4, 33);
                }
                i2 = i3;
            }
            CharSequence m = s24.m(spannableString, f14Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (p24VarArr = (p24[]) ((Spanned) m).getSpans(0, m.length(), p24.class)) != null) {
                for (p24 p24Var : p24VarArr) {
                    p24Var.b = 0.85f;
                }
            }
            f14Var.setText(m);
            f14Var.setTextColor(zycVar.l);
            int i5 = zycVar.p;
            f14Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
            int i6 = zycVar.p;
            if (i6 != 1) {
                boolean z = uo6.a0;
                i = (i6 == 2 ? !z : z) ? 3 : 2;
            } else {
                i = 4;
            }
            f14Var.setTextAlignment(i);
            f14Var.setHorizontallyScrolling(false);
            f14Var.setImeOptions(TLObject.FLAG_28);
            f14Var.setFocusableInTouchMode(true);
            f14Var.setInputType(f14Var.getInputType() | TLObject.FLAG_14);
            setBreakStrategy(f14Var);
            byte b2 = zycVar.b;
            if (b2 == 0) {
                f14Var.setFrameColor(zycVar.l);
                f14Var.setTextColor(cn.B(zycVar.l) >= 0.721f ? -16777216 : -1);
            } else if (b2 == 1) {
                f14Var.setFrameColor(cn.B(zycVar.l) >= 0.25f ? -1728053248 : -1711276033);
                f14Var.setTextColor(zycVar.l);
            } else if (b2 == 2) {
                f14Var.setFrameColor(cn.B(zycVar.l) >= 0.25f ? -16777216 : -1);
                f14Var.setTextColor(zycVar.l);
            } else if (b2 == 3) {
                f14Var.setFrameColor(0);
                f14Var.setTextColor(zycVar.l);
            }
            f14Var.measure(View.MeasureSpec.makeMeasureSpec(zycVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(zycVar.r, TLObject.FLAG_30));
            f14Var.layout(0, 0, zycVar.q, zycVar.r);
            zycVar.G = Bitmap.createBitmap(zycVar.q, zycVar.r, Bitmap.Config.ARGB_8888);
            f14Var.draw(new Canvas(zycVar.G));
            setupMatrix(zycVar);
        }

        private void setupMatrix(zyc zycVar) {
            ho hoVar;
            Matrix matrix = new Matrix();
            zycVar.H = matrix;
            Bitmap bitmap = zycVar.G;
            if (bitmap == null && (hoVar = zycVar.K) != null) {
                eo eoVar = hoVar.w;
                bitmap = eoVar != null ? eoVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (zycVar.a != 1 && (zycVar.b & 2) != 0) {
                zycVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            zycVar.H.postScale(zycVar.f * this.W, zycVar.g * this.H);
            zycVar.H.postTranslate(zycVar.c * this.W, zycVar.d * this.H);
            zycVar.H.postRotate((float) (((-zycVar.e) / 3.141592653589793d) * 180.0d), ((zycVar.f / 2.0f) + zycVar.c) * this.W, ((zycVar.g / 2.0f) + zycVar.d) * this.H);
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
                zyc zycVar = this.mediaEntities.get(i2);
                drawEntity(canvas, zycVar, zycVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(f14 f14Var) {
            f14Var.setBreakStrategy(0);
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
        s17 s17Var;
        int i2;
        int i3;
        s17 s17Var2;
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
                            rk4.b("webm writeFile error at " + i6 + "/" + ceil);
                            stop(createEncoder);
                            bitmap.recycle();
                            return z2;
                        } catch (Exception e) {
                            e = e;
                            j = createEncoder;
                            rk4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            s17Var = convertVideoParams.callback;
                            if (s17Var != null) {
                            }
                            rk4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    }
                    s17 s17Var3 = convertVideoParams.callback;
                    if (s17Var3 != null) {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                        try {
                            try {
                                ((u90) s17Var3).l(Math.min(261120L, convertVideoParams.cacheFile.length()), i6 / ceil);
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
                            rk4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            s17Var = convertVideoParams.callback;
                            if (s17Var != null) {
                            }
                            rk4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    } else {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                    }
                    if (i6 % 3 == 0 && (s17Var2 = convertVideoParams.callback) != null) {
                        boolean z3 = ((bzc) ((u90) s17Var2).b).W;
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
            s17Var = convertVideoParams.callback;
            if (s17Var != null) {
                ((u90) s17Var).l(length, 1.0f);
            }
            rk4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
            return z;
        }
        int i7 = convertVideoParams.bitrate;
        convertVideoParams.bitrate = (int) ((261120.0f / length) * 0.9f * i7);
        convertVideoParams.cacheFile.delete();
        rk4.b("webm encoded too much, got " + length + ", old bitrate = " + i7 + " new bitrate = " + convertVideoParams.bitrate);
        return convert(convertVideoParams, i - 1);
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
