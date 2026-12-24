// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class sbc extends FrameLayout implements f38, e8c {
    public ValueAnimator H;
    public TextPaint I;
    public StaticLayout J;
    public bj2 K;
    public final yg0 L;
    public final int M;
    public vub N;
    public final byte O;
    public int P;
    public float Q;
    public fc2 R;
    public boolean S;
    public final ImageReceiver T;
    public le0 U;
    public final fh7 V;
    public final fh7 W;
    public final float a;
    public TLRPC.WallPaper a0;
    public final float b;
    public long b0;
    public final float c;
    public int c0;
    public final float d;
    public boolean d0;
    public final float e;
    public rbc f;
    public rbc h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final h8c y;

    /* JADX WARN: Multi-variable type inference failed */
    public sbc(int i, int i2, h8c h8cVar, Context context) {
        super(context);
        this.a = cn.M(8.0f);
        this.b = cn.M(6.0f);
        this.c = cn.M(4.0f);
        this.d = cn.M(21.0f);
        this.e = cn.M(41.0f);
        this.f = new rbc(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.V = new fh7(0, true, false, null);
        this.W = new fh7(0, false, false, null);
        this.O = i2;
        this.M = i;
        this.y = h8cVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.T = imageReceiver;
        imageReceiver.p0(cn.M(8.0f));
        n9c.h(l8c.c5, h8cVar, this);
        yg0 yg0Var = new yg0(context);
        this.L = yg0Var;
        yg0Var.getImageReceiver().E0 = true;
        yg0Var.getImageReceiver().y0 = false;
        yg0Var.getImageReceiver().L(0);
        if (i2 == 0 || i2 == 3 || i2 == 2) {
            addView(yg0Var, mgf.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(yg0Var, mgf.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        }
        paint.setStrokeWidth(cn.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(551805923);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float max = Math.max(cn.M(120.0f) / bitmap.getWidth(), cn.M(140.0f) / bitmap.getHeight());
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0 || Math.abs(max - 1.0f) < 0.0125f) {
            return bitmap;
        }
        int width = (int) (bitmap.getWidth() * max);
        int height = (int) (bitmap.getHeight() * max);
        return (height <= 0 || width <= 0) ? bitmap : Bitmap.createScaledBitmap(bitmap, width, height, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StaticLayout getNoThemeStaticLayout() {
        StaticLayout staticLayout = this.J;
        if (staticLayout != null) {
            return staticLayout;
        }
        TextPaint textPaint = new TextPaint(j38.M1);
        this.I = textPaint;
        textPaint.setColor(l8c.u0(l8c.If, this.y));
        this.I.setTextSize(cn.M(d()));
        this.I.setTypeface(cn.o());
        int M = cn.M(52.0f);
        byte b = this.O;
        if (b == 3 || b == 4) {
            M = cn.M(77.0f);
        }
        String c = c();
        TextPaint textPaint2 = this.I;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout d = ekb.d(c, textPaint2, true, M, 3);
        this.J = d;
        return d;
    }

    public String c() {
        return xo6.M0(2131752141, null);
    }

    public int d() {
        return 14;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.r4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        rbc rbcVar;
        rbc rbcVar2;
        if (this.K == null) {
            super.dispatchDraw(canvas);
            return;
        }
        if (this.R != null) {
            canvas.save();
            canvas.clipPath(this.x);
            this.R.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.R.draw(canvas);
            canvas.restore();
        }
        if (this.n != 1.0f && (rbcVar2 = this.h) != null) {
            rbcVar2.b(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.b(canvas, f);
        }
        if (this.n != 1.0f && (rbcVar = this.h) != null) {
            rbcVar.a(canvas, 1.0f);
        }
        float f2 = this.n;
        if (f2 != 0.0f) {
            this.f.a(canvas, f2);
        }
        float f3 = this.n;
        if (f3 != 1.0f) {
            float f4 = f3 + 0.10666667f;
            this.n = f4;
            if (f4 >= 1.0f) {
                this.n = 1.0f;
            }
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        if (this.L.getImageReceiver().x() != null) {
            cn.r(this.N);
            this.L.setVisibility(0);
            if (!this.L.getImageReceiver().x().m0) {
                this.L.getImageReceiver().x().J(0, true, false);
                this.L.getImageReceiver().x().start();
            }
            this.L.animate().scaleX(2.0f).scaleY(2.0f).setDuration(300L).setInterpolator(cn.H).start();
            vub vubVar = new vub(this, (byte) 19);
            this.N = vubVar;
            cn.h3(vubVar, 2500L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(bj2 bj2Var, long j, boolean z) {
        long j2;
        rbc rbcVar;
        bj2 bj2Var2;
        long i;
        TLRPC.TL_theme tL_theme;
        TLRPC.Document document;
        h64 h64Var;
        sx5 sx5Var;
        bj2 bj2Var3;
        Drawable dv7Var;
        bj2 bj2Var4;
        int i2;
        int i3;
        int i4;
        int i5;
        dv7 dv7Var2;
        h64 h64Var2;
        fc2 fc2Var;
        fc2 fc2Var2;
        boolean z2 = this.K != bj2Var;
        int i6 = this.c0;
        int i7 = bj2Var.c;
        boolean z3 = i6 != i7;
        this.c0 = i7;
        this.K = bj2Var;
        TLRPC.Document e = bj2Var.a.e();
        h64 h64Var3 = bj2Var.a;
        if (h64Var3.d instanceof TLRPC.TL_chatThemeUniqueGift) {
            Long l = (Long) oj2.e(h64Var3.g).r.get(((TLRPC.TL_chatThemeUniqueGift) h64Var3.d).gift.slug);
            if (l != null) {
                j2 = l.longValue();
                this.b0 = j2;
                if (j == j2) {
                    this.b0 = 0L;
                    j2 = 0;
                }
                String str = null;
                if (j2 == 0) {
                    if (this.U == null) {
                        this.U = new le0((h8c) null);
                    }
                    TLObject e2 = pq7.v1(this.M).e2(this.b0);
                    this.U.o(e2);
                    this.T.T(e2, this.U, null);
                } else {
                    this.T.f();
                }
                if (z2) {
                    vub vubVar = this.N;
                    if (vubVar != null) {
                        cn.r(vubVar);
                        this.N = null;
                    }
                    this.L.animate().cancel();
                    this.L.setScaleX(1.0f);
                    this.L.setScaleY(1.0f);
                }
                if (z2) {
                    Drawable f = e != null ? hw3.f(e, l8c.W6, 0.2f, null) : null;
                    if (f == null) {
                        u24.k(bj2Var.a.e);
                        f = u24.g(bj2Var.a.e);
                    }
                    this.L.m(xz5.b(e), "50_50", f, null);
                    bj2Var.a.getClass();
                    TLRPC.WallPaper wallPaper = this.a0;
                    boolean z4 = this.S;
                    if (wallPaper != null) {
                        if (z4 && (fc2Var2 = this.R) != null) {
                            fc2Var2.g(this);
                        }
                        fc2 fc2Var3 = new fc2(wallPaper, false, true);
                        this.R = fc2Var3;
                        fc2Var3.b = this;
                        dv7 dv7Var3 = fc2Var3.f;
                        if (dv7Var3 != null) {
                            dv7Var3.t(this);
                        }
                        if (this.S) {
                            this.R.f(this);
                        }
                    } else {
                        if (z4 && (fc2Var = this.R) != null) {
                            fc2Var.g(this);
                        }
                        this.R = null;
                    }
                }
                this.L.setVisibility((bj2Var.a.m() || this.a0 == null) ? 0 : 8);
                if (!z2 || z3) {
                    if (z) {
                        this.n = 1.0f;
                    } else {
                        this.n = 0.0f;
                        this.h = this.f;
                        this.f = new rbc(this);
                        invalidate();
                    }
                    rbcVar = this.f;
                    bj2Var2 = this.K;
                    if (bj2Var2 != null && (h64Var = bj2Var2.a) != null) {
                        g64 g64Var = (g64) h64Var.f.get(bj2Var2.c);
                        int i8 = g64Var.h;
                        if (this.b0 != 0) {
                            i8 = g64Var.k;
                        }
                        Paint paint = rbcVar.c;
                        Paint paint2 = rbcVar.a;
                        Paint paint3 = rbcVar.b;
                        paint.setColor(i8);
                        paint3.setColor(g64Var.i);
                        int u0 = !this.K.a.m() ? l8c.u0(l8c.xi, this.y) : g64Var.j;
                        int alpha = paint2.getAlpha();
                        paint2.setColor(u0);
                        paint2.setAlpha(alpha);
                        bj2 bj2Var5 = this.K;
                        sx5Var = (sx5) bj2Var5.a.f.get(bj2Var5.c);
                        if (sx5Var != null) {
                            g64 g64Var2 = (g64) sx5Var;
                            if (g64Var2.a() != 0) {
                                bj2 bj2Var6 = this.K;
                                int i9 = ((g64) bj2Var6.a.f.get(bj2Var6.c)).d;
                                ArrayList<Integer> arrayList = g64Var2.b(i9).message_colors;
                                if (arrayList.size() > 1) {
                                    int[] iArr = new int[arrayList.size()];
                                    for (int i10 = 0; i10 != arrayList.size(); i10++) {
                                        iArr[i10] = arrayList.get(i10).intValue() | (-16777216);
                                    }
                                    float M = this.c + cn.M(8.0f);
                                    paint3.setShader(new LinearGradient(0.0f, M, 0.0f, M + this.d, iArr, (float[]) null, Shader.TileMode.CLAMP));
                                } else {
                                    paint3.setShader(null);
                                }
                                paint3.setAlpha(j38.d4);
                                bj2Var4 = this.K;
                                if (bj2Var4 != null) {
                                    if (i9 >= 0) {
                                        TLRPC.WallPaperSettings wallPaperSettings = g64Var2.b(i9).wallpaper.settings;
                                        int i11 = wallPaperSettings.background_color;
                                        int i12 = wallPaperSettings.second_background_color;
                                        int i13 = wallPaperSettings.third_background_color;
                                        i5 = wallPaperSettings.fourth_background_color;
                                        i2 = i11;
                                        i3 = i12;
                                        i4 = i13;
                                    } else {
                                        i2 = 0;
                                        i3 = 0;
                                        i4 = 0;
                                        i5 = 0;
                                    }
                                    int i14 = i2;
                                    if (i3 != 0) {
                                        dv7Var2 = new dv7(false, i14, i3, i4, i5);
                                        this.P = dv7Var2.f();
                                    } else {
                                        dv7 dv7Var4 = new dv7(false, i2, i14, i14, i2);
                                        this.P = -16777216;
                                        dv7Var2 = dv7Var4;
                                    }
                                    bj2Var4 = this.K;
                                    bj2Var4.b = dv7Var2;
                                }
                                rbcVar.d = bj2Var4.b;
                                invalidate();
                            }
                        }
                        bj2 bj2Var7 = this.K;
                        g64 g64Var3 = (g64) bj2Var7.a.f.get(bj2Var7.c);
                        bj2Var3 = this.K;
                        if (bj2Var3 != null) {
                            bj2Var4 = bj2Var3;
                        } else {
                            int i15 = g64Var3.k;
                            int i16 = g64Var3.l;
                            int i17 = g64Var3.m;
                            int i18 = g64Var3.n;
                            if (g64Var3.a.i(false) != null) {
                                if (i16 != 0) {
                                    dv7 dv7Var5 = new dv7(false, i15, i16, i17, i18);
                                    this.P = dv7Var5.f();
                                    dv7Var = dv7Var5;
                                } else {
                                    Drawable dv7Var6 = new dv7(false, i15, i15, i15, i15);
                                    this.P = -16777216;
                                    dv7Var = dv7Var6;
                                }
                            } else if (i15 != 0) {
                                dv7Var = i16 != 0 ? new dv7(false, i15, i16, i17, i18) : new ColorDrawable(i15);
                            } else {
                                k8c k8cVar = g64Var3.a;
                                if (k8cVar == null || (k8cVar.T <= 0 && k8cVar.c == null)) {
                                    h64 h64Var4 = this.K.a;
                                    if (h64Var4 == null || !h64Var4.m()) {
                                        dv7Var = new dv7(false, -2368069, -9722489, -2762611, -7817084);
                                    }
                                    dv7Var = null;
                                } else {
                                    float M2 = cn.M(112.0f);
                                    float M3 = cn.M(134.0f);
                                    k8c k8cVar2 = g64Var3.a;
                                    Bitmap h1 = cn.h1(M2, M3, k8cVar2.c, k8cVar2.b, k8cVar2.T);
                                    if (h1 != null) {
                                        BitmapDrawable bitmapDrawable = new BitmapDrawable(h1);
                                        bitmapDrawable.setFilterBitmap(true);
                                        dv7Var = bitmapDrawable;
                                    }
                                    dv7Var = null;
                                }
                            }
                            bj2Var4 = this.K;
                            bj2Var4.b = dv7Var;
                        }
                        rbcVar.d = bj2Var4.b;
                        invalidate();
                    }
                    i = bj2Var.a.i(this.c0);
                    h64 h64Var5 = bj2Var.a;
                    int i19 = this.c0;
                    if (i == 0) {
                        TLRPC.WallPaper k = h64Var5.k(i19);
                        if (k != null) {
                            bj2Var.a.q(this.c0, new bh(this, i, bj2Var, k.settings.intensity));
                        }
                    } else {
                        SparseArray sparseArray = h64Var5.j(i19).e0;
                        j8c j8cVar = sparseArray != null ? (j8c) sparseArray.get(((g64) bj2Var.a.f.get(this.c0)).e) : null;
                        if (j8cVar != null && (tL_theme = j8cVar.r) != null && tL_theme.settings.size() > 0) {
                            TLRPC.WallPaper wallPaper2 = j8cVar.r.settings.get(0).wallpaper;
                            if (wallPaper2 != null && (document = wallPaper2.document) != null) {
                                xz5 c = xz5.c(ok4.y(document.thumbs, j38.E1, false, null, false), document);
                                ImageReceiver imageReceiver = new ImageReceiver(null);
                                imageReceiver.C1 = false;
                                imageReceiver.c0(c, "120_140", null, null, null, 1);
                                imageReceiver.k1 = new kl8((Object) this, (Object) bj2Var, (Object) wallPaper2, (byte) 18);
                                wz5.z().J(imageReceiver, null);
                            }
                        } else if (j8cVar != null && j8cVar.r == null) {
                            int i20 = (int) (j8cVar.p * 100.0f);
                            Drawable drawable = bj2Var.b;
                            if (drawable instanceof dv7) {
                                dv7 dv7Var7 = (dv7) drawable;
                                dv7Var7.v(i20, dv7Var7.t);
                            }
                            oj2.s.b(new s89((Object) this, (Object) bj2Var, i20, (byte) 28));
                        }
                    }
                }
                if (!z) {
                    this.L.animate().cancel();
                    this.L.setScaleX(1.0f);
                    this.L.setScaleY(1.0f);
                    cn.r(this.N);
                    if (this.L.getImageReceiver().x() != null) {
                        this.L.getImageReceiver().x().stop();
                        this.L.getImageReceiver().x().J(0, false, false);
                    }
                }
                h64Var2 = this.K.a;
                if (h64Var2 != null || h64Var2.m()) {
                    setContentDescription(xo6.M0(2131752141, null));
                }
                s9c s9cVar = this.K.a.c;
                if (s9cVar != null && (str = s9cVar.b) == null) {
                    str = s9cVar.a;
                }
                setContentDescription(str);
                return;
            }
        }
        j2 = 0;
        this.b0 = j2;
        if (j == j2) {
        }
        String str2 = null;
        if (j2 == 0) {
        }
        if (z2) {
        }
        if (z2) {
        }
        this.L.setVisibility((bj2Var.a.m() || this.a0 == null) ? 0 : 8);
        if (!z2) {
        }
        if (z) {
        }
        rbcVar = this.f;
        bj2Var2 = this.K;
        if (bj2Var2 != null) {
            g64 g64Var4 = (g64) h64Var.f.get(bj2Var2.c);
            int i82 = g64Var4.h;
            if (this.b0 != 0) {
            }
            Paint paint4 = rbcVar.c;
            Paint paint22 = rbcVar.a;
            Paint paint32 = rbcVar.b;
            paint4.setColor(i82);
            paint32.setColor(g64Var4.i);
            if (!this.K.a.m()) {
            }
            int alpha2 = paint22.getAlpha();
            paint22.setColor(u0);
            paint22.setAlpha(alpha2);
            bj2 bj2Var52 = this.K;
            sx5Var = (sx5) bj2Var52.a.f.get(bj2Var52.c);
            if (sx5Var != null) {
            }
            bj2 bj2Var72 = this.K;
            g64 g64Var32 = (g64) bj2Var72.a.f.get(bj2Var72.c);
            bj2Var3 = this.K;
            if (bj2Var3 != null) {
            }
            rbcVar.d = bj2Var4.b;
            invalidate();
        }
        i = bj2Var.a.i(this.c0);
        h64 h64Var52 = bj2Var.a;
        int i192 = this.c0;
        if (i == 0) {
        }
        if (!z) {
        }
        h64Var2 = this.K.a;
        if (h64Var2 != null) {
        }
        setContentDescription(xo6.M0(2131752141, null));
    }

    public final void h(boolean z, boolean z2) {
        if (!z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.d0 = z;
            this.Q = z ? 1.0f : 0.0f;
            invalidate();
            return;
        }
        if (this.d0 != z) {
            float f = this.Q;
            ValueAnimator valueAnimator2 = this.H;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.H = ofFloat;
            ofFloat.addUpdateListener(new usb(this, (byte) 9));
            this.H.addListener(new kua((byte) 6, this, z));
            this.H.setDuration(250L);
            this.H.start();
        }
        this.d0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.e().b(this, j38.r4);
        this.S = true;
        fc2 fc2Var = this.R;
        if (fc2Var != null) {
            fc2Var.f(this);
        }
        this.T.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.e().n(this, j38.r4);
        this.S = false;
        fc2 fc2Var = this.R;
        if (fc2Var != null) {
            fc2Var.g(this);
        }
        this.T.J();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setSelected(this.d0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.O;
        if (b == 1 || b == 4) {
            int size = View.MeasureSpec.getSize(i);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (size * 1.2f), TLObject.FLAG_30));
        } else {
            int M = cn.M(b == 0 ? 77.0f : 83.0f);
            int size2 = View.MeasureSpec.getSize(i2);
            if (size2 == 0) {
                size2 = (int) (M * 1.35f);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        yg0 yg0Var = this.L;
        yg0Var.setPivotY(yg0Var.getMeasuredHeight());
        yg0Var.setPivotX(yg0Var.getMeasuredWidth() / 2.0f);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        float f = this.c;
        RectF rectF = this.w;
        rectF.set(f, f, i - f, i2 - f);
        this.x.reset();
        Path path = this.x;
        float f2 = this.b;
        path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        int i2 = l8c.c5;
        h8c h8cVar = this.y;
        this.s.setColor(l8c.u0(i2, h8cVar));
        TextPaint textPaint = this.I;
        if (textPaint != null) {
            textPaint.setColor(l8c.u0(l8c.If, h8cVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(TLRPC.WallPaper wallPaper) {
        if (this.a0 != wallPaper) {
            this.a0 = wallPaper;
            bj2 bj2Var = this.K;
            if (bj2Var != null) {
                this.K = null;
                g(bj2Var, 0L, false);
            }
        }
    }

    @Override // e8c
    public final void updateColors() {
        h8c h8cVar = this.y;
        try {
            this.s.setColor(l8c.u0(l8c.c5, h8cVar));
            TextPaint textPaint = this.I;
            if (textPaint != null) {
                textPaint.setColor(l8c.u0(l8c.If, h8cVar));
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
