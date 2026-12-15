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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class WebmEncoder {

    /* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
    public static class FrameDrawer {
        private final int H;
        private final int W;
        private final Paint bitmapPaint;
        private final Paint clearPaint;
        private final Path clipPath;
        private final int fps;
        private final ArrayList<xoc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<xoc> arrayList = new ArrayList<>();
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
                xoc xocVar = this.mediaEntities.get(i3);
                byte b = xocVar.a;
                if (b == 0 || b == 2 || b == 5) {
                    initStickerEntity(xocVar);
                } else if (b == 1) {
                    initTextEntity(xocVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(xoc xocVar, Bitmap bitmap, int i) {
            if (bitmap == null || xocVar == null) {
                return;
            }
            if (xocVar.s == 0.0f && i == 0) {
                return;
            }
            if (xocVar.M == null) {
                xocVar.M = new Canvas(bitmap);
            }
            if (xocVar.s != 0.0f) {
                if (this.path == null) {
                    this.path = new Path();
                }
                if (this.xRefPaint == null) {
                    Paint paint = new Paint(1);
                    this.xRefPaint = paint;
                    paint.setColor(-16777216);
                    this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                }
                float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * xocVar.s;
                this.path.rewind();
                this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                this.path.toggleInverseFillType();
                xocVar.M.drawPath(this.path, this.xRefPaint);
            }
            if (i != 0) {
                if (this.textColorPaint == null) {
                    Paint paint2 = new Paint(1);
                    this.textColorPaint = paint2;
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                }
                this.textColorPaint.setColor(i);
                xocVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
            }
        }

        private void drawEntity(Canvas canvas, xoc xocVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            xoc xocVar2;
            fn fnVar;
            RLottieNative rLottieNative = xocVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap = xocVar.G;
                if (bitmap == null || xocVar.Y <= 0 || xocVar.Z <= 0) {
                    return;
                }
                rLottieNative.c((int) xocVar.E, bitmap, true);
                Bitmap bitmap2 = xocVar.G;
                if ((xocVar.b & 8) == 0) {
                    i = 0;
                }
                applyRoundRadius(xocVar, bitmap2, i);
                canvas.drawBitmap(xocVar.G, xocVar.H, this.bitmapPaint);
                float f = xocVar.E + xocVar.F;
                xocVar.E = f;
                if (f >= xocVar.D.a[0]) {
                    xocVar.E = 0.0f;
                    return;
                }
                return;
            }
            if (xocVar.K != null) {
                float f2 = xocVar.E;
                int i3 = (int) f2;
                float f3 = f2 + xocVar.F;
                xocVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    fnVar = xocVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    fnVar.r(true);
                    i4--;
                }
                cn cnVar = fnVar.w;
                Bitmap bitmap3 = cnVar != null ? cnVar.b : null;
                if (bitmap3 != null) {
                    canvas.drawBitmap(bitmap3, xocVar.H, this.bitmapPaint);
                    return;
                }
                return;
            }
            canvas.drawBitmap(xocVar.G, xocVar.H, this.bitmapPaint);
            ArrayList arrayList = xocVar.k;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            while (i2 < xocVar.k.size()) {
                woc wocVar = (woc) xocVar.k.get(i2);
                if (wocVar == null || (xocVar2 = wocVar.b) == null) {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                } else {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                    frameDrawer.drawEntity(canvas2, xocVar2, xocVar.l, j2);
                }
                i2++;
                this = frameDrawer;
                canvas = canvas2;
                j = j2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void initStickerEntity(xoc xocVar) {
            int i = (int) (xocVar.f * this.W);
            xocVar.Y = i;
            int i2 = (int) (xocVar.g * this.H);
            xocVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                xocVar.Z = i2;
                xocVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                xocVar.Y = i;
                xocVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = xocVar.b;
            if ((b & 1) != 0) {
                if (i <= 0 || i3 <= 0) {
                    return;
                }
                xocVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                RLottieNative a = RLottieNative.a(xocVar.j, null, null, null, 0, null);
                xocVar.D = a;
                xocVar.F = a != null ? a.a[1] / this.fps : 0.0f;
            } else if ((b & 4) != 0) {
                xocVar.L = false;
                fn fnVar = new fn(new File(xocVar.j), true, 0L, 0, null, null, null, 0L, glc.t0, true, 512, 512, null, 0, true);
                xocVar.K = fnVar;
                xocVar.F = fnVar.d[5] / this.fps;
                xocVar.E = 1.0f;
                fnVar.r(true);
            } else {
                String str = xocVar.j;
                if (!TextUtils.isEmpty(xocVar.t) && (xocVar.b & 16) != 0) {
                    str = xocVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (xocVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                xocVar.G = decodeFile;
                if (xocVar.a == 2 && decodeFile != null) {
                    xocVar.s = bm.M(12.0f) / Math.min(xocVar.q, xocVar.r);
                    Pair O0 = bm.O0(xocVar.j);
                    xocVar.e = (float) (xocVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f = xocVar.c;
                        float f2 = xocVar.f;
                        float f3 = (f2 / 2.0f) + f;
                        float f4 = xocVar.d;
                        float f5 = xocVar.g;
                        float f6 = (f5 / 2.0f) + f4;
                        float f7 = this.W;
                        float f8 = this.H;
                        float f9 = (f2 * f7) / f8;
                        float f10 = (f5 * f8) / f7;
                        xocVar.f = f10;
                        xocVar.g = f9;
                        xocVar.c = f3 - (f10 / 2.0f);
                        xocVar.d = f6 - (f9 / 2.0f);
                    }
                    applyRoundRadius(xocVar, xocVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / xocVar.G.getHeight();
                    if (width > 1.0f) {
                        float f11 = xocVar.g;
                        float f12 = f11 / width;
                        xocVar.d = ds1.y(f11, f12, 2.0f, xocVar.d);
                        xocVar.g = f12;
                    } else if (width < 1.0f) {
                        float f13 = xocVar.f;
                        float f14 = width * f13;
                        xocVar.c = ds1.y(f13, f14, 2.0f, xocVar.c);
                        xocVar.f = f14;
                    }
                }
            }
            setupMatrix(xocVar);
        }

        private void initTextEntity(final xoc xocVar) {
            int i;
            oy3[] oy3VarArr;
            Typeface b;
            final nx3 nx3Var = new nx3(org.telegram.messenger.a.b);
            nx3Var.getPaint().setAntiAlias(true);
            nx3Var.H = false;
            nx3Var.setBackgroundColor(0);
            nx3Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
            k48 k48Var = xocVar.n;
            if (k48Var != null && (b = k48Var.b()) != null) {
                nx3Var.setTypeface(b);
            }
            nx3Var.setTextSize(0, xocVar.m);
            SpannableString spannableString = new SpannableString(xocVar.j);
            ArrayList arrayList = xocVar.k;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                final woc wocVar = (woc) arrayList.get(i2);
                if (wocVar.a != null) {
                    xoc xocVar2 = new xoc();
                    wocVar.b = xocVar2;
                    xocVar2.j = wocVar.a;
                    xocVar2.b = wocVar.c;
                    bn bnVar = new bn(0L, 1.0f, nx3Var.getPaint().getFontMetricsInt()) { // from class: org.telegram.messenger.video.WebmEncoder.FrameDrawer.1
                        @Override // bn, android.text.style.ReplacementSpan
                        public void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
                            super.draw(canvas, charSequence, i4, i5, f, i6, i7, i8, paint);
                            xoc xocVar3 = xocVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (nx3Var.getPaddingLeft() + f)) / xocVar3.q) * xocVar3.f) + xocVar.c;
                            float f2 = xocVar3.d;
                            xoc xocVar4 = xocVar;
                            float paddingTop = (((i8 - i6) / 2.0f) + (nx3Var.getPaddingTop() + i6)) / xocVar4.r;
                            float f3 = xocVar4.g;
                            float f4 = (paddingTop * f3) + f2;
                            if (xocVar4.e != 0.0f) {
                                float f5 = (xocVar4.f / 2.0f) + xocVar4.c;
                                float f6 = (f3 / 2.0f) + xocVar4.d;
                                float f7 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f5;
                                double d2 = (f4 - f6) / f7;
                                paddingLeft = ((float) ((Math.cos(-xocVar.e) * d) - (Math.sin(-xocVar.e) * d2))) + f5;
                                f4 = (((float) dt8.d(-xocVar.e, d2, Math.sin(-xocVar.e) * d)) * f7) + f6;
                            }
                            xoc xocVar5 = wocVar.b;
                            float f8 = this.measuredSize;
                            xoc xocVar6 = xocVar;
                            float f9 = (f8 / xocVar6.q) * xocVar6.f;
                            xocVar5.f = f9;
                            float f10 = (f8 / xocVar6.r) * xocVar6.g;
                            xocVar5.g = f10;
                            xocVar5.c = paddingLeft - (f9 / 2.0f);
                            xocVar5.d = f4 - (f10 / 2.0f);
                            xocVar5.e = xocVar6.e;
                            if (xocVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(xocVar5);
                            }
                        }
                    };
                    int i4 = wocVar.offset;
                    spannableString.setSpan(bnVar, i4, wocVar.length + i4, 33);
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
            nx3Var.setTextColor(xocVar.l);
            int i5 = xocVar.p;
            nx3Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
            int i6 = xocVar.p;
            if (i6 != 1) {
                boolean z = ii6.a0;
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
            byte b2 = xocVar.b;
            if (b2 == 0) {
                nx3Var.setFrameColor(xocVar.l);
                nx3Var.setTextColor(bm.B(xocVar.l) >= 0.721f ? -16777216 : -1);
            } else if (b2 == 1) {
                nx3Var.setFrameColor(bm.B(xocVar.l) >= 0.25f ? -1728053248 : -1711276033);
                nx3Var.setTextColor(xocVar.l);
            } else if (b2 == 2) {
                nx3Var.setFrameColor(bm.B(xocVar.l) >= 0.25f ? -16777216 : -1);
                nx3Var.setTextColor(xocVar.l);
            } else if (b2 == 3) {
                nx3Var.setFrameColor(0);
                nx3Var.setTextColor(xocVar.l);
            }
            nx3Var.measure(View.MeasureSpec.makeMeasureSpec(xocVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(xocVar.r, TLObject.FLAG_30));
            nx3Var.layout(0, 0, xocVar.q, xocVar.r);
            xocVar.G = Bitmap.createBitmap(xocVar.q, xocVar.r, Bitmap.Config.ARGB_8888);
            nx3Var.draw(new Canvas(xocVar.G));
            setupMatrix(xocVar);
        }

        private void setupMatrix(xoc xocVar) {
            fn fnVar;
            Matrix matrix = new Matrix();
            xocVar.H = matrix;
            Bitmap bitmap = xocVar.G;
            if (bitmap == null && (fnVar = xocVar.K) != null) {
                cn cnVar = fnVar.w;
                bitmap = cnVar != null ? cnVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (xocVar.a != 1 && (xocVar.b & 2) != 0) {
                xocVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            xocVar.H.postScale(xocVar.f * this.W, xocVar.g * this.H);
            xocVar.H.postTranslate(xocVar.c * this.W, xocVar.d * this.H);
            xocVar.H.postRotate((float) (((-xocVar.e) / 3.141592653589793d) * 180.0d), ((xocVar.f / 2.0f) + xocVar.c) * this.W, ((xocVar.g / 2.0f) + xocVar.d) * this.H);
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
                xoc xocVar = this.mediaEntities.get(i2);
                drawEntity(canvas, xocVar, xocVar.l, j);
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
        av6 av6Var;
        int i2;
        int i3;
        av6 av6Var2;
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
                            av6Var = convertVideoParams.callback;
                            if (av6Var != null) {
                            }
                            cg4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    }
                    av6 av6Var3 = convertVideoParams.callback;
                    if (av6Var3 != null) {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                        try {
                            try {
                                ((j80) av6Var3).k(Math.min(261120L, convertVideoParams.cacheFile.length()), i6 / ceil);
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
                            av6Var = convertVideoParams.callback;
                            if (av6Var != null) {
                            }
                            cg4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    } else {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                    }
                    if (i6 % 3 == 0 && (av6Var2 = convertVideoParams.callback) != null) {
                        boolean z3 = ((zoc) ((j80) av6Var2).b).V;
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
            av6Var = convertVideoParams.callback;
            if (av6Var != null) {
                ((j80) av6Var).k(length, 1.0f);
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
