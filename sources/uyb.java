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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class uyb extends FrameLayout implements ut7, kvb {
    public ValueAnimator E;
    public TextPaint F;
    public StaticLayout G;
    public ig2 H;
    public final gf0 I;
    public final int J;
    public wub K;
    public final byte L;
    public int M;
    public float N;
    public z92 O;
    public boolean P;
    public final ImageReceiver Q;
    public uc0 R;
    public final j87 S;
    public final j87 T;
    public TLRPC.WallPaper U;
    public long V;
    public int W;
    public final float a;
    public boolean a0;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public tyb f;
    public tyb h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final nvb y;

    /* JADX WARN: Multi-variable type inference failed */
    public uyb(int i, int i2, nvb nvbVar, Context context) {
        super(context);
        this.a = ul.M(8.0f);
        this.b = ul.M(6.0f);
        this.c = ul.M(4.0f);
        this.d = ul.M(21.0f);
        this.e = ul.M(41.0f);
        this.f = new tyb(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.S = new j87(0, true, false, null);
        this.T = new j87(0, false, false, null);
        this.L = i2;
        this.J = i;
        this.y = nvbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Q = imageReceiver;
        imageReceiver.q0(ul.M(8.0f));
        qwb.h(svb.i5, nvbVar, this);
        gf0 gf0Var = new gf0(context);
        this.I = gf0Var;
        gf0Var.getImageReceiver().B0 = true;
        gf0Var.getImageReceiver().v0 = false;
        gf0Var.getImageReceiver().M(0);
        if (i2 == 0 || i2 == 3 || i2 == 2) {
            addView(gf0Var, n0f.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(gf0Var, n0f.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        }
        paint.setStrokeWidth(ul.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(551805923);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float max = Math.max(ul.M(120.0f) / bitmap.getWidth(), ul.M(140.0f) / bitmap.getHeight());
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0 || Math.abs(max - 1.0f) < 0.0125f) {
            return bitmap;
        }
        int width = (int) (bitmap.getWidth() * max);
        int height = (int) (bitmap.getHeight() * max);
        return (height <= 0 || width <= 0) ? bitmap : Bitmap.createScaledBitmap(bitmap, width, height, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StaticLayout getNoThemeStaticLayout() {
        StaticLayout staticLayout = this.G;
        if (staticLayout != null) {
            return staticLayout;
        }
        TextPaint textPaint = new TextPaint(yt7.M1);
        this.F = textPaint;
        textPaint.setColor(svb.w0(svb.Of, this.y));
        this.F.setTextSize(ul.M(d()));
        this.F.setTypeface(ul.o());
        int M = ul.M(52.0f);
        byte b = this.L;
        if (b == 3 || b == 4) {
            M = ul.M(77.0f);
        }
        String c = c();
        TextPaint textPaint2 = this.F;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout d = d8b.d(c, textPaint2, true, M, 3);
        this.G = d;
        return d;
    }

    public String c() {
        return fg6.M0(2131752175, null);
    }

    public int d() {
        return 14;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.n4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        tyb tybVar;
        tyb tybVar2;
        if (this.H == null) {
            super.dispatchDraw(canvas);
            return;
        }
        if (this.O != null) {
            canvas.save();
            canvas.clipPath(this.x);
            this.O.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.O.draw(canvas);
            canvas.restore();
        }
        if (this.n != 1.0f && (tybVar2 = this.h) != null) {
            tybVar2.b(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.b(canvas, f);
        }
        if (this.n != 1.0f && (tybVar = this.h) != null) {
            tybVar.a(canvas, 1.0f);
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
        if (this.I.getImageReceiver().y() != null) {
            ul.r(this.K);
            this.I.setVisibility(0);
            if (!this.I.getImageReceiver().y().l0) {
                this.I.getImageReceiver().y().J(0, true, false);
                this.I.getImageReceiver().y().start();
            }
            this.I.animate().scaleX(2.0f).scaleY(2.0f).setDuration(300L).setInterpolator(ul.H).start();
            wub wubVar = new wub(this, (byte) 3);
            this.K = wubVar;
            ul.f3(wubVar, 2500L);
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
    public final void g(ig2 ig2Var, long j, boolean z) {
        long j2;
        tyb tybVar;
        ig2 ig2Var2;
        long h;
        TLRPC.TL_theme tL_theme;
        TLRPC.Document document;
        m14 m14Var;
        qp5 qp5Var;
        ig2 ig2Var3;
        Drawable em7Var;
        ig2 ig2Var4;
        int i;
        int i2;
        int i3;
        int i4;
        em7 em7Var2;
        m14 m14Var2;
        z92 z92Var;
        z92 z92Var2;
        boolean z2 = this.H != ig2Var;
        int i5 = this.W;
        int i6 = ig2Var.c;
        boolean z3 = i5 != i6;
        this.W = i6;
        this.H = ig2Var;
        TLRPC.Document e = ig2Var.a.e();
        m14 m14Var3 = ig2Var.a;
        if (m14Var3.d instanceof TLRPC.TL_chatThemeUniqueGift) {
            Long l = (Long) vg2.e(m14Var3.g).r.get(((TLRPC.TL_chatThemeUniqueGift) m14Var3.d).gift.slug);
            if (l != null) {
                j2 = l.longValue();
                this.V = j2;
                if (j == j2) {
                    this.V = 0L;
                    j2 = 0;
                }
                String str = null;
                if (j2 == 0) {
                    if (this.R == null) {
                        this.R = new uc0((nvb) null);
                    }
                    TLObject b2 = qh7.s1(this.J).b2(this.V);
                    this.R.o(b2);
                    this.Q.U(b2, this.R, null);
                } else {
                    this.Q.f();
                }
                if (z2) {
                    wub wubVar = this.K;
                    if (wubVar != null) {
                        ul.r(wubVar);
                        this.K = null;
                    }
                    this.I.animate().cancel();
                    this.I.setScaleX(1.0f);
                    this.I.setScaleY(1.0f);
                }
                if (z2) {
                    Drawable f = e != null ? sr3.f(e, svb.c7, 0.2f, null) : null;
                    if (f == null) {
                        yx3.k(ig2Var.a.e);
                        f = yx3.g(ig2Var.a.e);
                    }
                    this.I.n(sr5.b(e), "50_50", f, null);
                    ig2Var.a.getClass();
                    TLRPC.WallPaper wallPaper = this.U;
                    boolean z4 = this.P;
                    if (wallPaper != null) {
                        if (z4 && (z92Var2 = this.O) != null) {
                            z92Var2.g(this);
                        }
                        z92 z92Var3 = new z92(wallPaper, false, true);
                        this.O = z92Var3;
                        z92Var3.b = this;
                        em7 em7Var3 = z92Var3.f;
                        if (em7Var3 != null) {
                            em7Var3.s(this);
                        }
                        if (this.P) {
                            this.O.f(this);
                        }
                    } else {
                        if (z4 && (z92Var = this.O) != null) {
                            z92Var.g(this);
                        }
                        this.O = null;
                    }
                }
                this.I.setVisibility((ig2Var.a.l() || this.U == null) ? 0 : 8);
                if (!z2 || z3) {
                    if (z) {
                        this.n = 1.0f;
                    } else {
                        this.n = 0.0f;
                        this.h = this.f;
                        this.f = new tyb(this);
                        invalidate();
                    }
                    tybVar = this.f;
                    ig2Var2 = this.H;
                    if (ig2Var2 != null && (m14Var = ig2Var2.a) != null) {
                        l14 l14Var = (l14) m14Var.f.get(ig2Var2.c);
                        int i7 = l14Var.h;
                        if (this.V != 0) {
                            i7 = l14Var.k;
                        }
                        Paint paint = tybVar.c;
                        Paint paint2 = tybVar.a;
                        Paint paint3 = tybVar.b;
                        paint.setColor(i7);
                        paint3.setColor(l14Var.i);
                        int w0 = !this.H.a.l() ? svb.w0(svb.Di, this.y) : l14Var.j;
                        int alpha = paint2.getAlpha();
                        paint2.setColor(w0);
                        paint2.setAlpha(alpha);
                        ig2 ig2Var5 = this.H;
                        qp5Var = (qp5) ig2Var5.a.f.get(ig2Var5.c);
                        if (qp5Var != null) {
                            l14 l14Var2 = (l14) qp5Var;
                            if (l14Var2.a() != 0) {
                                ig2 ig2Var6 = this.H;
                                int i8 = ((l14) ig2Var6.a.f.get(ig2Var6.c)).d;
                                ArrayList<Integer> arrayList = l14Var2.b(i8).message_colors;
                                if (arrayList.size() > 1) {
                                    int[] iArr = new int[arrayList.size()];
                                    for (int i9 = 0; i9 != arrayList.size(); i9++) {
                                        iArr[i9] = arrayList.get(i9).intValue() | (-16777216);
                                    }
                                    float M = this.c + ul.M(8.0f);
                                    paint3.setShader(new LinearGradient(0.0f, M, 0.0f, M + this.d, iArr, (float[]) null, Shader.TileMode.CLAMP));
                                } else {
                                    paint3.setShader(null);
                                }
                                paint3.setAlpha(yt7.d4);
                                ig2Var4 = this.H;
                                if (ig2Var4 != null) {
                                    if (i8 >= 0) {
                                        TLRPC.WallPaperSettings wallPaperSettings = l14Var2.b(i8).wallpaper.settings;
                                        int i10 = wallPaperSettings.background_color;
                                        int i11 = wallPaperSettings.second_background_color;
                                        int i12 = wallPaperSettings.third_background_color;
                                        i4 = wallPaperSettings.fourth_background_color;
                                        i = i10;
                                        i2 = i11;
                                        i3 = i12;
                                    } else {
                                        i = 0;
                                        i2 = 0;
                                        i3 = 0;
                                        i4 = 0;
                                    }
                                    int i13 = i;
                                    if (i2 != 0) {
                                        em7Var2 = new em7(false, i13, i2, i3, i4);
                                        this.M = em7Var2.e();
                                    } else {
                                        em7 em7Var4 = new em7(false, i, i13, i13, i);
                                        this.M = -16777216;
                                        em7Var2 = em7Var4;
                                    }
                                    ig2Var4 = this.H;
                                    ig2Var4.b = em7Var2;
                                }
                                tybVar.d = ig2Var4.b;
                                invalidate();
                            }
                        }
                        ig2 ig2Var7 = this.H;
                        l14 l14Var3 = (l14) ig2Var7.a.f.get(ig2Var7.c);
                        ig2Var3 = this.H;
                        if (ig2Var3 != null) {
                            ig2Var4 = ig2Var3;
                        } else {
                            int i14 = l14Var3.k;
                            int i15 = l14Var3.l;
                            int i16 = l14Var3.m;
                            int i17 = l14Var3.n;
                            if (l14Var3.a.i(false) != null) {
                                if (i15 != 0) {
                                    em7 em7Var5 = new em7(false, i14, i15, i16, i17);
                                    this.M = em7Var5.e();
                                    em7Var = em7Var5;
                                } else {
                                    Drawable em7Var6 = new em7(false, i14, i14, i14, i14);
                                    this.M = -16777216;
                                    em7Var = em7Var6;
                                }
                            } else if (i14 != 0) {
                                em7Var = i15 != 0 ? new em7(false, i14, i15, i16, i17) : new ColorDrawable(i14);
                            } else {
                                rvb rvbVar = l14Var3.a;
                                if (rvbVar == null || (rvbVar.Q <= 0 && rvbVar.c == null)) {
                                    m14 m14Var4 = this.H.a;
                                    if (m14Var4 == null || !m14Var4.l()) {
                                        em7Var = new em7(false, -2368069, -9722489, -2762611, -7817084);
                                    }
                                    em7Var = null;
                                } else {
                                    float M2 = ul.M(112.0f);
                                    float M3 = ul.M(134.0f);
                                    rvb rvbVar2 = l14Var3.a;
                                    Bitmap f1 = ul.f1(M2, M3, rvbVar2.c, rvbVar2.b, rvbVar2.Q);
                                    if (f1 != null) {
                                        BitmapDrawable bitmapDrawable = new BitmapDrawable(f1);
                                        bitmapDrawable.setFilterBitmap(true);
                                        em7Var = bitmapDrawable;
                                    }
                                    em7Var = null;
                                }
                            }
                            ig2Var4 = this.H;
                            ig2Var4.b = em7Var;
                        }
                        tybVar.d = ig2Var4.b;
                        invalidate();
                    }
                    h = ig2Var.a.h(this.W);
                    m14 m14Var5 = ig2Var.a;
                    int i18 = this.W;
                    if (h == 0) {
                        TLRPC.WallPaper j3 = m14Var5.j(i18);
                        if (j3 != null) {
                            ig2Var.a.p(this.W, new uf(this, h, ig2Var, j3.settings.intensity));
                        }
                    } else {
                        SparseArray sparseArray = m14Var5.i(i18).b0;
                        qvb qvbVar = sparseArray != null ? (qvb) sparseArray.get(((l14) ig2Var.a.f.get(this.W)).e) : null;
                        if (qvbVar != null && (tL_theme = qvbVar.r) != null && tL_theme.settings.size() > 0) {
                            TLRPC.WallPaper wallPaper2 = qvbVar.r.settings.get(0).wallpaper;
                            if (wallPaper2 != null && (document = wallPaper2.document) != null) {
                                sr5 c = sr5.c(df4.x(document.thumbs, yt7.E1, false, null, false), document);
                                ImageReceiver imageReceiver = new ImageReceiver(null);
                                imageReceiver.A1 = false;
                                imageReceiver.d0(c, "120_140", null, null, null, 1);
                                imageReceiver.h1 = new db8((Object) this, (Object) ig2Var, (Object) wallPaper2, (byte) 18);
                                rr5.z().J(imageReceiver, null);
                            }
                        } else if (qvbVar != null && qvbVar.r == null) {
                            int i19 = (int) (qvbVar.p * 100.0f);
                            Drawable drawable = ig2Var.b;
                            if (drawable instanceof em7) {
                                em7 em7Var7 = (em7) drawable;
                                em7Var7.u(i19, em7Var7.t);
                            }
                            vg2.s.b(new j69((Object) this, (Object) ig2Var, i19, (byte) 26));
                        }
                    }
                }
                if (!z) {
                    this.I.animate().cancel();
                    this.I.setScaleX(1.0f);
                    this.I.setScaleY(1.0f);
                    ul.r(this.K);
                    if (this.I.getImageReceiver().y() != null) {
                        this.I.getImageReceiver().y().stop();
                        this.I.getImageReceiver().y().J(0, false, false);
                    }
                }
                m14Var2 = this.H.a;
                if (m14Var2 != null || m14Var2.l()) {
                    setContentDescription(fg6.M0(2131752175, null));
                }
                vwb vwbVar = this.H.a.c;
                if (vwbVar != null && (str = vwbVar.b) == null) {
                    str = vwbVar.a;
                }
                setContentDescription(str);
                return;
            }
        }
        j2 = 0;
        this.V = j2;
        if (j == j2) {
        }
        String str2 = null;
        if (j2 == 0) {
        }
        if (z2) {
        }
        if (z2) {
        }
        this.I.setVisibility((ig2Var.a.l() || this.U == null) ? 0 : 8);
        if (!z2) {
        }
        if (z) {
        }
        tybVar = this.f;
        ig2Var2 = this.H;
        if (ig2Var2 != null) {
            l14 l14Var4 = (l14) m14Var.f.get(ig2Var2.c);
            int i72 = l14Var4.h;
            if (this.V != 0) {
            }
            Paint paint4 = tybVar.c;
            Paint paint22 = tybVar.a;
            Paint paint32 = tybVar.b;
            paint4.setColor(i72);
            paint32.setColor(l14Var4.i);
            if (!this.H.a.l()) {
            }
            int alpha2 = paint22.getAlpha();
            paint22.setColor(w0);
            paint22.setAlpha(alpha2);
            ig2 ig2Var52 = this.H;
            qp5Var = (qp5) ig2Var52.a.f.get(ig2Var52.c);
            if (qp5Var != null) {
            }
            ig2 ig2Var72 = this.H;
            l14 l14Var32 = (l14) ig2Var72.a.f.get(ig2Var72.c);
            ig2Var3 = this.H;
            if (ig2Var3 != null) {
            }
            tybVar.d = ig2Var4.b;
            invalidate();
        }
        h = ig2Var.a.h(this.W);
        m14 m14Var52 = ig2Var.a;
        int i182 = this.W;
        if (h == 0) {
        }
        if (!z) {
        }
        m14Var2 = this.H.a;
        if (m14Var2 != null) {
        }
        setContentDescription(fg6.M0(2131752175, null));
    }

    public final void h(boolean z, boolean z2) {
        if (!z2) {
            ValueAnimator valueAnimator = this.E;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.a0 = z;
            this.N = z ? 1.0f : 0.0f;
            invalidate();
            return;
        }
        if (this.a0 != z) {
            float f = this.N;
            ValueAnimator valueAnimator2 = this.E;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.E = ofFloat;
            ofFloat.addUpdateListener(new dxb(this, (byte) 3));
            this.E.addListener(new m8a((byte) 7, this, z));
            this.E.setDuration(250L);
            this.E.start();
        }
        this.a0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.e().b(this, yt7.n4);
        this.P = true;
        z92 z92Var = this.O;
        if (z92Var != null) {
            z92Var.f(this);
        }
        this.Q.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.e().n(this, yt7.n4);
        this.P = false;
        z92 z92Var = this.O;
        if (z92Var != null) {
            z92Var.g(this);
        }
        this.Q.K();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setSelected(this.a0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.L;
        if (b == 1 || b == 4) {
            int size = View.MeasureSpec.getSize(i);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (size * 1.2f), TLObject.FLAG_30));
        } else {
            int M = ul.M(b == 0 ? 77.0f : 83.0f);
            int size2 = View.MeasureSpec.getSize(i2);
            if (size2 == 0) {
                size2 = (int) (M * 1.35f);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        gf0 gf0Var = this.I;
        gf0Var.setPivotY(gf0Var.getMeasuredHeight());
        gf0Var.setPivotX(gf0Var.getMeasuredWidth() / 2.0f);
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
        int i2 = svb.i5;
        nvb nvbVar = this.y;
        this.s.setColor(svb.w0(i2, nvbVar));
        TextPaint textPaint = this.F;
        if (textPaint != null) {
            textPaint.setColor(svb.w0(svb.Of, nvbVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(TLRPC.WallPaper wallPaper) {
        if (this.U != wallPaper) {
            this.U = wallPaper;
            ig2 ig2Var = this.H;
            if (ig2Var != null) {
                this.H = null;
                g(ig2Var, 0L, false);
            }
        }
    }

    @Override // kvb
    public final void updateColors() {
        nvb nvbVar = this.y;
        try {
            this.s.setColor(svb.w0(svb.i5, nvbVar));
            TextPaint textPaint = this.F;
            if (textPaint != null) {
                textPaint.setColor(svb.w0(svb.Of, nvbVar));
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
