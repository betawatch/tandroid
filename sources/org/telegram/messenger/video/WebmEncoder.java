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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class WebmEncoder {

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class FrameDrawer {
        private final int H;
        private final int W;
        private final Paint bitmapPaint;
        private final Paint clearPaint;
        private final Path clipPath;
        private final int fps;
        private final ArrayList<zxc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<zxc> arrayList = new ArrayList<>();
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
                zxc zxcVar = this.mediaEntities.get(i3);
                byte b = zxcVar.a;
                if (b == 0 || b == 2 || b == 5) {
                    initStickerEntity(zxcVar);
                } else if (b == 1) {
                    initTextEntity(zxcVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(zxc zxcVar, Bitmap bitmap, int i) {
            if (bitmap == null || zxcVar == null) {
                return;
            }
            if (zxcVar.s == 0.0f && i == 0) {
                return;
            }
            if (zxcVar.M == null) {
                zxcVar.M = new Canvas(bitmap);
            }
            if (zxcVar.s != 0.0f) {
                if (this.path == null) {
                    this.path = new Path();
                }
                if (this.xRefPaint == null) {
                    Paint paint = new Paint(1);
                    this.xRefPaint = paint;
                    paint.setColor(-16777216);
                    this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                }
                float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * zxcVar.s;
                this.path.rewind();
                this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                this.path.toggleInverseFillType();
                zxcVar.M.drawPath(this.path, this.xRefPaint);
            }
            if (i != 0) {
                if (this.textColorPaint == null) {
                    Paint paint2 = new Paint(1);
                    this.textColorPaint = paint2;
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                }
                this.textColorPaint.setColor(i);
                zxcVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
            }
        }

        private void drawEntity(Canvas canvas, zxc zxcVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            zxc zxcVar2;
            gn gnVar;
            RLottieNative rLottieNative = zxcVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap = zxcVar.G;
                if (bitmap == null || zxcVar.Y <= 0 || zxcVar.Z <= 0) {
                    return;
                }
                rLottieNative.c((int) zxcVar.E, bitmap, true);
                Bitmap bitmap2 = zxcVar.G;
                if ((zxcVar.b & 8) == 0) {
                    i = 0;
                }
                applyRoundRadius(zxcVar, bitmap2, i);
                canvas.drawBitmap(zxcVar.G, zxcVar.H, this.bitmapPaint);
                float f = zxcVar.E + zxcVar.F;
                zxcVar.E = f;
                if (f >= zxcVar.D.a[0]) {
                    zxcVar.E = 0.0f;
                    return;
                }
                return;
            }
            if (zxcVar.K != null) {
                float f2 = zxcVar.E;
                int i3 = (int) f2;
                float f3 = f2 + zxcVar.F;
                zxcVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    gnVar = zxcVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    gnVar.r(true);
                    i4--;
                }
                dn dnVar = gnVar.w;
                Bitmap bitmap3 = dnVar != null ? dnVar.b : null;
                if (bitmap3 != null) {
                    canvas.drawBitmap(bitmap3, zxcVar.H, this.bitmapPaint);
                    return;
                }
                return;
            }
            canvas.drawBitmap(zxcVar.G, zxcVar.H, this.bitmapPaint);
            ArrayList arrayList = zxcVar.k;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            while (i2 < zxcVar.k.size()) {
                yxc yxcVar = (yxc) zxcVar.k.get(i2);
                if (yxcVar == null || (zxcVar2 = yxcVar.b) == null) {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                } else {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                    frameDrawer.drawEntity(canvas2, zxcVar2, zxcVar.l, j2);
                }
                i2++;
                this = frameDrawer;
                canvas = canvas2;
                j = j2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void initStickerEntity(zxc zxcVar) {
            int i = (int) (zxcVar.f * this.W);
            zxcVar.Y = i;
            int i2 = (int) (zxcVar.g * this.H);
            zxcVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                zxcVar.Z = i2;
                zxcVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                zxcVar.Y = i;
                zxcVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = zxcVar.b;
            if ((b & 1) != 0) {
                if (i <= 0 || i3 <= 0) {
                    return;
                }
                zxcVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                RLottieNative a = RLottieNative.a(zxcVar.j, null, null, null, 0, null);
                zxcVar.D = a;
                zxcVar.F = a != null ? a.a[1] / this.fps : 0.0f;
            } else if ((b & 4) != 0) {
                zxcVar.L = false;
                gn gnVar = new gn(new File(zxcVar.j), true, 0L, 0, null, null, null, 0L, ztc.w0, true, 512, 512, null, 0, true);
                zxcVar.K = gnVar;
                zxcVar.F = gnVar.d[5] / this.fps;
                zxcVar.E = 1.0f;
                gnVar.r(true);
            } else {
                String str = zxcVar.j;
                if (!TextUtils.isEmpty(zxcVar.t) && (zxcVar.b & 16) != 0) {
                    str = zxcVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (zxcVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                zxcVar.G = decodeFile;
                if (zxcVar.a == 2 && decodeFile != null) {
                    zxcVar.s = cm.M(12.0f) / Math.min(zxcVar.q, zxcVar.r);
                    Pair O0 = cm.O0(zxcVar.j);
                    zxcVar.e = (float) (zxcVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f = zxcVar.c;
                        float f2 = zxcVar.f;
                        float f3 = (f2 / 2.0f) + f;
                        float f4 = zxcVar.d;
                        float f5 = zxcVar.g;
                        float f6 = (f5 / 2.0f) + f4;
                        float f7 = this.W;
                        float f8 = this.H;
                        float f9 = (f2 * f7) / f8;
                        float f10 = (f5 * f8) / f7;
                        zxcVar.f = f10;
                        zxcVar.g = f9;
                        zxcVar.c = f3 - (f10 / 2.0f);
                        zxcVar.d = f6 - (f9 / 2.0f);
                    }
                    applyRoundRadius(zxcVar, zxcVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / zxcVar.G.getHeight();
                    if (width > 1.0f) {
                        float f11 = zxcVar.g;
                        float f12 = f11 / width;
                        zxcVar.d = fr1.x(f11, f12, 2.0f, zxcVar.d);
                        zxcVar.g = f12;
                    } else if (width < 1.0f) {
                        float f13 = zxcVar.f;
                        float f14 = width * f13;
                        zxcVar.c = fr1.x(f13, f14, 2.0f, zxcVar.c);
                        zxcVar.f = f14;
                    }
                }
            }
            setupMatrix(zxcVar);
        }

        private void initTextEntity(final zxc zxcVar) {
            int i;
            j14[] j14VarArr;
            Typeface b;
            final zz3 zz3Var = new zz3(org.telegram.messenger.a.b);
            zz3Var.getPaint().setAntiAlias(true);
            zz3Var.K = false;
            zz3Var.setBackgroundColor(0);
            zz3Var.setPadding(cm.M(7.0f), cm.M(7.0f), cm.M(7.0f), cm.M(7.0f));
            za8 za8Var = zxcVar.n;
            if (za8Var != null && (b = za8Var.b()) != null) {
                zz3Var.setTypeface(b);
            }
            zz3Var.setTextSize(0, zxcVar.m);
            SpannableString spannableString = new SpannableString(zxcVar.j);
            ArrayList arrayList = zxcVar.k;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                final yxc yxcVar = (yxc) arrayList.get(i2);
                if (yxcVar.a != null) {
                    zxc zxcVar2 = new zxc();
                    yxcVar.b = zxcVar2;
                    zxcVar2.j = yxcVar.a;
                    zxcVar2.b = yxcVar.c;
                    cn cnVar = new cn(0L, 1.0f, zz3Var.getPaint().getFontMetricsInt()) { // from class: org.telegram.messenger.video.WebmEncoder.FrameDrawer.1
                        @Override // cn, android.text.style.ReplacementSpan
                        public void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
                            super.draw(canvas, charSequence, i4, i5, f, i6, i7, i8, paint);
                            zxc zxcVar3 = zxcVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (zz3Var.getPaddingLeft() + f)) / zxcVar3.q) * zxcVar3.f) + zxcVar.c;
                            float f2 = zxcVar3.d;
                            zxc zxcVar4 = zxcVar;
                            float paddingTop = (((i8 - i6) / 2.0f) + (zz3Var.getPaddingTop() + i6)) / zxcVar4.r;
                            float f3 = zxcVar4.g;
                            float f4 = (paddingTop * f3) + f2;
                            if (zxcVar4.e != 0.0f) {
                                float f5 = (zxcVar4.f / 2.0f) + zxcVar4.c;
                                float f6 = (f3 / 2.0f) + zxcVar4.d;
                                float f7 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f5;
                                double d2 = (f4 - f6) / f7;
                                paddingLeft = ((float) ((Math.cos(-zxcVar.e) * d) - (Math.sin(-zxcVar.e) * d2))) + f5;
                                f4 = (((float) wz8.d(-zxcVar.e, d2, Math.sin(-zxcVar.e) * d)) * f7) + f6;
                            }
                            zxc zxcVar5 = yxcVar.b;
                            float f8 = this.measuredSize;
                            zxc zxcVar6 = zxcVar;
                            float f9 = (f8 / zxcVar6.q) * zxcVar6.f;
                            zxcVar5.f = f9;
                            float f10 = (f8 / zxcVar6.r) * zxcVar6.g;
                            zxcVar5.g = f10;
                            zxcVar5.c = paddingLeft - (f9 / 2.0f);
                            zxcVar5.d = f4 - (f10 / 2.0f);
                            zxcVar5.e = zxcVar6.e;
                            if (zxcVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(zxcVar5);
                            }
                        }
                    };
                    int i4 = yxcVar.offset;
                    spannableString.setSpan(cnVar, i4, yxcVar.length + i4, 33);
                }
                i2 = i3;
            }
            CharSequence m = m14.m(spannableString, zz3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (j14VarArr = (j14[]) ((Spanned) m).getSpans(0, m.length(), j14.class)) != null) {
                for (j14 j14Var : j14VarArr) {
                    j14Var.b = 0.85f;
                }
            }
            zz3Var.setText(m);
            zz3Var.setTextColor(zxcVar.l);
            int i5 = zxcVar.p;
            zz3Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
            int i6 = zxcVar.p;
            if (i6 != 1) {
                boolean z = on6.a0;
                i = (i6 == 2 ? !z : z) ? 3 : 2;
            } else {
                i = 4;
            }
            zz3Var.setTextAlignment(i);
            zz3Var.setHorizontallyScrolling(false);
            zz3Var.setImeOptions(TLObject.FLAG_28);
            zz3Var.setFocusableInTouchMode(true);
            zz3Var.setInputType(zz3Var.getInputType() | TLObject.FLAG_14);
            setBreakStrategy(zz3Var);
            byte b2 = zxcVar.b;
            if (b2 == 0) {
                zz3Var.setFrameColor(zxcVar.l);
                zz3Var.setTextColor(cm.B(zxcVar.l) >= 0.721f ? -16777216 : -1);
            } else if (b2 == 1) {
                zz3Var.setFrameColor(cm.B(zxcVar.l) >= 0.25f ? -1728053248 : -1711276033);
                zz3Var.setTextColor(zxcVar.l);
            } else if (b2 == 2) {
                zz3Var.setFrameColor(cm.B(zxcVar.l) >= 0.25f ? -16777216 : -1);
                zz3Var.setTextColor(zxcVar.l);
            } else if (b2 == 3) {
                zz3Var.setFrameColor(0);
                zz3Var.setTextColor(zxcVar.l);
            }
            zz3Var.measure(View.MeasureSpec.makeMeasureSpec(zxcVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(zxcVar.r, TLObject.FLAG_30));
            zz3Var.layout(0, 0, zxcVar.q, zxcVar.r);
            zxcVar.G = Bitmap.createBitmap(zxcVar.q, zxcVar.r, Bitmap.Config.ARGB_8888);
            zz3Var.draw(new Canvas(zxcVar.G));
            setupMatrix(zxcVar);
        }

        private void setupMatrix(zxc zxcVar) {
            gn gnVar;
            Matrix matrix = new Matrix();
            zxcVar.H = matrix;
            Bitmap bitmap = zxcVar.G;
            if (bitmap == null && (gnVar = zxcVar.K) != null) {
                dn dnVar = gnVar.w;
                bitmap = dnVar != null ? dnVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (zxcVar.a != 1 && (zxcVar.b & 2) != 0) {
                zxcVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            zxcVar.H.postScale(zxcVar.f * this.W, zxcVar.g * this.H);
            zxcVar.H.postTranslate(zxcVar.c * this.W, zxcVar.d * this.H);
            zxcVar.H.postRotate((float) (((-zxcVar.e) / 3.141592653589793d) * 180.0d), ((zxcVar.f / 2.0f) + zxcVar.c) * this.W, ((zxcVar.g / 2.0f) + zxcVar.d) * this.H);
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
                zxc zxcVar = this.mediaEntities.get(i2);
                drawEntity(canvas, zxcVar, zxcVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(zz3 zz3Var) {
            zz3Var.setBreakStrategy(0);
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
        v07 v07Var;
        int i2;
        int i3;
        v07 v07Var2;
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
                            pj4.b("webm writeFile error at " + i6 + "/" + ceil);
                            stop(createEncoder);
                            bitmap.recycle();
                            return z2;
                        } catch (Exception e) {
                            e = e;
                            j = createEncoder;
                            pj4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            v07Var = convertVideoParams.callback;
                            if (v07Var != null) {
                            }
                            pj4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    }
                    v07 v07Var3 = convertVideoParams.callback;
                    if (v07Var3 != null) {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                        try {
                            try {
                                ((u80) v07Var3).l(Math.min(261120L, convertVideoParams.cacheFile.length()), i6 / ceil);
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
                            pj4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            v07Var = convertVideoParams.callback;
                            if (v07Var != null) {
                            }
                            pj4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    } else {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                    }
                    if (i6 % 3 == 0 && (v07Var2 = convertVideoParams.callback) != null) {
                        boolean z3 = ((byc) ((u80) v07Var2).b).W;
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
            v07Var = convertVideoParams.callback;
            if (v07Var != null) {
                ((u80) v07Var).l(length, 1.0f);
            }
            pj4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
            return z;
        }
        int i7 = convertVideoParams.bitrate;
        convertVideoParams.bitrate = (int) ((261120.0f / length) * 0.9f * i7);
        convertVideoParams.cacheFile.delete();
        pj4.b("webm encoded too much, got " + length + ", old bitrate = " + i7 + " new bitrate = " + convertVideoParams.bitrate);
        return convert(convertVideoParams, i - 1);
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
