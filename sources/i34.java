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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class i34 extends FrameLayout implements rle, lc4 {
    public ValueAnimator H;
    public xy3 I;
    public boolean J;
    public final /* synthetic */ u54 K;
    public final /* synthetic */ byte L;
    public final /* synthetic */ u54 M;
    public final fo0 a;
    public final byte b;
    public final c6a c;
    public final h54 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final i54 r;
    public final p8a s;
    public final View w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i34(u54 u54Var, Context context, int i) {
        super(context);
        h54 h54Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        this.K = u54Var;
        this.a = new fo0(0, this, i63.g, 200L, false);
        final byte b = 0;
        this.y = false;
        zme zmeVar = ane.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i3 = yle.wf;
        ule uleVar = u54Var.d2;
        boolean z = u54Var.l2;
        ane.h(i3, uleVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, nm.i1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (u54Var.y0) {
            ane.h(yle.tf, uleVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, u54Var.f1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        frameLayout.setBackground(yle.Z(nm.M(18.0f), z ? u54Var.t(0.06f) : u54Var.x(yle.uf)));
        frameLayout.setClipToOutline(true);
        float M = nm.M(18.0f);
        hk hkVar = uif.a;
        frameLayout.setOutlineProvider(new sif(0, M));
        if (i == 2) {
            addView(frameLayout, euh.d(-1, 36.0f, ex7.D1, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, euh.d(-1, 36.0f, ex7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        p8a p8aVar = new p8a((byte) 15, context, (Object) this);
        this.s = p8aVar;
        frameLayout.addView(p8aVar, euh.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        c6a c6aVar = new c6a();
        this.c = c6aVar;
        c6aVar.c(0, false, false);
        c6aVar.a(z ? u54Var.t(0.4f) : u54Var.x(yle.vf));
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(c6aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: f54
            public final /* synthetic */ i34 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                i34 i34Var = this.b;
                switch (b2) {
                    case 0:
                        i54 i54Var = i34Var.r;
                        h54 h54Var2 = i34Var.d;
                        if (i34Var.c.k == 1) {
                            h54Var2.setText("");
                            i34Var.b(null, false);
                            if (i54Var != null) {
                                i54Var.P1();
                                i54Var.R1(null);
                                i54Var.S1(true, true);
                            }
                            i34Var.f(false);
                            h54Var2.clearAnimation();
                            h54Var2.animate().translationX(0.0f).setInterpolator(i63.h).start();
                            i34Var.c(false);
                            break;
                        }
                        break;
                    default:
                        h54 h54Var3 = i34Var.d;
                        h54Var3.setText("");
                        i34Var.b(null, false);
                        i54 i54Var2 = i34Var.r;
                        if (i54Var2 != null) {
                            i54Var2.P1();
                            i54Var2.R1(null);
                            i54Var2.S1(true, true);
                        }
                        i34Var.f(false);
                        h54Var3.clearAnimation();
                        h54Var3.animate().translationX(0.0f).setInterpolator(i63.h).start();
                        i34Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView, euh.e(36, 36, 51));
        h54 h54Var2 = new h54(this, context, i);
        this.d = h54Var2;
        h54Var2.setTextSize(1, 16.0f);
        h54Var2.setHintTextColor(z ? u54Var.t(0.45f) : u54Var.x(yle.vf));
        h54Var2.setTextColor(z ? u54Var.t(0.8f) : u54Var.x(yle.A6));
        h54Var2.setBackgroundDrawable(null);
        h54Var2.setPadding(0, 0, 0, 0);
        h54Var2.setMaxLines(1);
        h54Var2.setLines(1);
        h54Var2.setSingleLine(true);
        h54Var2.setImeOptions(268435459);
        h54Var2.setHint(fj6.M0(2131745365, null));
        ane.l(h54Var2, 30, yle.vi, uleVar);
        h54Var2.setCursorSize(nm.M(20.0f));
        h54Var2.setCursorWidth(1.5f);
        h54Var2.setTranslationY(nm.M(-2.0f));
        p8aVar.addView(h54Var2, euh.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        h54Var2.addTextChangedListener(new u(this, (byte) 25));
        if (u54Var.y0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = h50.e(context, R.drawable.gradient_right);
            wme p = ane.p(yle.tf, yle.uf);
            h54Var = h54Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            ane.k(this, e, p.a, p.b, 4, 0.0f, uleVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            p8aVar.addView(view3, euh.e(18, -1, 3));
        } else {
            h54Var = h54Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i4 = yle.c6;
        final byte b2 = 1;
        qw9 d0 = yle.d0(yle.u0(i4, uleVar), 1, nm.M(15.0f));
        wme M2 = ane.M(i4);
        imageView2.setBackground(d0);
        ane.j(imageView2, d0, null, M2, uleVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: f54
            public final /* synthetic */ i34 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view32) {
                byte b22 = b2;
                i34 i34Var = this.b;
                switch (b22) {
                    case 0:
                        i54 i54Var = i34Var.r;
                        h54 h54Var22 = i34Var.d;
                        if (i34Var.c.k == 1) {
                            h54Var22.setText("");
                            i34Var.b(null, false);
                            if (i54Var != null) {
                                i54Var.P1();
                                i54Var.R1(null);
                                i54Var.S1(true, true);
                            }
                            i34Var.f(false);
                            h54Var22.clearAnimation();
                            h54Var22.animate().translationX(0.0f).setInterpolator(i63.h).start();
                            i34Var.c(false);
                            break;
                        }
                        break;
                    default:
                        h54 h54Var3 = i34Var.d;
                        h54Var3.setText("");
                        i34Var.b(null, false);
                        i54 i54Var2 = i34Var.r;
                        if (i54Var2 != null) {
                            i54Var2.P1();
                            i54Var2.R1(null);
                            i54Var2.S1(true, true);
                        }
                        i34Var.f(false);
                        h54Var3.clearAnimation();
                        h54Var3.animate().translationX(0.0f).setInterpolator(i63.h).start();
                        i34Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, euh.e(36, 36, 53));
        if (i != 1 || (u54Var.g2 && t9f.h(t9f.w0).p())) {
            i54 i54Var = new i54(this, context, i == 0 ? i2 : 0, u54Var.d2, i);
            this.r = i54Var;
            i54Var.H3 = z;
            i54Var.setDontOccupyWidth(nm.M(f) + ((int) h54Var.getPaint().measureText(((Object) h54Var.getHint()) + "")));
            if (u54Var.y0) {
                ane.i(i54Var, ane.p(yle.tf, yle.uf), uleVar);
            }
            final byte b3 = 0;
            i54Var.setOnScrollIntoOccupiedWidth(new ubf(this) { // from class: g54
                public final /* synthetic */ i34 b;

                {
                    this.b = this;
                }

                @Override // ubf
                public final void a(Object obj) {
                    byte b4 = b3;
                    i34 i34Var = this.b;
                    switch (b4) {
                        case 0:
                            Integer num = (Integer) obj;
                            i34Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            i34Var.c(num.intValue() > 0);
                            i34Var.g(false);
                            break;
                        default:
                            jcb jcbVar = (jcb) obj;
                            u54 u54Var2 = i34Var.K;
                            i54 i54Var2 = i34Var.r;
                            if (jcbVar != null) {
                                if (i54Var2.getSelectedCategory() != jcbVar) {
                                    i34Var.b(jcbVar.a, false);
                                    i54Var2.R1(jcbVar);
                                    break;
                                } else {
                                    i34Var.b(null, false);
                                    i54Var2.R1(null);
                                    break;
                                }
                            } else {
                                i34Var.c(false);
                                i54Var2.R1(null);
                                u54Var2.s0.d.setText("");
                                u54Var2.m0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            final byte b4 = 1;
            i54Var.setOnTouchListener(new r44(this, b4));
            i54Var.setOnCategoryClick(new ubf(this) { // from class: g54
                public final /* synthetic */ i34 b;

                {
                    this.b = this;
                }

                @Override // ubf
                public final void a(Object obj) {
                    byte b42 = b4;
                    i34 i34Var = this.b;
                    switch (b42) {
                        case 0:
                            Integer num = (Integer) obj;
                            i34Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            i34Var.c(num.intValue() > 0);
                            i34Var.g(false);
                            break;
                        default:
                            jcb jcbVar = (jcb) obj;
                            u54 u54Var2 = i34Var.K;
                            i54 i54Var2 = i34Var.r;
                            if (jcbVar != null) {
                                if (i54Var2.getSelectedCategory() != jcbVar) {
                                    i34Var.b(jcbVar.a, false);
                                    i54Var2.R1(jcbVar);
                                    break;
                                } else {
                                    i34Var.b(null, false);
                                    i54Var2.R1(null);
                                    break;
                                }
                            } else {
                                i34Var.c(false);
                                i54Var2.R1(null);
                                u54Var2.s0.d.setText("");
                                u54Var2.m0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            frameLayout.addView(i54Var, euh.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 0) {
            View view = this.e;
            view.setAlpha(f);
            view.setVisibility(f > 0.0f ? 0 : 4);
        }
    }

    public final void a() {
        nm.x1(this.d);
    }

    public final void b(String str, boolean z) {
        u54 u54Var = this.K;
        byte b = this.b;
        if (b != 0) {
            if (b == 1) {
                u54Var.W.E(str, z);
                return;
            } else {
                if (b == 2) {
                    u54Var.n0.G(str, z);
                    return;
                }
                return;
            }
        }
        p54 p54Var = u54Var.D0;
        o54 o54Var = p54Var.S;
        u54 u54Var2 = p54Var.U;
        i34 i34Var = u54Var2.K0;
        k34 k34Var = u54Var2.H0;
        if (p54Var.P != 0) {
            ConnectionsManager.getInstance(u54Var2.g1).cancelRequest(p54Var.P, true);
            p54Var.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            p54Var.R = null;
            p54Var.I.clear();
            p54Var.L.clear();
            p54Var.O = new ArrayList();
            gh9 adapter = k34Var.getAdapter();
            m54 m54Var = u54Var2.C0;
            if (adapter != m54Var) {
                k34Var.setAdapter(m54Var);
            }
            p54Var.d = 0L;
            u54Var2.a.a(false, true);
            p54Var.f();
            i34Var.d(false);
        } else {
            p54Var.R = str.toLowerCase();
            i34Var.d(true);
        }
        nm.r(o54Var);
        nm.i3(o54Var, 300L);
    }

    public final void c(boolean z) {
        if (z == this.y) {
            return;
        }
        this.y = z;
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new jt1(this, (byte) 29));
        this.H.setDuration(120L);
        this.H.setInterpolator(i63.h);
        this.H.start();
    }

    public final void d(boolean z) {
        this.J = z;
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
        xy3 xy3Var = this.I;
        if (!z) {
            if (xy3Var != null) {
                nm.r(xy3Var);
                this.I = null;
            }
            nm.U3(this.h, false, true);
            return;
        }
        if (xy3Var == null) {
            xy3 xy3Var2 = new xy3((Object) this, (byte) 13);
            this.I = xy3Var2;
            nm.i3(xy3Var2, 340L);
        }
    }

    public final void g(boolean z) {
        boolean z2 = this.J;
        h54 h54Var = this.d;
        i54 i54Var = this.r;
        if (!z2 || ((h54Var.length() == 0 && (i54Var == null || i54Var.getSelectedCategory() == null)) || z)) {
            this.c.b((h54Var.length() > 0 || (i54Var != null && i54Var.z3 > 0.5f && (i54Var.u3 || i54Var.getSelectedCategory() != null))) ? 1 : 0);
            this.J = false;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        byte b = this.L;
        u54 u54Var = this.M;
        switch (b) {
            case 0:
                if (f != getTranslationY()) {
                    super.setTranslationY(f);
                    u54Var.N.invalidate();
                    break;
                }
                break;
            case 1:
                if (getTranslationY() != f) {
                    super.setTranslationY(f);
                    u54Var.k0.invalidate();
                    break;
                }
                break;
            default:
                if (f != getTranslationY()) {
                    super.setTranslationY(f);
                    u54Var.B0.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // rle
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.K.x(yle.vi));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // lc4
    public final void V(float f, int i) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i34(u54 u54Var, Context context, byte b) {
        this(u54Var, context, 1);
        this.L = b;
        switch (b) {
            case 1:
                this.M = u54Var;
                this(u54Var, context, 2);
                break;
            case 2:
                this.M = u54Var;
                this(u54Var, context, 0);
                break;
            default:
                this.M = u54Var;
                break;
        }
    }
}
