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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class WebmEncoder {

    /* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
    public static class FrameDrawer {
        private final int H;
        private final int W;
        private final Paint bitmapPaint;
        private final Paint clearPaint;
        private final Path clipPath;
        private final int fps;
        private final ArrayList<mkc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<mkc> arrayList = new ArrayList<>();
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
                mkc mkcVar = this.mediaEntities.get(i3);
                byte b = mkcVar.a;
                if (b == 0 || b == 2 || b == 5) {
                    initStickerEntity(mkcVar);
                } else if (b == 1) {
                    initTextEntity(mkcVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(mkc mkcVar, Bitmap bitmap, int i) {
            if (bitmap == null || mkcVar == null) {
                return;
            }
            if (mkcVar.s == 0.0f && i == 0) {
                return;
            }
            if (mkcVar.M == null) {
                mkcVar.M = new Canvas(bitmap);
            }
            if (mkcVar.s != 0.0f) {
                if (this.path == null) {
                    this.path = new Path();
                }
                if (this.xRefPaint == null) {
                    Paint paint = new Paint(1);
                    this.xRefPaint = paint;
                    paint.setColor(-16777216);
                    this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                }
                float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * mkcVar.s;
                this.path.rewind();
                this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                this.path.toggleInverseFillType();
                mkcVar.M.drawPath(this.path, this.xRefPaint);
            }
            if (i != 0) {
                if (this.textColorPaint == null) {
                    Paint paint2 = new Paint(1);
                    this.textColorPaint = paint2;
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                }
                this.textColorPaint.setColor(i);
                mkcVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
            }
        }

        private void drawEntity(Canvas canvas, mkc mkcVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            mkc mkcVar2;
            sm smVar;
            RLottieNative rLottieNative = mkcVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap = mkcVar.G;
                if (bitmap == null || mkcVar.Y <= 0 || mkcVar.Z <= 0) {
                    return;
                }
                rLottieNative.c((int) mkcVar.E, bitmap, true);
                Bitmap bitmap2 = mkcVar.G;
                if ((mkcVar.b & 8) == 0) {
                    i = 0;
                }
                applyRoundRadius(mkcVar, bitmap2, i);
                canvas.drawBitmap(mkcVar.G, mkcVar.H, this.bitmapPaint);
                float f = mkcVar.E + mkcVar.F;
                mkcVar.E = f;
                if (f >= mkcVar.D.a[0]) {
                    mkcVar.E = 0.0f;
                    return;
                }
                return;
            }
            if (mkcVar.K != null) {
                float f2 = mkcVar.E;
                int i3 = (int) f2;
                float f3 = f2 + mkcVar.F;
                mkcVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    smVar = mkcVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    smVar.r(true);
                    i4--;
                }
                pm pmVar = smVar.w;
                Bitmap bitmap3 = pmVar != null ? pmVar.b : null;
                if (bitmap3 != null) {
                    canvas.drawBitmap(bitmap3, mkcVar.H, this.bitmapPaint);
                    return;
                }
                return;
            }
            canvas.drawBitmap(mkcVar.G, mkcVar.H, this.bitmapPaint);
            ArrayList arrayList = mkcVar.k;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            while (i2 < mkcVar.k.size()) {
                lkc lkcVar = (lkc) mkcVar.k.get(i2);
                if (lkcVar == null || (mkcVar2 = lkcVar.b) == null) {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                } else {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                    frameDrawer.drawEntity(canvas2, mkcVar2, mkcVar.l, j2);
                }
                i2++;
                this = frameDrawer;
                canvas = canvas2;
                j = j2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void initStickerEntity(mkc mkcVar) {
            int i = (int) (mkcVar.f * this.W);
            mkcVar.Y = i;
            int i2 = (int) (mkcVar.g * this.H);
            mkcVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                mkcVar.Z = i2;
                mkcVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                mkcVar.Y = i;
                mkcVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = mkcVar.b;
            if ((b & 1) != 0) {
                if (i <= 0 || i3 <= 0) {
                    return;
                }
                mkcVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                RLottieNative a = RLottieNative.a(mkcVar.j, null, null, null, 0, null);
                mkcVar.D = a;
                mkcVar.F = a != null ? a.a[1] / this.fps : 0.0f;
            } else if ((b & 4) != 0) {
                mkcVar.L = false;
                sm smVar = new sm(new File(mkcVar.j), true, 0L, 0, null, null, null, 0L, xgc.t0, true, 512, 512, null, 0, true);
                mkcVar.K = smVar;
                mkcVar.F = smVar.d[5] / this.fps;
                mkcVar.E = 1.0f;
                smVar.r(true);
            } else {
                String str = mkcVar.j;
                if (!TextUtils.isEmpty(mkcVar.t) && (mkcVar.b & 16) != 0) {
                    str = mkcVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (mkcVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                mkcVar.G = decodeFile;
                if (mkcVar.a == 2 && decodeFile != null) {
                    mkcVar.s = ol.M(12.0f) / Math.min(mkcVar.q, mkcVar.r);
                    Pair O0 = ol.O0(mkcVar.j);
                    mkcVar.e = (float) (mkcVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f = mkcVar.c;
                        float f2 = mkcVar.f;
                        float f3 = (f2 / 2.0f) + f;
                        float f4 = mkcVar.d;
                        float f5 = mkcVar.g;
                        float f6 = (f5 / 2.0f) + f4;
                        float f7 = this.W;
                        float f8 = this.H;
                        float f9 = (f2 * f7) / f8;
                        float f10 = (f5 * f8) / f7;
                        mkcVar.f = f10;
                        mkcVar.g = f9;
                        mkcVar.c = f3 - (f10 / 2.0f);
                        mkcVar.d = f6 - (f9 / 2.0f);
                    }
                    applyRoundRadius(mkcVar, mkcVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / mkcVar.G.getHeight();
                    if (width > 1.0f) {
                        float f11 = mkcVar.g;
                        float f12 = f11 / width;
                        mkcVar.d = cq1.z(f11, f12, 2.0f, mkcVar.d);
                        mkcVar.g = f12;
                    } else if (width < 1.0f) {
                        float f13 = mkcVar.f;
                        float f14 = width * f13;
                        mkcVar.c = cq1.z(f13, f14, 2.0f, mkcVar.c);
                        mkcVar.f = f14;
                    }
                }
            }
            setupMatrix(mkcVar);
        }

        private void initTextEntity(final mkc mkcVar) {
            int i;
            px3[] px3VarArr;
            Typeface b;
            final ow3 ow3Var = new ow3(org.telegram.messenger.a.b);
            ow3Var.getPaint().setAntiAlias(true);
            ow3Var.H = false;
            ow3Var.setBackgroundColor(0);
            ow3Var.setPadding(ol.M(7.0f), ol.M(7.0f), ol.M(7.0f), ol.M(7.0f));
            t08 t08Var = mkcVar.n;
            if (t08Var != null && (b = t08Var.b()) != null) {
                ow3Var.setTypeface(b);
            }
            ow3Var.setTextSize(0, mkcVar.m);
            SpannableString spannableString = new SpannableString(mkcVar.j);
            ArrayList arrayList = mkcVar.k;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                final lkc lkcVar = (lkc) arrayList.get(i2);
                if (lkcVar.a != null) {
                    mkc mkcVar2 = new mkc();
                    lkcVar.b = mkcVar2;
                    mkcVar2.j = lkcVar.a;
                    mkcVar2.b = lkcVar.c;
                    om omVar = new om(0L, 1.0f, ow3Var.getPaint().getFontMetricsInt()) { // from class: org.telegram.messenger.video.WebmEncoder.FrameDrawer.1
                        @Override // om, android.text.style.ReplacementSpan
                        public void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
                            super.draw(canvas, charSequence, i4, i5, f, i6, i7, i8, paint);
                            mkc mkcVar3 = mkcVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (ow3Var.getPaddingLeft() + f)) / mkcVar3.q) * mkcVar3.f) + mkcVar.c;
                            float f2 = mkcVar3.d;
                            mkc mkcVar4 = mkcVar;
                            float paddingTop = (((i8 - i6) / 2.0f) + (ow3Var.getPaddingTop() + i6)) / mkcVar4.r;
                            float f3 = mkcVar4.g;
                            float f4 = (paddingTop * f3) + f2;
                            if (mkcVar4.e != 0.0f) {
                                float f5 = (mkcVar4.f / 2.0f) + mkcVar4.c;
                                float f6 = (f3 / 2.0f) + mkcVar4.d;
                                float f7 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f5;
                                double d2 = (f4 - f6) / f7;
                                paddingLeft = ((float) ((Math.cos(-mkcVar.e) * d) - (Math.sin(-mkcVar.e) * d2))) + f5;
                                f4 = (((float) np8.d(-mkcVar.e, d2, Math.sin(-mkcVar.e) * d)) * f7) + f6;
                            }
                            mkc mkcVar5 = lkcVar.b;
                            float f8 = this.measuredSize;
                            mkc mkcVar6 = mkcVar;
                            float f9 = (f8 / mkcVar6.q) * mkcVar6.f;
                            mkcVar5.f = f9;
                            float f10 = (f8 / mkcVar6.r) * mkcVar6.g;
                            mkcVar5.g = f10;
                            mkcVar5.c = paddingLeft - (f9 / 2.0f);
                            mkcVar5.d = f4 - (f10 / 2.0f);
                            mkcVar5.e = mkcVar6.e;
                            if (mkcVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(mkcVar5);
                            }
                        }
                    };
                    int i4 = lkcVar.offset;
                    spannableString.setSpan(omVar, i4, lkcVar.length + i4, 33);
                }
                i2 = i3;
            }
            CharSequence m = sx3.m(spannableString, ow3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (px3VarArr = (px3[]) ((Spanned) m).getSpans(0, m.length(), px3.class)) != null) {
                for (px3 px3Var : px3VarArr) {
                    px3Var.b = 0.85f;
                }
            }
            ow3Var.setText(m);
            ow3Var.setTextColor(mkcVar.l);
            int i5 = mkcVar.p;
            ow3Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
            int i6 = mkcVar.p;
            if (i6 != 1) {
                boolean z = of6.a0;
                i = (i6 == 2 ? !z : z) ? 3 : 2;
            } else {
                i = 4;
            }
            ow3Var.setTextAlignment(i);
            ow3Var.setHorizontallyScrolling(false);
            ow3Var.setImeOptions(TLObject.FLAG_28);
            ow3Var.setFocusableInTouchMode(true);
            ow3Var.setInputType(ow3Var.getInputType() | TLObject.FLAG_14);
            setBreakStrategy(ow3Var);
            byte b2 = mkcVar.b;
            if (b2 == 0) {
                ow3Var.setFrameColor(mkcVar.l);
                ow3Var.setTextColor(ol.B(mkcVar.l) >= 0.721f ? -16777216 : -1);
            } else if (b2 == 1) {
                ow3Var.setFrameColor(ol.B(mkcVar.l) >= 0.25f ? -1728053248 : -1711276033);
                ow3Var.setTextColor(mkcVar.l);
            } else if (b2 == 2) {
                ow3Var.setFrameColor(ol.B(mkcVar.l) >= 0.25f ? -16777216 : -1);
                ow3Var.setTextColor(mkcVar.l);
            } else if (b2 == 3) {
                ow3Var.setFrameColor(0);
                ow3Var.setTextColor(mkcVar.l);
            }
            ow3Var.measure(View.MeasureSpec.makeMeasureSpec(mkcVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(mkcVar.r, TLObject.FLAG_30));
            ow3Var.layout(0, 0, mkcVar.q, mkcVar.r);
            mkcVar.G = Bitmap.createBitmap(mkcVar.q, mkcVar.r, Bitmap.Config.ARGB_8888);
            ow3Var.draw(new Canvas(mkcVar.G));
            setupMatrix(mkcVar);
        }

        private void setupMatrix(mkc mkcVar) {
            sm smVar;
            Matrix matrix = new Matrix();
            mkcVar.H = matrix;
            Bitmap bitmap = mkcVar.G;
            if (bitmap == null && (smVar = mkcVar.K) != null) {
                pm pmVar = smVar.w;
                bitmap = pmVar != null ? pmVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (mkcVar.a != 1 && (mkcVar.b & 2) != 0) {
                mkcVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            mkcVar.H.postScale(mkcVar.f * this.W, mkcVar.g * this.H);
            mkcVar.H.postTranslate(mkcVar.c * this.W, mkcVar.d * this.H);
            mkcVar.H.postRotate((float) (((-mkcVar.e) / 3.141592653589793d) * 180.0d), ((mkcVar.f / 2.0f) + mkcVar.c) * this.W, ((mkcVar.g / 2.0f) + mkcVar.d) * this.H);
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
                mkc mkcVar = this.mediaEntities.get(i2);
                drawEntity(canvas, mkcVar, mkcVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(ow3 ow3Var) {
            ow3Var.setBreakStrategy(0);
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
        qs6 qs6Var;
        int i2;
        int i3;
        qs6 qs6Var2;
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
                            ue4.b("webm writeFile error at " + i6 + "/" + ceil);
                            stop(createEncoder);
                            bitmap.recycle();
                            return z2;
                        } catch (Exception e) {
                            e = e;
                            j = createEncoder;
                            ue4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            qs6Var = convertVideoParams.callback;
                            if (qs6Var != null) {
                            }
                            ue4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    }
                    qs6 qs6Var3 = convertVideoParams.callback;
                    if (qs6Var3 != null) {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                        try {
                            try {
                                ((x70) qs6Var3).l(Math.min(261120L, convertVideoParams.cacheFile.length()), i6 / ceil);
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
                            ue4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            qs6Var = convertVideoParams.callback;
                            if (qs6Var != null) {
                            }
                            ue4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    } else {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                    }
                    if (i6 % 3 == 0 && (qs6Var2 = convertVideoParams.callback) != null) {
                        boolean z3 = ((okc) ((x70) qs6Var2).b).V;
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
            qs6Var = convertVideoParams.callback;
            if (qs6Var != null) {
                ((x70) qs6Var).l(length, 1.0f);
            }
            ue4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
            return z;
        }
        int i7 = convertVideoParams.bitrate;
        convertVideoParams.bitrate = (int) ((261120.0f / length) * 0.9f * i7);
        convertVideoParams.cacheFile.delete();
        ue4.b("webm encoded too much, got " + length + ", old bitrate = " + i7 + " new bitrate = " + convertVideoParams.bitrate);
        return convert(convertVideoParams, i - 1);
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
