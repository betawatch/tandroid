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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class WebmEncoder {

    /* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
    public static class FrameDrawer {
        private final int H;
        private final int W;
        private final Paint bitmapPaint;
        private final Paint clearPaint;
        private final Path clipPath;
        private final int fps;
        private final ArrayList<qjc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<qjc> arrayList = new ArrayList<>();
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
                qjc qjcVar = this.mediaEntities.get(i3);
                byte b = qjcVar.a;
                if (b == 0 || b == 2 || b == 5) {
                    initStickerEntity(qjcVar);
                } else if (b == 1) {
                    initTextEntity(qjcVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(qjc qjcVar, Bitmap bitmap, int i) {
            if (bitmap == null || qjcVar == null) {
                return;
            }
            if (qjcVar.s == 0.0f && i == 0) {
                return;
            }
            if (qjcVar.M == null) {
                qjcVar.M = new Canvas(bitmap);
            }
            if (qjcVar.s != 0.0f) {
                if (this.path == null) {
                    this.path = new Path();
                }
                if (this.xRefPaint == null) {
                    Paint paint = new Paint(1);
                    this.xRefPaint = paint;
                    paint.setColor(-16777216);
                    this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                }
                float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * qjcVar.s;
                this.path.rewind();
                this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                this.path.toggleInverseFillType();
                qjcVar.M.drawPath(this.path, this.xRefPaint);
            }
            if (i != 0) {
                if (this.textColorPaint == null) {
                    Paint paint2 = new Paint(1);
                    this.textColorPaint = paint2;
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                }
                this.textColorPaint.setColor(i);
                qjcVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
            }
        }

        private void drawEntity(Canvas canvas, qjc qjcVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            qjc qjcVar2;
            km kmVar;
            RLottieNative rLottieNative = qjcVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap = qjcVar.G;
                if (bitmap == null || qjcVar.Y <= 0 || qjcVar.Z <= 0) {
                    return;
                }
                rLottieNative.c((int) qjcVar.E, bitmap, true);
                Bitmap bitmap2 = qjcVar.G;
                if ((qjcVar.b & 8) == 0) {
                    i = 0;
                }
                applyRoundRadius(qjcVar, bitmap2, i);
                canvas.drawBitmap(qjcVar.G, qjcVar.H, this.bitmapPaint);
                float f = qjcVar.E + qjcVar.F;
                qjcVar.E = f;
                if (f >= qjcVar.D.a[0]) {
                    qjcVar.E = 0.0f;
                    return;
                }
                return;
            }
            if (qjcVar.K != null) {
                float f2 = qjcVar.E;
                int i3 = (int) f2;
                float f3 = f2 + qjcVar.F;
                qjcVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    kmVar = qjcVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    kmVar.r(true);
                    i4--;
                }
                hm hmVar = kmVar.w;
                Bitmap bitmap3 = hmVar != null ? hmVar.b : null;
                if (bitmap3 != null) {
                    canvas.drawBitmap(bitmap3, qjcVar.H, this.bitmapPaint);
                    return;
                }
                return;
            }
            canvas.drawBitmap(qjcVar.G, qjcVar.H, this.bitmapPaint);
            ArrayList arrayList = qjcVar.k;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            while (i2 < qjcVar.k.size()) {
                pjc pjcVar = (pjc) qjcVar.k.get(i2);
                if (pjcVar == null || (qjcVar2 = pjcVar.b) == null) {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                } else {
                    frameDrawer = this;
                    canvas2 = canvas;
                    j2 = j;
                    frameDrawer.drawEntity(canvas2, qjcVar2, qjcVar.l, j2);
                }
                i2++;
                this = frameDrawer;
                canvas = canvas2;
                j = j2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void initStickerEntity(qjc qjcVar) {
            int i = (int) (qjcVar.f * this.W);
            qjcVar.Y = i;
            int i2 = (int) (qjcVar.g * this.H);
            qjcVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                qjcVar.Z = i2;
                qjcVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                qjcVar.Y = i;
                qjcVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = qjcVar.b;
            if ((b & 1) != 0) {
                if (i <= 0 || i3 <= 0) {
                    return;
                }
                qjcVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                RLottieNative a = RLottieNative.a(qjcVar.j, null, null, null, 0, null);
                qjcVar.D = a;
                qjcVar.F = a != null ? a.a[1] / this.fps : 0.0f;
            } else if ((b & 4) != 0) {
                qjcVar.L = false;
                km kmVar = new km(new File(qjcVar.j), true, 0L, 0, null, null, null, 0L, bgc.t0, true, 512, 512, null, 0, true);
                qjcVar.K = kmVar;
                qjcVar.F = kmVar.d[5] / this.fps;
                qjcVar.E = 1.0f;
                kmVar.r(true);
            } else {
                String str = qjcVar.j;
                if (!TextUtils.isEmpty(qjcVar.t) && (qjcVar.b & 16) != 0) {
                    str = qjcVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (qjcVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                qjcVar.G = decodeFile;
                if (qjcVar.a == 2 && decodeFile != null) {
                    qjcVar.s = gl.M(12.0f) / Math.min(qjcVar.q, qjcVar.r);
                    Pair O0 = gl.O0(qjcVar.j);
                    qjcVar.e = (float) (qjcVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f = qjcVar.c;
                        float f2 = qjcVar.f;
                        float f3 = (f2 / 2.0f) + f;
                        float f4 = qjcVar.d;
                        float f5 = qjcVar.g;
                        float f6 = (f5 / 2.0f) + f4;
                        float f7 = this.W;
                        float f8 = this.H;
                        float f9 = (f2 * f7) / f8;
                        float f10 = (f5 * f8) / f7;
                        qjcVar.f = f10;
                        qjcVar.g = f9;
                        qjcVar.c = f3 - (f10 / 2.0f);
                        qjcVar.d = f6 - (f9 / 2.0f);
                    }
                    applyRoundRadius(qjcVar, qjcVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / qjcVar.G.getHeight();
                    if (width > 1.0f) {
                        float f11 = qjcVar.g;
                        float f12 = f11 / width;
                        qjcVar.d = pp1.z(f11, f12, 2.0f, qjcVar.d);
                        qjcVar.g = f12;
                    } else if (width < 1.0f) {
                        float f13 = qjcVar.f;
                        float f14 = width * f13;
                        qjcVar.c = pp1.z(f13, f14, 2.0f, qjcVar.c);
                        qjcVar.f = f14;
                    }
                }
            }
            setupMatrix(qjcVar);
        }

        private void initTextEntity(final qjc qjcVar) {
            int i;
            ww3[] ww3VarArr;
            Typeface b;
            final vv3 vv3Var = new vv3(org.telegram.messenger.a.b);
            vv3Var.getPaint().setAntiAlias(true);
            vv3Var.H = false;
            vv3Var.setBackgroundColor(0);
            vv3Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
            d08 d08Var = qjcVar.n;
            if (d08Var != null && (b = d08Var.b()) != null) {
                vv3Var.setTypeface(b);
            }
            vv3Var.setTextSize(0, qjcVar.m);
            SpannableString spannableString = new SpannableString(qjcVar.j);
            ArrayList arrayList = qjcVar.k;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                final pjc pjcVar = (pjc) arrayList.get(i2);
                if (pjcVar.a != null) {
                    qjc qjcVar2 = new qjc();
                    pjcVar.b = qjcVar2;
                    qjcVar2.j = pjcVar.a;
                    qjcVar2.b = pjcVar.c;
                    gm gmVar = new gm(0L, 1.0f, vv3Var.getPaint().getFontMetricsInt()) { // from class: org.telegram.messenger.video.WebmEncoder.FrameDrawer.1
                        @Override // gm, android.text.style.ReplacementSpan
                        public void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
                            super.draw(canvas, charSequence, i4, i5, f, i6, i7, i8, paint);
                            qjc qjcVar3 = qjcVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (vv3Var.getPaddingLeft() + f)) / qjcVar3.q) * qjcVar3.f) + qjcVar.c;
                            float f2 = qjcVar3.d;
                            qjc qjcVar4 = qjcVar;
                            float paddingTop = (((i8 - i6) / 2.0f) + (vv3Var.getPaddingTop() + i6)) / qjcVar4.r;
                            float f3 = qjcVar4.g;
                            float f4 = (paddingTop * f3) + f2;
                            if (qjcVar4.e != 0.0f) {
                                float f5 = (qjcVar4.f / 2.0f) + qjcVar4.c;
                                float f6 = (f3 / 2.0f) + qjcVar4.d;
                                float f7 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f5;
                                double d2 = (f4 - f6) / f7;
                                paddingLeft = ((float) ((Math.cos(-qjcVar.e) * d) - (Math.sin(-qjcVar.e) * d2))) + f5;
                                f4 = (((float) yo8.d(-qjcVar.e, d2, Math.sin(-qjcVar.e) * d)) * f7) + f6;
                            }
                            qjc qjcVar5 = pjcVar.b;
                            float f8 = this.measuredSize;
                            qjc qjcVar6 = qjcVar;
                            float f9 = (f8 / qjcVar6.q) * qjcVar6.f;
                            qjcVar5.f = f9;
                            float f10 = (f8 / qjcVar6.r) * qjcVar6.g;
                            qjcVar5.g = f10;
                            qjcVar5.c = paddingLeft - (f9 / 2.0f);
                            qjcVar5.d = f4 - (f10 / 2.0f);
                            qjcVar5.e = qjcVar6.e;
                            if (qjcVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(qjcVar5);
                            }
                        }
                    };
                    int i4 = pjcVar.offset;
                    spannableString.setSpan(gmVar, i4, pjcVar.length + i4, 33);
                }
                i2 = i3;
            }
            CharSequence m = zw3.m(spannableString, vv3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (ww3VarArr = (ww3[]) ((Spanned) m).getSpans(0, m.length(), ww3.class)) != null) {
                for (ww3 ww3Var : ww3VarArr) {
                    ww3Var.b = 0.85f;
                }
            }
            vv3Var.setText(m);
            vv3Var.setTextColor(qjcVar.l);
            int i5 = qjcVar.p;
            vv3Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
            int i6 = qjcVar.p;
            if (i6 != 1) {
                boolean z = ve6.a0;
                i = (i6 == 2 ? !z : z) ? 3 : 2;
            } else {
                i = 4;
            }
            vv3Var.setTextAlignment(i);
            vv3Var.setHorizontallyScrolling(false);
            vv3Var.setImeOptions(TLObject.FLAG_28);
            vv3Var.setFocusableInTouchMode(true);
            vv3Var.setInputType(vv3Var.getInputType() | TLObject.FLAG_14);
            setBreakStrategy(vv3Var);
            byte b2 = qjcVar.b;
            if (b2 == 0) {
                vv3Var.setFrameColor(qjcVar.l);
                vv3Var.setTextColor(gl.B(qjcVar.l) >= 0.721f ? -16777216 : -1);
            } else if (b2 == 1) {
                vv3Var.setFrameColor(gl.B(qjcVar.l) >= 0.25f ? -1728053248 : -1711276033);
                vv3Var.setTextColor(qjcVar.l);
            } else if (b2 == 2) {
                vv3Var.setFrameColor(gl.B(qjcVar.l) >= 0.25f ? -16777216 : -1);
                vv3Var.setTextColor(qjcVar.l);
            } else if (b2 == 3) {
                vv3Var.setFrameColor(0);
                vv3Var.setTextColor(qjcVar.l);
            }
            vv3Var.measure(View.MeasureSpec.makeMeasureSpec(qjcVar.q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(qjcVar.r, TLObject.FLAG_30));
            vv3Var.layout(0, 0, qjcVar.q, qjcVar.r);
            qjcVar.G = Bitmap.createBitmap(qjcVar.q, qjcVar.r, Bitmap.Config.ARGB_8888);
            vv3Var.draw(new Canvas(qjcVar.G));
            setupMatrix(qjcVar);
        }

        private void setupMatrix(qjc qjcVar) {
            km kmVar;
            Matrix matrix = new Matrix();
            qjcVar.H = matrix;
            Bitmap bitmap = qjcVar.G;
            if (bitmap == null && (kmVar = qjcVar.K) != null) {
                hm hmVar = kmVar.w;
                bitmap = hmVar != null ? hmVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (qjcVar.a != 1 && (qjcVar.b & 2) != 0) {
                qjcVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            qjcVar.H.postScale(qjcVar.f * this.W, qjcVar.g * this.H);
            qjcVar.H.postTranslate(qjcVar.c * this.W, qjcVar.d * this.H);
            qjcVar.H.postRotate((float) (((-qjcVar.e) / 3.141592653589793d) * 180.0d), ((qjcVar.f / 2.0f) + qjcVar.c) * this.W, ((qjcVar.g / 2.0f) + qjcVar.d) * this.H);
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
                qjc qjcVar = this.mediaEntities.get(i2);
                drawEntity(canvas, qjcVar, qjcVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(vv3 vv3Var) {
            vv3Var.setBreakStrategy(0);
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
        yr6 yr6Var;
        int i2;
        int i3;
        yr6 yr6Var2;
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
                            ae4.b("webm writeFile error at " + i6 + "/" + ceil);
                            stop(createEncoder);
                            bitmap.recycle();
                            return z2;
                        } catch (Exception e) {
                            e = e;
                            j = createEncoder;
                            ae4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            yr6Var = convertVideoParams.callback;
                            if (yr6Var != null) {
                            }
                            ae4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    }
                    yr6 yr6Var3 = convertVideoParams.callback;
                    if (yr6Var3 != null) {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                        try {
                            try {
                                ((k70) yr6Var3).l(Math.min(261120L, convertVideoParams.cacheFile.length()), i6 / ceil);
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
                            ae4.g(e, z2);
                            stop(j);
                            if (bitmap != null) {
                            }
                            z = true;
                            length = convertVideoParams.cacheFile.length();
                            if (i > 0) {
                            }
                            yr6Var = convertVideoParams.callback;
                            if (yr6Var != null) {
                            }
                            ae4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
                            return z;
                        }
                    } else {
                        i2 = i4;
                        j = createEncoder;
                        i3 = i5;
                    }
                    if (i6 % 3 == 0 && (yr6Var2 = convertVideoParams.callback) != null) {
                        boolean z3 = ((sjc) ((k70) yr6Var2).b).V;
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
            yr6Var = convertVideoParams.callback;
            if (yr6Var != null) {
                ((k70) yr6Var).l(length, 1.0f);
            }
            ae4.b("webm encoded to " + convertVideoParams.cacheFile + " with size=" + length + " triesLeft=" + i);
            return z;
        }
        int i7 = convertVideoParams.bitrate;
        convertVideoParams.bitrate = (int) ((261120.0f / length) * 0.9f * i7);
        convertVideoParams.cacheFile.delete();
        ae4.b("webm encoded too much, got " + length + ", old bitrate = " + i7 + " new bitrate = " + convertVideoParams.bitrate);
        return convert(convertVideoParams, i - 1);
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
