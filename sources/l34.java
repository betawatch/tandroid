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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class l34 extends FrameLayout implements vsb, z94 {
    public ValueAnimator E;
    public px3 F;
    public boolean G;
    public final /* synthetic */ x34 H;
    public final qm0 a;
    public final byte b;
    public final x0a c;
    public final j34 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final k34 r;
    public final rt s;
    public final View w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public l34(x34 x34Var, Context context, int i) {
        super(context);
        j34 j34Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        this.H = x34Var;
        this.a = new qm0(0, this, q53.g, 200L, false);
        final byte b = 0;
        this.y = false;
        ztb ztbVar = aub.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i3 = ctb.Cf;
        ysb ysbVar = x34Var.a2;
        boolean z = x34Var.j2;
        aub.h(i3, ysbVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, gl.f1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (x34Var.v0) {
            aub.h(ctb.zf, ysbVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, x34Var.c1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        frameLayout.setBackground(ctb.b0(gl.M(18.0f), z ? x34Var.t(0.06f) : x34Var.y(ctb.Af)));
        frameLayout.setClipToOutline(true);
        float M = gl.M(18.0f);
        xi xiVar = bnc.a;
        frameLayout.setOutlineProvider(new zmc(0, M));
        if (i == 2) {
            addView(frameLayout, uxe.d(-1, 36.0f, nr7.D1, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, uxe.d(-1, 36.0f, nr7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        rt rtVar = new rt((byte) 13, context, (Object) this);
        this.s = rtVar;
        frameLayout.addView(rtVar, uxe.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        x0a x0aVar = new x0a();
        this.c = x0aVar;
        x0aVar.c(0, false, false);
        x0aVar.a(z ? x34Var.t(0.4f) : x34Var.y(ctb.Bf));
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(x0aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: h34
            public final /* synthetic */ l34 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                l34 l34Var = this.b;
                switch (b2) {
                    case 0:
                        k34 k34Var = l34Var.r;
                        j34 j34Var2 = l34Var.d;
                        if (l34Var.c.k == 1) {
                            j34Var2.setText("");
                            l34Var.b(null, false);
                            if (k34Var != null) {
                                k34Var.M1();
                                k34Var.O1(null);
                                k34Var.P1(true, true);
                            }
                            l34Var.f(false);
                            j34Var2.clearAnimation();
                            j34Var2.animate().translationX(0.0f).setInterpolator(q53.h).start();
                            l34Var.c(false);
                            break;
                        }
                        break;
                    default:
                        j34 j34Var3 = l34Var.d;
                        j34Var3.setText("");
                        l34Var.b(null, false);
                        k34 k34Var2 = l34Var.r;
                        if (k34Var2 != null) {
                            k34Var2.M1();
                            k34Var2.O1(null);
                            k34Var2.P1(true, true);
                        }
                        l34Var.f(false);
                        j34Var3.clearAnimation();
                        j34Var3.animate().translationX(0.0f).setInterpolator(q53.h).start();
                        l34Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView, uxe.e(36, 36, 51));
        j34 j34Var2 = new j34(this, context, i);
        this.d = j34Var2;
        j34Var2.setTextSize(1, 16.0f);
        j34Var2.setHintTextColor(z ? x34Var.t(0.45f) : x34Var.y(ctb.Bf));
        j34Var2.setTextColor(z ? x34Var.t(0.8f) : x34Var.y(ctb.G6));
        j34Var2.setBackgroundDrawable(null);
        j34Var2.setPadding(0, 0, 0, 0);
        j34Var2.setMaxLines(1);
        j34Var2.setLines(1);
        j34Var2.setSingleLine(true);
        j34Var2.setImeOptions(268435459);
        j34Var2.setHint(ve6.M0(2131745556, null));
        aub.l(j34Var2, 30, ctb.Di, ysbVar);
        j34Var2.setCursorSize(gl.M(20.0f));
        j34Var2.setCursorWidth(1.5f);
        j34Var2.setTranslationY(gl.M(-2.0f));
        rtVar.addView(j34Var2, uxe.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        j34Var2.addTextChangedListener(new b7(this, (byte) 21));
        if (x34Var.v0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = m00.e(context, R.drawable.gradient_right);
            wtb p = aub.p(ctb.zf, ctb.Af);
            j34Var = j34Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            aub.k(this, e, p.a, p.b, 4, 0.0f, ysbVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            rtVar.addView(view3, uxe.e(18, -1, 3));
        } else {
            j34Var = j34Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i4 = ctb.i6;
        final byte b2 = 1;
        rf0 f0 = ctb.f0(ctb.v0(i4, ysbVar), 1, gl.M(15.0f));
        wtb M2 = aub.M(i4);
        imageView2.setBackground(f0);
        aub.j(imageView2, f0, null, M2, ysbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: h34
            public final /* synthetic */ l34 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view32) {
                byte b22 = b2;
                l34 l34Var = this.b;
                switch (b22) {
                    case 0:
                        k34 k34Var = l34Var.r;
                        j34 j34Var22 = l34Var.d;
                        if (l34Var.c.k == 1) {
                            j34Var22.setText("");
                            l34Var.b(null, false);
                            if (k34Var != null) {
                                k34Var.M1();
                                k34Var.O1(null);
                                k34Var.P1(true, true);
                            }
                            l34Var.f(false);
                            j34Var22.clearAnimation();
                            j34Var22.animate().translationX(0.0f).setInterpolator(q53.h).start();
                            l34Var.c(false);
                            break;
                        }
                        break;
                    default:
                        j34 j34Var3 = l34Var.d;
                        j34Var3.setText("");
                        l34Var.b(null, false);
                        k34 k34Var2 = l34Var.r;
                        if (k34Var2 != null) {
                            k34Var2.M1();
                            k34Var2.O1(null);
                            k34Var2.P1(true, true);
                        }
                        l34Var.f(false);
                        j34Var3.clearAnimation();
                        j34Var3.animate().translationX(0.0f).setInterpolator(q53.h).start();
                        l34Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, uxe.e(36, 36, 53));
        if (i != 1 || (x34Var.d2 && bgc.h(bgc.t0).p())) {
            k34 k34Var = new k34(this, context, i == 0 ? i2 : 0, x34Var.a2, i);
            this.r = k34Var;
            k34Var.E3 = z;
            k34Var.setDontOccupyWidth(gl.M(f) + ((int) j34Var.getPaint().measureText(((Object) j34Var.getHint()) + "")));
            if (x34Var.v0) {
                aub.i(k34Var, aub.p(ctb.zf, ctb.Af), ysbVar);
            }
            final byte b3 = 0;
            k34Var.setOnScrollIntoOccupiedWidth(new shc(this) { // from class: i34
                public final /* synthetic */ l34 b;

                {
                    this.b = this;
                }

                @Override // shc
                public final void a(Object obj) {
                    byte b4 = b3;
                    l34 l34Var = this.b;
                    switch (b4) {
                        case 0:
                            Integer num = (Integer) obj;
                            l34Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            l34Var.c(num.intValue() > 0);
                            l34Var.g(false);
                            break;
                        default:
                            q7b q7bVar = (q7b) obj;
                            x34 x34Var2 = l34Var.H;
                            k34 k34Var2 = l34Var.r;
                            if (q7bVar != null) {
                                if (k34Var2.getSelectedCategory() != q7bVar) {
                                    l34Var.b(q7bVar.a, false);
                                    k34Var2.O1(q7bVar);
                                    break;
                                } else {
                                    l34Var.b(null, false);
                                    k34Var2.O1(null);
                                    break;
                                }
                            } else {
                                l34Var.c(false);
                                k34Var2.O1(null);
                                x34Var2.p0.d.setText("");
                                x34Var2.j0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            final byte b4 = 1;
            k34Var.setOnTouchListener(new t24(this, b4));
            k34Var.setOnCategoryClick(new shc(this) { // from class: i34
                public final /* synthetic */ l34 b;

                {
                    this.b = this;
                }

                @Override // shc
                public final void a(Object obj) {
                    byte b42 = b4;
                    l34 l34Var = this.b;
                    switch (b42) {
                        case 0:
                            Integer num = (Integer) obj;
                            l34Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            l34Var.c(num.intValue() > 0);
                            l34Var.g(false);
                            break;
                        default:
                            q7b q7bVar = (q7b) obj;
                            x34 x34Var2 = l34Var.H;
                            k34 k34Var2 = l34Var.r;
                            if (q7bVar != null) {
                                if (k34Var2.getSelectedCategory() != q7bVar) {
                                    l34Var.b(q7bVar.a, false);
                                    k34Var2.O1(q7bVar);
                                    break;
                                } else {
                                    l34Var.b(null, false);
                                    k34Var2.O1(null);
                                    break;
                                }
                            } else {
                                l34Var.c(false);
                                k34Var2.O1(null);
                                x34Var2.p0.d.setText("");
                                x34Var2.j0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            frameLayout.addView(k34Var, uxe.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void a() {
        gl.u1(this.d);
    }

    public final void b(String str, boolean z) {
        x34 x34Var = this.H;
        byte b = this.b;
        if (b != 0) {
            if (b == 1) {
                x34Var.T.E(str, z);
                return;
            } else {
                if (b == 2) {
                    x34Var.k0.G(str, z);
                    return;
                }
                return;
            }
        }
        s34 s34Var = x34Var.A0;
        r34 r34Var = s34Var.P;
        x34 x34Var2 = s34Var.R;
        j14 j14Var = x34Var2.H0;
        f14 f14Var = x34Var2.E0;
        if (s34Var.M != 0) {
            ConnectionsManager.getInstance(x34Var2.d1).cancelRequest(s34Var.M, true);
            s34Var.M = 0;
        }
        if (TextUtils.isEmpty(str)) {
            s34Var.O = null;
            s34Var.F.clear();
            s34Var.I.clear();
            s34Var.L = new ArrayList();
            bc9 adapter = f14Var.getAdapter();
            p34 p34Var = x34Var2.z0;
            if (adapter != p34Var) {
                f14Var.setAdapter(p34Var);
            }
            s34Var.d = 0L;
            x34Var2.a.a(false, true);
            s34Var.f();
            j14Var.d(false);
        } else {
            s34Var.O = str.toLowerCase();
            j14Var.d(true);
        }
        gl.r(r34Var);
        gl.e3(r34Var, 300L);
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
        ofFloat.addUpdateListener(new ts1(this, (byte) 28));
        this.E.setDuration(120L);
        this.E.setInterpolator(q53.h);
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
        px3 px3Var = this.F;
        if (!z) {
            if (px3Var != null) {
                gl.r(px3Var);
                this.F = null;
            }
            gl.Q3(this.h, false, true);
            return;
        }
        if (px3Var == null) {
            px3 px3Var2 = new px3((Object) this, (byte) 8);
            this.F = px3Var2;
            gl.e3(px3Var2, 340L);
        }
    }

    public final void g(boolean z) {
        boolean z2 = this.G;
        j34 j34Var = this.d;
        k34 k34Var = this.r;
        if (!z2 || ((j34Var.length() == 0 && (k34Var == null || k34Var.getSelectedCategory() == null)) || z)) {
            this.c.b((j34Var.length() > 0 || (k34Var != null && k34Var.w3 > 0.5f && (k34Var.r3 || k34Var.getSelectedCategory() != null))) ? 1 : 0);
            this.G = false;
        }
    }

    @Override // vsb
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.H.y(ctb.Di));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        if (i == 0) {
            View view = this.e;
            view.setAlpha(f);
            view.setVisibility(f > 0.0f ? 0 : 4);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // z94
    public final void D(float f, int i) {
    }
}
