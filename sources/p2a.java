// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.Date;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p2a extends zg0 implements xue {
    public final ImageView H;
    public boolean I;
    public final ImageView J;
    public boolean K;
    public w8d L;
    public jlb M;
    public vhc N;
    public final u38 O;
    public int P;
    public final boolean[] s;
    public final cg2 w;
    public final ImageView x;
    public boolean y;

    public p2a(Context context, boolean z, boolean z2, ave aveVar, boolean z3) {
        super(context, aveVar);
        this.s = new boolean[1];
        this.K = true;
        this.O = new u38(this);
        this.d.setTypeface(pm.o());
        this.f.setVisibility(8);
        if (z2) {
            cg2 cg2Var = new cg2(21, aveVar, context);
            this.w = cg2Var;
            cg2Var.b(eve.v5, eve.b5, eve.e7);
            cg2Var.setDrawUnchecked(false);
            cg2Var.setDrawBackgroundAsArc(3);
            boolean z4 = md6.a0;
            addView(cg2Var, f2i.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 40.0f, 33.0f, z4 ? 39.0f : 0.0f, 0.0f));
            d();
        } else if (z) {
            cg2 cg2Var2 = new cg2(21, aveVar, context);
            this.w = cg2Var2;
            if (z3) {
                cg2Var2.b(eve.c7, eve.d7, eve.w5);
            } else {
                cg2Var2.b(eve.v5, eve.d7, eve.w5);
            }
            cg2Var2.setDrawUnchecked(true);
            cg2Var2.setDrawBackgroundAsArc(10);
            addView(cg2Var2);
            cg2Var2.a(false, false);
            cg2Var2.setLayoutParams(f2i.d(24, 24.0f, (md6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
            d();
        } else {
            this.w = null;
        }
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int i = eve.ld;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        fwe.s(imageView, i, aveVar, mode);
        addView(imageView, f2i.d(32, 32.0f, (md6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.menu_phone);
        int i2 = eve.xi;
        fwe.s(imageView2, i2, aveVar, mode);
        boolean z5 = md6.a0;
        addView(imageView2, f2i.d(32, 32.0f, (z5 ? 3 : 5) | 16, z5 ? 52.0f : 12.0f, 0.0f, z5 ? 12.0f : 52.0f, 0.0f));
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_videocall);
        fwe.s(imageView3, i2, aveVar, mode);
        addView(imageView3, f2i.d(32, 32.0f, (md6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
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

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.t9));
    }

    @Override // zg0
    public final boolean b() {
        cg2 cg2Var = this.w;
        return cg2Var != null && cg2Var.getDrawUnchecked();
    }

    @Override // zg0
    public final void c(boolean z, boolean z2) {
        cg2 cg2Var = this.w;
        if (cg2Var == null || cg2Var.getVisibility() != 0) {
            return;
        }
        cg2Var.a(z, z2);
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
        alpha.withEndAction((z && this.y) ? null : new Runnable(this) { // from class: n2a
            public final /* synthetic */ p2a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b = r2;
                p2a p2aVar = this.b;
                switch (b) {
                    case 0:
                        p2aVar.H.setVisibility(8);
                        break;
                    default:
                        p2aVar.J.setVisibility(8);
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
            runnable = new Runnable(this) { // from class: n2a
                public final /* synthetic */ p2a b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    p2a p2aVar = this.b;
                    switch (b2) {
                        case 0:
                            p2aVar.H.setVisibility(8);
                            break;
                        default:
                            p2aVar.J.setVisibility(8);
                            break;
                    }
                }
            };
        }
        alpha2.withEndAction(runnable).start();
    }

    public vhc getBoost() {
        return this.N;
    }

    public jlb getChat() {
        return this.M;
    }

    public w8d getUser() {
        return this.L;
    }

    public final void h(int i, jlb jlbVar) {
        String M0;
        this.x.setVisibility(8);
        this.M = jlbVar;
        this.L = null;
        md0 md0Var = this.b;
        md0Var.o(jlbVar);
        int M = pm.M(lc2.c0(jlbVar) ? 12.0f : 20.0f);
        vf0 vf0Var = this.c;
        vf0Var.setRoundRadius(M);
        vf0Var.h(jlbVar, md0Var);
        String str = jlbVar.title;
        xg0 xg0Var = this.d;
        xg0Var.k(str);
        xg0Var.i(null);
        if (i <= 0) {
            i = jlbVar.participants_count;
        }
        boolean V = lc2.V(jlbVar);
        if (i >= 1) {
            M0 = md6.G(i, V ? "Subscribers" : "Members", new Object[0]);
        } else {
            M0 = md6.M0(V ? 2131751313 : 2131754872, null);
        }
        setSubtitle(M0);
        fwe.W(this.e, eve.l5, this.a);
        i(false, i > 200 ? 0.3f : 1.0f);
    }

    public final void i(boolean z, float f) {
        cg2 cg2Var = this.w;
        if (cg2Var != null) {
            if (!z) {
                cg2Var.animate().cancel();
                cg2Var.setAlpha(f);
            } else if (Math.abs(cg2Var.getAlpha() - f) > 0.1d) {
                cg2Var.animate().cancel();
                cg2Var.animate().alpha(f).start();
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

    public void setBoost(vhc vhcVar) {
        this.x.setVisibility(8);
        this.N = vhcVar;
        jlb O0 = rd7.w1(yhf.w0).O0(Long.valueOf(-pth.n(vhcVar.peer)));
        this.M = O0;
        md0 md0Var = this.b;
        md0Var.o(O0);
        int M = pm.M(20.0f);
        vf0 vf0Var = this.c;
        vf0Var.setRoundRadius(M);
        vf0Var.h(this.M, md0Var);
        String str = this.M.title;
        xg0 xg0Var = this.d;
        xg0Var.k(str);
        int i = eve.l5;
        ave aveVar = this.a;
        nka nkaVar = this.e;
        fwe.W(nkaVar, i, aveVar);
        setSubtitle(md6.a0(null, null, 2131753616, md6.D0().n0().format(new Date(vhcVar.expires * 1000))));
        int i2 = vhcVar.cooldown_until_date;
        if (i2 <= 0) {
            xg0Var.setAlpha(1.0f);
            nkaVar.setAlpha(1.0f);
            i(false, 1.0f);
        } else {
            setSubtitle(md6.a0(null, null, 2131753549, f((i2 * 1000) - System.currentTimeMillis())));
            xg0Var.setAlpha(0.65f);
            nkaVar.setAlpha(0.65f);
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

    public void setUser(w8d w8dVar) {
        this.x.setVisibility(8);
        this.L = w8dVar;
        this.M = null;
        md0 md0Var = this.b;
        md0Var.p(w8dVar);
        int M = pm.M(20.0f);
        vf0 vf0Var = this.c;
        vf0Var.setRoundRadius(M);
        vf0Var.h(w8dVar, md0Var);
        String r = hif.r(w8dVar);
        xg0 xg0Var = this.d;
        xg0Var.k(r);
        boolean[] zArr = this.s;
        zArr[0] = false;
        if (hif.v(w8dVar)) {
            int i = w8dVar.bot_active_users;
            if (i > 0) {
                setSubtitle(md6.H(',', "BotUsers", i));
            } else {
                setSubtitle(md6.M0(2131753111, null));
            }
        } else {
            setSubtitle(md6.d0(yhf.w0, w8dVar, zArr, null));
        }
        fwe.W(this.e, zArr[0] ? eve.h5 : eve.l5, this.a);
        cg2 cg2Var = this.w;
        if (cg2Var != null) {
            cg2Var.setAlpha(1.0f);
        }
        int v0 = eve.v0(null, eve.t9, false);
        this.P = v0;
        xg0Var.i(this.O.s0(w8dVar, v0, false));
    }

    @Override // xue
    public final void updateColors() {
        u38 u38Var;
        xg0 xg0Var;
        int v0;
        try {
            if (this.L == null || (u38Var = this.O) == null || (xg0Var = this.d) == null || (v0 = eve.v0(null, eve.t9, false)) == this.P) {
                return;
            }
            this.P = v0;
            u38Var.s0(this.L, v0, false);
            xg0Var.invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
