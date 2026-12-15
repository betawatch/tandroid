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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class a54 extends FrameLayout implements oxb, nb4 {
    public ValueAnimator E;
    public ty3 F;
    public boolean G;
    public final /* synthetic */ m54 H;
    public final on0 a;
    public final byte b;
    public final x4a c;
    public final y44 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final z44 r;
    public final j7a s;
    public final View w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a54(m54 m54Var, Context context, int i) {
        super(context);
        y44 y44Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        this.H = m54Var;
        this.a = new on0(0, this, f73.g, 200L, false);
        final byte b = 0;
        this.y = false;
        wyb wybVar = xyb.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i3 = vxb.wf;
        rxb rxbVar = m54Var.a2;
        boolean z = m54Var.j2;
        xyb.h(i3, rxbVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, bm.h1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (m54Var.v0) {
            xyb.h(vxb.tf, rxbVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, m54Var.c1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        frameLayout.setBackground(vxb.Y(bm.M(18.0f), z ? m54Var.t(0.06f) : m54Var.y(vxb.uf)));
        frameLayout.setClipToOutline(true);
        float M = bm.M(18.0f);
        sj sjVar = zrc.a;
        frameLayout.setOutlineProvider(new xrc(0, M));
        if (i == 2) {
            addView(frameLayout, x2f.d(-1, 36.0f, ov7.D1, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, x2f.d(-1, 36.0f, ov7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        j7a j7aVar = new j7a((byte) 14, context, (Object) this);
        this.s = j7aVar;
        frameLayout.addView(j7aVar, x2f.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        x4a x4aVar = new x4a();
        this.c = x4aVar;
        x4aVar.c(0, false, false);
        x4aVar.a(z ? m54Var.t(0.4f) : m54Var.y(vxb.vf));
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(x4aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: w44
            public final /* synthetic */ a54 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                a54 a54Var = this.b;
                switch (b2) {
                    case 0:
                        z44 z44Var = a54Var.r;
                        y44 y44Var2 = a54Var.d;
                        if (a54Var.c.k == 1) {
                            y44Var2.setText("");
                            a54Var.b(null, false);
                            if (z44Var != null) {
                                z44Var.N1();
                                z44Var.P1(null);
                                z44Var.Q1(true, true);
                            }
                            a54Var.f(false);
                            y44Var2.clearAnimation();
                            y44Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            a54Var.c(false);
                            break;
                        }
                        break;
                    default:
                        y44 y44Var3 = a54Var.d;
                        y44Var3.setText("");
                        a54Var.b(null, false);
                        z44 z44Var2 = a54Var.r;
                        if (z44Var2 != null) {
                            z44Var2.N1();
                            z44Var2.P1(null);
                            z44Var2.Q1(true, true);
                        }
                        a54Var.f(false);
                        y44Var3.clearAnimation();
                        y44Var3.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        a54Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView, x2f.e(36, 36, 51));
        y44 y44Var2 = new y44(this, context, i);
        this.d = y44Var2;
        y44Var2.setTextSize(1, 16.0f);
        y44Var2.setHintTextColor(z ? m54Var.t(0.45f) : m54Var.y(vxb.vf));
        y44Var2.setTextColor(z ? m54Var.t(0.8f) : m54Var.y(vxb.A6));
        y44Var2.setBackgroundDrawable(null);
        y44Var2.setPadding(0, 0, 0, 0);
        y44Var2.setMaxLines(1);
        y44Var2.setLines(1);
        y44Var2.setSingleLine(true);
        y44Var2.setImeOptions(268435459);
        y44Var2.setHint(fi6.M0(2131745476, null));
        xyb.l(y44Var2, 30, vxb.vi, rxbVar);
        y44Var2.setCursorSize(bm.M(20.0f));
        y44Var2.setCursorWidth(1.5f);
        y44Var2.setTranslationY(bm.M(-2.0f));
        j7aVar.addView(y44Var2, x2f.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        y44Var2.addTextChangedListener(new d7(this, (byte) 20));
        if (m54Var.v0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = o40.e(context, R.drawable.gradient_right);
            tyb p = xyb.p(vxb.tf, vxb.uf);
            y44Var = y44Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            xyb.k(this, e, p.a, p.b, 4, 0.0f, rxbVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            j7aVar.addView(view3, x2f.e(18, -1, 3));
        } else {
            y44Var = y44Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i4 = vxb.c6;
        final byte b2 = 1;
        tv9 c0 = vxb.c0(vxb.u0(i4, rxbVar), 1, bm.M(15.0f));
        tyb M2 = xyb.M(i4);
        imageView2.setBackground(c0);
        xyb.j(imageView2, c0, null, M2, rxbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: w44
            public final /* synthetic */ a54 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view32) {
                byte b22 = b2;
                a54 a54Var = this.b;
                switch (b22) {
                    case 0:
                        z44 z44Var = a54Var.r;
                        y44 y44Var22 = a54Var.d;
                        if (a54Var.c.k == 1) {
                            y44Var22.setText("");
                            a54Var.b(null, false);
                            if (z44Var != null) {
                                z44Var.N1();
                                z44Var.P1(null);
                                z44Var.Q1(true, true);
                            }
                            a54Var.f(false);
                            y44Var22.clearAnimation();
                            y44Var22.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            a54Var.c(false);
                            break;
                        }
                        break;
                    default:
                        y44 y44Var3 = a54Var.d;
                        y44Var3.setText("");
                        a54Var.b(null, false);
                        z44 z44Var2 = a54Var.r;
                        if (z44Var2 != null) {
                            z44Var2.N1();
                            z44Var2.P1(null);
                            z44Var2.Q1(true, true);
                        }
                        a54Var.f(false);
                        y44Var3.clearAnimation();
                        y44Var3.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        a54Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, x2f.e(36, 36, 53));
        if (i != 1 || (m54Var.d2 && wkc.h(wkc.t0).p())) {
            z44 z44Var = new z44(this, context, i == 0 ? i2 : 0, m54Var.a2, i);
            this.r = z44Var;
            z44Var.F3 = z;
            z44Var.setDontOccupyWidth(bm.M(f) + ((int) y44Var.getPaint().measureText(((Object) y44Var.getHint()) + "")));
            if (m54Var.v0) {
                xyb.i(z44Var, xyb.p(vxb.tf, vxb.uf), rxbVar);
            }
            final byte b3 = 0;
            z44Var.setOnScrollIntoOccupiedWidth(new qmc(this) { // from class: x44
                public final /* synthetic */ a54 b;

                {
                    this.b = this;
                }

                @Override // qmc
                public final void a(Object obj) {
                    byte b4 = b3;
                    a54 a54Var = this.b;
                    switch (b4) {
                        case 0:
                            Integer num = (Integer) obj;
                            a54Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            a54Var.c(num.intValue() > 0);
                            a54Var.g(false);
                            break;
                        default:
                            kcb kcbVar = (kcb) obj;
                            m54 m54Var2 = a54Var.H;
                            z44 z44Var2 = a54Var.r;
                            if (kcbVar != null) {
                                if (z44Var2.getSelectedCategory() != kcbVar) {
                                    a54Var.b(kcbVar.a, false);
                                    z44Var2.P1(kcbVar);
                                    break;
                                } else {
                                    a54Var.b(null, false);
                                    z44Var2.P1(null);
                                    break;
                                }
                            } else {
                                a54Var.c(false);
                                z44Var2.P1(null);
                                m54Var2.p0.d.setText("");
                                m54Var2.j0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            final byte b4 = 1;
            z44Var.setOnTouchListener(new i44(this, b4));
            z44Var.setOnCategoryClick(new qmc(this) { // from class: x44
                public final /* synthetic */ a54 b;

                {
                    this.b = this;
                }

                @Override // qmc
                public final void a(Object obj) {
                    byte b42 = b4;
                    a54 a54Var = this.b;
                    switch (b42) {
                        case 0:
                            Integer num = (Integer) obj;
                            a54Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            a54Var.c(num.intValue() > 0);
                            a54Var.g(false);
                            break;
                        default:
                            kcb kcbVar = (kcb) obj;
                            m54 m54Var2 = a54Var.H;
                            z44 z44Var2 = a54Var.r;
                            if (kcbVar != null) {
                                if (z44Var2.getSelectedCategory() != kcbVar) {
                                    a54Var.b(kcbVar.a, false);
                                    z44Var2.P1(kcbVar);
                                    break;
                                } else {
                                    a54Var.b(null, false);
                                    z44Var2.P1(null);
                                    break;
                                }
                            } else {
                                a54Var.c(false);
                                z44Var2.P1(null);
                                m54Var2.p0.d.setText("");
                                m54Var2.j0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            frameLayout.addView(z44Var, x2f.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void a() {
        bm.w1(this.d);
    }

    public final void b(String str, boolean z) {
        m54 m54Var = this.H;
        byte b = this.b;
        if (b != 0) {
            if (b == 1) {
                m54Var.T.E(str, z);
                return;
            } else {
                if (b == 2) {
                    m54Var.k0.G(str, z);
                    return;
                }
                return;
            }
        }
        h54 h54Var = m54Var.A0;
        g54 g54Var = h54Var.P;
        m54 m54Var2 = h54Var.R;
        y24 y24Var = m54Var2.H0;
        u24 u24Var = m54Var2.E0;
        if (h54Var.M != 0) {
            ConnectionsManager.getInstance(m54Var2.d1).cancelRequest(h54Var.M, true);
            h54Var.M = 0;
        }
        if (TextUtils.isEmpty(str)) {
            h54Var.O = null;
            h54Var.F.clear();
            h54Var.I.clear();
            h54Var.L = new ArrayList();
            fg9 adapter = u24Var.getAdapter();
            e54 e54Var = m54Var2.z0;
            if (adapter != e54Var) {
                u24Var.setAdapter(e54Var);
            }
            h54Var.d = 0L;
            m54Var2.a.a(false, true);
            h54Var.f();
            y24Var.d(false);
        } else {
            h54Var.O = str.toLowerCase();
            y24Var.d(true);
        }
        bm.r(g54Var);
        bm.g3(g54Var, 300L);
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
        ofFloat.addUpdateListener(new h02(this, (byte) 27));
        this.E.setDuration(120L);
        this.E.setInterpolator(f73.h);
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
        ty3 ty3Var = this.F;
        if (!z) {
            if (ty3Var != null) {
                bm.r(ty3Var);
                this.F = null;
            }
            bm.S3(this.h, false, true);
            return;
        }
        if (ty3Var == null) {
            ty3 ty3Var2 = new ty3((Object) this, (byte) 9);
            this.F = ty3Var2;
            bm.g3(ty3Var2, 340L);
        }
    }

    public final void g(boolean z) {
        boolean z2 = this.G;
        y44 y44Var = this.d;
        z44 z44Var = this.r;
        if (!z2 || ((y44Var.length() == 0 && (z44Var == null || z44Var.getSelectedCategory() == null)) || z)) {
            this.c.b((y44Var.length() > 0 || (z44Var != null && z44Var.x3 > 0.5f && (z44Var.s3 || z44Var.getSelectedCategory() != null))) ? 1 : 0);
            this.G = false;
        }
    }

    @Override // oxb
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.H.y(vxb.vi));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            View view = this.e;
            view.setAlpha(f);
            view.setVisibility(f > 0.0f ? 0 : 4);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // nb4
    public final void F(float f, int i) {
    }
}
