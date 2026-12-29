// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.Date;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bda extends gh0 implements rle {
    public final ImageView H;
    public boolean I;
    public final ImageView J;
    public boolean K;
    public k2d L;
    public bxb M;
    public fjc N;
    public final wbb O;
    public int P;
    public final boolean[] s;
    public final ki2 w;
    public final ImageView x;
    public boolean y;

    public bda(Context context, boolean z, boolean z2, ule uleVar, boolean z3) {
        super(context, uleVar);
        this.s = new boolean[1];
        this.K = true;
        this.O = new wbb(this);
        this.d.setTypeface(nm.o());
        this.f.setVisibility(8);
        if (z2) {
            ki2 ki2Var = new ki2(21, uleVar, context);
            this.w = ki2Var;
            ki2Var.b(yle.v5, yle.b5, yle.e7);
            ki2Var.setDrawUnchecked(false);
            ki2Var.setDrawBackgroundAsArc(3);
            boolean z4 = fj6.a0;
            addView(ki2Var, euh.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 40.0f, 33.0f, z4 ? 39.0f : 0.0f, 0.0f));
            d();
        } else if (z) {
            ki2 ki2Var2 = new ki2(21, uleVar, context);
            this.w = ki2Var2;
            if (z3) {
                ki2Var2.b(yle.c7, yle.d7, yle.w5);
            } else {
                ki2Var2.b(yle.v5, yle.d7, yle.w5);
            }
            ki2Var2.setDrawUnchecked(true);
            ki2Var2.setDrawBackgroundAsArc(10);
            addView(ki2Var2);
            ki2Var2.a(false, false);
            ki2Var2.setLayoutParams(euh.d(24, 24.0f, (fj6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
            d();
        } else {
            this.w = null;
        }
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int i = yle.ld;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ane.s(imageView, i, uleVar, mode);
        addView(imageView, euh.d(32, 32.0f, (fj6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.menu_phone);
        int i2 = yle.xi;
        ane.s(imageView2, i2, uleVar, mode);
        boolean z5 = fj6.a0;
        addView(imageView2, euh.d(32, 32.0f, (z5 ? 3 : 5) | 16, z5 ? 52.0f : 12.0f, 0.0f, z5 ? 12.0f : 52.0f, 0.0f));
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_videocall);
        ane.s(imageView3, i2, uleVar, mode);
        addView(imageView3, euh.d(32, 32.0f, (fj6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        imageView3.setVisibility(8);
    }

    public static String f(long j) {
        long j2 = j / 3600000;
        long j3 = j % 3600000;
        long j4 = j3 / 60000;
        long j5 = (j3 % 60000) / 1000;
        StringBuilder sb = new StringBuilder();
        if (j2 > 0) {
            sb.append(String.format("%02d", Long.valueOf(j2)));
            sb.append(":");
        }
        sb.append(String.format("%02d", Long.valueOf(j4)));
        sb.append(":");
        sb.append(String.format("%02d", Long.valueOf(j5)));
        return sb.toString();
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.t9));
    }

    @Override // gh0
    public final boolean b() {
        ki2 ki2Var = this.w;
        return ki2Var != null && ki2Var.getDrawUnchecked();
    }

    @Override // gh0
    public final void c(boolean z, boolean z2) {
        ki2 ki2Var = this.w;
        if (ki2Var == null || ki2Var.getVisibility() != 0) {
            return;
        }
        ki2Var.a(z, z2);
    }

    public final void g(boolean z, boolean z2) {
        if (this.K == z) {
            return;
        }
        this.K = z;
        float f = 0.0f;
        ImageView imageView = this.H;
        ImageView imageView2 = this.J;
        if (!z2) {
            imageView.animate().cancel();
            imageView.setAlpha((z && this.y) ? 1.0f : 0.0f);
            imageView.setVisibility((z && this.y) ? 0 : 8);
            imageView2.animate().cancel();
            if (z && this.I) {
                f = 1.0f;
            }
            imageView2.setAlpha(f);
            imageView2.setVisibility((z && this.I) ? (byte) 0 : (byte) 8);
            return;
        }
        imageView.setVisibility(0);
        ViewPropertyAnimator alpha = imageView.animate().alpha((z && this.y) ? 1.0f : 0.0f);
        Runnable runnable = null;
        alpha.withEndAction((z && this.y) ? null : new Runnable(this) { // from class: zca
            public final /* synthetic */ bda b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b = r2;
                bda bdaVar = this.b;
                switch (b) {
                    case 0:
                        bdaVar.H.setVisibility(8);
                        break;
                    default:
                        bdaVar.J.setVisibility(8);
                        break;
                }
            }
        }).start();
        imageView2.setVisibility(0);
        ViewPropertyAnimator animate = imageView2.animate();
        if (z && this.I) {
            f = 1.0f;
        }
        ViewPropertyAnimator alpha2 = animate.alpha(f);
        if (!z || !this.I) {
            final byte b = 1;
            runnable = new Runnable(this) { // from class: zca
                public final /* synthetic */ bda b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    bda bdaVar = this.b;
                    switch (b2) {
                        case 0:
                            bdaVar.H.setVisibility(8);
                            break;
                        default:
                            bdaVar.J.setVisibility(8);
                            break;
                    }
                }
            };
        }
        alpha2.withEndAction(runnable).start();
    }

    public fjc getBoost() {
        return this.N;
    }

    public bxb getChat() {
        return this.M;
    }

    public k2d getUser() {
        return this.L;
    }

    public final void h(int i, bxb bxbVar) {
        String M0;
        this.x.setVisibility(8);
        this.M = bxbVar;
        this.L = null;
        sd0 sd0Var = this.b;
        sd0Var.o(bxbVar);
        int M = nm.M(qe2.c0(bxbVar) ? 12.0f : 20.0f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(bxbVar, sd0Var);
        String str = bxbVar.title;
        eh0 eh0Var = this.d;
        eh0Var.k(str);
        eh0Var.i(null);
        if (i <= 0) {
            i = bxbVar.participants_count;
        }
        boolean V = qe2.V(bxbVar);
        if (i >= 1) {
            M0 = fj6.G(i, V ? "Subscribers" : "Members", new Object[0]);
        } else {
            M0 = fj6.M0(V ? 2131751313 : 2131754872, null);
        }
        setSubtitle(M0);
        ane.W(this.e, yle.l5, this.a);
        i(false, i > 200 ? 0.3f : 1.0f);
    }

    public final void i(boolean z, float f) {
        ki2 ki2Var = this.w;
        if (ki2Var != null) {
            if (!z) {
                ki2Var.animate().cancel();
                ki2Var.setAlpha(f);
            } else if (Math.abs(ki2Var.getAlpha() - f) > 0.1d) {
                ki2Var.animate().cancel();
                ki2Var.animate().alpha(f).start();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O.a.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O.a.b();
    }

    public void setBoost(fjc fjcVar) {
        this.x.setVisibility(8);
        this.N = fjcVar;
        bxb O0 = mk7.w1(t9f.w0).O0(Long.valueOf(-gj3.n(fjcVar.peer)));
        this.M = O0;
        sd0 sd0Var = this.b;
        sd0Var.o(O0);
        int M = nm.M(20.0f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(this.M, sd0Var);
        String str = this.M.title;
        eh0 eh0Var = this.d;
        eh0Var.k(str);
        int i = yle.l5;
        ule uleVar = this.a;
        bwa bwaVar = this.e;
        ane.W(bwaVar, i, uleVar);
        setSubtitle(fj6.a0(null, null, 2131753616, fj6.D0().n0().format(new Date(fjcVar.expires * 1000))));
        int i2 = fjcVar.cooldown_until_date;
        if (i2 <= 0) {
            eh0Var.setAlpha(1.0f);
            bwaVar.setAlpha(1.0f);
            i(false, 1.0f);
        } else {
            setSubtitle(fj6.a0(null, null, 2131753549, f((i2 * 1000) - System.currentTimeMillis())));
            eh0Var.setAlpha(0.65f);
            bwaVar.setAlpha(0.65f);
            i(false, 0.3f);
        }
    }

    public void setOptions(View.OnClickListener onClickListener) {
        ImageView imageView = this.x;
        if (onClickListener == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void setUser(k2d k2dVar) {
        this.x.setVisibility(8);
        this.L = k2dVar;
        this.M = null;
        sd0 sd0Var = this.b;
        sd0Var.p(k2dVar);
        int M = nm.M(20.0f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(k2dVar, sd0Var);
        String r = faf.r(k2dVar);
        eh0 eh0Var = this.d;
        eh0Var.k(r);
        boolean[] zArr = this.s;
        zArr[0] = false;
        if (faf.v(k2dVar)) {
            int i = k2dVar.bot_active_users;
            if (i > 0) {
                setSubtitle(fj6.H(',', "BotUsers", i));
            } else {
                setSubtitle(fj6.M0(2131753111, null));
            }
        } else {
            setSubtitle(fj6.d0(t9f.w0, k2dVar, zArr, null));
        }
        ane.W(this.e, zArr[0] ? yle.h5 : yle.l5, this.a);
        ki2 ki2Var = this.w;
        if (ki2Var != null) {
            ki2Var.setAlpha(1.0f);
        }
        int v0 = yle.v0(null, yle.t9, false);
        this.P = v0;
        eh0Var.i(this.O.b(k2dVar, v0, false));
    }

    @Override // rle
    public final void updateColors() {
        wbb wbbVar;
        eh0 eh0Var;
        int v0;
        try {
            if (this.L == null || (wbbVar = this.O) == null || (eh0Var = this.d) == null || (v0 = yle.v0(null, yle.t9, false)) == this.P) {
                return;
            }
            this.P = v0;
            wbbVar.b(this.L, v0, false);
            eh0Var.invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
