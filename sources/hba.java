// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.Date;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hba extends gh0 implements tie {
    public final ImageView H;
    public boolean I;
    public final ImageView J;
    public boolean K;
    public qzc L;
    public tub M;
    public ngc N;
    public final dab O;
    public int P;
    public final boolean[] s;
    public final ji2 w;
    public final ImageView x;
    public boolean y;

    public hba(Context context, boolean z, boolean z2, wie wieVar, boolean z3) {
        super(context, wieVar);
        this.s = new boolean[1];
        this.K = true;
        this.O = new dab(this);
        this.d.setTypeface(nm.o());
        this.f.setVisibility(8);
        if (z2) {
            ji2 ji2Var = new ji2(21, wieVar, context);
            this.w = ji2Var;
            ji2Var.b(aje.v5, aje.b5, aje.e7);
            ji2Var.setDrawUnchecked(false);
            ji2Var.setDrawBackgroundAsArc(3);
            boolean z4 = ki6.a0;
            addView(ji2Var, nqh.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 40.0f, 33.0f, z4 ? 39.0f : 0.0f, 0.0f));
            d();
        } else if (z) {
            ji2 ji2Var2 = new ji2(21, wieVar, context);
            this.w = ji2Var2;
            if (z3) {
                ji2Var2.b(aje.c7, aje.d7, aje.w5);
            } else {
                ji2Var2.b(aje.v5, aje.d7, aje.w5);
            }
            ji2Var2.setDrawUnchecked(true);
            ji2Var2.setDrawBackgroundAsArc(10);
            addView(ji2Var2);
            ji2Var2.a(false, false);
            ji2Var2.setLayoutParams(nqh.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
            d();
        } else {
            this.w = null;
        }
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int i = aje.ld;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cke.s(imageView, i, wieVar, mode);
        addView(imageView, nqh.d(32, 32.0f, (ki6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.menu_phone);
        int i2 = aje.xi;
        cke.s(imageView2, i2, wieVar, mode);
        boolean z5 = ki6.a0;
        addView(imageView2, nqh.d(32, 32.0f, (z5 ? 3 : 5) | 16, z5 ? 52.0f : 12.0f, 0.0f, z5 ? 12.0f : 52.0f, 0.0f));
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_videocall);
        cke.s(imageView3, i2, wieVar, mode);
        addView(imageView3, nqh.d(32, 32.0f, (ki6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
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

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.t9));
    }

    @Override // gh0
    public final boolean b() {
        ji2 ji2Var = this.w;
        return ji2Var != null && ji2Var.getDrawUnchecked();
    }

    @Override // gh0
    public final void c(boolean z, boolean z2) {
        ji2 ji2Var = this.w;
        if (ji2Var == null || ji2Var.getVisibility() != 0) {
            return;
        }
        ji2Var.a(z, z2);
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
        alpha.withEndAction((z && this.y) ? null : new Runnable(this) { // from class: fba
            public final /* synthetic */ hba b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b = r2;
                hba hbaVar = this.b;
                switch (b) {
                    case 0:
                        hbaVar.H.setVisibility(8);
                        break;
                    default:
                        hbaVar.J.setVisibility(8);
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
            runnable = new Runnable(this) { // from class: fba
                public final /* synthetic */ hba b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    hba hbaVar = this.b;
                    switch (b2) {
                        case 0:
                            hbaVar.H.setVisibility(8);
                            break;
                        default:
                            hbaVar.J.setVisibility(8);
                            break;
                    }
                }
            };
        }
        alpha2.withEndAction(runnable).start();
    }

    public ngc getBoost() {
        return this.N;
    }

    public tub getChat() {
        return this.M;
    }

    public qzc getUser() {
        return this.L;
    }

    public final void h(int i, tub tubVar) {
        String M0;
        this.x.setVisibility(8);
        this.M = tubVar;
        this.L = null;
        sd0 sd0Var = this.b;
        sd0Var.o(tubVar);
        int M = nm.M(pe2.c0(tubVar) ? 12.0f : 20.0f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(tubVar, sd0Var);
        String str = tubVar.title;
        eh0 eh0Var = this.d;
        eh0Var.k(str);
        eh0Var.i(null);
        if (i <= 0) {
            i = tubVar.participants_count;
        }
        boolean V = pe2.V(tubVar);
        if (i >= 1) {
            M0 = ki6.G(i, V ? "Subscribers" : "Members", new Object[0]);
        } else {
            M0 = ki6.M0(V ? 2131751313 : 2131754872, null);
        }
        setSubtitle(M0);
        cke.W(this.e, aje.l5, this.a);
        i(false, i > 200 ? 0.3f : 1.0f);
    }

    public final void i(boolean z, float f) {
        ji2 ji2Var = this.w;
        if (ji2Var != null) {
            if (!z) {
                ji2Var.animate().cancel();
                ji2Var.setAlpha(f);
            } else if (Math.abs(ji2Var.getAlpha() - f) > 0.1d) {
                ji2Var.animate().cancel();
                ji2Var.animate().alpha(f).start();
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

    public void setBoost(ngc ngcVar) {
        this.x.setVisibility(8);
        this.N = ngcVar;
        tub O0 = gj7.w1(b6f.w0).O0(Long.valueOf(-fj3.n(ngcVar.peer)));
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
        int i = aje.l5;
        wie wieVar = this.a;
        hua huaVar = this.e;
        cke.W(huaVar, i, wieVar);
        setSubtitle(ki6.a0(null, null, 2131753616, ki6.D0().n0().format(new Date(ngcVar.expires * 1000))));
        int i2 = ngcVar.cooldown_until_date;
        if (i2 <= 0) {
            eh0Var.setAlpha(1.0f);
            huaVar.setAlpha(1.0f);
            i(false, 1.0f);
        } else {
            setSubtitle(ki6.a0(null, null, 2131753549, f((i2 * 1000) - System.currentTimeMillis())));
            eh0Var.setAlpha(0.65f);
            huaVar.setAlpha(0.65f);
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

    public void setUser(qzc qzcVar) {
        this.x.setVisibility(8);
        this.L = qzcVar;
        this.M = null;
        sd0 sd0Var = this.b;
        sd0Var.p(qzcVar);
        int M = nm.M(20.0f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(qzcVar, sd0Var);
        String r = n6f.r(qzcVar);
        eh0 eh0Var = this.d;
        eh0Var.k(r);
        boolean[] zArr = this.s;
        zArr[0] = false;
        if (n6f.v(qzcVar)) {
            int i = qzcVar.bot_active_users;
            if (i > 0) {
                setSubtitle(ki6.H(',', "BotUsers", i));
            } else {
                setSubtitle(ki6.M0(2131753111, null));
            }
        } else {
            setSubtitle(ki6.d0(b6f.w0, qzcVar, zArr, null));
        }
        cke.W(this.e, zArr[0] ? aje.h5 : aje.l5, this.a);
        ji2 ji2Var = this.w;
        if (ji2Var != null) {
            ji2Var.setAlpha(1.0f);
        }
        int v0 = aje.v0(null, aje.t9, false);
        this.P = v0;
        eh0Var.i(this.O.b(qzcVar, v0, false));
    }

    @Override // tie
    public final void updateColors() {
        dab dabVar;
        eh0 eh0Var;
        int v0;
        try {
            if (this.L == null || (dabVar = this.O) == null || (eh0Var = this.d) == null || (v0 = aje.v0(null, aje.t9, false)) == this.P) {
                return;
            }
            this.P = v0;
            dabVar.b(this.L, v0, false);
            eh0Var.invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
