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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class g44 extends FrameLayout implements ptb, ta4 {
    public ValueAnimator E;
    public yx3 F;
    public boolean G;
    public final /* synthetic */ s44 H;
    public final dn0 a;
    public final byte b;
    public final o1a c;
    public final e44 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final f44 r;
    public final fu s;
    public final View w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g44(s44 s44Var, Context context, int i) {
        super(context);
        e44 e44Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        this.H = s44Var;
        this.a = new dn0(0, this, k63.g, 200L, false);
        final byte b = 0;
        this.y = false;
        tub tubVar = uub.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i3 = wtb.Cf;
        stb stbVar = s44Var.a2;
        boolean z = s44Var.j2;
        uub.h(i3, stbVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, pl.g1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (s44Var.v0) {
            uub.h(wtb.zf, stbVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, s44Var.c1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        frameLayout.setBackground(wtb.b0(pl.M(18.0f), z ? s44Var.t(0.06f) : s44Var.x(wtb.Af)));
        frameLayout.setClipToOutline(true);
        float M = pl.M(18.0f);
        gj gjVar = aoc.a;
        frameLayout.setOutlineProvider(new ync(0, M));
        if (i == 2) {
            addView(frameLayout, sye.d(-1, 36.0f, es7.D1, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, sye.d(-1, 36.0f, es7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        fu fuVar = new fu((byte) 13, context, (Object) this);
        this.s = fuVar;
        frameLayout.addView(fuVar, sye.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        o1a o1aVar = new o1a();
        this.c = o1aVar;
        o1aVar.c(0, false, false);
        o1aVar.a(z ? s44Var.t(0.4f) : s44Var.x(wtb.Bf));
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(o1aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: c44
            public final /* synthetic */ g44 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                g44 g44Var = this.b;
                switch (b2) {
                    case 0:
                        f44 f44Var = g44Var.r;
                        e44 e44Var2 = g44Var.d;
                        if (g44Var.c.k == 1) {
                            e44Var2.setText("");
                            g44Var.b(null, false);
                            if (f44Var != null) {
                                f44Var.N1();
                                f44Var.P1(null);
                                f44Var.Q1(true, true);
                            }
                            g44Var.f(false);
                            e44Var2.clearAnimation();
                            e44Var2.animate().translationX(0.0f).setInterpolator(k63.h).start();
                            g44Var.c(false);
                            break;
                        }
                        break;
                    default:
                        e44 e44Var3 = g44Var.d;
                        e44Var3.setText("");
                        g44Var.b(null, false);
                        f44 f44Var2 = g44Var.r;
                        if (f44Var2 != null) {
                            f44Var2.N1();
                            f44Var2.P1(null);
                            f44Var2.Q1(true, true);
                        }
                        g44Var.f(false);
                        e44Var3.clearAnimation();
                        e44Var3.animate().translationX(0.0f).setInterpolator(k63.h).start();
                        g44Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView, sye.e(36, 36, 51));
        e44 e44Var2 = new e44(this, context, i);
        this.d = e44Var2;
        e44Var2.setTextSize(1, 16.0f);
        e44Var2.setHintTextColor(z ? s44Var.t(0.45f) : s44Var.x(wtb.Bf));
        e44Var2.setTextColor(z ? s44Var.t(0.8f) : s44Var.x(wtb.G6));
        e44Var2.setBackgroundDrawable(null);
        e44Var2.setPadding(0, 0, 0, 0);
        e44Var2.setMaxLines(1);
        e44Var2.setLines(1);
        e44Var2.setSingleLine(true);
        e44Var2.setImeOptions(268435459);
        e44Var2.setHint(qf6.M0(2131745549, null));
        uub.l(e44Var2, 30, wtb.Di, stbVar);
        e44Var2.setCursorSize(pl.M(20.0f));
        e44Var2.setCursorWidth(1.5f);
        e44Var2.setTranslationY(pl.M(-2.0f));
        fuVar.addView(e44Var2, sye.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        e44Var2.addTextChangedListener(new b7(this, (byte) 21));
        if (s44Var.v0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = a10.e(context, R.drawable.gradient_right);
            qub p = uub.p(wtb.zf, wtb.Af);
            e44Var = e44Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            uub.k(this, e, p.a, p.b, 4, 0.0f, stbVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            fuVar.addView(view3, sye.e(18, -1, 3));
        } else {
            e44Var = e44Var2;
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
        fg0 f0 = wtb.f0(wtb.v0(i4, stbVar), 1, pl.M(15.0f));
        qub M2 = uub.M(i4);
        imageView2.setBackground(f0);
        uub.j(imageView2, f0, null, M2, stbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: c44
            public final /* synthetic */ g44 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view32) {
                byte b22 = b2;
                g44 g44Var = this.b;
                switch (b22) {
                    case 0:
                        f44 f44Var = g44Var.r;
                        e44 e44Var22 = g44Var.d;
                        if (g44Var.c.k == 1) {
                            e44Var22.setText("");
                            g44Var.b(null, false);
                            if (f44Var != null) {
                                f44Var.N1();
                                f44Var.P1(null);
                                f44Var.Q1(true, true);
                            }
                            g44Var.f(false);
                            e44Var22.clearAnimation();
                            e44Var22.animate().translationX(0.0f).setInterpolator(k63.h).start();
                            g44Var.c(false);
                            break;
                        }
                        break;
                    default:
                        e44 e44Var3 = g44Var.d;
                        e44Var3.setText("");
                        g44Var.b(null, false);
                        f44 f44Var2 = g44Var.r;
                        if (f44Var2 != null) {
                            f44Var2.N1();
                            f44Var2.P1(null);
                            f44Var2.Q1(true, true);
                        }
                        g44Var.f(false);
                        e44Var3.clearAnimation();
                        e44Var3.animate().translationX(0.0f).setInterpolator(k63.h).start();
                        g44Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, sye.e(36, 36, 53));
        if (i != 1 || (s44Var.d2 && ygc.h(ygc.t0).p())) {
            f44 f44Var = new f44(this, context, i == 0 ? i2 : 0, s44Var.a2, i);
            this.r = f44Var;
            f44Var.E3 = z;
            f44Var.setDontOccupyWidth(pl.M(f) + ((int) e44Var.getPaint().measureText(((Object) e44Var.getHint()) + "")));
            if (s44Var.v0) {
                uub.i(f44Var, uub.p(wtb.zf, wtb.Af), stbVar);
            }
            final byte b3 = 0;
            f44Var.setOnScrollIntoOccupiedWidth(new qic(this) { // from class: d44
                public final /* synthetic */ g44 b;

                {
                    this.b = this;
                }

                @Override // qic
                public final void a(Object obj) {
                    byte b4 = b3;
                    g44 g44Var = this.b;
                    switch (b4) {
                        case 0:
                            Integer num = (Integer) obj;
                            g44Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            g44Var.c(num.intValue() > 0);
                            g44Var.g(false);
                            break;
                        default:
                            k8b k8bVar = (k8b) obj;
                            s44 s44Var2 = g44Var.H;
                            f44 f44Var2 = g44Var.r;
                            if (k8bVar != null) {
                                if (f44Var2.getSelectedCategory() != k8bVar) {
                                    g44Var.b(k8bVar.a, false);
                                    f44Var2.P1(k8bVar);
                                    break;
                                } else {
                                    g44Var.b(null, false);
                                    f44Var2.P1(null);
                                    break;
                                }
                            } else {
                                g44Var.c(false);
                                f44Var2.P1(null);
                                s44Var2.p0.d.setText("");
                                s44Var2.j0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            final byte b4 = 1;
            f44Var.setOnTouchListener(new o34(this, b4));
            f44Var.setOnCategoryClick(new qic(this) { // from class: d44
                public final /* synthetic */ g44 b;

                {
                    this.b = this;
                }

                @Override // qic
                public final void a(Object obj) {
                    byte b42 = b4;
                    g44 g44Var = this.b;
                    switch (b42) {
                        case 0:
                            Integer num = (Integer) obj;
                            g44Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            g44Var.c(num.intValue() > 0);
                            g44Var.g(false);
                            break;
                        default:
                            k8b k8bVar = (k8b) obj;
                            s44 s44Var2 = g44Var.H;
                            f44 f44Var2 = g44Var.r;
                            if (k8bVar != null) {
                                if (f44Var2.getSelectedCategory() != k8bVar) {
                                    g44Var.b(k8bVar.a, false);
                                    f44Var2.P1(k8bVar);
                                    break;
                                } else {
                                    g44Var.b(null, false);
                                    f44Var2.P1(null);
                                    break;
                                }
                            } else {
                                g44Var.c(false);
                                f44Var2.P1(null);
                                s44Var2.p0.d.setText("");
                                s44Var2.j0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            frameLayout.addView(f44Var, sye.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 0) {
            View view = this.e;
            view.setAlpha(f);
            view.setVisibility(f > 0.0f ? 0 : 4);
        }
    }

    public final void a() {
        pl.v1(this.d);
    }

    public final void b(String str, boolean z) {
        s44 s44Var = this.H;
        byte b = this.b;
        if (b != 0) {
            if (b == 1) {
                s44Var.T.E(str, z);
                return;
            } else {
                if (b == 2) {
                    s44Var.k0.G(str, z);
                    return;
                }
                return;
            }
        }
        n44 n44Var = s44Var.A0;
        m44 m44Var = n44Var.P;
        s44 s44Var2 = n44Var.R;
        e24 e24Var = s44Var2.H0;
        a24 a24Var = s44Var2.E0;
        if (n44Var.M != 0) {
            ConnectionsManager.getInstance(s44Var2.d1).cancelRequest(n44Var.M, true);
            n44Var.M = 0;
        }
        if (TextUtils.isEmpty(str)) {
            n44Var.O = null;
            n44Var.F.clear();
            n44Var.I.clear();
            n44Var.L = new ArrayList();
            sc9 adapter = a24Var.getAdapter();
            k44 k44Var = s44Var2.z0;
            if (adapter != k44Var) {
                a24Var.setAdapter(k44Var);
            }
            n44Var.d = 0L;
            s44Var2.a.a(false, true);
            n44Var.f();
            e24Var.d(false);
        } else {
            n44Var.O = str.toLowerCase();
            e24Var.d(true);
        }
        pl.r(m44Var);
        pl.f3(m44Var, 300L);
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
        ofFloat.addUpdateListener(new ht1(this, (byte) 28));
        this.E.setDuration(120L);
        this.E.setInterpolator(k63.h);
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
        yx3 yx3Var = this.F;
        if (!z) {
            if (yx3Var != null) {
                pl.r(yx3Var);
                this.F = null;
            }
            pl.R3(this.h, false, true);
            return;
        }
        if (yx3Var == null) {
            yx3 yx3Var2 = new yx3((Object) this, (byte) 9);
            this.F = yx3Var2;
            pl.f3(yx3Var2, 340L);
        }
    }

    public final void g(boolean z) {
        boolean z2 = this.G;
        e44 e44Var = this.d;
        f44 f44Var = this.r;
        if (!z2 || ((e44Var.length() == 0 && (f44Var == null || f44Var.getSelectedCategory() == null)) || z)) {
            this.c.b((e44Var.length() > 0 || (f44Var != null && f44Var.w3 > 0.5f && (f44Var.r3 || f44Var.getSelectedCategory() != null))) ? 1 : 0);
            this.G = false;
        }
    }

    @Override // ptb
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.H.x(wtb.Di));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
