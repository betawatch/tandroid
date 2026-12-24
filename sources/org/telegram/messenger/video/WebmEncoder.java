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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class WebmEncoder {

    /* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
    public static class FrameDrawer {
        private final int H;
        private final int W;
        private final Paint bitmapPaint;
        private final Paint clearPaint;
        private final Path clipPath;
        private final int fps;
        private final ArrayList<l0d> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<l0d> arrayList = new ArrayList<>();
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
                l0d l0dVar = this.mediaEntities.get(i3);
                byte b = l0dVar.a;
                if (b == 0 || b == 2 || b == 5) {
                    initStickerEntity(l0dVar);
                } else if (b == 1) {
                    initTextEntity(l0dVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(l0d l0dVar, Bitmap bitmap, int i) {
            if (bitmap == null || l0dVar == null) {
                return;
            }
            if (l0dVar.s == 0.0f && i == 0) {
                return;
            }
            if (l0dVar.M == null) {
                l0dVar.M = new Canvas(bitmap);
            }
            if (l0dVar.s != 0.0f) {
                if (this.path == null) {
                    this.path = new Path();
                }
                if (this.xRefPaint == null) {
                    Paint paint = new Paint(1);
                    this.xRefPaint = paint;
                    paint.setColor(-16777216);
                    this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                }
                float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * l0dVar.s;
                this.path.rewind();
                this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                this.path.toggleInverseFillType();
                l0dVar.M.drawPath(this.path, this.xRefPaint);
            }
            if (i != 0) {
                if (this.textColorPaint == null) {
                    Paint paint2 = new Paint(1);
                    this.textColorPaint = paint2;
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                }
                this.textColorPaint.setColor(i);
                l0dVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
            }
        }

        private void drawEntity(Canvas canvas, l0d l0dVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            l0d l0dVar2;
            ho hoVar;
            RLottieNative rLottieNative = l0dVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap = l0dVar.G;
                if (bitmap == null || l0dVar.Y <= 0 || l0dVar.Z <= 0) {
                    return;
                }
                rLottieNative.c((int) l0dVar.E, bitmap, true);
                Bitmap bitmap2 = l0dVar.G;
                if ((l0dVar.b & 8) == 0) {
                    i = 0;
                }
                applyRoundRadius(l0dVar, bitmap2, i);
                canvas.drawBitmap(l0dVar.G, l0dVar.H, this.bitmapPaint);
                float f = l0dVar.E + l0dVar.F;
                l0dVar.E = f;
                if (f >= l0dVar.D.a[0]) {
                    l0dVar.E = 0.0f;
                    return;
                }
                return;
            }
            if (l0dVar.K != null) {
                float f2 = l0dVar.E;
                int i3 = (int) f2;
                float f3 = f2 + l0dVar.F;
                l0dVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    hoVar = l0dVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    hoVar.r(true);
                    i4--;
                }
                eo eoVar = hoVar.w;
                Bitmap bitmap3 = eoVar != null ? eoVar.b : null;
                if (bitmap3 != null) {
                    canvas.drawBitmap(bitmap3, l0dVar.H, this.bitmapPaint);
                    return;
                }
                return;
            }
            canvas.drawBitmap(l0dVar.G, l0dVar.H, this.bitmapPaint);
            ArrayList arrayList = l0dVar.k;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            while (i2 < l0dVar.k.size()) {
                k0d k0dVar = (k0d) l0dVar.k.get(i2);
                if (k0dVar == null || (l0dVar2 = k0dVar.b) == null) {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                } else {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                    frameDrawer.drawEntity(canvas2, l0dVar2, l0dVar.l, j2);
                }
                i2++;
                this = frameDrawer;
                canvas = canvas2;
                j = j2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void initStickerEntity(l0d l0dVar) {
            int i = (int) (l0dVar.f * this.W);
            l0dVar.Y = i;
            int i2 = (int) (l0dVar.g * this.H);
            l0dVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                l0dVar.Z = i2;
                l0dVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                l0dVar.Y = i;
                l0dVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = l0dVar.b;
            if ((b & 1) != 0) {
                if (i <= 0 || i3 <= 0) {
                    return;
                }
                l0dVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                RLottieNative a = RLottieNative.a(l0dVar.j, null, null, null, 0, null);
                l0dVar.D = a;
                l0dVar.F = a != null ? a.a[1] / this.fps : 0.0f;
            } else if ((b & 4) != 0) {
                l0dVar.L = false;
                ho hoVar = new ho(new File(l0dVar.j), true, 0L, 0, null, null, null, 0L, hwc.w0, true, 512, 512, null, 0, true);
                l0dVar.K = hoVar;
                l0dVar.F = hoVar.d[5] / this.fps;
                l0dVar.E = 1.0f;
                hoVar.r(true);
            } else {
                String str = l0dVar.j;
                if (!TextUtils.isEmpty(l0dVar.t) && (l0dVar.b & 16) != 0) {
                    str = l0dVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (l0dVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                l0dVar.G = decodeFile;
                if (l0dVar.a == 2 && decodeFile != null) {
                    l0dVar.s = cn.M(12.0f) / Math.min(l0dVar.q, l0dVar.r);
                    Pair P0 = cn.P0(l0dVar.j);
                    l0dVar.e = (float) (l0dVar.e - Math.toRadians(((Integer) P0.first).intValue()));
                    if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
                        float f = l0dVar.c;
                        float f2 = l0dVar.f;
                        float f3 = (f2 / 2.0f) + f;
                        float f4 = l0dVar.d;
                        float f5 = l0dVar.g;
                        float f6 = (f5 / 2.0f) + f4;
                        float f7 = this.W;
                        float f8 = this.H;
                        float f9 = (f2 * f7) / f8;
                        float f10 = (f5 * f8) / f7;
                        l0dVar.f = f10;
                        l0dVar.g = f9;
                        l0dVar.c = f3 - (f10 / 2.0f);
                        l0dVar.d = f6 - (f9 / 2.0f);
                    }
                    applyRoundRadius(l0dVar, l0dVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / l0dVar.G.getHeight();
                    if (width > 1.0f) {
                        float f11 = l0dVar.g;
                        float f12 = f11 / width;
                        l0dVar.d = ds1.x(f11, f12, 2.0f, l0dVar.d);
                        l0dVar.g = f12;
                    } else if (width < 1.0f) {
                        float f13 = l0dVar.f;
                        float f14 = width * f13;
                        l0dVar.c = ds1.x(f13, f14, 2.0f, l0dVar.c);
                        l0dVar.f = f14;
                    }
                }
            }
            setupMatrix(l0dVar);
        }

        private void initTextEntity(final l0d l0dVar) {
            int i;
            r24[] r24VarArr;
            Typeface b;
            final h14 h14Var = new h14(org.telegram.messenger.a.b);
            h14Var.getPaint().setAntiAlias(true);
            h14Var.K = false;
            h14Var.setBackgroundColor(0);
            h14Var.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
            nc8 nc8Var = l0dVar.n;
            if (nc8Var != null && (b = nc8Var.b()) != null) {
                h14Var.setTypeface(b);
            }
            h14Var.setTextSize(0, l0dVar.m);
            SpannableString spannableString = new SpannableString(l0dVar.j);
            ArrayList arrayList = l0dVar.k;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                final k0d k0dVar = (k0d) arrayList.get(i2);
                if (k0dVar.a != null) {
                    l0d l0dVar2 = new l0d();
                    k0dVar.b = l0dVar2;
                    l0dVar2.j = k0dVar.a;
                    l0dVar2.b = k0dVar.c;
                    co coVar = new co(0L, 1.0f, h14Var.getPaint().getFontMetricsInt()) { // from class: org.telegram.messenger.video.WebmEncoder.FrameDrawer.1
                        @Override // co, android.text.style.ReplacementSpan
                        public void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
                            super.draw(canvas, charSequence, i4, i5, f, i6, i7, i8, paint);
                            l0d l0dVar3 = l0dVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (h14Var.getPaddingLeft() + f)) / l0dVar3.q) * l0dVar3.f) + l0dVar.c;
                            float f2 = l0dVar3.d;
                            l0d l0dVar4 = l0dVar;
                            float paddingTop = (((i8 - i6) / 2.0f) + (h14Var.getPaddingTop() + i6)) / l0dVar4.r;
                            float f3 = l0dVar4.g;
                            float f4 = (paddingTop * f3) + f2;
                            if (l0dVar4.e != 0.0f) {
                                float f5 = (l0dVar4.f / 2.0f) + l0dVar4.c;
                                float f6 = (f3 / 2.0f) + l0dVar4.d;
                                float f7 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f5;
                                double d2 = (f4 - f6) / f7;
                                paddingLeft = ((float) ((Math.cos(-l0dVar.e) * d) - (Math.sin(-l0dVar.e) * d2))) + f5;
                                f4 = (((float) j19.d(-l0dVar.e, d2, Math.sin(-l0dVar.e) * d)) * f7) + f6;
                            }
                            l0d l0dVar5 = k0dVar.b;
                            float f8 = this.measuredSize;
                            l0d l0dVar6 = l0dVar;
                            float f9 = (f8 / l0dVar6.q) * l0dVar6.f;
                            l0dVar5.f = f9;
                            float f10 = (f8 / l0dVar6.r) * l0dVar6.g;
                            l0dVar5.g = f10;
                            l0dVar5.c = paddingLeft - (f9 / 2.0f);
                            l0dVar5.d = f4 - (f10 / 2.0f);
                            l0dVar5.e = l0dVar6.e;
                            if (l0dVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(l0dVar5);
                            }
                        }
                    };
                    int i4 = k0dVar.offset;
                    spannableString.setSpan(coVar, i4, k0dVar.length + i4, 33);
                }
                i2 = i3;
            }
            CharSequence m = u24.m(spannableString, h14Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (r24VarArr = (r24[]) ((Spanned) m).getSpans(0, m.length(), r24.class)) != null) {
                for (r24 r24Var : r24VarArr) {
                    r24Var.b = 0.85f;
                }
            }
            h14Var.setText(m);
            h14Var.setTextColor(l0dVar.l);
            int i5 = l0dVar.p;
            h14Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
            int i6 = l0dVar.p;
            if (i6 != 1) {
                boolean z = xo6.a0;
                i = (i6 == 2 ? !z : z) ? 3 : 2;
            } else {
                i = 4;
            }
            h14Var.setTextAlignment(i);
            h14Var.setHorizontallyScrolling(false);
            h14Var.setImeOptions(TLObject.FLAG_28);
            h14Var.setFocusableInTouchMode(true);
            h14Var.setInputType(h14Var.getInputType() | TLObject.FLAG_14);
            setBreakStrategy(h14Var);
            byte b2 = l0dVar.b;
            if (b2 == 0) {
                h14Var.setFrameColor(l0dVar.l);
                h14Var.setTextColor(cn.B(l0dVar.l) >= 0.721f ? -16777216 : -1);
            } else if (b2 == 1) {
                h14Var.setFrameColor(cn.B(l0dVar.l) >= 0.25f ? -1728053248 : -1711276033);
                h14Var.setTextColor(l0dVar.l);
            } else if (b2 == 2) {
                h14Var.setFrameColor(cn.B(l0dVar.l) >= 0.25f ? -16777216 : -1);
                h14Var.setTextColor(l0dVar.l);
            } else if (b2 == 3) {
                h14Var.setFrameColor(0);
                h14Var.setTextColor(l0dVar.l);
            }
            h14Var.measure(View.MeasureSpec.makeMeasureSpec(l0dVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(l0dVar.r, TLObject.FLAG_30));
            h14Var.layout(0, 0, l0dVar.q, l0dVar.r);
            l0dVar.G = Bitmap.createBitmap(l0dVar.q, l0dVar.r, Bitmap.Config.ARGB_8888);
            h14Var.draw(new Canvas(l0dVar.G));
            setupMatrix(l0dVar);
        }

        private void setupMatrix(l0d l0dVar) {
            ho hoVar;
            Matrix matrix = new Matrix();
            l0dVar.H = matrix;
            Bitmap bitmap = l0dVar.G;
            if (bitmap == null && (hoVar = l0dVar.K) != null) {
                eo eoVar = hoVar.w;
                bitmap = eoVar != null ? eoVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (l0dVar.a != 1 && (l0dVar.b & 2) != 0) {
                l0dVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            l0dVar.H.postScale(l0dVar.f * this.W, l0dVar.g * this.H);
            l0dVar.H.postTranslate(l0dVar.c * this.W, l0dVar.d * this.H);
            l0dVar.H.postRotate((float) (((-l0dVar.e) / 3.141592653589793d) * 180.0d), ((l0dVar.f / 2.0f) + l0dVar.c) * this.W, ((l0dVar.g / 2.0f) + l0dVar.d) * this.H);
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
                l0d l0dVar = this.mediaEntities.get(i2);
                drawEntity(canvas, l0dVar, l0dVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(h14 h14Var) {
            h14Var.setBreakStrategy(0);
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
        g27 g27Var;
        int i2;
        int i3;
        g27 g27Var2;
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
                            tk4.b("webm writeFile error at " + i6 + "/" + ceil);
                            stop(createEncoder);
                            bitmap.recycle();
                            return z2;
                        } catch (Exception e) {
                            e = e;
                            j = createEncoder;
                            tk4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            g27Var = convertVideoParams.callback;
                            if (g27Var != null) {
                            }
                            tk4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    }
                    g27 g27Var3 = convertVideoParams.callback;
                    if (g27Var3 != null) {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                        try {
                            try {
                                ((u90) g27Var3).l(Math.min(261120L, convertVideoParams.cacheFile.length()), i6 / ceil);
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
                            tk4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            g27Var = convertVideoParams.callback;
                            if (g27Var != null) {
                            }
                            tk4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    } else {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                    }
                    if (i6 % 3 == 0 && (g27Var2 = convertVideoParams.callback) != null) {
                        boolean z3 = ((n0d) ((u90) g27Var2).b).W;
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
            g27Var = convertVideoParams.callback;
            if (g27Var != null) {
                ((u90) g27Var).l(length, 1.0f);
            }
            tk4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
            return z;
        }
        int i7 = convertVideoParams.bitrate;
        convertVideoParams.bitrate = (int) ((261120.0f / length) * 0.9f * i7);
        convertVideoParams.cacheFile.delete();
        tk4.b("webm encoded too much, got " + length + ", old bitrate = " + i7 + " new bitrate = " + convertVideoParams.bitrate);
        return convert(convertVideoParams, i - 1);
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
