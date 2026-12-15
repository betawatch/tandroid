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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class WebmEncoder {

    /* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
    public static class FrameDrawer {
        private final int H;
        private final int W;
        private final Paint bitmapPaint;
        private final Paint clearPaint;
        private final Path clipPath;
        private final int fps;
        private final ArrayList<zoc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<zoc> arrayList = new ArrayList<>();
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
                zoc zocVar = this.mediaEntities.get(i3);
                byte b = zocVar.a;
                if (b == 0 || b == 2 || b == 5) {
                    initStickerEntity(zocVar);
                } else if (b == 1) {
                    initTextEntity(zocVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(zoc zocVar, Bitmap bitmap, int i) {
            if (bitmap == null || zocVar == null) {
                return;
            }
            if (zocVar.s == 0.0f && i == 0) {
                return;
            }
            if (zocVar.M == null) {
                zocVar.M = new Canvas(bitmap);
            }
            if (zocVar.s != 0.0f) {
                if (this.path == null) {
                    this.path = new Path();
                }
                if (this.xRefPaint == null) {
                    Paint paint = new Paint(1);
                    this.xRefPaint = paint;
                    paint.setColor(-16777216);
                    this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                }
                float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * zocVar.s;
                this.path.rewind();
                this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                this.path.toggleInverseFillType();
                zocVar.M.drawPath(this.path, this.xRefPaint);
            }
            if (i != 0) {
                if (this.textColorPaint == null) {
                    Paint paint2 = new Paint(1);
                    this.textColorPaint = paint2;
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                }
                this.textColorPaint.setColor(i);
                zocVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
            }
        }

        private void drawEntity(Canvas canvas, zoc zocVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            zoc zocVar2;
            fn fnVar;
            RLottieNative rLottieNative = zocVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap = zocVar.G;
                if (bitmap == null || zocVar.Y <= 0 || zocVar.Z <= 0) {
                    return;
                }
                rLottieNative.c((int) zocVar.E, bitmap, true);
                Bitmap bitmap2 = zocVar.G;
                if ((zocVar.b & 8) == 0) {
                    i = 0;
                }
                applyRoundRadius(zocVar, bitmap2, i);
                canvas.drawBitmap(zocVar.G, zocVar.H, this.bitmapPaint);
                float f = zocVar.E + zocVar.F;
                zocVar.E = f;
                if (f >= zocVar.D.a[0]) {
                    zocVar.E = 0.0f;
                    return;
                }
                return;
            }
            if (zocVar.K != null) {
                float f2 = zocVar.E;
                int i3 = (int) f2;
                float f3 = f2 + zocVar.F;
                zocVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    fnVar = zocVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    fnVar.r(true);
                    i4--;
                }
                cn cnVar = fnVar.w;
                Bitmap bitmap3 = cnVar != null ? cnVar.b : null;
                if (bitmap3 != null) {
                    canvas.drawBitmap(bitmap3, zocVar.H, this.bitmapPaint);
                    return;
                }
                return;
            }
            canvas.drawBitmap(zocVar.G, zocVar.H, this.bitmapPaint);
            ArrayList arrayList = zocVar.k;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            while (i2 < zocVar.k.size()) {
                yoc yocVar = (yoc) zocVar.k.get(i2);
                if (yocVar == null || (zocVar2 = yocVar.b) == null) {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                } else {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                    frameDrawer.drawEntity(canvas2, zocVar2, zocVar.l, j2);
                }
                i2++;
                this = frameDrawer;
                canvas = canvas2;
                j = j2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void initStickerEntity(zoc zocVar) {
            int i = (int) (zocVar.f * this.W);
            zocVar.Y = i;
            int i2 = (int) (zocVar.g * this.H);
            zocVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                zocVar.Z = i2;
                zocVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                zocVar.Y = i;
                zocVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = zocVar.b;
            if ((b & 1) != 0) {
                if (i <= 0 || i3 <= 0) {
                    return;
                }
                zocVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                RLottieNative a = RLottieNative.a(zocVar.j, null, null, null, 0, null);
                zocVar.D = a;
                zocVar.F = a != null ? a.a[1] / this.fps : 0.0f;
            } else if ((b & 4) != 0) {
                zocVar.L = false;
                fn fnVar = new fn(new File(zocVar.j), true, 0L, 0, null, null, null, 0L, ilc.t0, true, 512, 512, null, 0, true);
                zocVar.K = fnVar;
                zocVar.F = fnVar.d[5] / this.fps;
                zocVar.E = 1.0f;
                fnVar.r(true);
            } else {
                String str = zocVar.j;
                if (!TextUtils.isEmpty(zocVar.t) && (zocVar.b & 16) != 0) {
                    str = zocVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (zocVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                zocVar.G = decodeFile;
                if (zocVar.a == 2 && decodeFile != null) {
                    zocVar.s = bm.M(12.0f) / Math.min(zocVar.q, zocVar.r);
                    Pair O0 = bm.O0(zocVar.j);
                    zocVar.e = (float) (zocVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f = zocVar.c;
                        float f2 = zocVar.f;
                        float f3 = (f2 / 2.0f) + f;
                        float f4 = zocVar.d;
                        float f5 = zocVar.g;
                        float f6 = (f5 / 2.0f) + f4;
                        float f7 = this.W;
                        float f8 = this.H;
                        float f9 = (f2 * f7) / f8;
                        float f10 = (f5 * f8) / f7;
                        zocVar.f = f10;
                        zocVar.g = f9;
                        zocVar.c = f3 - (f10 / 2.0f);
                        zocVar.d = f6 - (f9 / 2.0f);
                    }
                    applyRoundRadius(zocVar, zocVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / zocVar.G.getHeight();
                    if (width > 1.0f) {
                        float f11 = zocVar.g;
                        float f12 = f11 / width;
                        zocVar.d = ds1.y(f11, f12, 2.0f, zocVar.d);
                        zocVar.g = f12;
                    } else if (width < 1.0f) {
                        float f13 = zocVar.f;
                        float f14 = width * f13;
                        zocVar.c = ds1.y(f13, f14, 2.0f, zocVar.c);
                        zocVar.f = f14;
                    }
                }
            }
            setupMatrix(zocVar);
        }

        private void initTextEntity(final zoc zocVar) {
            int i;
            oy3[] oy3VarArr;
            Typeface b;
            final nx3 nx3Var = new nx3(org.telegram.messenger.a.b);
            nx3Var.getPaint().setAntiAlias(true);
            nx3Var.H = false;
            nx3Var.setBackgroundColor(0);
            nx3Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
            m48 m48Var = zocVar.n;
            if (m48Var != null && (b = m48Var.b()) != null) {
                nx3Var.setTypeface(b);
            }
            nx3Var.setTextSize(0, zocVar.m);
            SpannableString spannableString = new SpannableString(zocVar.j);
            ArrayList arrayList = zocVar.k;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                final yoc yocVar = (yoc) arrayList.get(i2);
                if (yocVar.a != null) {
                    zoc zocVar2 = new zoc();
                    yocVar.b = zocVar2;
                    zocVar2.j = yocVar.a;
                    zocVar2.b = yocVar.c;
                    bn bnVar = new bn(0L, 1.0f, nx3Var.getPaint().getFontMetricsInt()) { // from class: org.telegram.messenger.video.WebmEncoder.FrameDrawer.1
                        @Override // bn, android.text.style.ReplacementSpan
                        public void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
                            super.draw(canvas, charSequence, i4, i5, f, i6, i7, i8, paint);
                            zoc zocVar3 = zocVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (nx3Var.getPaddingLeft() + f)) / zocVar3.q) * zocVar3.f) + zocVar.c;
                            float f2 = zocVar3.d;
                            zoc zocVar4 = zocVar;
                            float paddingTop = (((i8 - i6) / 2.0f) + (nx3Var.getPaddingTop() + i6)) / zocVar4.r;
                            float f3 = zocVar4.g;
                            float f4 = (paddingTop * f3) + f2;
                            if (zocVar4.e != 0.0f) {
                                float f5 = (zocVar4.f / 2.0f) + zocVar4.c;
                                float f6 = (f3 / 2.0f) + zocVar4.d;
                                float f7 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f5;
                                double d2 = (f4 - f6) / f7;
                                paddingLeft = ((float) ((Math.cos(-zocVar.e) * d) - (Math.sin(-zocVar.e) * d2))) + f5;
                                f4 = (((float) ft8.d(-zocVar.e, d2, Math.sin(-zocVar.e) * d)) * f7) + f6;
                            }
                            zoc zocVar5 = yocVar.b;
                            float f8 = this.measuredSize;
                            zoc zocVar6 = zocVar;
                            float f9 = (f8 / zocVar6.q) * zocVar6.f;
                            zocVar5.f = f9;
                            float f10 = (f8 / zocVar6.r) * zocVar6.g;
                            zocVar5.g = f10;
                            zocVar5.c = paddingLeft - (f9 / 2.0f);
                            zocVar5.d = f4 - (f10 / 2.0f);
                            zocVar5.e = zocVar6.e;
                            if (zocVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(zocVar5);
                            }
                        }
                    };
                    int i4 = yocVar.offset;
                    spannableString.setSpan(bnVar, i4, yocVar.length + i4, 33);
                }
                i2 = i3;
            }
            CharSequence m = ry3.m(spannableString, nx3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (oy3VarArr = (oy3[]) ((Spanned) m).getSpans(0, m.length(), oy3.class)) != null) {
                for (oy3 oy3Var : oy3VarArr) {
                    oy3Var.b = 0.85f;
                }
            }
            nx3Var.setText(m);
            nx3Var.setTextColor(zocVar.l);
            int i5 = zocVar.p;
            nx3Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
            int i6 = zocVar.p;
            if (i6 != 1) {
                boolean z = ki6.a0;
                i = (i6 == 2 ? !z : z) ? 3 : 2;
            } else {
                i = 4;
            }
            nx3Var.setTextAlignment(i);
            nx3Var.setHorizontallyScrolling(false);
            nx3Var.setImeOptions(TLObject.FLAG_28);
            nx3Var.setFocusableInTouchMode(true);
            nx3Var.setInputType(nx3Var.getInputType() | TLObject.FLAG_14);
            setBreakStrategy(nx3Var);
            byte b2 = zocVar.b;
            if (b2 == 0) {
                nx3Var.setFrameColor(zocVar.l);
                nx3Var.setTextColor(bm.B(zocVar.l) >= 0.721f ? -16777216 : -1);
            } else if (b2 == 1) {
                nx3Var.setFrameColor(bm.B(zocVar.l) >= 0.25f ? -1728053248 : -1711276033);
                nx3Var.setTextColor(zocVar.l);
            } else if (b2 == 2) {
                nx3Var.setFrameColor(bm.B(zocVar.l) >= 0.25f ? -16777216 : -1);
                nx3Var.setTextColor(zocVar.l);
            } else if (b2 == 3) {
                nx3Var.setFrameColor(0);
                nx3Var.setTextColor(zocVar.l);
            }
            nx3Var.measure(View.MeasureSpec.makeMeasureSpec(zocVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(zocVar.r, TLObject.FLAG_30));
            nx3Var.layout(0, 0, zocVar.q, zocVar.r);
            zocVar.G = Bitmap.createBitmap(zocVar.q, zocVar.r, Bitmap.Config.ARGB_8888);
            nx3Var.draw(new Canvas(zocVar.G));
            setupMatrix(zocVar);
        }

        private void setupMatrix(zoc zocVar) {
            fn fnVar;
            Matrix matrix = new Matrix();
            zocVar.H = matrix;
            Bitmap bitmap = zocVar.G;
            if (bitmap == null && (fnVar = zocVar.K) != null) {
                cn cnVar = fnVar.w;
                bitmap = cnVar != null ? cnVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (zocVar.a != 1 && (zocVar.b & 2) != 0) {
                zocVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            zocVar.H.postScale(zocVar.f * this.W, zocVar.g * this.H);
            zocVar.H.postTranslate(zocVar.c * this.W, zocVar.d * this.H);
            zocVar.H.postRotate((float) (((-zocVar.e) / 3.141592653589793d) * 180.0d), ((zocVar.f / 2.0f) + zocVar.c) * this.W, ((zocVar.g / 2.0f) + zocVar.d) * this.H);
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
                zoc zocVar = this.mediaEntities.get(i2);
                drawEntity(canvas, zocVar, zocVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(nx3 nx3Var) {
            nx3Var.setBreakStrategy(0);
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
        cv6 cv6Var;
        int i2;
        int i3;
        cv6 cv6Var2;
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
                            cg4.b("webm writeFile error at " + i6 + "/" + ceil);
                            stop(createEncoder);
                            bitmap.recycle();
                            return z2;
                        } catch (Exception e) {
                            e = e;
                            j = createEncoder;
                            cg4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            cv6Var = convertVideoParams.callback;
                            if (cv6Var != null) {
                            }
                            cg4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    }
                    cv6 cv6Var3 = convertVideoParams.callback;
                    if (cv6Var3 != null) {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                        try {
                            try {
                                ((j80) cv6Var3).k(Math.min(261120L, convertVideoParams.cacheFile.length()), i6 / ceil);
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
                            cg4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            cv6Var = convertVideoParams.callback;
                            if (cv6Var != null) {
                            }
                            cg4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    } else {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                    }
                    if (i6 % 3 == 0 && (cv6Var2 = convertVideoParams.callback) != null) {
                        boolean z3 = ((bpc) ((j80) cv6Var2).b).V;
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
            cv6Var = convertVideoParams.callback;
            if (cv6Var != null) {
                ((j80) cv6Var).k(length, 1.0f);
            }
            cg4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
            return z;
        }
        int i7 = convertVideoParams.bitrate;
        convertVideoParams.bitrate = (int) ((261120.0f / length) * 0.9f * i7);
        convertVideoParams.cacheFile.delete();
        cg4.b("webm encoded too much, got " + length + ", old bitrate = " + i7 + " new bitrate = " + convertVideoParams.bitrate);
        return convert(convertVideoParams, i - 1);
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
