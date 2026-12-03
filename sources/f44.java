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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class f44 extends FrameLayout implements otb, sa4 {
    public ValueAnimator E;
    public xx3 F;
    public boolean G;
    public final /* synthetic */ r44 H;
    public final cn0 a;
    public final byte b;
    public final n1a c;
    public final d44 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final e44 r;
    public final eu s;
    public final View w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f44(r44 r44Var, Context context, int i) {
        super(context);
        d44 d44Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        this.H = r44Var;
        this.a = new cn0(0, this, j63.g, 200L, false);
        final byte b = 0;
        this.y = false;
        tub tubVar = uub.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i3 = wtb.Cf;
        rtb rtbVar = r44Var.a2;
        boolean z = r44Var.j2;
        uub.h(i3, rtbVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, ol.f1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (r44Var.v0) {
            uub.h(wtb.zf, rtbVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, r44Var.c1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        frameLayout.setBackground(wtb.b0(ol.M(18.0f), z ? r44Var.t(0.06f) : r44Var.x(wtb.Af)));
        frameLayout.setClipToOutline(true);
        float M = ol.M(18.0f);
        fj fjVar = znc.a;
        frameLayout.setOutlineProvider(new xnc(0, M));
        if (i == 2) {
            addView(frameLayout, sye.d(-1, 36.0f, ds7.D1, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, sye.d(-1, 36.0f, ds7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        eu euVar = new eu((byte) 13, context, (Object) this);
        this.s = euVar;
        frameLayout.addView(euVar, sye.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        n1a n1aVar = new n1a();
        this.c = n1aVar;
        n1aVar.c(0, false, false);
        n1aVar.a(z ? r44Var.t(0.4f) : r44Var.x(wtb.Bf));
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(n1aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: b44
            public final /* synthetic */ f44 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                f44 f44Var = this.b;
                switch (b2) {
                    case 0:
                        e44 e44Var = f44Var.r;
                        d44 d44Var2 = f44Var.d;
                        if (f44Var.c.k == 1) {
                            d44Var2.setText("");
                            f44Var.b(null, false);
                            if (e44Var != null) {
                                e44Var.N1();
                                e44Var.P1(null);
                                e44Var.Q1(true, true);
                            }
                            f44Var.f(false);
                            d44Var2.clearAnimation();
                            d44Var2.animate().translationX(0.0f).setInterpolator(j63.h).start();
                            f44Var.c(false);
                            break;
                        }
                        break;
                    default:
                        d44 d44Var3 = f44Var.d;
                        d44Var3.setText("");
                        f44Var.b(null, false);
                        e44 e44Var2 = f44Var.r;
                        if (e44Var2 != null) {
                            e44Var2.N1();
                            e44Var2.P1(null);
                            e44Var2.Q1(true, true);
                        }
                        f44Var.f(false);
                        d44Var3.clearAnimation();
                        d44Var3.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        f44Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView, sye.e(36, 36, 51));
        d44 d44Var2 = new d44(this, context, i);
        this.d = d44Var2;
        d44Var2.setTextSize(1, 16.0f);
        d44Var2.setHintTextColor(z ? r44Var.t(0.45f) : r44Var.x(wtb.Bf));
        d44Var2.setTextColor(z ? r44Var.t(0.8f) : r44Var.x(wtb.G6));
        d44Var2.setBackgroundDrawable(null);
        d44Var2.setPadding(0, 0, 0, 0);
        d44Var2.setMaxLines(1);
        d44Var2.setLines(1);
        d44Var2.setSingleLine(true);
        d44Var2.setImeOptions(268435459);
        d44Var2.setHint(of6.M0(2131745551, null));
        uub.l(d44Var2, 30, wtb.Di, rtbVar);
        d44Var2.setCursorSize(ol.M(20.0f));
        d44Var2.setCursorWidth(1.5f);
        d44Var2.setTranslationY(ol.M(-2.0f));
        euVar.addView(d44Var2, sye.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        d44Var2.addTextChangedListener(new b7(this, (byte) 21));
        if (r44Var.v0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = z00.e(context, R.drawable.gradient_right);
            qub p = uub.p(wtb.zf, wtb.Af);
            d44Var = d44Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            uub.k(this, e, p.a, p.b, 4, 0.0f, rtbVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            euVar.addView(view3, sye.e(18, -1, 3));
        } else {
            d44Var = d44Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i4 = wtb.i6;
        final byte b2 = 1;
        eg0 f0 = wtb.f0(wtb.v0(i4, rtbVar), 1, ol.M(15.0f));
        qub M2 = uub.M(i4);
        imageView2.setBackground(f0);
        uub.j(imageView2, f0, null, M2, rtbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: b44
            public final /* synthetic */ f44 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view32) {
                byte b22 = b2;
                f44 f44Var = this.b;
                switch (b22) {
                    case 0:
                        e44 e44Var = f44Var.r;
                        d44 d44Var22 = f44Var.d;
                        if (f44Var.c.k == 1) {
                            d44Var22.setText("");
                            f44Var.b(null, false);
                            if (e44Var != null) {
                                e44Var.N1();
                                e44Var.P1(null);
                                e44Var.Q1(true, true);
                            }
                            f44Var.f(false);
                            d44Var22.clearAnimation();
                            d44Var22.animate().translationX(0.0f).setInterpolator(j63.h).start();
                            f44Var.c(false);
                            break;
                        }
                        break;
                    default:
                        d44 d44Var3 = f44Var.d;
                        d44Var3.setText("");
                        f44Var.b(null, false);
                        e44 e44Var2 = f44Var.r;
                        if (e44Var2 != null) {
                            e44Var2.N1();
                            e44Var2.P1(null);
                            e44Var2.Q1(true, true);
                        }
                        f44Var.f(false);
                        d44Var3.clearAnimation();
                        d44Var3.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        f44Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, sye.e(36, 36, 53));
        if (i != 1 || (r44Var.d2 && xgc.h(xgc.t0).p())) {
            e44 e44Var = new e44(this, context, i == 0 ? i2 : 0, r44Var.a2, i);
            this.r = e44Var;
            e44Var.E3 = z;
            e44Var.setDontOccupyWidth(ol.M(f) + ((int) d44Var.getPaint().measureText(((Object) d44Var.getHint()) + "")));
            if (r44Var.v0) {
                uub.i(e44Var, uub.p(wtb.zf, wtb.Af), rtbVar);
            }
            final byte b3 = 0;
            e44Var.setOnScrollIntoOccupiedWidth(new pic(this) { // from class: c44
                public final /* synthetic */ f44 b;

                {
                    this.b = this;
                }

                @Override // pic
                public final void a(Object obj) {
                    byte b4 = b3;
                    f44 f44Var = this.b;
                    switch (b4) {
                        case 0:
                            Integer num = (Integer) obj;
                            f44Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            f44Var.c(num.intValue() > 0);
                            f44Var.g(false);
                            break;
                        default:
                            j8b j8bVar = (j8b) obj;
                            r44 r44Var2 = f44Var.H;
                            e44 e44Var2 = f44Var.r;
                            if (j8bVar != null) {
                                if (e44Var2.getSelectedCategory() != j8bVar) {
                                    f44Var.b(j8bVar.a, false);
                                    e44Var2.P1(j8bVar);
                                    break;
                                } else {
                                    f44Var.b(null, false);
                                    e44Var2.P1(null);
                                    break;
                                }
                            } else {
                                f44Var.c(false);
                                e44Var2.P1(null);
                                r44Var2.p0.d.setText("");
                                r44Var2.j0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            final byte b4 = 1;
            e44Var.setOnTouchListener(new n34(this, b4));
            e44Var.setOnCategoryClick(new pic(this) { // from class: c44
                public final /* synthetic */ f44 b;

                {
                    this.b = this;
                }

                @Override // pic
                public final void a(Object obj) {
                    byte b42 = b4;
                    f44 f44Var = this.b;
                    switch (b42) {
                        case 0:
                            Integer num = (Integer) obj;
                            f44Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            f44Var.c(num.intValue() > 0);
                            f44Var.g(false);
                            break;
                        default:
                            j8b j8bVar = (j8b) obj;
                            r44 r44Var2 = f44Var.H;
                            e44 e44Var2 = f44Var.r;
                            if (j8bVar != null) {
                                if (e44Var2.getSelectedCategory() != j8bVar) {
                                    f44Var.b(j8bVar.a, false);
                                    e44Var2.P1(j8bVar);
                                    break;
                                } else {
                                    f44Var.b(null, false);
                                    e44Var2.P1(null);
                                    break;
                                }
                            } else {
                                f44Var.c(false);
                                e44Var2.P1(null);
                                r44Var2.p0.d.setText("");
                                r44Var2.j0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            frameLayout.addView(e44Var, sye.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            View view = this.e;
            view.setAlpha(f);
            view.setVisibility(f > 0.0f ? 0 : 4);
        }
    }

    public final void a() {
        ol.u1(this.d);
    }

    public final void b(String str, boolean z) {
        r44 r44Var = this.H;
        byte b = this.b;
        if (b != 0) {
            if (b == 1) {
                r44Var.T.E(str, z);
                return;
            } else {
                if (b == 2) {
                    r44Var.k0.G(str, z);
                    return;
                }
                return;
            }
        }
        m44 m44Var = r44Var.A0;
        l44 l44Var = m44Var.P;
        r44 r44Var2 = m44Var.R;
        d24 d24Var = r44Var2.H0;
        z14 z14Var = r44Var2.E0;
        if (m44Var.M != 0) {
            ConnectionsManager.getInstance(r44Var2.d1).cancelRequest(m44Var.M, true);
            m44Var.M = 0;
        }
        if (TextUtils.isEmpty(str)) {
            m44Var.O = null;
            m44Var.F.clear();
            m44Var.I.clear();
            m44Var.L = new ArrayList();
            rc9 adapter = z14Var.getAdapter();
            j44 j44Var = r44Var2.z0;
            if (adapter != j44Var) {
                z14Var.setAdapter(j44Var);
            }
            m44Var.d = 0L;
            r44Var2.a.a(false, true);
            m44Var.f();
            d24Var.d(false);
        } else {
            m44Var.O = str.toLowerCase();
            d24Var.d(true);
        }
        ol.r(l44Var);
        ol.e3(l44Var, 300L);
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
        ofFloat.addUpdateListener(new gt1(this, (byte) 28));
        this.E.setDuration(120L);
        this.E.setInterpolator(j63.h);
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
        xx3 xx3Var = this.F;
        if (!z) {
            if (xx3Var != null) {
                ol.r(xx3Var);
                this.F = null;
            }
            ol.Q3(this.h, false, true);
            return;
        }
        if (xx3Var == null) {
            xx3 xx3Var2 = new xx3((Object) this, (byte) 9);
            this.F = xx3Var2;
            ol.e3(xx3Var2, 340L);
        }
    }

    public final void g(boolean z) {
        boolean z2 = this.G;
        d44 d44Var = this.d;
        e44 e44Var = this.r;
        if (!z2 || ((d44Var.length() == 0 && (e44Var == null || e44Var.getSelectedCategory() == null)) || z)) {
            this.c.b((d44Var.length() > 0 || (e44Var != null && e44Var.w3 > 0.5f && (e44Var.r3 || e44Var.getSelectedCategory() != null))) ? 1 : 0);
            this.G = false;
        }
    }

    @Override // otb
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.H.x(wtb.Di));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // sa4
    public final void G(float f, int i) {
    }
}
