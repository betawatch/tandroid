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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class c54 extends FrameLayout implements vxb, pb4 {
    public ValueAnimator E;
    public vy3 F;
    public boolean G;
    public final /* synthetic */ o54 H;
    public final on0 a;
    public final byte b;
    public final a5a c;
    public final a54 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final b54 r;
    public final m7a s;
    public final View w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c54(o54 o54Var, Context context, int i) {
        super(context);
        a54 a54Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        this.H = o54Var;
        this.a = new on0(0, this, f73.g, 200L, false);
        final byte b = 0;
        this.y = false;
        dzb dzbVar = ezb.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i3 = cyb.wf;
        yxb yxbVar = o54Var.a2;
        boolean z = o54Var.j2;
        ezb.h(i3, yxbVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, bm.h1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (o54Var.v0) {
            ezb.h(cyb.tf, yxbVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, o54Var.c1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        frameLayout.setBackground(cyb.Y(bm.M(18.0f), z ? o54Var.t(0.06f) : o54Var.y(cyb.uf)));
        frameLayout.setClipToOutline(true);
        float M = bm.M(18.0f);
        sj sjVar = hsc.a;
        frameLayout.setOutlineProvider(new fsc(0, M));
        if (i == 2) {
            addView(frameLayout, h3f.d(-1, 36.0f, rv7.D1, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, h3f.d(-1, 36.0f, rv7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        m7a m7aVar = new m7a((byte) 14, context, (Object) this);
        this.s = m7aVar;
        frameLayout.addView(m7aVar, h3f.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        a5a a5aVar = new a5a();
        this.c = a5aVar;
        a5aVar.c(0, false, false);
        a5aVar.a(z ? o54Var.t(0.4f) : o54Var.y(cyb.vf));
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(a5aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: y44
            public final /* synthetic */ c54 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                c54 c54Var = this.b;
                switch (b2) {
                    case 0:
                        b54 b54Var = c54Var.r;
                        a54 a54Var2 = c54Var.d;
                        if (c54Var.c.k == 1) {
                            a54Var2.setText("");
                            c54Var.b(null, false);
                            if (b54Var != null) {
                                b54Var.N1();
                                b54Var.P1(null);
                                b54Var.Q1(true, true);
                            }
                            c54Var.f(false);
                            a54Var2.clearAnimation();
                            a54Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            c54Var.c(false);
                            break;
                        }
                        break;
                    default:
                        a54 a54Var3 = c54Var.d;
                        a54Var3.setText("");
                        c54Var.b(null, false);
                        b54 b54Var2 = c54Var.r;
                        if (b54Var2 != null) {
                            b54Var2.N1();
                            b54Var2.P1(null);
                            b54Var2.Q1(true, true);
                        }
                        c54Var.f(false);
                        a54Var3.clearAnimation();
                        a54Var3.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        c54Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView, h3f.e(36, 36, 51));
        a54 a54Var2 = new a54(this, context, i);
        this.d = a54Var2;
        a54Var2.setTextSize(1, 16.0f);
        a54Var2.setHintTextColor(z ? o54Var.t(0.45f) : o54Var.y(cyb.vf));
        a54Var2.setTextColor(z ? o54Var.t(0.8f) : o54Var.y(cyb.A6));
        a54Var2.setBackgroundDrawable(null);
        a54Var2.setPadding(0, 0, 0, 0);
        a54Var2.setMaxLines(1);
        a54Var2.setLines(1);
        a54Var2.setSingleLine(true);
        a54Var2.setImeOptions(268435459);
        a54Var2.setHint(hi6.M0(2131745476, null));
        ezb.l(a54Var2, 30, cyb.vi, yxbVar);
        a54Var2.setCursorSize(bm.M(20.0f));
        a54Var2.setCursorWidth(1.5f);
        a54Var2.setTranslationY(bm.M(-2.0f));
        m7aVar.addView(a54Var2, h3f.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        a54Var2.addTextChangedListener(new d7(this, (byte) 20));
        if (o54Var.v0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = o40.e(context, R.drawable.gradient_right);
            azb p = ezb.p(cyb.tf, cyb.uf);
            a54Var = a54Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            ezb.k(this, e, p.a, p.b, 4, 0.0f, yxbVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            m7aVar.addView(view3, h3f.e(18, -1, 3));
        } else {
            a54Var = a54Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i4 = cyb.c6;
        final byte b2 = 1;
        wv9 c0 = cyb.c0(cyb.u0(i4, yxbVar), 1, bm.M(15.0f));
        azb M2 = ezb.M(i4);
        imageView2.setBackground(c0);
        ezb.j(imageView2, c0, null, M2, yxbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: y44
            public final /* synthetic */ c54 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view32) {
                byte b22 = b2;
                c54 c54Var = this.b;
                switch (b22) {
                    case 0:
                        b54 b54Var = c54Var.r;
                        a54 a54Var22 = c54Var.d;
                        if (c54Var.c.k == 1) {
                            a54Var22.setText("");
                            c54Var.b(null, false);
                            if (b54Var != null) {
                                b54Var.N1();
                                b54Var.P1(null);
                                b54Var.Q1(true, true);
                            }
                            c54Var.f(false);
                            a54Var22.clearAnimation();
                            a54Var22.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            c54Var.c(false);
                            break;
                        }
                        break;
                    default:
                        a54 a54Var3 = c54Var.d;
                        a54Var3.setText("");
                        c54Var.b(null, false);
                        b54 b54Var2 = c54Var.r;
                        if (b54Var2 != null) {
                            b54Var2.N1();
                            b54Var2.P1(null);
                            b54Var2.Q1(true, true);
                        }
                        c54Var.f(false);
                        a54Var3.clearAnimation();
                        a54Var3.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        c54Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, h3f.e(36, 36, 53));
        if (i != 1 || (o54Var.d2 && dlc.h(dlc.t0).p())) {
            b54 b54Var = new b54(this, context, i == 0 ? i2 : 0, o54Var.a2, i);
            this.r = b54Var;
            b54Var.F3 = z;
            b54Var.setDontOccupyWidth(bm.M(f) + ((int) a54Var.getPaint().measureText(((Object) a54Var.getHint()) + "")));
            if (o54Var.v0) {
                ezb.i(b54Var, ezb.p(cyb.tf, cyb.uf), yxbVar);
            }
            final byte b3 = 0;
            b54Var.setOnScrollIntoOccupiedWidth(new xmc(this) { // from class: z44
                public final /* synthetic */ c54 b;

                {
                    this.b = this;
                }

                @Override // xmc
                public final void a(Object obj) {
                    byte b4 = b3;
                    c54 c54Var = this.b;
                    switch (b4) {
                        case 0:
                            Integer num = (Integer) obj;
                            c54Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            c54Var.c(num.intValue() > 0);
                            c54Var.g(false);
                            break;
                        default:
                            ncb ncbVar = (ncb) obj;
                            o54 o54Var2 = c54Var.H;
                            b54 b54Var2 = c54Var.r;
                            if (ncbVar != null) {
                                if (b54Var2.getSelectedCategory() != ncbVar) {
                                    c54Var.b(ncbVar.a, false);
                                    b54Var2.P1(ncbVar);
                                    break;
                                } else {
                                    c54Var.b(null, false);
                                    b54Var2.P1(null);
                                    break;
                                }
                            } else {
                                c54Var.c(false);
                                b54Var2.P1(null);
                                o54Var2.p0.d.setText("");
                                o54Var2.j0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            final byte b4 = 1;
            b54Var.setOnTouchListener(new k44(this, b4));
            b54Var.setOnCategoryClick(new xmc(this) { // from class: z44
                public final /* synthetic */ c54 b;

                {
                    this.b = this;
                }

                @Override // xmc
                public final void a(Object obj) {
                    byte b42 = b4;
                    c54 c54Var = this.b;
                    switch (b42) {
                        case 0:
                            Integer num = (Integer) obj;
                            c54Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            c54Var.c(num.intValue() > 0);
                            c54Var.g(false);
                            break;
                        default:
                            ncb ncbVar = (ncb) obj;
                            o54 o54Var2 = c54Var.H;
                            b54 b54Var2 = c54Var.r;
                            if (ncbVar != null) {
                                if (b54Var2.getSelectedCategory() != ncbVar) {
                                    c54Var.b(ncbVar.a, false);
                                    b54Var2.P1(ncbVar);
                                    break;
                                } else {
                                    c54Var.b(null, false);
                                    b54Var2.P1(null);
                                    break;
                                }
                            } else {
                                c54Var.c(false);
                                b54Var2.P1(null);
                                o54Var2.p0.d.setText("");
                                o54Var2.j0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            frameLayout.addView(b54Var, h3f.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void a() {
        bm.w1(this.d);
    }

    public final void b(String str, boolean z) {
        o54 o54Var = this.H;
        byte b = this.b;
        if (b != 0) {
            if (b == 1) {
                o54Var.T.E(str, z);
                return;
            } else {
                if (b == 2) {
                    o54Var.k0.G(str, z);
                    return;
                }
                return;
            }
        }
        j54 j54Var = o54Var.A0;
        i54 i54Var = j54Var.P;
        o54 o54Var2 = j54Var.R;
        a34 a34Var = o54Var2.H0;
        w24 w24Var = o54Var2.E0;
        if (j54Var.M != 0) {
            ConnectionsManager.getInstance(o54Var2.d1).cancelRequest(j54Var.M, true);
            j54Var.M = 0;
        }
        if (TextUtils.isEmpty(str)) {
            j54Var.O = null;
            j54Var.F.clear();
            j54Var.I.clear();
            j54Var.L = new ArrayList();
            ig9 adapter = w24Var.getAdapter();
            g54 g54Var = o54Var2.z0;
            if (adapter != g54Var) {
                w24Var.setAdapter(g54Var);
            }
            j54Var.d = 0L;
            o54Var2.a.a(false, true);
            j54Var.f();
            a34Var.d(false);
        } else {
            j54Var.O = str.toLowerCase();
            a34Var.d(true);
        }
        bm.r(i54Var);
        bm.g3(i54Var, 300L);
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
        vy3 vy3Var = this.F;
        if (!z) {
            if (vy3Var != null) {
                bm.r(vy3Var);
                this.F = null;
            }
            bm.S3(this.h, false, true);
            return;
        }
        if (vy3Var == null) {
            vy3 vy3Var2 = new vy3((Object) this, (byte) 9);
            this.F = vy3Var2;
            bm.g3(vy3Var2, 340L);
        }
    }

    public final void g(boolean z) {
        boolean z2 = this.G;
        a54 a54Var = this.d;
        b54 b54Var = this.r;
        if (!z2 || ((a54Var.length() == 0 && (b54Var == null || b54Var.getSelectedCategory() == null)) || z)) {
            this.c.b((a54Var.length() > 0 || (b54Var != null && b54Var.x3 > 0.5f && (b54Var.s3 || b54Var.getSelectedCategory() != null))) ? 1 : 0);
            this.G = false;
        }
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        if (i == 0) {
            View view = this.e;
            view.setAlpha(f);
            view.setVisibility(f > 0.0f ? 0 : 4);
        }
    }

    @Override // vxb
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.H.y(cyb.vi));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // pb4
    public final void E(float f, int i) {
    }
}
