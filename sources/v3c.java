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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class v3c extends FrameLayout implements tw7, h0c {
    public ValueAnimator E;
    public TextPaint F;
    public StaticLayout G;
    public ug2 H;
    public final mf0 I;
    public final int J;
    public eyb K;
    public final byte L;
    public int M;
    public float N;
    public aa2 O;
    public boolean P;
    public final ImageReceiver Q;
    public ad0 R;
    public final eb7 S;
    public final eb7 T;
    public TLRPC.WallPaper U;
    public long V;
    public int W;
    public final float a;
    public boolean a0;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public u3c f;
    public u3c h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final k0c y;

    /* JADX WARN: Multi-variable type inference failed */
    public v3c(int i, int i2, k0c k0cVar, Context context) {
        super(context);
        this.a = bm.M(8.0f);
        this.b = bm.M(6.0f);
        this.c = bm.M(4.0f);
        this.d = bm.M(21.0f);
        this.e = bm.M(41.0f);
        this.f = new u3c(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.S = new eb7(0, true, false, null);
        this.T = new eb7(0, false, false, null);
        this.L = i2;
        this.J = i;
        this.y = k0cVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Q = imageReceiver;
        imageReceiver.o0(bm.M(8.0f));
        r1c.h(p0c.c5, k0cVar, this);
        mf0 mf0Var = new mf0(context);
        this.I = mf0Var;
        mf0Var.getImageReceiver().B0 = true;
        mf0Var.getImageReceiver().v0 = false;
        mf0Var.getImageReceiver().L(0);
        if (i2 == 0 || i2 == 3 || i2 == 2) {
            addView(mf0Var, n6f.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(mf0Var, n6f.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        }
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(551805923);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float max = Math.max(bm.M(120.0f) / bitmap.getWidth(), bm.M(140.0f) / bitmap.getHeight());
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
        TextPaint textPaint = new TextPaint(xw7.M1);
        this.F = textPaint;
        textPaint.setColor(p0c.u0(p0c.If, this.y));
        this.F.setTextSize(bm.M(d()));
        this.F.setTypeface(bm.o());
        int M = bm.M(52.0f);
        byte b = this.L;
        if (b == 3 || b == 4) {
            M = bm.M(77.0f);
        }
        String c = c();
        TextPaint textPaint2 = this.F;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout d = gcb.d(c, textPaint2, true, M, 3);
        this.G = d;
        return d;
    }

    public String c() {
        return wi6.M0(2131752173, null);
    }

    public int d() {
        return 14;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.q4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        u3c u3cVar;
        u3c u3cVar2;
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
        if (this.n != 1.0f && (u3cVar2 = this.h) != null) {
            u3cVar2.b(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.b(canvas, f);
        }
        if (this.n != 1.0f && (u3cVar = this.h) != null) {
            u3cVar.a(canvas, 1.0f);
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
        if (this.I.getImageReceiver().x() != null) {
            bm.r(this.K);
            this.I.setVisibility(0);
            if (!this.I.getImageReceiver().x().j0) {
                this.I.getImageReceiver().x().J(0, true, false);
                this.I.getImageReceiver().x().start();
            }
            this.I.animate().scaleX(2.0f).scaleY(2.0f).setDuration(300L).setInterpolator(bm.H).start();
            eyb eybVar = new eyb(this, (byte) 8);
            this.K = eybVar;
            bm.h3(eybVar, 2500L);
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
    public final void g(ug2 ug2Var, long j, boolean z) {
        long j2;
        u3c u3cVar;
        ug2 ug2Var2;
        long h;
        TLRPC.TL_theme tL_theme;
        TLRPC.Document document;
        e24 e24Var;
        es5 es5Var;
        ug2 ug2Var3;
        Drawable cp7Var;
        ug2 ug2Var4;
        int i;
        int i2;
        int i3;
        int i4;
        cp7 cp7Var2;
        e24 e24Var2;
        aa2 aa2Var;
        aa2 aa2Var2;
        boolean z2 = this.H != ug2Var;
        int i5 = this.W;
        int i6 = ug2Var.c;
        boolean z3 = i5 != i6;
        this.W = i6;
        this.H = ug2Var;
        TLRPC.Document e = ug2Var.a.e();
        e24 e24Var3 = ug2Var.a;
        if (e24Var3.d instanceof TLRPC.TL_chatThemeUniqueGift) {
            Long l = (Long) hh2.e(e24Var3.g).r.get(((TLRPC.TL_chatThemeUniqueGift) e24Var3.d).gift.slug);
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
                        this.R = new ad0((k0c) null);
                    }
                    TLObject d2 = pk7.u1(this.J).d2(this.V);
                    this.R.o(d2);
                    this.Q.S(d2, this.R, null);
                } else {
                    this.Q.f();
                }
                if (z2) {
                    eyb eybVar = this.K;
                    if (eybVar != null) {
                        bm.r(eybVar);
                        this.K = null;
                    }
                    this.I.animate().cancel();
                    this.I.setScaleX(1.0f);
                    this.I.setScaleY(1.0f);
                }
                if (z2) {
                    Drawable f = e != null ? os3.f(e, p0c.W6, 0.2f, null) : null;
                    if (f == null) {
                        sy3.k(ug2Var.a.e);
                        f = sy3.g(ug2Var.a.e);
                    }
                    this.I.n(gu5.b(e), "50_50", f, null);
                    ug2Var.a.getClass();
                    TLRPC.WallPaper wallPaper = this.U;
                    boolean z4 = this.P;
                    if (wallPaper != null) {
                        if (z4 && (aa2Var2 = this.O) != null) {
                            aa2Var2.g(this);
                        }
                        aa2 aa2Var3 = new aa2(wallPaper, false, true);
                        this.O = aa2Var3;
                        aa2Var3.b = this;
                        cp7 cp7Var3 = aa2Var3.f;
                        if (cp7Var3 != null) {
                            cp7Var3.t(this);
                        }
                        if (this.P) {
                            this.O.f(this);
                        }
                    } else {
                        if (z4 && (aa2Var = this.O) != null) {
                            aa2Var.g(this);
                        }
                        this.O = null;
                    }
                }
                this.I.setVisibility((ug2Var.a.l() || this.U == null) ? 0 : 8);
                if (!z2 || z3) {
                    if (z) {
                        this.n = 1.0f;
                    } else {
                        this.n = 0.0f;
                        this.h = this.f;
                        this.f = new u3c(this);
                        invalidate();
                    }
                    u3cVar = this.f;
                    ug2Var2 = this.H;
                    if (ug2Var2 != null && (e24Var = ug2Var2.a) != null) {
                        d24 d24Var = (d24) e24Var.f.get(ug2Var2.c);
                        int i7 = d24Var.h;
                        if (this.V != 0) {
                            i7 = d24Var.k;
                        }
                        Paint paint = u3cVar.c;
                        Paint paint2 = u3cVar.a;
                        Paint paint3 = u3cVar.b;
                        paint.setColor(i7);
                        paint3.setColor(d24Var.i);
                        int u0 = !this.H.a.l() ? p0c.u0(p0c.xi, this.y) : d24Var.j;
                        int alpha = paint2.getAlpha();
                        paint2.setColor(u0);
                        paint2.setAlpha(alpha);
                        ug2 ug2Var5 = this.H;
                        es5Var = (es5) ug2Var5.a.f.get(ug2Var5.c);
                        if (es5Var != null) {
                            d24 d24Var2 = (d24) es5Var;
                            if (d24Var2.a() != 0) {
                                ug2 ug2Var6 = this.H;
                                int i8 = ((d24) ug2Var6.a.f.get(ug2Var6.c)).d;
                                ArrayList<Integer> arrayList = d24Var2.b(i8).message_colors;
                                if (arrayList.size() > 1) {
                                    int[] iArr = new int[arrayList.size()];
                                    for (int i9 = 0; i9 != arrayList.size(); i9++) {
                                        iArr[i9] = arrayList.get(i9).intValue() | (-16777216);
                                    }
                                    float M = this.c + bm.M(8.0f);
                                    paint3.setShader(new LinearGradient(0.0f, M, 0.0f, M + this.d, iArr, (float[]) null, Shader.TileMode.CLAMP));
                                } else {
                                    paint3.setShader(null);
                                }
                                paint3.setAlpha(xw7.d4);
                                ug2Var4 = this.H;
                                if (ug2Var4 != null) {
                                    if (i8 >= 0) {
                                        TLRPC.WallPaperSettings wallPaperSettings = d24Var2.b(i8).wallpaper.settings;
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
                                        cp7Var2 = new cp7(false, i13, i2, i3, i4);
                                        this.M = cp7Var2.f();
                                    } else {
                                        cp7 cp7Var4 = new cp7(false, i, i13, i13, i);
                                        this.M = -16777216;
                                        cp7Var2 = cp7Var4;
                                    }
                                    ug2Var4 = this.H;
                                    ug2Var4.b = cp7Var2;
                                }
                                u3cVar.d = ug2Var4.b;
                                invalidate();
                            }
                        }
                        ug2 ug2Var7 = this.H;
                        d24 d24Var3 = (d24) ug2Var7.a.f.get(ug2Var7.c);
                        ug2Var3 = this.H;
                        if (ug2Var3 != null) {
                            ug2Var4 = ug2Var3;
                        } else {
                            int i14 = d24Var3.k;
                            int i15 = d24Var3.l;
                            int i16 = d24Var3.m;
                            int i17 = d24Var3.n;
                            if (d24Var3.a.i(false) != null) {
                                if (i15 != 0) {
                                    cp7 cp7Var5 = new cp7(false, i14, i15, i16, i17);
                                    this.M = cp7Var5.f();
                                    cp7Var = cp7Var5;
                                } else {
                                    Drawable cp7Var6 = new cp7(false, i14, i14, i14, i14);
                                    this.M = -16777216;
                                    cp7Var = cp7Var6;
                                }
                            } else if (i14 != 0) {
                                cp7Var = i15 != 0 ? new cp7(false, i14, i15, i16, i17) : new ColorDrawable(i14);
                            } else {
                                o0c o0cVar = d24Var3.a;
                                if (o0cVar == null || (o0cVar.Q <= 0 && o0cVar.c == null)) {
                                    e24 e24Var4 = this.H.a;
                                    if (e24Var4 == null || !e24Var4.l()) {
                                        cp7Var = new cp7(false, -2368069, -9722489, -2762611, -7817084);
                                    }
                                    cp7Var = null;
                                } else {
                                    float M2 = bm.M(112.0f);
                                    float M3 = bm.M(134.0f);
                                    o0c o0cVar2 = d24Var3.a;
                                    Bitmap h1 = bm.h1(M2, M3, o0cVar2.c, o0cVar2.b, o0cVar2.Q);
                                    if (h1 != null) {
                                        BitmapDrawable bitmapDrawable = new BitmapDrawable(h1);
                                        bitmapDrawable.setFilterBitmap(true);
                                        cp7Var = bitmapDrawable;
                                    }
                                    cp7Var = null;
                                }
                            }
                            ug2Var4 = this.H;
                            ug2Var4.b = cp7Var;
                        }
                        u3cVar.d = ug2Var4.b;
                        invalidate();
                    }
                    h = ug2Var.a.h(this.W);
                    e24 e24Var5 = ug2Var.a;
                    int i18 = this.W;
                    if (h == 0) {
                        TLRPC.WallPaper j3 = e24Var5.j(i18);
                        if (j3 != null) {
                            ug2Var.a.p(this.W, new ag(this, h, ug2Var, j3.settings.intensity));
                        }
                    } else {
                        SparseArray sparseArray = e24Var5.i(i18).b0;
                        n0c n0cVar = sparseArray != null ? (n0c) sparseArray.get(((d24) ug2Var.a.f.get(this.W)).e) : null;
                        if (n0cVar != null && (tL_theme = n0cVar.r) != null && tL_theme.settings.size() > 0) {
                            TLRPC.WallPaper wallPaper2 = n0cVar.r.settings.get(0).wallpaper;
                            if (wallPaper2 != null && (document = wallPaper2.document) != null) {
                                gu5 c = gu5.c(uf4.y(document.thumbs, xw7.E1, false, null, false), document);
                                ImageReceiver imageReceiver = new ImageReceiver(null);
                                imageReceiver.z1 = false;
                                imageReceiver.b0(c, "120_140", null, null, null, 1);
                                imageReceiver.h1 = new ve8((Object) this, (Object) ug2Var, (Object) wallPaper2, (byte) 18);
                                fu5.z().J(imageReceiver, null);
                            }
                        } else if (n0cVar != null && n0cVar.r == null) {
                            int i19 = (int) (n0cVar.p * 100.0f);
                            Drawable drawable = ug2Var.b;
                            if (drawable instanceof cp7) {
                                cp7 cp7Var7 = (cp7) drawable;
                                cp7Var7.v(i19, cp7Var7.t);
                            }
                            hh2.s.b(new b29((Object) this, (Object) ug2Var, i19, (byte) 28));
                        }
                    }
                }
                if (!z) {
                    this.I.animate().cancel();
                    this.I.setScaleX(1.0f);
                    this.I.setScaleY(1.0f);
                    bm.r(this.K);
                    if (this.I.getImageReceiver().x() != null) {
                        this.I.getImageReceiver().x().stop();
                        this.I.getImageReceiver().x().J(0, false, false);
                    }
                }
                e24Var2 = this.H.a;
                if (e24Var2 != null || e24Var2.l()) {
                    setContentDescription(wi6.M0(2131752173, null));
                }
                w1c w1cVar = this.H.a.c;
                if (w1cVar != null && (str = w1cVar.b) == null) {
                    str = w1cVar.a;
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
        this.I.setVisibility((ug2Var.a.l() || this.U == null) ? 0 : 8);
        if (!z2) {
        }
        if (z) {
        }
        u3cVar = this.f;
        ug2Var2 = this.H;
        if (ug2Var2 != null) {
            d24 d24Var4 = (d24) e24Var.f.get(ug2Var2.c);
            int i72 = d24Var4.h;
            if (this.V != 0) {
            }
            Paint paint4 = u3cVar.c;
            Paint paint22 = u3cVar.a;
            Paint paint32 = u3cVar.b;
            paint4.setColor(i72);
            paint32.setColor(d24Var4.i);
            if (!this.H.a.l()) {
            }
            int alpha2 = paint22.getAlpha();
            paint22.setColor(u0);
            paint22.setAlpha(alpha2);
            ug2 ug2Var52 = this.H;
            es5Var = (es5) ug2Var52.a.f.get(ug2Var52.c);
            if (es5Var != null) {
            }
            ug2 ug2Var72 = this.H;
            d24 d24Var32 = (d24) ug2Var72.a.f.get(ug2Var72.c);
            ug2Var3 = this.H;
            if (ug2Var3 != null) {
            }
            u3cVar.d = ug2Var4.b;
            invalidate();
        }
        h = ug2Var.a.h(this.W);
        e24 e24Var52 = ug2Var.a;
        int i182 = this.W;
        if (h == 0) {
        }
        if (!z) {
        }
        e24Var2 = this.H.a;
        if (e24Var2 != null) {
        }
        setContentDescription(wi6.M0(2131752173, null));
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
            ofFloat.addUpdateListener(new wlb(this, (byte) 7));
            this.E.addListener(new uma((byte) 6, this, z));
            this.E.setDuration(250L);
            this.E.start();
        }
        this.a0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.e().b(this, xw7.q4);
        this.P = true;
        aa2 aa2Var = this.O;
        if (aa2Var != null) {
            aa2Var.f(this);
        }
        this.Q.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.e().n(this, xw7.q4);
        this.P = false;
        aa2 aa2Var = this.O;
        if (aa2Var != null) {
            aa2Var.g(this);
        }
        this.Q.J();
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
            int M = bm.M(b == 0 ? 77.0f : 83.0f);
            int size2 = View.MeasureSpec.getSize(i2);
            if (size2 == 0) {
                size2 = (int) (M * 1.35f);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        mf0 mf0Var = this.I;
        mf0Var.setPivotY(mf0Var.getMeasuredHeight());
        mf0Var.setPivotX(mf0Var.getMeasuredWidth() / 2.0f);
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
        int i2 = p0c.c5;
        k0c k0cVar = this.y;
        this.s.setColor(p0c.u0(i2, k0cVar));
        TextPaint textPaint = this.F;
        if (textPaint != null) {
            textPaint.setColor(p0c.u0(p0c.If, k0cVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(TLRPC.WallPaper wallPaper) {
        if (this.U != wallPaper) {
            this.U = wallPaper;
            ug2 ug2Var = this.H;
            if (ug2Var != null) {
                this.H = null;
                g(ug2Var, 0L, false);
            }
        }
    }

    @Override // h0c
    public final void updateColors() {
        k0c k0cVar = this.y;
        try {
            this.s.setColor(p0c.u0(p0c.c5, k0cVar));
            TextPaint textPaint = this.F;
            if (textPaint != null) {
                textPaint.setColor(p0c.u0(p0c.If, k0cVar));
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
