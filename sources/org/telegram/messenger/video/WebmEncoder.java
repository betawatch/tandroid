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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class WebmEncoder {

    /* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
    public static class FrameDrawer {
        private final int H;
        private final int W;
        private final Paint bitmapPaint;
        private final Paint clearPaint;
        private final Path clipPath;
        private final int fps;
        private final ArrayList<ohc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<ohc> arrayList = new ArrayList<>();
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
                ohc ohcVar = this.mediaEntities.get(i3);
                byte b = ohcVar.a;
                if (b == 0 || b == 2 || b == 5) {
                    initStickerEntity(ohcVar);
                } else if (b == 1) {
                    initTextEntity(ohcVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(ohc ohcVar, Bitmap bitmap, int i) {
            if (bitmap == null || ohcVar == null) {
                return;
            }
            if (ohcVar.s == 0.0f && i == 0) {
                return;
            }
            if (ohcVar.M == null) {
                ohcVar.M = new Canvas(bitmap);
            }
            if (ohcVar.s != 0.0f) {
                if (this.path == null) {
                    this.path = new Path();
                }
                if (this.xRefPaint == null) {
                    Paint paint = new Paint(1);
                    this.xRefPaint = paint;
                    paint.setColor(-16777216);
                    this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                }
                float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * ohcVar.s;
                this.path.rewind();
                this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                this.path.toggleInverseFillType();
                ohcVar.M.drawPath(this.path, this.xRefPaint);
            }
            if (i != 0) {
                if (this.textColorPaint == null) {
                    Paint paint2 = new Paint(1);
                    this.textColorPaint = paint2;
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                }
                this.textColorPaint.setColor(i);
                ohcVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
            }
        }

        private void drawEntity(Canvas canvas, ohc ohcVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            ohc ohcVar2;
            ln lnVar;
            RLottieNative rLottieNative = ohcVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap = ohcVar.G;
                if (bitmap == null || ohcVar.Y <= 0 || ohcVar.Z <= 0) {
                    return;
                }
                rLottieNative.c((int) ohcVar.E, bitmap, true);
                Bitmap bitmap2 = ohcVar.G;
                if ((ohcVar.b & 8) == 0) {
                    i = 0;
                }
                applyRoundRadius(ohcVar, bitmap2, i);
                canvas.drawBitmap(ohcVar.G, ohcVar.H, this.bitmapPaint);
                float f = ohcVar.E + ohcVar.F;
                ohcVar.E = f;
                if (f >= ohcVar.D.a[0]) {
                    ohcVar.E = 0.0f;
                    return;
                }
                return;
            }
            if (ohcVar.K != null) {
                float f2 = ohcVar.E;
                int i3 = (int) f2;
                float f3 = f2 + ohcVar.F;
                ohcVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    lnVar = ohcVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    lnVar.r(true);
                    i4--;
                }
                in inVar = lnVar.w;
                Bitmap bitmap3 = inVar != null ? inVar.b : null;
                if (bitmap3 != null) {
                    canvas.drawBitmap(bitmap3, ohcVar.H, this.bitmapPaint);
                    return;
                }
                return;
            }
            canvas.drawBitmap(ohcVar.G, ohcVar.H, this.bitmapPaint);
            ArrayList arrayList = ohcVar.k;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            while (i2 < ohcVar.k.size()) {
                nhc nhcVar = (nhc) ohcVar.k.get(i2);
                if (nhcVar == null || (ohcVar2 = nhcVar.b) == null) {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                } else {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                    frameDrawer.drawEntity(canvas2, ohcVar2, ohcVar.l, j2);
                }
                i2++;
                this = frameDrawer;
                canvas = canvas2;
                j = j2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void initStickerEntity(ohc ohcVar) {
            int i = (int) (ohcVar.f * this.W);
            ohcVar.Y = i;
            int i2 = (int) (ohcVar.g * this.H);
            ohcVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                ohcVar.Z = i2;
                ohcVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                ohcVar.Y = i;
                ohcVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = ohcVar.b;
            if ((b & 1) != 0) {
                if (i <= 0 || i3 <= 0) {
                    return;
                }
                ohcVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                RLottieNative a = RLottieNative.a(ohcVar.j, null, null, null, 0, null);
                ohcVar.D = a;
                ohcVar.F = a != null ? a.a[1] / this.fps : 0.0f;
            } else if ((b & 4) != 0) {
                ohcVar.L = false;
                ln lnVar = new ln(new File(ohcVar.j), true, 0L, 0, null, null, null, 0L, aec.t0, true, 512, 512, null, 0, true);
                ohcVar.K = lnVar;
                ohcVar.F = lnVar.d[5] / this.fps;
                ohcVar.E = 1.0f;
                lnVar.r(true);
            } else {
                String str = ohcVar.j;
                if (!TextUtils.isEmpty(ohcVar.t) && (ohcVar.b & 16) != 0) {
                    str = ohcVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (ohcVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                ohcVar.G = decodeFile;
                if (ohcVar.a == 2 && decodeFile != null) {
                    ohcVar.s = hm.L(12.0f) / Math.min(ohcVar.q, ohcVar.r);
                    Pair N0 = hm.N0(ohcVar.j);
                    ohcVar.e = (float) (ohcVar.e - Math.toRadians(((Integer) N0.first).intValue()));
                    if ((((Integer) N0.first).intValue() / 90) % 2 == 1) {
                        float f = ohcVar.c;
                        float f2 = ohcVar.f;
                        float f3 = (f2 / 2.0f) + f;
                        float f4 = ohcVar.d;
                        float f5 = ohcVar.g;
                        float f6 = (f5 / 2.0f) + f4;
                        float f7 = this.W;
                        float f8 = this.H;
                        float f9 = (f2 * f7) / f8;
                        float f10 = (f5 * f8) / f7;
                        ohcVar.f = f10;
                        ohcVar.g = f9;
                        ohcVar.c = f3 - (f10 / 2.0f);
                        ohcVar.d = f6 - (f9 / 2.0f);
                    }
                    applyRoundRadius(ohcVar, ohcVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / ohcVar.G.getHeight();
                    if (width > 1.0f) {
                        float f11 = ohcVar.g;
                        float f12 = f11 / width;
                        ohcVar.d = bq1.z(f11, f12, 2.0f, ohcVar.d);
                        ohcVar.g = f12;
                    } else if (width < 1.0f) {
                        float f13 = ohcVar.f;
                        float f14 = width * f13;
                        ohcVar.c = bq1.z(f13, f14, 2.0f, ohcVar.c);
                        ohcVar.f = f14;
                    }
                }
            }
            setupMatrix(ohcVar);
        }

        private void initTextEntity(final ohc ohcVar) {
            int i;
            rw3[] rw3VarArr;
            Typeface b;
            final rv3 rv3Var = new rv3(org.telegram.messenger.a.b);
            rv3Var.getPaint().setAntiAlias(true);
            rv3Var.H = false;
            rv3Var.setBackgroundColor(0);
            rv3Var.setPadding(hm.L(7.0f), hm.L(7.0f), hm.L(7.0f), hm.L(7.0f));
            dy7 dy7Var = ohcVar.n;
            if (dy7Var != null && (b = dy7Var.b()) != null) {
                rv3Var.setTypeface(b);
            }
            rv3Var.setTextSize(0, ohcVar.m);
            SpannableString spannableString = new SpannableString(ohcVar.j);
            ArrayList arrayList = ohcVar.k;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                final nhc nhcVar = (nhc) arrayList.get(i2);
                if (nhcVar.a != null) {
                    ohc ohcVar2 = new ohc();
                    nhcVar.b = ohcVar2;
                    ohcVar2.j = nhcVar.a;
                    ohcVar2.b = nhcVar.c;
                    hn hnVar = new hn(0L, 1.0f, rv3Var.getPaint().getFontMetricsInt()) { // from class: org.telegram.messenger.video.WebmEncoder.FrameDrawer.1
                        @Override // hn, android.text.style.ReplacementSpan
                        public void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
                            super.draw(canvas, charSequence, i4, i5, f, i6, i7, i8, paint);
                            ohc ohcVar3 = ohcVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (rv3Var.getPaddingLeft() + f)) / ohcVar3.q) * ohcVar3.f) + ohcVar.c;
                            float f2 = ohcVar3.d;
                            ohc ohcVar4 = ohcVar;
                            float paddingTop = (((i8 - i6) / 2.0f) + (rv3Var.getPaddingTop() + i6)) / ohcVar4.r;
                            float f3 = ohcVar4.g;
                            float f4 = (paddingTop * f3) + f2;
                            if (ohcVar4.e != 0.0f) {
                                float f5 = (ohcVar4.f / 2.0f) + ohcVar4.c;
                                float f6 = (f3 / 2.0f) + ohcVar4.d;
                                float f7 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f5;
                                double d2 = (f4 - f6) / f7;
                                paddingLeft = ((float) ((Math.cos(-ohcVar.e) * d) - (Math.sin(-ohcVar.e) * d2))) + f5;
                                f4 = (((float) um8.d(-ohcVar.e, d2, Math.sin(-ohcVar.e) * d)) * f7) + f6;
                            }
                            ohc ohcVar5 = nhcVar.b;
                            float f8 = this.measuredSize;
                            ohc ohcVar6 = ohcVar;
                            float f9 = (f8 / ohcVar6.q) * ohcVar6.f;
                            ohcVar5.f = f9;
                            float f10 = (f8 / ohcVar6.r) * ohcVar6.g;
                            ohcVar5.g = f10;
                            ohcVar5.c = paddingLeft - (f9 / 2.0f);
                            ohcVar5.d = f4 - (f10 / 2.0f);
                            ohcVar5.e = ohcVar6.e;
                            if (ohcVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(ohcVar5);
                            }
                        }
                    };
                    int i4 = nhcVar.offset;
                    spannableString.setSpan(hnVar, i4, nhcVar.length + i4, 33);
                }
                i2 = i3;
            }
            CharSequence m = uw3.m(spannableString, rv3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (rw3VarArr = (rw3[]) ((Spanned) m).getSpans(0, m.length(), rw3.class)) != null) {
                for (rw3 rw3Var : rw3VarArr) {
                    rw3Var.b = 0.85f;
                }
            }
            rv3Var.setText(m);
            rv3Var.setTextColor(ohcVar.l);
            int i5 = ohcVar.p;
            rv3Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
            int i6 = ohcVar.p;
            if (i6 != 1) {
                boolean z = nd6.a0;
                i = (i6 == 2 ? !z : z) ? 3 : 2;
            } else {
                i = 4;
            }
            rv3Var.setTextAlignment(i);
            rv3Var.setHorizontallyScrolling(false);
            rv3Var.setImeOptions(TLObject.FLAG_28);
            rv3Var.setFocusableInTouchMode(true);
            rv3Var.setInputType(rv3Var.getInputType() | TLObject.FLAG_14);
            setBreakStrategy(rv3Var);
            byte b2 = ohcVar.b;
            if (b2 == 0) {
                rv3Var.setFrameColor(ohcVar.l);
                rv3Var.setTextColor(hm.B(ohcVar.l) >= 0.721f ? -16777216 : -1);
            } else if (b2 == 1) {
                rv3Var.setFrameColor(hm.B(ohcVar.l) >= 0.25f ? -1728053248 : -1711276033);
                rv3Var.setTextColor(ohcVar.l);
            } else if (b2 == 2) {
                rv3Var.setFrameColor(hm.B(ohcVar.l) >= 0.25f ? -16777216 : -1);
                rv3Var.setTextColor(ohcVar.l);
            } else if (b2 == 3) {
                rv3Var.setFrameColor(0);
                rv3Var.setTextColor(ohcVar.l);
            }
            rv3Var.measure(View.MeasureSpec.makeMeasureSpec(ohcVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ohcVar.r, TLObject.FLAG_30));
            rv3Var.layout(0, 0, ohcVar.q, ohcVar.r);
            ohcVar.G = Bitmap.createBitmap(ohcVar.q, ohcVar.r, Bitmap.Config.ARGB_8888);
            rv3Var.draw(new Canvas(ohcVar.G));
            setupMatrix(ohcVar);
        }

        private void setupMatrix(ohc ohcVar) {
            ln lnVar;
            Matrix matrix = new Matrix();
            ohcVar.H = matrix;
            Bitmap bitmap = ohcVar.G;
            if (bitmap == null && (lnVar = ohcVar.K) != null) {
                in inVar = lnVar.w;
                bitmap = inVar != null ? inVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (ohcVar.a != 1 && (ohcVar.b & 2) != 0) {
                ohcVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            ohcVar.H.postScale(ohcVar.f * this.W, ohcVar.g * this.H);
            ohcVar.H.postTranslate(ohcVar.c * this.W, ohcVar.d * this.H);
            ohcVar.H.postRotate((float) (((-ohcVar.e) / 3.141592653589793d) * 180.0d), ((ohcVar.f / 2.0f) + ohcVar.c) * this.W, ((ohcVar.g / 2.0f) + ohcVar.d) * this.H);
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
                ohc ohcVar = this.mediaEntities.get(i2);
                drawEntity(canvas, ohcVar, ohcVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(rv3 rv3Var) {
            rv3Var.setBreakStrategy(0);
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
        rq6 rq6Var;
        int i2;
        int i3;
        rq6 rq6Var2;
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
                            fd4.b("webm writeFile error at " + i6 + "/" + ceil);
                            stop(createEncoder);
                            bitmap.recycle();
                            return z2;
                        } catch (Exception e) {
                            e = e;
                            j = createEncoder;
                            fd4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            rq6Var = convertVideoParams.callback;
                            if (rq6Var != null) {
                            }
                            fd4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    }
                    rq6 rq6Var3 = convertVideoParams.callback;
                    if (rq6Var3 != null) {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                        try {
                            try {
                                ((a80) rq6Var3).l(Math.min(261120L, convertVideoParams.cacheFile.length()), i6 / ceil);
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
                            fd4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            rq6Var = convertVideoParams.callback;
                            if (rq6Var != null) {
                            }
                            fd4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    } else {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                    }
                    if (i6 % 3 == 0 && (rq6Var2 = convertVideoParams.callback) != null) {
                        boolean z3 = ((qhc) ((a80) rq6Var2).b).V;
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
            rq6Var = convertVideoParams.callback;
            if (rq6Var != null) {
                ((a80) rq6Var).l(length, 1.0f);
            }
            fd4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
            return z;
        }
        int i7 = convertVideoParams.bitrate;
        convertVideoParams.bitrate = (int) ((261120.0f / length) * 0.9f * i7);
        convertVideoParams.cacheFile.delete();
        fd4.b("webm encoded too much, got " + length + ", old bitrate = " + i7 + " new bitrate = " + convertVideoParams.bitrate);
        return convert(convertVideoParams, i - 1);
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
