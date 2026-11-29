// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class h34 extends FrameLayout implements tqb, v94 {
    public ValueAnimator E;
    public zw3 F;
    public boolean G;
    public final /* synthetic */ t34 H;
    public final fn0 a;
    public final byte b;
    public final vy9 c;
    public final f34 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final g34 r;
    public final su s;
    public final View w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public h34(t34 t34Var, Context context, int i) {
        super(context);
        f34 f34Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        this.H = t34Var;
        this.a = new fn0(0, this, r53.g, 200L, false);
        final byte b = 0;
        this.y = false;
        zrb zrbVar = asb.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i3 = brb.Cf;
        wqb wqbVar = t34Var.a2;
        boolean z = t34Var.j2;
        asb.h(i3, wqbVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, hm.e1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (t34Var.v0) {
            asb.h(brb.zf, wqbVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, t34Var.c1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        frameLayout.setBackground(brb.b0(hm.L(18.0f), z ? t34Var.t(0.06f) : t34Var.x(brb.Af)));
        frameLayout.setClipToOutline(true);
        float L = hm.L(18.0f);
        yj yjVar = blc.a;
        frameLayout.setOutlineProvider(new zkc(0, L));
        if (i == 2) {
            addView(frameLayout, dve.d(-1, 36.0f, op7.D1, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, dve.d(-1, 36.0f, op7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        su suVar = new su((byte) 13, context, (Object) this);
        this.s = suVar;
        frameLayout.addView(suVar, dve.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        vy9 vy9Var = new vy9();
        this.c = vy9Var;
        vy9Var.c(0, false, false);
        vy9Var.a(z ? t34Var.t(0.4f) : t34Var.x(brb.Bf));
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(vy9Var);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: d34
            public final /* synthetic */ h34 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                h34 h34Var = this.b;
                switch (b2) {
                    case 0:
                        g34 g34Var = h34Var.r;
                        f34 f34Var2 = h34Var.d;
                        if (h34Var.c.k == 1) {
                            f34Var2.setText("");
                            h34Var.b(null, false);
                            if (g34Var != null) {
                                g34Var.I1();
                                g34Var.K1(null);
                                g34Var.L1(true, true);
                            }
                            h34Var.f(false);
                            f34Var2.clearAnimation();
                            f34Var2.animate().translationX(0.0f).setInterpolator(r53.h).start();
                            h34Var.c(false);
                            break;
                        }
                        break;
                    default:
                        f34 f34Var3 = h34Var.d;
                        f34Var3.setText("");
                        h34Var.b(null, false);
                        g34 g34Var2 = h34Var.r;
                        if (g34Var2 != null) {
                            g34Var2.I1();
                            g34Var2.K1(null);
                            g34Var2.L1(true, true);
                        }
                        h34Var.f(false);
                        f34Var3.clearAnimation();
                        f34Var3.animate().translationX(0.0f).setInterpolator(r53.h).start();
                        h34Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView, dve.e(36, 36, 51));
        f34 f34Var2 = new f34(this, context, i);
        this.d = f34Var2;
        f34Var2.setTextSize(1, 16.0f);
        f34Var2.setHintTextColor(z ? t34Var.t(0.45f) : t34Var.x(brb.Bf));
        f34Var2.setTextColor(z ? t34Var.t(0.8f) : t34Var.x(brb.G6));
        f34Var2.setBackgroundDrawable(null);
        f34Var2.setPadding(0, 0, 0, 0);
        f34Var2.setMaxLines(1);
        f34Var2.setLines(1);
        f34Var2.setSingleLine(true);
        f34Var2.setImeOptions(268435459);
        f34Var2.setHint(nd6.M0(2131745532, null));
        asb.l(f34Var2, 30, brb.Di, wqbVar);
        f34Var2.setCursorSize(hm.L(20.0f));
        f34Var2.setCursorWidth(1.5f);
        f34Var2.setTranslationY(hm.L(-2.0f));
        suVar.addView(f34Var2, dve.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        f34Var2.addTextChangedListener(new b7(this, (byte) 22));
        if (t34Var.v0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = b10.e(context, R.drawable.gradient_right);
            wrb p = asb.p(brb.zf, brb.Af);
            f34Var = f34Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            asb.k(this, e, p.a, p.b, 4, 0.0f, wqbVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            suVar.addView(view3, dve.e(18, -1, 3));
        } else {
            f34Var = f34Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i4 = brb.i6;
        final byte b2 = 1;
        hg0 f0 = brb.f0(brb.v0(i4, wqbVar), 1, hm.L(15.0f));
        wrb M = asb.M(i4);
        imageView2.setBackground(f0);
        asb.j(imageView2, f0, null, M, wqbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: d34
            public final /* synthetic */ h34 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view32) {
                byte b22 = b2;
                h34 h34Var = this.b;
                switch (b22) {
                    case 0:
                        g34 g34Var = h34Var.r;
                        f34 f34Var22 = h34Var.d;
                        if (h34Var.c.k == 1) {
                            f34Var22.setText("");
                            h34Var.b(null, false);
                            if (g34Var != null) {
                                g34Var.I1();
                                g34Var.K1(null);
                                g34Var.L1(true, true);
                            }
                            h34Var.f(false);
                            f34Var22.clearAnimation();
                            f34Var22.animate().translationX(0.0f).setInterpolator(r53.h).start();
                            h34Var.c(false);
                            break;
                        }
                        break;
                    default:
                        f34 f34Var3 = h34Var.d;
                        f34Var3.setText("");
                        h34Var.b(null, false);
                        g34 g34Var2 = h34Var.r;
                        if (g34Var2 != null) {
                            g34Var2.I1();
                            g34Var2.K1(null);
                            g34Var2.L1(true, true);
                        }
                        h34Var.f(false);
                        f34Var3.clearAnimation();
                        f34Var3.animate().translationX(0.0f).setInterpolator(r53.h).start();
                        h34Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, dve.e(36, 36, 53));
        if (i != 1 || (t34Var.d2 && aec.h(aec.t0).p())) {
            g34 g34Var = new g34(this, context, i == 0 ? i2 : 0, t34Var.a2, i);
            this.r = g34Var;
            g34Var.E3 = z;
            g34Var.setDontOccupyWidth(hm.L(f) + ((int) f34Var.getPaint().measureText(((Object) f34Var.getHint()) + "")));
            if (t34Var.v0) {
                asb.i(g34Var, asb.p(brb.zf, brb.Af), wqbVar);
            }
            final byte b3 = 0;
            g34Var.setOnScrollIntoOccupiedWidth(new rfc(this) { // from class: e34
                public final /* synthetic */ h34 b;

                {
                    this.b = this;
                }

                @Override // rfc
                public final void a(Object obj) {
                    byte b4 = b3;
                    h34 h34Var = this.b;
                    switch (b4) {
                        case 0:
                            Integer num = (Integer) obj;
                            h34Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            h34Var.c(num.intValue() > 0);
                            h34Var.g(false);
                            break;
                        default:
                            m5b m5bVar = (m5b) obj;
                            t34 t34Var2 = h34Var.H;
                            g34 g34Var2 = h34Var.r;
                            if (m5bVar != null) {
                                if (g34Var2.getSelectedCategory() != m5bVar) {
                                    h34Var.b(m5bVar.a, false);
                                    g34Var2.K1(m5bVar);
                                    break;
                                } else {
                                    h34Var.b(null, false);
                                    g34Var2.K1(null);
                                    break;
                                }
                            } else {
                                h34Var.c(false);
                                g34Var2.K1(null);
                                t34Var2.p0.d.setText("");
                                t34Var2.j0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            final byte b4 = 1;
            g34Var.setOnTouchListener(new p24(this, b4));
            g34Var.setOnCategoryClick(new rfc(this) { // from class: e34
                public final /* synthetic */ h34 b;

                {
                    this.b = this;
                }

                @Override // rfc
                public final void a(Object obj) {
                    byte b42 = b4;
                    h34 h34Var = this.b;
                    switch (b42) {
                        case 0:
                            Integer num = (Integer) obj;
                            h34Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            h34Var.c(num.intValue() > 0);
                            h34Var.g(false);
                            break;
                        default:
                            m5b m5bVar = (m5b) obj;
                            t34 t34Var2 = h34Var.H;
                            g34 g34Var2 = h34Var.r;
                            if (m5bVar != null) {
                                if (g34Var2.getSelectedCategory() != m5bVar) {
                                    h34Var.b(m5bVar.a, false);
                                    g34Var2.K1(m5bVar);
                                    break;
                                } else {
                                    h34Var.b(null, false);
                                    g34Var2.K1(null);
                                    break;
                                }
                            } else {
                                h34Var.c(false);
                                g34Var2.K1(null);
                                t34Var2.p0.d.setText("");
                                t34Var2.j0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            frameLayout.addView(g34Var, dve.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (i == 0) {
            View view = this.e;
            view.setAlpha(f);
            view.setVisibility(f > 0.0f ? 0 : 4);
        }
    }

    public final void a() {
        hm.t1(this.d);
    }

    public final void b(String str, boolean z) {
        t34 t34Var = this.H;
        byte b = this.b;
        if (b != 0) {
            if (b == 1) {
                t34Var.T.E(str, z);
                return;
            } else {
                if (b == 2) {
                    t34Var.k0.G(str, z);
                    return;
                }
                return;
            }
        }
        o34 o34Var = t34Var.A0;
        n34 n34Var = o34Var.P;
        t34 t34Var2 = o34Var.R;
        f14 f14Var = t34Var2.H0;
        b14 b14Var = t34Var2.E0;
        if (o34Var.M != 0) {
            ConnectionsManager.getInstance(t34Var2.d1).cancelRequest(o34Var.M, true);
            o34Var.M = 0;
        }
        if (TextUtils.isEmpty(str)) {
            o34Var.O = null;
            o34Var.F.clear();
            o34Var.I.clear();
            o34Var.L = new ArrayList();
            aa9 adapter = b14Var.getAdapter();
            l34 l34Var = t34Var2.z0;
            if (adapter != l34Var) {
                b14Var.setAdapter(l34Var);
            }
            o34Var.d = 0L;
            t34Var2.a.a(false, true);
            o34Var.f();
            f14Var.d(false);
        } else {
            o34Var.O = str.toLowerCase();
            f14Var.d(true);
        }
        hm.r(n34Var);
        hm.d3(n34Var, 300L);
    }

    public final void c(boolean z) {
        if (z == this.y) {
            return;
        }
        this.y = z;
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.E = ofFloat;
        ofFloat.addUpdateListener(new ft1(this, (byte) 26));
        this.E.setDuration(120L);
        this.E.setInterpolator(r53.h);
        this.E.start();
    }

    public final void d(boolean z) {
        this.G = z;
        if (z) {
            this.c.b(2);
        } else {
            g(true);
        }
    }

    public final void e(boolean z, boolean z2) {
        this.a.a(z, z2);
    }

    public final void f(boolean z) {
        zw3 zw3Var = this.F;
        if (!z) {
            if (zw3Var != null) {
                hm.r(zw3Var);
                this.F = null;
            }
            hm.P3(this.h, false, true);
            return;
        }
        if (zw3Var == null) {
            zw3 zw3Var2 = new zw3((Object) this, (byte) 9);
            this.F = zw3Var2;
            hm.d3(zw3Var2, 340L);
        }
    }

    public final void g(boolean z) {
        boolean z2 = this.G;
        f34 f34Var = this.d;
        g34 g34Var = this.r;
        if (!z2 || ((f34Var.length() == 0 && (g34Var == null || g34Var.getSelectedCategory() == null)) || z)) {
            this.c.b((f34Var.length() > 0 || (g34Var != null && g34Var.w3 > 0.5f && (g34Var.r3 || g34Var.getSelectedCategory() != null))) ? 1 : 0);
            this.G = false;
        }
    }

    @Override // tqb
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.H.x(brb.Di));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
