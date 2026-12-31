// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.Date;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b7a extends ah0 implements tue {
    public final ImageView H;
    public boolean I;
    public final ImageView J;
    public boolean K;
    public s8d L;
    public iqb M;
    public djc N;
    public final k49 O;
    public int P;
    public final boolean[] s;
    public final xg2 w;
    public final ImageView x;
    public boolean y;

    public b7a(Context context, boolean z, boolean z2, wue wueVar, boolean z3) {
        super(context, wueVar);
        this.s = new boolean[1];
        this.K = true;
        this.O = new k49(this);
        this.d.setTypeface(pm.o());
        this.f.setVisibility(8);
        if (z2) {
            xg2 xg2Var = new xg2(21, wueVar, context);
            this.w = xg2Var;
            xg2Var.b(ave.v5, ave.b5, ave.e7);
            xg2Var.setDrawUnchecked(false);
            xg2Var.setDrawBackgroundAsArc(3);
            boolean z4 = rf6.a0;
            addView(xg2Var, g2i.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 40.0f, 33.0f, z4 ? 39.0f : 0.0f, 0.0f));
            d();
        } else if (z) {
            xg2 xg2Var2 = new xg2(21, wueVar, context);
            this.w = xg2Var2;
            if (z3) {
                xg2Var2.b(ave.c7, ave.d7, ave.w5);
            } else {
                xg2Var2.b(ave.v5, ave.d7, ave.w5);
            }
            xg2Var2.setDrawUnchecked(true);
            xg2Var2.setDrawBackgroundAsArc(10);
            addView(xg2Var2);
            xg2Var2.a(false, false);
            xg2Var2.setLayoutParams(g2i.d(24, 24.0f, (rf6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
            d();
        } else {
            this.w = null;
        }
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int i = ave.ld;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.s(imageView, i, wueVar, mode);
        addView(imageView, g2i.d(32, 32.0f, (rf6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.menu_phone);
        int i2 = ave.xi;
        bwe.s(imageView2, i2, wueVar, mode);
        boolean z5 = rf6.a0;
        addView(imageView2, g2i.d(32, 32.0f, (z5 ? 3 : 5) | 16, z5 ? 52.0f : 12.0f, 0.0f, z5 ? 12.0f : 52.0f, 0.0f));
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_videocall);
        bwe.s(imageView3, i2, wueVar, mode);
        addView(imageView3, g2i.d(32, 32.0f, (rf6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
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

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.t9));
    }

    @Override // ah0
    public final boolean b() {
        xg2 xg2Var = this.w;
        return xg2Var != null && xg2Var.getDrawUnchecked();
    }

    @Override // ah0
    public final void c(boolean z, boolean z2) {
        xg2 xg2Var = this.w;
        if (xg2Var == null || xg2Var.getVisibility() != 0) {
            return;
        }
        xg2Var.a(z, z2);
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
        alpha.withEndAction((z && this.y) ? null : new Runnable(this) { // from class: z6a
            public final /* synthetic */ b7a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b = r2;
                b7a b7aVar = this.b;
                switch (b) {
                    case 0:
                        b7aVar.H.setVisibility(8);
                        break;
                    default:
                        b7aVar.J.setVisibility(8);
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
            runnable = new Runnable(this) { // from class: z6a
                public final /* synthetic */ b7a b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    b7a b7aVar = this.b;
                    switch (b2) {
                        case 0:
                            b7aVar.H.setVisibility(8);
                            break;
                        default:
                            b7aVar.J.setVisibility(8);
                            break;
                    }
                }
            };
        }
        alpha2.withEndAction(runnable).start();
    }

    public djc getBoost() {
        return this.N;
    }

    public iqb getChat() {
        return this.M;
    }

    public s8d getUser() {
        return this.L;
    }

    public final void h(int i, iqb iqbVar) {
        String M0;
        this.x.setVisibility(8);
        this.M = iqbVar;
        this.L = null;
        nd0 nd0Var = this.b;
        nd0Var.o(iqbVar);
        int M = pm.M(gd2.c0(iqbVar) ? 12.0f : 20.0f);
        wf0 wf0Var = this.c;
        wf0Var.setRoundRadius(M);
        wf0Var.g(iqbVar, nd0Var);
        String str = iqbVar.title;
        yg0 yg0Var = this.d;
        yg0Var.k(str);
        yg0Var.i(null);
        if (i <= 0) {
            i = iqbVar.participants_count;
        }
        boolean V = gd2.V(iqbVar);
        if (i >= 1) {
            M0 = rf6.G(i, V ? "Subscribers" : "Members", new Object[0]);
        } else {
            M0 = rf6.M0(V ? 2131751313 : 2131754872, null);
        }
        setSubtitle(M0);
        bwe.W(this.e, ave.l5, this.a);
        i(false, i > 200 ? 0.3f : 1.0f);
    }

    public final void i(boolean z, float f) {
        xg2 xg2Var = this.w;
        if (xg2Var != null) {
            if (!z) {
                xg2Var.animate().cancel();
                xg2Var.setAlpha(f);
            } else if (Math.abs(xg2Var.getAlpha() - f) > 0.1d) {
                xg2Var.animate().cancel();
                xg2Var.animate().alpha(f).start();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((cn) this.O.b).a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((cn) this.O.b).b();
    }

    public void setBoost(djc djcVar) {
        this.x.setVisibility(8);
        this.N = djcVar;
        iqb O0 = gg7.w1(zhf.w0).O0(Long.valueOf(-nth.n(djcVar.peer)));
        this.M = O0;
        nd0 nd0Var = this.b;
        nd0Var.o(O0);
        int M = pm.M(20.0f);
        wf0 wf0Var = this.c;
        wf0Var.setRoundRadius(M);
        wf0Var.g(this.M, nd0Var);
        String str = this.M.title;
        yg0 yg0Var = this.d;
        yg0Var.k(str);
        int i = ave.l5;
        wue wueVar = this.a;
        kpa kpaVar = this.e;
        bwe.W(kpaVar, i, wueVar);
        setSubtitle(rf6.a0(null, null, 2131753616, rf6.D0().n0().format(new Date(djcVar.expires * 1000))));
        int i2 = djcVar.cooldown_until_date;
        if (i2 <= 0) {
            yg0Var.setAlpha(1.0f);
            kpaVar.setAlpha(1.0f);
            i(false, 1.0f);
        } else {
            setSubtitle(rf6.a0(null, null, 2131753549, f((i2 * 1000) - System.currentTimeMillis())));
            yg0Var.setAlpha(0.65f);
            kpaVar.setAlpha(0.65f);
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

    public void setUser(s8d s8dVar) {
        this.x.setVisibility(8);
        this.L = s8dVar;
        this.M = null;
        nd0 nd0Var = this.b;
        nd0Var.p(s8dVar);
        int M = pm.M(20.0f);
        wf0 wf0Var = this.c;
        wf0Var.setRoundRadius(M);
        wf0Var.g(s8dVar, nd0Var);
        String r = iif.r(s8dVar);
        yg0 yg0Var = this.d;
        yg0Var.k(r);
        boolean[] zArr = this.s;
        zArr[0] = false;
        if (iif.v(s8dVar)) {
            int i = s8dVar.bot_active_users;
            if (i > 0) {
                setSubtitle(rf6.H(',', "BotUsers", i));
            } else {
                setSubtitle(rf6.M0(2131753111, null));
            }
        } else {
            setSubtitle(rf6.d0(zhf.w0, s8dVar, zArr, null));
        }
        bwe.W(this.e, zArr[0] ? ave.h5 : ave.l5, this.a);
        xg2 xg2Var = this.w;
        if (xg2Var != null) {
            xg2Var.setAlpha(1.0f);
        }
        int v0 = ave.v0(null, ave.t9, false);
        this.P = v0;
        yg0Var.i(this.O.y0(s8dVar, v0, false));
    }

    @Override // tue
    public final void updateColors() {
        k49 k49Var;
        yg0 yg0Var;
        int v0;
        try {
            if (this.L == null || (k49Var = this.O) == null || (yg0Var = this.d) == null || (v0 = ave.v0(null, ave.t9, false)) == this.P) {
                return;
            }
            this.P = v0;
            k49Var.y0(this.L, v0, false);
            yg0Var.invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
