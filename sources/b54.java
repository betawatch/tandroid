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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class b54 extends FrameLayout implements h0c, nb4 {
    public ValueAnimator E;
    public nz3 F;
    public boolean G;
    public final /* synthetic */ n54 H;
    public final mn0 a;
    public final byte b;
    public final z6a c;
    public final z44 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final a54 r;
    public final k9a s;
    public final View w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b54(n54 n54Var, Context context, int i) {
        super(context);
        z44 z44Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        this.H = n54Var;
        this.a = new mn0(0, this, a73.g, 200L, false);
        final byte b = 0;
        this.y = false;
        q1c q1cVar = r1c.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i3 = p0c.wf;
        k0c k0cVar = n54Var.a2;
        boolean z = n54Var.i2;
        r1c.h(i3, k0cVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, bm.i1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (n54Var.v0) {
            r1c.h(p0c.tf, k0cVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, n54Var.c1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        frameLayout.setBackground(p0c.Z(bm.M(18.0f), z ? n54Var.t(0.06f) : n54Var.x(p0c.uf)));
        frameLayout.setClipToOutline(true);
        float M = bm.M(18.0f);
        sj sjVar = svc.a;
        frameLayout.setOutlineProvider(new qvc(0, M));
        if (i == 2) {
            addView(frameLayout, n6f.d(-1, 36.0f, xw7.D1, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, n6f.d(-1, 36.0f, xw7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        k9a k9aVar = new k9a((byte) 14, context, (Object) this);
        this.s = k9aVar;
        frameLayout.addView(k9aVar, n6f.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        z6a z6aVar = new z6a();
        this.c = z6aVar;
        z6aVar.c(0, false, false);
        z6aVar.a(z ? n54Var.t(0.4f) : n54Var.x(p0c.vf));
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(z6aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: x44
            public final /* synthetic */ b54 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                b54 b54Var = this.b;
                switch (b2) {
                    case 0:
                        a54 a54Var = b54Var.r;
                        z44 z44Var2 = b54Var.d;
                        if (b54Var.c.k == 1) {
                            z44Var2.setText("");
                            b54Var.b(null, false);
                            if (a54Var != null) {
                                a54Var.O1();
                                a54Var.Q1(null);
                                a54Var.R1(true, true);
                            }
                            b54Var.f(false);
                            z44Var2.clearAnimation();
                            z44Var2.animate().translationX(0.0f).setInterpolator(a73.h).start();
                            b54Var.c(false);
                            break;
                        }
                        break;
                    default:
                        z44 z44Var3 = b54Var.d;
                        z44Var3.setText("");
                        b54Var.b(null, false);
                        a54 a54Var2 = b54Var.r;
                        if (a54Var2 != null) {
                            a54Var2.O1();
                            a54Var2.Q1(null);
                            a54Var2.R1(true, true);
                        }
                        b54Var.f(false);
                        z44Var3.clearAnimation();
                        z44Var3.animate().translationX(0.0f).setInterpolator(a73.h).start();
                        b54Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView, n6f.e(36, 36, 51));
        z44 z44Var2 = new z44(this, context, i);
        this.d = z44Var2;
        z44Var2.setTextSize(1, 16.0f);
        z44Var2.setHintTextColor(z ? n54Var.t(0.45f) : n54Var.x(p0c.vf));
        z44Var2.setTextColor(z ? n54Var.t(0.8f) : n54Var.x(p0c.A6));
        z44Var2.setBackgroundDrawable(null);
        z44Var2.setPadding(0, 0, 0, 0);
        z44Var2.setMaxLines(1);
        z44Var2.setLines(1);
        z44Var2.setSingleLine(true);
        z44Var2.setImeOptions(268435459);
        z44Var2.setHint(wi6.M0(2131745426, null));
        r1c.l(z44Var2, 30, p0c.vi, k0cVar);
        z44Var2.setCursorSize(bm.M(20.0f));
        z44Var2.setCursorWidth(1.5f);
        z44Var2.setTranslationY(bm.M(-2.0f));
        k9aVar.addView(z44Var2, n6f.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        z44Var2.addTextChangedListener(new d7(this, (byte) 20));
        if (n54Var.v0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = o40.e(context, R.drawable.gradient_right);
            n1c p = r1c.p(p0c.tf, p0c.uf);
            z44Var = z44Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            r1c.k(this, e, p.a, p.b, 4, 0.0f, k0cVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            k9aVar.addView(view3, n6f.e(18, -1, 3));
        } else {
            z44Var = z44Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i4 = p0c.c6;
        final byte b2 = 1;
        tx9 d0 = p0c.d0(p0c.u0(i4, k0cVar), 1, bm.M(15.0f));
        n1c M2 = r1c.M(i4);
        imageView2.setBackground(d0);
        r1c.j(imageView2, d0, null, M2, k0cVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: x44
            public final /* synthetic */ b54 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view32) {
                byte b22 = b2;
                b54 b54Var = this.b;
                switch (b22) {
                    case 0:
                        a54 a54Var = b54Var.r;
                        z44 z44Var22 = b54Var.d;
                        if (b54Var.c.k == 1) {
                            z44Var22.setText("");
                            b54Var.b(null, false);
                            if (a54Var != null) {
                                a54Var.O1();
                                a54Var.Q1(null);
                                a54Var.R1(true, true);
                            }
                            b54Var.f(false);
                            z44Var22.clearAnimation();
                            z44Var22.animate().translationX(0.0f).setInterpolator(a73.h).start();
                            b54Var.c(false);
                            break;
                        }
                        break;
                    default:
                        z44 z44Var3 = b54Var.d;
                        z44Var3.setText("");
                        b54Var.b(null, false);
                        a54 a54Var2 = b54Var.r;
                        if (a54Var2 != null) {
                            a54Var2.O1();
                            a54Var2.Q1(null);
                            a54Var2.R1(true, true);
                        }
                        b54Var.f(false);
                        z44Var3.clearAnimation();
                        z44Var3.animate().translationX(0.0f).setInterpolator(a73.h).start();
                        b54Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, n6f.e(36, 36, 53));
        if (i != 1 || (n54Var.d2 && znc.h(znc.t0).p())) {
            a54 a54Var = new a54(this, context, i == 0 ? i2 : 0, n54Var.a2, i);
            this.r = a54Var;
            a54Var.E3 = z;
            a54Var.setDontOccupyWidth(bm.M(f) + ((int) z44Var.getPaint().measureText(((Object) z44Var.getHint()) + "")));
            if (n54Var.v0) {
                r1c.i(a54Var, r1c.p(p0c.tf, p0c.uf), k0cVar);
            }
            final byte b3 = 0;
            a54Var.setOnScrollIntoOccupiedWidth(new cqc(this) { // from class: y44
                public final /* synthetic */ b54 b;

                {
                    this.b = this;
                }

                @Override // cqc
                public final void a(Object obj) {
                    byte b4 = b3;
                    b54 b54Var = this.b;
                    switch (b4) {
                        case 0:
                            Integer num = (Integer) obj;
                            b54Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            b54Var.c(num.intValue() > 0);
                            b54Var.g(false);
                            break;
                        default:
                            keb kebVar = (keb) obj;
                            n54 n54Var2 = b54Var.H;
                            a54 a54Var2 = b54Var.r;
                            if (kebVar != null) {
                                if (a54Var2.getSelectedCategory() != kebVar) {
                                    b54Var.b(kebVar.a, false);
                                    a54Var2.Q1(kebVar);
                                    break;
                                } else {
                                    b54Var.b(null, false);
                                    a54Var2.Q1(null);
                                    break;
                                }
                            } else {
                                b54Var.c(false);
                                a54Var2.Q1(null);
                                n54Var2.p0.d.setText("");
                                n54Var2.j0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            final byte b4 = 1;
            a54Var.setOnTouchListener(new j44(this, b4));
            a54Var.setOnCategoryClick(new cqc(this) { // from class: y44
                public final /* synthetic */ b54 b;

                {
                    this.b = this;
                }

                @Override // cqc
                public final void a(Object obj) {
                    byte b42 = b4;
                    b54 b54Var = this.b;
                    switch (b42) {
                        case 0:
                            Integer num = (Integer) obj;
                            b54Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            b54Var.c(num.intValue() > 0);
                            b54Var.g(false);
                            break;
                        default:
                            keb kebVar = (keb) obj;
                            n54 n54Var2 = b54Var.H;
                            a54 a54Var2 = b54Var.r;
                            if (kebVar != null) {
                                if (a54Var2.getSelectedCategory() != kebVar) {
                                    b54Var.b(kebVar.a, false);
                                    a54Var2.Q1(kebVar);
                                    break;
                                } else {
                                    b54Var.b(null, false);
                                    a54Var2.Q1(null);
                                    break;
                                }
                            } else {
                                b54Var.c(false);
                                a54Var2.Q1(null);
                                n54Var2.p0.d.setText("");
                                n54Var2.j0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            frameLayout.addView(a54Var, n6f.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void a() {
        bm.x1(this.d);
    }

    public final void b(String str, boolean z) {
        n54 n54Var = this.H;
        byte b = this.b;
        if (b != 0) {
            if (b == 1) {
                n54Var.T.E(str, z);
                return;
            } else {
                if (b == 2) {
                    n54Var.k0.G(str, z);
                    return;
                }
                return;
            }
        }
        i54 i54Var = n54Var.A0;
        h54 h54Var = i54Var.P;
        n54 n54Var2 = i54Var.R;
        a34 a34Var = n54Var2.H0;
        w24 w24Var = n54Var2.E0;
        if (i54Var.M != 0) {
            ConnectionsManager.getInstance(n54Var2.d1).cancelRequest(i54Var.M, true);
            i54Var.M = 0;
        }
        if (TextUtils.isEmpty(str)) {
            i54Var.O = null;
            i54Var.F.clear();
            i54Var.I.clear();
            i54Var.L = new ArrayList();
            gi9 adapter = w24Var.getAdapter();
            f54 f54Var = n54Var2.z0;
            if (adapter != f54Var) {
                w24Var.setAdapter(f54Var);
            }
            i54Var.d = 0L;
            n54Var2.a.a(false, true);
            i54Var.f();
            a34Var.d(false);
        } else {
            i54Var.O = str.toLowerCase();
            a34Var.d(true);
        }
        bm.r(h54Var);
        bm.h3(h54Var, 300L);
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
        ofFloat.addUpdateListener(new a02(this, (byte) 27));
        this.E.setDuration(120L);
        this.E.setInterpolator(a73.h);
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
        nz3 nz3Var = this.F;
        if (!z) {
            if (nz3Var != null) {
                bm.r(nz3Var);
                this.F = null;
            }
            bm.T3(this.h, false, true);
            return;
        }
        if (nz3Var == null) {
            nz3 nz3Var2 = new nz3((Object) this, (byte) 7);
            this.F = nz3Var2;
            bm.h3(nz3Var2, 340L);
        }
    }

    public final void g(boolean z) {
        boolean z2 = this.G;
        z44 z44Var = this.d;
        a54 a54Var = this.r;
        if (!z2 || ((z44Var.length() == 0 && (a54Var == null || a54Var.getSelectedCategory() == null)) || z)) {
            this.c.b((z44Var.length() > 0 || (a54Var != null && a54Var.w3 > 0.5f && (a54Var.r3 || a54Var.getSelectedCategory() != null))) ? 1 : 0);
            this.G = false;
        }
    }

    @Override // h0c
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.H.x(p0c.vi));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            View view = this.e;
            view.setAlpha(f);
            view.setVisibility(f > 0.0f ? 0 : 4);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
