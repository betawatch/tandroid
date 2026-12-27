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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class WebmEncoder {

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
    public static class FrameDrawer {
        private final int H;
        private final int W;
        private final Paint bitmapPaint;
        private final Paint clearPaint;
        private final Path clipPath;
        private final int fps;
        private final ArrayList<qje> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<qje> arrayList = new ArrayList<>();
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
                qje qjeVar = this.mediaEntities.get(i3);
                byte b = qjeVar.a;
                if (b == 0 || b == 2 || b == 5) {
                    initStickerEntity(qjeVar);
                } else if (b == 1) {
                    initTextEntity(qjeVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(qje qjeVar, Bitmap bitmap, int i) {
            if (bitmap == null || qjeVar == null) {
                return;
            }
            if (qjeVar.s == 0.0f && i == 0) {
                return;
            }
            if (qjeVar.M == null) {
                qjeVar.M = new Canvas(bitmap);
            }
            if (qjeVar.s != 0.0f) {
                if (this.path == null) {
                    this.path = new Path();
                }
                if (this.xRefPaint == null) {
                    Paint paint = new Paint(1);
                    this.xRefPaint = paint;
                    paint.setColor(-16777216);
                    this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                }
                float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * qjeVar.s;
                this.path.rewind();
                this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                this.path.toggleInverseFillType();
                qjeVar.M.drawPath(this.path, this.xRefPaint);
            }
            if (i != 0) {
                if (this.textColorPaint == null) {
                    Paint paint2 = new Paint(1);
                    this.textColorPaint = paint2;
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                }
                this.textColorPaint.setColor(i);
                qjeVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
            }
        }

        private void drawEntity(Canvas canvas, qje qjeVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            qje qjeVar2;
            fo foVar;
            RLottieNative rLottieNative = qjeVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap = qjeVar.G;
                if (bitmap == null || qjeVar.Y <= 0 || qjeVar.Z <= 0) {
                    return;
                }
                rLottieNative.c((int) qjeVar.E, bitmap, true);
                Bitmap bitmap2 = qjeVar.G;
                if ((qjeVar.b & 8) == 0) {
                    i = 0;
                }
                applyRoundRadius(qjeVar, bitmap2, i);
                canvas.drawBitmap(qjeVar.G, qjeVar.H, this.bitmapPaint);
                float f = qjeVar.E + qjeVar.F;
                qjeVar.E = f;
                if (f >= qjeVar.D.a[0]) {
                    qjeVar.E = 0.0f;
                    return;
                }
                return;
            }
            if (qjeVar.K != null) {
                float f2 = qjeVar.E;
                int i3 = (int) f2;
                float f3 = f2 + qjeVar.F;
                qjeVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    foVar = qjeVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    foVar.r(true);
                    i4--;
                }
                bo boVar = foVar.w;
                Bitmap bitmap3 = boVar != null ? boVar.b : null;
                if (bitmap3 != null) {
                    canvas.drawBitmap(bitmap3, qjeVar.H, this.bitmapPaint);
                    return;
                }
                return;
            }
            canvas.drawBitmap(qjeVar.G, qjeVar.H, this.bitmapPaint);
            ArrayList arrayList = qjeVar.k;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            while (i2 < qjeVar.k.size()) {
                pje pjeVar = (pje) qjeVar.k.get(i2);
                if (pjeVar == null || (qjeVar2 = pjeVar.b) == null) {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                } else {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                    frameDrawer.drawEntity(canvas2, qjeVar2, qjeVar.l, j2);
                }
                i2++;
                this = frameDrawer;
                canvas = canvas2;
                j = j2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void initStickerEntity(qje qjeVar) {
            int i = (int) (qjeVar.f * this.W);
            qjeVar.Y = i;
            int i2 = (int) (qjeVar.g * this.H);
            qjeVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                qjeVar.Z = i2;
                qjeVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                qjeVar.Y = i;
                qjeVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = qjeVar.b;
            if ((b & 1) != 0) {
                if (i <= 0 || i3 <= 0) {
                    return;
                }
                qjeVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                RLottieNative a = RLottieNative.a(qjeVar.j, null, null, null, 0, null);
                qjeVar.D = a;
                qjeVar.F = a != null ? a.a[1] / this.fps : 0.0f;
            } else if ((b & 4) != 0) {
                qjeVar.L = false;
                fo foVar = new fo(new File(qjeVar.j), true, 0L, 0, null, null, null, 0L, mfe.w0, true, 512, 512, null, 0, true);
                qjeVar.K = foVar;
                qjeVar.F = foVar.d[5] / this.fps;
                qjeVar.E = 1.0f;
                foVar.r(true);
            } else {
                String str = qjeVar.j;
                if (!TextUtils.isEmpty(qjeVar.t) && (qjeVar.b & 16) != 0) {
                    str = qjeVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (qjeVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                qjeVar.G = decodeFile;
                if (qjeVar.a == 2 && decodeFile != null) {
                    qjeVar.s = an.M(12.0f) / Math.min(qjeVar.q, qjeVar.r);
                    Pair P0 = an.P0(qjeVar.j);
                    qjeVar.e = (float) (qjeVar.e - Math.toRadians(((Integer) P0.first).intValue()));
                    if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
                        float f = qjeVar.c;
                        float f2 = qjeVar.f;
                        float f3 = (f2 / 2.0f) + f;
                        float f4 = qjeVar.d;
                        float f5 = qjeVar.g;
                        float f6 = (f5 / 2.0f) + f4;
                        float f7 = this.W;
                        float f8 = this.H;
                        float f9 = (f2 * f7) / f8;
                        float f10 = (f5 * f8) / f7;
                        qjeVar.f = f10;
                        qjeVar.g = f9;
                        qjeVar.c = f3 - (f10 / 2.0f);
                        qjeVar.d = f6 - (f9 / 2.0f);
                    }
                    applyRoundRadius(qjeVar, qjeVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / qjeVar.G.getHeight();
                    if (width > 1.0f) {
                        float f11 = qjeVar.g;
                        float f12 = f11 / width;
                        qjeVar.d = xr1.x(f11, f12, 2.0f, qjeVar.d);
                        qjeVar.g = f12;
                    } else if (width < 1.0f) {
                        float f13 = qjeVar.f;
                        float f14 = width * f13;
                        qjeVar.c = xr1.x(f13, f14, 2.0f, qjeVar.c);
                        qjeVar.f = f14;
                    }
                }
            }
            setupMatrix(qjeVar);
        }

        private void initTextEntity(final qje qjeVar) {
            int i;
            m24[] m24VarArr;
            Typeface b;
            final c14 c14Var = new c14(org.telegram.messenger.a.b);
            c14Var.getPaint().setAntiAlias(true);
            c14Var.K = false;
            c14Var.setBackgroundColor(0);
            c14Var.setPadding(an.M(7.0f), an.M(7.0f), an.M(7.0f), an.M(7.0f));
            jc8 jc8Var = qjeVar.n;
            if (jc8Var != null && (b = jc8Var.b()) != null) {
                c14Var.setTypeface(b);
            }
            c14Var.setTextSize(0, qjeVar.m);
            SpannableString spannableString = new SpannableString(qjeVar.j);
            ArrayList arrayList = qjeVar.k;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                final pje pjeVar = (pje) arrayList.get(i2);
                if (pjeVar.a != null) {
                    qje qjeVar2 = new qje();
                    pjeVar.b = qjeVar2;
                    qjeVar2.j = pjeVar.a;
                    qjeVar2.b = pjeVar.c;
                    ao aoVar = new ao(0L, 1.0f, c14Var.getPaint().getFontMetricsInt()) { // from class: org.telegram.messenger.video.WebmEncoder.FrameDrawer.1
                        @Override // ao, android.text.style.ReplacementSpan
                        public void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
                            super.draw(canvas, charSequence, i4, i5, f, i6, i7, i8, paint);
                            qje qjeVar3 = qjeVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (c14Var.getPaddingLeft() + f)) / qjeVar3.q) * qjeVar3.f) + qjeVar.c;
                            float f2 = qjeVar3.d;
                            qje qjeVar4 = qjeVar;
                            float paddingTop = (((i8 - i6) / 2.0f) + (c14Var.getPaddingTop() + i6)) / qjeVar4.r;
                            float f3 = qjeVar4.g;
                            float f4 = (paddingTop * f3) + f2;
                            if (qjeVar4.e != 0.0f) {
                                float f5 = (qjeVar4.f / 2.0f) + qjeVar4.c;
                                float f6 = (f3 / 2.0f) + qjeVar4.d;
                                float f7 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f5;
                                double d2 = (f4 - f6) / f7;
                                paddingLeft = ((float) ((Math.cos(-qjeVar.e) * d) - (Math.sin(-qjeVar.e) * d2))) + f5;
                                f4 = (((float) g19.d(-qjeVar.e, d2, Math.sin(-qjeVar.e) * d)) * f7) + f6;
                            }
                            qje qjeVar5 = pjeVar.b;
                            float f8 = this.measuredSize;
                            qje qjeVar6 = qjeVar;
                            float f9 = (f8 / qjeVar6.q) * qjeVar6.f;
                            qjeVar5.f = f9;
                            float f10 = (f8 / qjeVar6.r) * qjeVar6.g;
                            qjeVar5.g = f10;
                            qjeVar5.c = paddingLeft - (f9 / 2.0f);
                            qjeVar5.d = f4 - (f10 / 2.0f);
                            qjeVar5.e = qjeVar6.e;
                            if (qjeVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(qjeVar5);
                            }
                        }
                    };
                    int i4 = pjeVar.offset;
                    spannableString.setSpan(aoVar, i4, pjeVar.length + i4, 33);
                }
                i2 = i3;
            }
            CharSequence m = p24.m(spannableString, c14Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (m24VarArr = (m24[]) ((Spanned) m).getSpans(0, m.length(), m24.class)) != null) {
                for (m24 m24Var : m24VarArr) {
                    m24Var.b = 0.85f;
                }
            }
            c14Var.setText(m);
            c14Var.setTextColor(qjeVar.l);
            int i5 = qjeVar.p;
            c14Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
            int i6 = qjeVar.p;
            if (i6 != 1) {
                boolean z = qo6.a0;
                i = (i6 == 2 ? !z : z) ? 3 : 2;
            } else {
                i = 4;
            }
            c14Var.setTextAlignment(i);
            c14Var.setHorizontallyScrolling(false);
            c14Var.setImeOptions(TLObject.FLAG_28);
            c14Var.setFocusableInTouchMode(true);
            c14Var.setInputType(c14Var.getInputType() | TLObject.FLAG_14);
            setBreakStrategy(c14Var);
            byte b2 = qjeVar.b;
            if (b2 == 0) {
                c14Var.setFrameColor(qjeVar.l);
                c14Var.setTextColor(an.B(qjeVar.l) >= 0.721f ? -16777216 : -1);
            } else if (b2 == 1) {
                c14Var.setFrameColor(an.B(qjeVar.l) >= 0.25f ? -1728053248 : -1711276033);
                c14Var.setTextColor(qjeVar.l);
            } else if (b2 == 2) {
                c14Var.setFrameColor(an.B(qjeVar.l) >= 0.25f ? -16777216 : -1);
                c14Var.setTextColor(qjeVar.l);
            } else if (b2 == 3) {
                c14Var.setFrameColor(0);
                c14Var.setTextColor(qjeVar.l);
            }
            c14Var.measure(View.MeasureSpec.makeMeasureSpec(qjeVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(qjeVar.r, TLObject.FLAG_30));
            c14Var.layout(0, 0, qjeVar.q, qjeVar.r);
            qjeVar.G = Bitmap.createBitmap(qjeVar.q, qjeVar.r, Bitmap.Config.ARGB_8888);
            c14Var.draw(new Canvas(qjeVar.G));
            setupMatrix(qjeVar);
        }

        private void setupMatrix(qje qjeVar) {
            fo foVar;
            Matrix matrix = new Matrix();
            qjeVar.H = matrix;
            Bitmap bitmap = qjeVar.G;
            if (bitmap == null && (foVar = qjeVar.K) != null) {
                bo boVar = foVar.w;
                bitmap = boVar != null ? boVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (qjeVar.a != 1 && (qjeVar.b & 2) != 0) {
                qjeVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            qjeVar.H.postScale(qjeVar.f * this.W, qjeVar.g * this.H);
            qjeVar.H.postTranslate(qjeVar.c * this.W, qjeVar.d * this.H);
            qjeVar.H.postRotate((float) (((-qjeVar.e) / 3.141592653589793d) * 180.0d), ((qjeVar.f / 2.0f) + qjeVar.c) * this.W, ((qjeVar.g / 2.0f) + qjeVar.d) * this.H);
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
                qje qjeVar = this.mediaEntities.get(i2);
                drawEntity(canvas, qjeVar, qjeVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(c14 c14Var) {
            c14Var.setBreakStrategy(0);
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
        z17 z17Var;
        int i2;
        int i3;
        z17 z17Var2;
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
                            mk4.b("webm writeFile error at " + i6 + "/" + ceil);
                            stop(createEncoder);
                            bitmap.recycle();
                            return z2;
                        } catch (Exception e) {
                            e = e;
                            j = createEncoder;
                            mk4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            z17Var = convertVideoParams.callback;
                            if (z17Var != null) {
                            }
                            mk4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    }
                    z17 z17Var3 = convertVideoParams.callback;
                    if (z17Var3 != null) {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                        try {
                            try {
                                ((s90) z17Var3).l(Math.min(261120L, convertVideoParams.cacheFile.length()), i6 / ceil);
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
                            mk4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            z17Var = convertVideoParams.callback;
                            if (z17Var != null) {
                            }
                            mk4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    } else {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                    }
                    if (i6 % 3 == 0 && (z17Var2 = convertVideoParams.callback) != null) {
                        boolean z3 = ((sje) ((s90) z17Var2).b).W;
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
            z17Var = convertVideoParams.callback;
            if (z17Var != null) {
                ((s90) z17Var).l(length, 1.0f);
            }
            mk4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
            return z;
        }
        int i7 = convertVideoParams.bitrate;
        convertVideoParams.bitrate = (int) ((261120.0f / length) * 0.9f * i7);
        convertVideoParams.cacheFile.delete();
        mk4.b("webm encoded too much, got " + length + ", old bitrate = " + i7 + " new bitrate = " + convertVideoParams.bitrate);
        return convert(convertVideoParams, i - 1);
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
