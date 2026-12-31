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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class o14 extends FrameLayout implements tue, ka4 {
    public ValueAnimator H;
    public xx3 I;
    public boolean J;
    public final /* synthetic */ w34 K;
    public final /* synthetic */ byte L;
    public final /* synthetic */ w34 M;
    public final zn0 a;
    public final byte b;
    public final e0a c;
    public final k34 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final l34 r;
    public final o2a s;
    public final View w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public o14(w34 w34Var, Context context, int i) {
        super(context);
        k34 k34Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        this.K = w34Var;
        this.a = new zn0(0, this, t43.g, 200L, false);
        final byte b = 0;
        this.y = false;
        awe aweVar = bwe.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i3 = ave.wf;
        wue wueVar = w34Var.d2;
        boolean z = w34Var.l2;
        bwe.h(i3, wueVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, pm.i1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (w34Var.y0) {
            bwe.h(ave.tf, wueVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, w34Var.f1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        frameLayout.setBackground(ave.Z(pm.M(18.0f), z ? w34Var.t(0.06f) : w34Var.x(ave.uf)));
        frameLayout.setClipToOutline(true);
        float M = pm.M(18.0f);
        jk jkVar = yqf.a;
        frameLayout.setOutlineProvider(new wqf(0, M));
        if (i == 2) {
            addView(frameLayout, g2i.d(-1, 36.0f, ws7.D1, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, g2i.d(-1, 36.0f, ws7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        o2a o2aVar = new o2a((byte) 15, context, (Object) this);
        this.s = o2aVar;
        frameLayout.addView(o2aVar, g2i.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        e0a e0aVar = new e0a();
        this.c = e0aVar;
        e0aVar.c(0, false, false);
        e0aVar.a(z ? w34Var.t(0.4f) : w34Var.x(ave.vf));
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(e0aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: i34
            public final /* synthetic */ o14 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                o14 o14Var = this.b;
                switch (b2) {
                    case 0:
                        l34 l34Var = o14Var.r;
                        k34 k34Var2 = o14Var.d;
                        if (o14Var.c.k == 1) {
                            k34Var2.setText("");
                            o14Var.b(null, false);
                            if (l34Var != null) {
                                l34Var.P1();
                                l34Var.R1(null);
                                l34Var.S1(true, true);
                            }
                            o14Var.f(false);
                            k34Var2.clearAnimation();
                            k34Var2.animate().translationX(0.0f).setInterpolator(t43.h).start();
                            o14Var.c(false);
                            break;
                        }
                        break;
                    default:
                        k34 k34Var3 = o14Var.d;
                        k34Var3.setText("");
                        o14Var.b(null, false);
                        l34 l34Var2 = o14Var.r;
                        if (l34Var2 != null) {
                            l34Var2.P1();
                            l34Var2.R1(null);
                            l34Var2.S1(true, true);
                        }
                        o14Var.f(false);
                        k34Var3.clearAnimation();
                        k34Var3.animate().translationX(0.0f).setInterpolator(t43.h).start();
                        o14Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView, g2i.e(36, 36, 51));
        k34 k34Var2 = new k34(this, context, i);
        this.d = k34Var2;
        k34Var2.setTextSize(1, 16.0f);
        k34Var2.setHintTextColor(z ? w34Var.t(0.45f) : w34Var.x(ave.vf));
        k34Var2.setTextColor(z ? w34Var.t(0.8f) : w34Var.x(ave.A6));
        k34Var2.setBackgroundDrawable(null);
        k34Var2.setPadding(0, 0, 0, 0);
        k34Var2.setMaxLines(1);
        k34Var2.setLines(1);
        k34Var2.setSingleLine(true);
        k34Var2.setImeOptions(268435459);
        k34Var2.setHint(rf6.M0(2131745365, null));
        bwe.l(k34Var2, 30, ave.vi, wueVar);
        k34Var2.setCursorSize(pm.M(20.0f));
        k34Var2.setCursorWidth(1.5f);
        k34Var2.setTranslationY(pm.M(-2.0f));
        o2aVar.addView(k34Var2, g2i.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        k34Var2.addTextChangedListener(new u(this, (byte) 26));
        if (w34Var.y0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = c50.e(context, R.drawable.gradient_right);
            xve p = bwe.p(ave.tf, ave.uf);
            k34Var = k34Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            bwe.k(this, e, p.a, p.b, 4, 0.0f, wueVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            o2aVar.addView(view3, g2i.e(18, -1, 3));
        } else {
            k34Var = k34Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i4 = ave.c6;
        final byte b2 = 1;
        rq9 d0 = ave.d0(ave.u0(i4, wueVar), 1, pm.M(15.0f));
        xve M2 = bwe.M(i4);
        imageView2.setBackground(d0);
        bwe.j(imageView2, d0, null, M2, wueVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: i34
            public final /* synthetic */ o14 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view32) {
                byte b22 = b2;
                o14 o14Var = this.b;
                switch (b22) {
                    case 0:
                        l34 l34Var = o14Var.r;
                        k34 k34Var22 = o14Var.d;
                        if (o14Var.c.k == 1) {
                            k34Var22.setText("");
                            o14Var.b(null, false);
                            if (l34Var != null) {
                                l34Var.P1();
                                l34Var.R1(null);
                                l34Var.S1(true, true);
                            }
                            o14Var.f(false);
                            k34Var22.clearAnimation();
                            k34Var22.animate().translationX(0.0f).setInterpolator(t43.h).start();
                            o14Var.c(false);
                            break;
                        }
                        break;
                    default:
                        k34 k34Var3 = o14Var.d;
                        k34Var3.setText("");
                        o14Var.b(null, false);
                        l34 l34Var2 = o14Var.r;
                        if (l34Var2 != null) {
                            l34Var2.P1();
                            l34Var2.R1(null);
                            l34Var2.S1(true, true);
                        }
                        o14Var.f(false);
                        k34Var3.clearAnimation();
                        k34Var3.animate().translationX(0.0f).setInterpolator(t43.h).start();
                        o14Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, g2i.e(36, 36, 53));
        if (i != 1 || (w34Var.g2 && zhf.h(zhf.w0).p())) {
            l34 l34Var = new l34(this, context, i == 0 ? i2 : 0, w34Var.d2, i);
            this.r = l34Var;
            l34Var.H3 = z;
            l34Var.setDontOccupyWidth(pm.M(f) + ((int) k34Var.getPaint().measureText(((Object) k34Var.getHint()) + "")));
            if (w34Var.y0) {
                bwe.i(l34Var, bwe.p(ave.tf, ave.uf), wueVar);
            }
            final byte b3 = 0;
            l34Var.setOnScrollIntoOccupiedWidth(new yjf(this) { // from class: j34
                public final /* synthetic */ o14 b;

                {
                    this.b = this;
                }

                @Override // yjf
                public final void a(Object obj) {
                    byte b4 = b3;
                    o14 o14Var = this.b;
                    switch (b4) {
                        case 0:
                            Integer num = (Integer) obj;
                            o14Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            o14Var.c(num.intValue() > 0);
                            o14Var.g(false);
                            break;
                        default:
                            j5b j5bVar = (j5b) obj;
                            w34 w34Var2 = o14Var.K;
                            l34 l34Var2 = o14Var.r;
                            if (j5bVar != null) {
                                if (l34Var2.getSelectedCategory() != j5bVar) {
                                    o14Var.b(j5bVar.a, false);
                                    l34Var2.R1(j5bVar);
                                    break;
                                } else {
                                    o14Var.b(null, false);
                                    l34Var2.R1(null);
                                    break;
                                }
                            } else {
                                o14Var.c(false);
                                l34Var2.R1(null);
                                w34Var2.s0.d.setText("");
                                w34Var2.m0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            final byte b4 = 1;
            l34Var.setOnTouchListener(new w24(this, b4));
            l34Var.setOnCategoryClick(new yjf(this) { // from class: j34
                public final /* synthetic */ o14 b;

                {
                    this.b = this;
                }

                @Override // yjf
                public final void a(Object obj) {
                    byte b42 = b4;
                    o14 o14Var = this.b;
                    switch (b42) {
                        case 0:
                            Integer num = (Integer) obj;
                            o14Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            o14Var.c(num.intValue() > 0);
                            o14Var.g(false);
                            break;
                        default:
                            j5b j5bVar = (j5b) obj;
                            w34 w34Var2 = o14Var.K;
                            l34 l34Var2 = o14Var.r;
                            if (j5bVar != null) {
                                if (l34Var2.getSelectedCategory() != j5bVar) {
                                    o14Var.b(j5bVar.a, false);
                                    l34Var2.R1(j5bVar);
                                    break;
                                } else {
                                    o14Var.b(null, false);
                                    l34Var2.R1(null);
                                    break;
                                }
                            } else {
                                o14Var.c(false);
                                l34Var2.R1(null);
                                w34Var2.s0.d.setText("");
                                w34Var2.m0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            frameLayout.addView(l34Var, g2i.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 0) {
            View view = this.e;
            view.setAlpha(f);
            view.setVisibility(f > 0.0f ? 0 : 4);
        }
    }

    public final void a() {
        pm.x1(this.d);
    }

    public final void b(String str, boolean z) {
        w34 w34Var = this.K;
        byte b = this.b;
        if (b != 0) {
            if (b == 1) {
                w34Var.W.E(str, z);
                return;
            } else {
                if (b == 2) {
                    w34Var.n0.G(str, z);
                    return;
                }
                return;
            }
        }
        s34 s34Var = w34Var.D0;
        r34 r34Var = s34Var.S;
        w34 w34Var2 = s34Var.U;
        o14 o14Var = w34Var2.K0;
        q14 q14Var = w34Var2.H0;
        if (s34Var.P != 0) {
            ConnectionsManager.getInstance(w34Var2.g1).cancelRequest(s34Var.P, true);
            s34Var.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            s34Var.R = null;
            s34Var.I.clear();
            s34Var.L.clear();
            s34Var.O = new ArrayList();
            vb9 adapter = q14Var.getAdapter();
            p34 p34Var = w34Var2.C0;
            if (adapter != p34Var) {
                q14Var.setAdapter(p34Var);
            }
            s34Var.d = 0L;
            w34Var2.a.a(false, true);
            s34Var.f();
            o14Var.d(false);
        } else {
            s34Var.R = str.toLowerCase();
            o14Var.d(true);
        }
        pm.r(r34Var);
        pm.i3(r34Var, 300L);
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
        ofFloat.addUpdateListener(new ls1(this, (byte) 29));
        this.H.setDuration(120L);
        this.H.setInterpolator(t43.h);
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
        xx3 xx3Var = this.I;
        if (!z) {
            if (xx3Var != null) {
                pm.r(xx3Var);
                this.I = null;
            }
            pm.U3(this.h, false, true);
            return;
        }
        if (xx3Var == null) {
            xx3 xx3Var2 = new xx3((Object) this, (byte) 10);
            this.I = xx3Var2;
            pm.i3(xx3Var2, 340L);
        }
    }

    public final void g(boolean z) {
        boolean z2 = this.J;
        k34 k34Var = this.d;
        l34 l34Var = this.r;
        if (!z2 || ((k34Var.length() == 0 && (l34Var == null || l34Var.getSelectedCategory() == null)) || z)) {
            this.c.b((k34Var.length() > 0 || (l34Var != null && l34Var.z3 > 0.5f && (l34Var.u3 || l34Var.getSelectedCategory() != null))) ? 1 : 0);
            this.J = false;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        byte b = this.L;
        w34 w34Var = this.M;
        switch (b) {
            case 0:
                if (f != getTranslationY()) {
                    super.setTranslationY(f);
                    w34Var.N.invalidate();
                    break;
                }
                break;
            case 1:
                if (getTranslationY() != f) {
                    super.setTranslationY(f);
                    w34Var.k0.invalidate();
                    break;
                }
                break;
            default:
                if (f != getTranslationY()) {
                    super.setTranslationY(f);
                    w34Var.B0.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // tue
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.K.x(ave.vi));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o14(w34 w34Var, Context context, byte b) {
        this(w34Var, context, 1);
        this.L = b;
        switch (b) {
            case 1:
                this.M = w34Var;
                this(w34Var, context, 2);
                break;
            case 2:
                this.M = w34Var;
                this(w34Var, context, 0);
                break;
            default:
                this.M = w34Var;
                break;
        }
    }
}
