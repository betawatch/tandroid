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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class WebmEncoder {

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    public static class FrameDrawer {
        private final int H;
        private final int W;
        private final Paint bitmapPaint;
        private final Paint clearPaint;
        private final Path clipPath;
        private final int fps;
        private final ArrayList<bie> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<bie> arrayList = new ArrayList<>();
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
                bie bieVar = this.mediaEntities.get(i3);
                byte b = bieVar.a;
                if (b == 0 || b == 2 || b == 5) {
                    initStickerEntity(bieVar);
                } else if (b == 1) {
                    initTextEntity(bieVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(bie bieVar, Bitmap bitmap, int i) {
            if (bitmap == null || bieVar == null) {
                return;
            }
            if (bieVar.s == 0.0f && i == 0) {
                return;
            }
            if (bieVar.M == null) {
                bieVar.M = new Canvas(bitmap);
            }
            if (bieVar.s != 0.0f) {
                if (this.path == null) {
                    this.path = new Path();
                }
                if (this.xRefPaint == null) {
                    Paint paint = new Paint(1);
                    this.xRefPaint = paint;
                    paint.setColor(-16777216);
                    this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                }
                float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * bieVar.s;
                this.path.rewind();
                this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                this.path.toggleInverseFillType();
                bieVar.M.drawPath(this.path, this.xRefPaint);
            }
            if (i != 0) {
                if (this.textColorPaint == null) {
                    Paint paint2 = new Paint(1);
                    this.textColorPaint = paint2;
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                }
                this.textColorPaint.setColor(i);
                bieVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
            }
        }

        private void drawEntity(Canvas canvas, bie bieVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            bie bieVar2;
            fo foVar;
            RLottieNative rLottieNative = bieVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap = bieVar.G;
                if (bitmap == null || bieVar.Y <= 0 || bieVar.Z <= 0) {
                    return;
                }
                rLottieNative.c((int) bieVar.E, bitmap, true);
                Bitmap bitmap2 = bieVar.G;
                if ((bieVar.b & 8) == 0) {
                    i = 0;
                }
                applyRoundRadius(bieVar, bitmap2, i);
                canvas.drawBitmap(bieVar.G, bieVar.H, this.bitmapPaint);
                float f = bieVar.E + bieVar.F;
                bieVar.E = f;
                if (f >= bieVar.D.a[0]) {
                    bieVar.E = 0.0f;
                    return;
                }
                return;
            }
            if (bieVar.K != null) {
                float f2 = bieVar.E;
                int i3 = (int) f2;
                float f3 = f2 + bieVar.F;
                bieVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    foVar = bieVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    foVar.r(true);
                    i4--;
                }
                bo boVar = foVar.w;
                Bitmap bitmap3 = boVar != null ? boVar.b : null;
                if (bitmap3 != null) {
                    canvas.drawBitmap(bitmap3, bieVar.H, this.bitmapPaint);
                    return;
                }
                return;
            }
            canvas.drawBitmap(bieVar.G, bieVar.H, this.bitmapPaint);
            ArrayList arrayList = bieVar.k;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            while (i2 < bieVar.k.size()) {
                aie aieVar = (aie) bieVar.k.get(i2);
                if (aieVar == null || (bieVar2 = aieVar.b) == null) {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                } else {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                    frameDrawer.drawEntity(canvas2, bieVar2, bieVar.l, j2);
                }
                i2++;
                this = frameDrawer;
                canvas = canvas2;
                j = j2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void initStickerEntity(bie bieVar) {
            int i = (int) (bieVar.f * this.W);
            bieVar.Y = i;
            int i2 = (int) (bieVar.g * this.H);
            bieVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                bieVar.Z = i2;
                bieVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                bieVar.Y = i;
                bieVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = bieVar.b;
            if ((b & 1) != 0) {
                if (i <= 0 || i3 <= 0) {
                    return;
                }
                bieVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                RLottieNative a = RLottieNative.a(bieVar.j, null, null, null, 0, null);
                bieVar.D = a;
                bieVar.F = a != null ? a.a[1] / this.fps : 0.0f;
            } else if ((b & 4) != 0) {
                bieVar.L = false;
                fo foVar = new fo(new File(bieVar.j), true, 0L, 0, null, null, null, 0L, aee.w0, true, 512, 512, null, 0, true);
                bieVar.K = foVar;
                bieVar.F = foVar.d[5] / this.fps;
                bieVar.E = 1.0f;
                foVar.r(true);
            } else {
                String str = bieVar.j;
                if (!TextUtils.isEmpty(bieVar.t) && (bieVar.b & 16) != 0) {
                    str = bieVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (bieVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                bieVar.G = decodeFile;
                if (bieVar.a == 2 && decodeFile != null) {
                    bieVar.s = an.M(12.0f) / Math.min(bieVar.q, bieVar.r);
                    Pair P0 = an.P0(bieVar.j);
                    bieVar.e = (float) (bieVar.e - Math.toRadians(((Integer) P0.first).intValue()));
                    if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
                        float f = bieVar.c;
                        float f2 = bieVar.f;
                        float f3 = (f2 / 2.0f) + f;
                        float f4 = bieVar.d;
                        float f5 = bieVar.g;
                        float f6 = (f5 / 2.0f) + f4;
                        float f7 = this.W;
                        float f8 = this.H;
                        float f9 = (f2 * f7) / f8;
                        float f10 = (f5 * f8) / f7;
                        bieVar.f = f10;
                        bieVar.g = f9;
                        bieVar.c = f3 - (f10 / 2.0f);
                        bieVar.d = f6 - (f9 / 2.0f);
                    }
                    applyRoundRadius(bieVar, bieVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / bieVar.G.getHeight();
                    if (width > 1.0f) {
                        float f11 = bieVar.g;
                        float f12 = f11 / width;
                        bieVar.d = wr1.x(f11, f12, 2.0f, bieVar.d);
                        bieVar.g = f12;
                    } else if (width < 1.0f) {
                        float f13 = bieVar.f;
                        float f14 = width * f13;
                        bieVar.c = wr1.x(f13, f14, 2.0f, bieVar.c);
                        bieVar.f = f14;
                    }
                }
            }
            setupMatrix(bieVar);
        }

        private void initTextEntity(final bie bieVar) {
            int i;
            l24[] l24VarArr;
            Typeface b;
            final b14 b14Var = new b14(org.telegram.messenger.a.b);
            b14Var.getPaint().setAntiAlias(true);
            b14Var.K = false;
            b14Var.setBackgroundColor(0);
            b14Var.setPadding(an.M(7.0f), an.M(7.0f), an.M(7.0f), an.M(7.0f));
            jb8 jb8Var = bieVar.n;
            if (jb8Var != null && (b = jb8Var.b()) != null) {
                b14Var.setTypeface(b);
            }
            b14Var.setTextSize(0, bieVar.m);
            SpannableString spannableString = new SpannableString(bieVar.j);
            ArrayList arrayList = bieVar.k;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                final aie aieVar = (aie) arrayList.get(i2);
                if (aieVar.a != null) {
                    bie bieVar2 = new bie();
                    aieVar.b = bieVar2;
                    bieVar2.j = aieVar.a;
                    bieVar2.b = aieVar.c;
                    ao aoVar = new ao(0L, 1.0f, b14Var.getPaint().getFontMetricsInt()) { // from class: org.telegram.messenger.video.WebmEncoder.FrameDrawer.1
                        @Override // ao, android.text.style.ReplacementSpan
                        public void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
                            super.draw(canvas, charSequence, i4, i5, f, i6, i7, i8, paint);
                            bie bieVar3 = bieVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (b14Var.getPaddingLeft() + f)) / bieVar3.q) * bieVar3.f) + bieVar.c;
                            float f2 = bieVar3.d;
                            bie bieVar4 = bieVar;
                            float paddingTop = (((i8 - i6) / 2.0f) + (b14Var.getPaddingTop() + i6)) / bieVar4.r;
                            float f3 = bieVar4.g;
                            float f4 = (paddingTop * f3) + f2;
                            if (bieVar4.e != 0.0f) {
                                float f5 = (bieVar4.f / 2.0f) + bieVar4.c;
                                float f6 = (f3 / 2.0f) + bieVar4.d;
                                float f7 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f5;
                                double d2 = (f4 - f6) / f7;
                                paddingLeft = ((float) ((Math.cos(-bieVar.e) * d) - (Math.sin(-bieVar.e) * d2))) + f5;
                                f4 = (((float) g09.d(-bieVar.e, d2, Math.sin(-bieVar.e) * d)) * f7) + f6;
                            }
                            bie bieVar5 = aieVar.b;
                            float f8 = this.measuredSize;
                            bie bieVar6 = bieVar;
                            float f9 = (f8 / bieVar6.q) * bieVar6.f;
                            bieVar5.f = f9;
                            float f10 = (f8 / bieVar6.r) * bieVar6.g;
                            bieVar5.g = f10;
                            bieVar5.c = paddingLeft - (f9 / 2.0f);
                            bieVar5.d = f4 - (f10 / 2.0f);
                            bieVar5.e = bieVar6.e;
                            if (bieVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(bieVar5);
                            }
                        }
                    };
                    int i4 = aieVar.offset;
                    spannableString.setSpan(aoVar, i4, aieVar.length + i4, 33);
                }
                i2 = i3;
            }
            CharSequence m = o24.m(spannableString, b14Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (l24VarArr = (l24[]) ((Spanned) m).getSpans(0, m.length(), l24.class)) != null) {
                for (l24 l24Var : l24VarArr) {
                    l24Var.b = 0.85f;
                }
            }
            b14Var.setText(m);
            b14Var.setTextColor(bieVar.l);
            int i5 = bieVar.p;
            b14Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
            int i6 = bieVar.p;
            if (i6 != 1) {
                boolean z = oo6.a0;
                i = (i6 == 2 ? !z : z) ? 3 : 2;
            } else {
                i = 4;
            }
            b14Var.setTextAlignment(i);
            b14Var.setHorizontallyScrolling(false);
            b14Var.setImeOptions(TLObject.FLAG_28);
            b14Var.setFocusableInTouchMode(true);
            b14Var.setInputType(b14Var.getInputType() | TLObject.FLAG_14);
            setBreakStrategy(b14Var);
            byte b2 = bieVar.b;
            if (b2 == 0) {
                b14Var.setFrameColor(bieVar.l);
                b14Var.setTextColor(an.B(bieVar.l) >= 0.721f ? -16777216 : -1);
            } else if (b2 == 1) {
                b14Var.setFrameColor(an.B(bieVar.l) >= 0.25f ? -1728053248 : -1711276033);
                b14Var.setTextColor(bieVar.l);
            } else if (b2 == 2) {
                b14Var.setFrameColor(an.B(bieVar.l) >= 0.25f ? -16777216 : -1);
                b14Var.setTextColor(bieVar.l);
            } else if (b2 == 3) {
                b14Var.setFrameColor(0);
                b14Var.setTextColor(bieVar.l);
            }
            b14Var.measure(View.MeasureSpec.makeMeasureSpec(bieVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bieVar.r, TLObject.FLAG_30));
            b14Var.layout(0, 0, bieVar.q, bieVar.r);
            bieVar.G = Bitmap.createBitmap(bieVar.q, bieVar.r, Bitmap.Config.ARGB_8888);
            b14Var.draw(new Canvas(bieVar.G));
            setupMatrix(bieVar);
        }

        private void setupMatrix(bie bieVar) {
            fo foVar;
            Matrix matrix = new Matrix();
            bieVar.H = matrix;
            Bitmap bitmap = bieVar.G;
            if (bitmap == null && (foVar = bieVar.K) != null) {
                bo boVar = foVar.w;
                bitmap = boVar != null ? boVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (bieVar.a != 1 && (bieVar.b & 2) != 0) {
                bieVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            bieVar.H.postScale(bieVar.f * this.W, bieVar.g * this.H);
            bieVar.H.postTranslate(bieVar.c * this.W, bieVar.d * this.H);
            bieVar.H.postRotate((float) (((-bieVar.e) / 3.141592653589793d) * 180.0d), ((bieVar.f / 2.0f) + bieVar.c) * this.W, ((bieVar.g / 2.0f) + bieVar.d) * this.H);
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
                bie bieVar = this.mediaEntities.get(i2);
                drawEntity(canvas, bieVar, bieVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(b14 b14Var) {
            b14Var.setBreakStrategy(0);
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
        l17 l17Var;
        int i2;
        int i3;
        l17 l17Var2;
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
                            lk4.b("webm writeFile error at " + i6 + "/" + ceil);
                            stop(createEncoder);
                            bitmap.recycle();
                            return z2;
                        } catch (Exception e) {
                            e = e;
                            j = createEncoder;
                            lk4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            l17Var = convertVideoParams.callback;
                            if (l17Var != null) {
                            }
                            lk4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    }
                    l17 l17Var3 = convertVideoParams.callback;
                    if (l17Var3 != null) {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                        try {
                            try {
                                ((s90) l17Var3).l(Math.min(261120L, convertVideoParams.cacheFile.length()), i6 / ceil);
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
                            lk4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            l17Var = convertVideoParams.callback;
                            if (l17Var != null) {
                            }
                            lk4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    } else {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                    }
                    if (i6 % 3 == 0 && (l17Var2 = convertVideoParams.callback) != null) {
                        boolean z3 = ((die) ((s90) l17Var2).b).W;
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
            l17Var = convertVideoParams.callback;
            if (l17Var != null) {
                ((s90) l17Var).l(length, 1.0f);
            }
            lk4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
            return z;
        }
        int i7 = convertVideoParams.bitrate;
        convertVideoParams.bitrate = (int) ((261120.0f / length) * 0.9f * i7);
        convertVideoParams.cacheFile.delete();
        lk4.b("webm encoded too much, got " + length + ", old bitrate = " + i7 + " new bitrate = " + convertVideoParams.bitrate);
        return convert(convertVideoParams, i - 1);
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
