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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class WebmEncoder {

    /* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
    public static class FrameDrawer {
        private final int H;
        private final int W;
        private final Paint bitmapPaint;
        private final Paint clearPaint;
        private final Path clipPath;
        private final int fps;
        private final ArrayList<dhc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<dhc> arrayList = new ArrayList<>();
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
                dhc dhcVar = this.mediaEntities.get(i3);
                byte b = dhcVar.a;
                if (b == 0 || b == 2 || b == 5) {
                    initStickerEntity(dhcVar);
                } else if (b == 1) {
                    initTextEntity(dhcVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(dhc dhcVar, Bitmap bitmap, int i) {
            if (bitmap == null || dhcVar == null) {
                return;
            }
            if (dhcVar.s == 0.0f && i == 0) {
                return;
            }
            if (dhcVar.M == null) {
                dhcVar.M = new Canvas(bitmap);
            }
            if (dhcVar.s != 0.0f) {
                if (this.path == null) {
                    this.path = new Path();
                }
                if (this.xRefPaint == null) {
                    Paint paint = new Paint(1);
                    this.xRefPaint = paint;
                    paint.setColor(-16777216);
                    this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                }
                float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * dhcVar.s;
                this.path.rewind();
                this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                this.path.toggleInverseFillType();
                dhcVar.M.drawPath(this.path, this.xRefPaint);
            }
            if (i != 0) {
                if (this.textColorPaint == null) {
                    Paint paint2 = new Paint(1);
                    this.textColorPaint = paint2;
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                }
                this.textColorPaint.setColor(i);
                dhcVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
            }
        }

        private void drawEntity(Canvas canvas, dhc dhcVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            dhc dhcVar2;
            km kmVar;
            RLottieNative rLottieNative = dhcVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap = dhcVar.G;
                if (bitmap == null || dhcVar.Y <= 0 || dhcVar.Z <= 0) {
                    return;
                }
                rLottieNative.c((int) dhcVar.E, bitmap, true);
                Bitmap bitmap2 = dhcVar.G;
                if ((dhcVar.b & 8) == 0) {
                    i = 0;
                }
                applyRoundRadius(dhcVar, bitmap2, i);
                canvas.drawBitmap(dhcVar.G, dhcVar.H, this.bitmapPaint);
                float f = dhcVar.E + dhcVar.F;
                dhcVar.E = f;
                if (f >= dhcVar.D.a[0]) {
                    dhcVar.E = 0.0f;
                    return;
                }
                return;
            }
            if (dhcVar.K != null) {
                float f2 = dhcVar.E;
                int i3 = (int) f2;
                float f3 = f2 + dhcVar.F;
                dhcVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    kmVar = dhcVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    kmVar.r(true);
                    i4--;
                }
                hm hmVar = kmVar.w;
                Bitmap bitmap3 = hmVar != null ? hmVar.b : null;
                if (bitmap3 != null) {
                    canvas.drawBitmap(bitmap3, dhcVar.H, this.bitmapPaint);
                    return;
                }
                return;
            }
            canvas.drawBitmap(dhcVar.G, dhcVar.H, this.bitmapPaint);
            ArrayList arrayList = dhcVar.k;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            while (i2 < dhcVar.k.size()) {
                chc chcVar = (chc) dhcVar.k.get(i2);
                if (chcVar == null || (dhcVar2 = chcVar.b) == null) {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                } else {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                    frameDrawer.drawEntity(canvas2, dhcVar2, dhcVar.l, j2);
                }
                i2++;
                this = frameDrawer;
                canvas = canvas2;
                j = j2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void initStickerEntity(dhc dhcVar) {
            int i = (int) (dhcVar.f * this.W);
            dhcVar.Y = i;
            int i2 = (int) (dhcVar.g * this.H);
            dhcVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                dhcVar.Z = i2;
                dhcVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                dhcVar.Y = i;
                dhcVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = dhcVar.b;
            if ((b & 1) != 0) {
                if (i <= 0 || i3 <= 0) {
                    return;
                }
                dhcVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                RLottieNative a = RLottieNative.a(dhcVar.j, null, null, null, 0, null);
                dhcVar.D = a;
                dhcVar.F = a != null ? a.a[1] / this.fps : 0.0f;
            } else if ((b & 4) != 0) {
                dhcVar.L = false;
                km kmVar = new km(new File(dhcVar.j), true, 0L, 0, null, null, null, 0L, pdc.t0, true, 512, 512, null, 0, true);
                dhcVar.K = kmVar;
                dhcVar.F = kmVar.d[5] / this.fps;
                dhcVar.E = 1.0f;
                kmVar.r(true);
            } else {
                String str = dhcVar.j;
                if (!TextUtils.isEmpty(dhcVar.t) && (dhcVar.b & 16) != 0) {
                    str = dhcVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (dhcVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                dhcVar.G = decodeFile;
                if (dhcVar.a == 2 && decodeFile != null) {
                    dhcVar.s = gl.M(12.0f) / Math.min(dhcVar.q, dhcVar.r);
                    Pair O0 = gl.O0(dhcVar.j);
                    dhcVar.e = (float) (dhcVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f = dhcVar.c;
                        float f2 = dhcVar.f;
                        float f3 = (f2 / 2.0f) + f;
                        float f4 = dhcVar.d;
                        float f5 = dhcVar.g;
                        float f6 = (f5 / 2.0f) + f4;
                        float f7 = this.W;
                        float f8 = this.H;
                        float f9 = (f2 * f7) / f8;
                        float f10 = (f5 * f8) / f7;
                        dhcVar.f = f10;
                        dhcVar.g = f9;
                        dhcVar.c = f3 - (f10 / 2.0f);
                        dhcVar.d = f6 - (f9 / 2.0f);
                    }
                    applyRoundRadius(dhcVar, dhcVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / dhcVar.G.getHeight();
                    if (width > 1.0f) {
                        float f11 = dhcVar.g;
                        float f12 = f11 / width;
                        dhcVar.d = dp1.z(f11, f12, 2.0f, dhcVar.d);
                        dhcVar.g = f12;
                    } else if (width < 1.0f) {
                        float f13 = dhcVar.f;
                        float f14 = width * f13;
                        dhcVar.c = dp1.z(f13, f14, 2.0f, dhcVar.c);
                        dhcVar.f = f14;
                    }
                }
            }
            setupMatrix(dhcVar);
        }

        private void initTextEntity(final dhc dhcVar) {
            int i;
            vv3[] vv3VarArr;
            Typeface b;
            final tu3 tu3Var = new tu3(org.telegram.messenger.a.b);
            tu3Var.getPaint().setAntiAlias(true);
            tu3Var.H = false;
            tu3Var.setBackgroundColor(0);
            tu3Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
            sx7 sx7Var = dhcVar.n;
            if (sx7Var != null && (b = sx7Var.b()) != null) {
                tu3Var.setTypeface(b);
            }
            tu3Var.setTextSize(0, dhcVar.m);
            SpannableString spannableString = new SpannableString(dhcVar.j);
            ArrayList arrayList = dhcVar.k;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                final chc chcVar = (chc) arrayList.get(i2);
                if (chcVar.a != null) {
                    dhc dhcVar2 = new dhc();
                    chcVar.b = dhcVar2;
                    dhcVar2.j = chcVar.a;
                    dhcVar2.b = chcVar.c;
                    gm gmVar = new gm(0L, 1.0f, tu3Var.getPaint().getFontMetricsInt()) { // from class: org.telegram.messenger.video.WebmEncoder.FrameDrawer.1
                        @Override // gm, android.text.style.ReplacementSpan
                        public void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
                            super.draw(canvas, charSequence, i4, i5, f, i6, i7, i8, paint);
                            dhc dhcVar3 = dhcVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (tu3Var.getPaddingLeft() + f)) / dhcVar3.q) * dhcVar3.f) + dhcVar.c;
                            float f2 = dhcVar3.d;
                            dhc dhcVar4 = dhcVar;
                            float paddingTop = (((i8 - i6) / 2.0f) + (tu3Var.getPaddingTop() + i6)) / dhcVar4.r;
                            float f3 = dhcVar4.g;
                            float f4 = (paddingTop * f3) + f2;
                            if (dhcVar4.e != 0.0f) {
                                float f5 = (dhcVar4.f / 2.0f) + dhcVar4.c;
                                float f6 = (f3 / 2.0f) + dhcVar4.d;
                                float f7 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f5;
                                double d2 = (f4 - f6) / f7;
                                paddingLeft = ((float) ((Math.cos(-dhcVar.e) * d) - (Math.sin(-dhcVar.e) * d2))) + f5;
                                f4 = (((float) km8.d(-dhcVar.e, d2, Math.sin(-dhcVar.e) * d)) * f7) + f6;
                            }
                            dhc dhcVar5 = chcVar.b;
                            float f8 = this.measuredSize;
                            dhc dhcVar6 = dhcVar;
                            float f9 = (f8 / dhcVar6.q) * dhcVar6.f;
                            dhcVar5.f = f9;
                            float f10 = (f8 / dhcVar6.r) * dhcVar6.g;
                            dhcVar5.g = f10;
                            dhcVar5.c = paddingLeft - (f9 / 2.0f);
                            dhcVar5.d = f4 - (f10 / 2.0f);
                            dhcVar5.e = dhcVar6.e;
                            if (dhcVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(dhcVar5);
                            }
                        }
                    };
                    int i4 = chcVar.offset;
                    spannableString.setSpan(gmVar, i4, chcVar.length + i4, 33);
                }
                i2 = i3;
            }
            CharSequence m = yv3.m(spannableString, tu3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (vv3VarArr = (vv3[]) ((Spanned) m).getSpans(0, m.length(), vv3.class)) != null) {
                for (vv3 vv3Var : vv3VarArr) {
                    vv3Var.b = 0.85f;
                }
            }
            tu3Var.setText(m);
            tu3Var.setTextColor(dhcVar.l);
            int i5 = dhcVar.p;
            tu3Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
            int i6 = dhcVar.p;
            if (i6 != 1) {
                boolean z = sc6.a0;
                i = (i6 == 2 ? !z : z) ? 3 : 2;
            } else {
                i = 4;
            }
            tu3Var.setTextAlignment(i);
            tu3Var.setHorizontallyScrolling(false);
            tu3Var.setImeOptions(TLObject.FLAG_28);
            tu3Var.setFocusableInTouchMode(true);
            tu3Var.setInputType(tu3Var.getInputType() | TLObject.FLAG_14);
            setBreakStrategy(tu3Var);
            byte b2 = dhcVar.b;
            if (b2 == 0) {
                tu3Var.setFrameColor(dhcVar.l);
                tu3Var.setTextColor(gl.B(dhcVar.l) >= 0.721f ? -16777216 : -1);
            } else if (b2 == 1) {
                tu3Var.setFrameColor(gl.B(dhcVar.l) >= 0.25f ? -1728053248 : -1711276033);
                tu3Var.setTextColor(dhcVar.l);
            } else if (b2 == 2) {
                tu3Var.setFrameColor(gl.B(dhcVar.l) >= 0.25f ? -16777216 : -1);
                tu3Var.setTextColor(dhcVar.l);
            } else if (b2 == 3) {
                tu3Var.setFrameColor(0);
                tu3Var.setTextColor(dhcVar.l);
            }
            tu3Var.measure(View.MeasureSpec.makeMeasureSpec(dhcVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(dhcVar.r, TLObject.FLAG_30));
            tu3Var.layout(0, 0, dhcVar.q, dhcVar.r);
            dhcVar.G = Bitmap.createBitmap(dhcVar.q, dhcVar.r, Bitmap.Config.ARGB_8888);
            tu3Var.draw(new Canvas(dhcVar.G));
            setupMatrix(dhcVar);
        }

        private void setupMatrix(dhc dhcVar) {
            km kmVar;
            Matrix matrix = new Matrix();
            dhcVar.H = matrix;
            Bitmap bitmap = dhcVar.G;
            if (bitmap == null && (kmVar = dhcVar.K) != null) {
                hm hmVar = kmVar.w;
                bitmap = hmVar != null ? hmVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (dhcVar.a != 1 && (dhcVar.b & 2) != 0) {
                dhcVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            dhcVar.H.postScale(dhcVar.f * this.W, dhcVar.g * this.H);
            dhcVar.H.postTranslate(dhcVar.c * this.W, dhcVar.d * this.H);
            dhcVar.H.postRotate((float) (((-dhcVar.e) / 3.141592653589793d) * 180.0d), ((dhcVar.f / 2.0f) + dhcVar.c) * this.W, ((dhcVar.g / 2.0f) + dhcVar.d) * this.H);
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
                dhc dhcVar = this.mediaEntities.get(i2);
                drawEntity(canvas, dhcVar, dhcVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(tu3 tu3Var) {
            tu3Var.setBreakStrategy(0);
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
        xp6 xp6Var;
        int i2;
        int i3;
        xp6 xp6Var2;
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
                            yc4.b("webm writeFile error at " + i6 + "/" + ceil);
                            stop(createEncoder);
                            bitmap.recycle();
                            return z2;
                        } catch (Exception e) {
                            e = e;
                            j = createEncoder;
                            yc4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            xp6Var = convertVideoParams.callback;
                            if (xp6Var != null) {
                            }
                            yc4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    }
                    xp6 xp6Var3 = convertVideoParams.callback;
                    if (xp6Var3 != null) {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                        try {
                            try {
                                ((a70) xp6Var3).l(Math.min(261120L, convertVideoParams.cacheFile.length()), i6 / ceil);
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
                            yc4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            xp6Var = convertVideoParams.callback;
                            if (xp6Var != null) {
                            }
                            yc4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    } else {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                    }
                    if (i6 % 3 == 0 && (xp6Var2 = convertVideoParams.callback) != null) {
                        boolean z3 = ((fhc) ((a70) xp6Var2).b).V;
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
            xp6Var = convertVideoParams.callback;
            if (xp6Var != null) {
                ((a70) xp6Var).l(length, 1.0f);
            }
            yc4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
            return z;
        }
        int i7 = convertVideoParams.bitrate;
        convertVideoParams.bitrate = (int) ((261120.0f / length) * 0.9f * i7);
        convertVideoParams.cacheFile.delete();
        yc4.b("webm encoded too much, got " + length + ", old bitrate = " + i7 + " new bitrate = " + convertVideoParams.bitrate);
        return convert(convertVideoParams, i - 1);
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
