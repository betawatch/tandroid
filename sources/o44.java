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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class o44 extends FrameLayout implements fwb, ab4 {
    public ValueAnimator E;
    public ux3 F;
    public boolean G;
    public final /* synthetic */ a54 H;
    public final nn0 a;
    public final byte b;
    public final b4a c;
    public final m44 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final n44 r;
    public final pu s;
    public final View w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public o44(a54 a54Var, Context context, int i) {
        super(context);
        m44 m44Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        this.H = a54Var;
        this.a = new nn0(0, this, t63.g, 200L, false);
        final byte b = 0;
        this.y = false;
        kxb kxbVar = lxb.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i3 = nwb.Cf;
        iwb iwbVar = a54Var.a2;
        boolean z = a54Var.j2;
        lxb.h(i3, iwbVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, bm.h1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (a54Var.v0) {
            lxb.h(nwb.zf, iwbVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, a54Var.c1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        frameLayout.setBackground(nwb.b0(bm.M(18.0f), z ? a54Var.u(0.06f) : a54Var.y(nwb.Af)));
        frameLayout.setClipToOutline(true);
        float M = bm.M(18.0f);
        sj sjVar = qqc.a;
        frameLayout.setOutlineProvider(new oqc(0, M));
        if (i == 2) {
            addView(frameLayout, k1f.d(-1, 36.0f, dv7.D1, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, k1f.d(-1, 36.0f, dv7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        pu puVar = new pu((byte) 13, context, (Object) this);
        this.s = puVar;
        frameLayout.addView(puVar, k1f.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        b4a b4aVar = new b4a();
        this.c = b4aVar;
        b4aVar.c(0, false, false);
        b4aVar.a(z ? a54Var.u(0.4f) : a54Var.y(nwb.Bf));
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(b4aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: k44
            public final /* synthetic */ o44 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                o44 o44Var = this.b;
                switch (b2) {
                    case 0:
                        n44 n44Var = o44Var.r;
                        m44 m44Var2 = o44Var.d;
                        if (o44Var.c.k == 1) {
                            m44Var2.setText("");
                            o44Var.b(null, false);
                            if (n44Var != null) {
                                n44Var.N1();
                                n44Var.P1(null);
                                n44Var.Q1(true, true);
                            }
                            o44Var.f(false);
                            m44Var2.clearAnimation();
                            m44Var2.animate().translationX(0.0f).setInterpolator(t63.h).start();
                            o44Var.c(false);
                            break;
                        }
                        break;
                    default:
                        m44 m44Var3 = o44Var.d;
                        m44Var3.setText("");
                        o44Var.b(null, false);
                        n44 n44Var2 = o44Var.r;
                        if (n44Var2 != null) {
                            n44Var2.N1();
                            n44Var2.P1(null);
                            n44Var2.Q1(true, true);
                        }
                        o44Var.f(false);
                        m44Var3.clearAnimation();
                        m44Var3.animate().translationX(0.0f).setInterpolator(t63.h).start();
                        o44Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView, k1f.e(36, 36, 51));
        m44 m44Var2 = new m44(this, context, i);
        this.d = m44Var2;
        m44Var2.setTextSize(1, 16.0f);
        m44Var2.setHintTextColor(z ? a54Var.u(0.45f) : a54Var.y(nwb.Bf));
        m44Var2.setTextColor(z ? a54Var.u(0.8f) : a54Var.y(nwb.G6));
        m44Var2.setBackgroundDrawable(null);
        m44Var2.setPadding(0, 0, 0, 0);
        m44Var2.setMaxLines(1);
        m44Var2.setLines(1);
        m44Var2.setSingleLine(true);
        m44Var2.setImeOptions(268435459);
        m44Var2.setHint(kh6.M0(2131745500, null));
        lxb.l(m44Var2, 30, nwb.Bi, iwbVar);
        m44Var2.setCursorSize(bm.M(20.0f));
        m44Var2.setCursorWidth(1.5f);
        m44Var2.setTranslationY(bm.M(-2.0f));
        puVar.addView(m44Var2, k1f.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        m44Var2.addTextChangedListener(new d7(this, (byte) 21));
        if (a54Var.v0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = k10.e(context, R.drawable.gradient_right);
            hxb p = lxb.p(nwb.zf, nwb.Af);
            m44Var = m44Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            lxb.k(this, e, p.a, p.b, 4, 0.0f, iwbVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            puVar.addView(view3, k1f.e(18, -1, 3));
        } else {
            m44Var = m44Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i4 = nwb.i6;
        final byte b2 = 1;
        pg0 f0 = nwb.f0(nwb.w0(i4, iwbVar), 1, bm.M(15.0f));
        hxb M2 = lxb.M(i4);
        imageView2.setBackground(f0);
        lxb.j(imageView2, f0, null, M2, iwbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: k44
            public final /* synthetic */ o44 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view32) {
                byte b22 = b2;
                o44 o44Var = this.b;
                switch (b22) {
                    case 0:
                        n44 n44Var = o44Var.r;
                        m44 m44Var22 = o44Var.d;
                        if (o44Var.c.k == 1) {
                            m44Var22.setText("");
                            o44Var.b(null, false);
                            if (n44Var != null) {
                                n44Var.N1();
                                n44Var.P1(null);
                                n44Var.Q1(true, true);
                            }
                            o44Var.f(false);
                            m44Var22.clearAnimation();
                            m44Var22.animate().translationX(0.0f).setInterpolator(t63.h).start();
                            o44Var.c(false);
                            break;
                        }
                        break;
                    default:
                        m44 m44Var3 = o44Var.d;
                        m44Var3.setText("");
                        o44Var.b(null, false);
                        n44 n44Var2 = o44Var.r;
                        if (n44Var2 != null) {
                            n44Var2.N1();
                            n44Var2.P1(null);
                            n44Var2.Q1(true, true);
                        }
                        o44Var.f(false);
                        m44Var3.clearAnimation();
                        m44Var3.animate().translationX(0.0f).setInterpolator(t63.h).start();
                        o44Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, k1f.e(36, 36, 53));
        if (i != 1 || (a54Var.d2 && njc.h(njc.t0).p())) {
            n44 n44Var = new n44(this, context, i == 0 ? i2 : 0, a54Var.a2, i);
            this.r = n44Var;
            n44Var.F3 = z;
            n44Var.setDontOccupyWidth(bm.M(f) + ((int) m44Var.getPaint().measureText(((Object) m44Var.getHint()) + "")));
            if (a54Var.v0) {
                lxb.i(n44Var, lxb.p(nwb.zf, nwb.Af), iwbVar);
            }
            final byte b3 = 0;
            n44Var.setOnScrollIntoOccupiedWidth(new glc(this) { // from class: l44
                public final /* synthetic */ o44 b;

                {
                    this.b = this;
                }

                @Override // glc
                public final void a(Object obj) {
                    byte b4 = b3;
                    o44 o44Var = this.b;
                    switch (b4) {
                        case 0:
                            Integer num = (Integer) obj;
                            o44Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            o44Var.c(num.intValue() > 0);
                            o44Var.g(false);
                            break;
                        default:
                            bbb bbbVar = (bbb) obj;
                            a54 a54Var2 = o44Var.H;
                            n44 n44Var2 = o44Var.r;
                            if (bbbVar != null) {
                                if (n44Var2.getSelectedCategory() != bbbVar) {
                                    o44Var.b(bbbVar.a, false);
                                    n44Var2.P1(bbbVar);
                                    break;
                                } else {
                                    o44Var.b(null, false);
                                    n44Var2.P1(null);
                                    break;
                                }
                            } else {
                                o44Var.c(false);
                                n44Var2.P1(null);
                                a54Var2.p0.d.setText("");
                                a54Var2.j0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            final byte b4 = 1;
            n44Var.setOnTouchListener(new w34(this, b4));
            n44Var.setOnCategoryClick(new glc(this) { // from class: l44
                public final /* synthetic */ o44 b;

                {
                    this.b = this;
                }

                @Override // glc
                public final void a(Object obj) {
                    byte b42 = b4;
                    o44 o44Var = this.b;
                    switch (b42) {
                        case 0:
                            Integer num = (Integer) obj;
                            o44Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            o44Var.c(num.intValue() > 0);
                            o44Var.g(false);
                            break;
                        default:
                            bbb bbbVar = (bbb) obj;
                            a54 a54Var2 = o44Var.H;
                            n44 n44Var2 = o44Var.r;
                            if (bbbVar != null) {
                                if (n44Var2.getSelectedCategory() != bbbVar) {
                                    o44Var.b(bbbVar.a, false);
                                    n44Var2.P1(bbbVar);
                                    break;
                                } else {
                                    o44Var.b(null, false);
                                    n44Var2.P1(null);
                                    break;
                                }
                            } else {
                                o44Var.c(false);
                                n44Var2.P1(null);
                                a54Var2.p0.d.setText("");
                                a54Var2.j0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            frameLayout.addView(n44Var, k1f.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void a() {
        bm.w1(this.d);
    }

    public final void b(String str, boolean z) {
        a54 a54Var = this.H;
        byte b = this.b;
        if (b != 0) {
            if (b == 1) {
                a54Var.T.E(str, z);
                return;
            } else {
                if (b == 2) {
                    a54Var.k0.G(str, z);
                    return;
                }
                return;
            }
        }
        v44 v44Var = a54Var.A0;
        u44 u44Var = v44Var.P;
        a54 a54Var2 = v44Var.R;
        m24 m24Var = a54Var2.H0;
        j24 j24Var = a54Var2.E0;
        if (v44Var.M != 0) {
            ConnectionsManager.getInstance(a54Var2.d1).cancelRequest(v44Var.M, true);
            v44Var.M = 0;
        }
        if (TextUtils.isEmpty(str)) {
            v44Var.O = null;
            v44Var.F.clear();
            v44Var.I.clear();
            v44Var.L = new ArrayList();
            mf9 adapter = j24Var.getAdapter();
            s44 s44Var = a54Var2.z0;
            if (adapter != s44Var) {
                j24Var.setAdapter(s44Var);
            }
            v44Var.d = 0L;
            a54Var2.a.a(false, true);
            v44Var.f();
            m24Var.d(false);
        } else {
            v44Var.O = str.toLowerCase();
            m24Var.d(true);
        }
        bm.r(u44Var);
        bm.g3(u44Var, 300L);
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
        ofFloat.addUpdateListener(new eq1(this, (byte) 29));
        this.E.setDuration(120L);
        this.E.setInterpolator(t63.h);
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
        ux3 ux3Var = this.F;
        if (!z) {
            if (ux3Var != null) {
                bm.r(ux3Var);
                this.F = null;
            }
            bm.S3(this.h, false, true);
            return;
        }
        if (ux3Var == null) {
            ux3 ux3Var2 = new ux3((Object) this, (byte) 11);
            this.F = ux3Var2;
            bm.g3(ux3Var2, 340L);
        }
    }

    public final void g(boolean z) {
        boolean z2 = this.G;
        m44 m44Var = this.d;
        n44 n44Var = this.r;
        if (!z2 || ((m44Var.length() == 0 && (n44Var == null || n44Var.getSelectedCategory() == null)) || z)) {
            this.c.b((m44Var.length() > 0 || (n44Var != null && n44Var.x3 > 0.5f && (n44Var.s3 || n44Var.getSelectedCategory() != null))) ? 1 : 0);
            this.G = false;
        }
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 0) {
            View view = this.e;
            view.setAlpha(f);
            view.setVisibility(f > 0.0f ? 0 : 4);
        }
    }

    @Override // fwb
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.H.y(nwb.Bi));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ab4
    public final void D(float f, int i) {
    }
}
