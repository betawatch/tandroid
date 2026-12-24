// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.Date;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rla extends ci0 implements e8c {
    public final ImageView H;
    public boolean I;
    public final ImageView J;
    public boolean K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public TL_stories.TL_myBoost N;
    public final rlb O;
    public int P;
    public final boolean[] s;
    public final fl2 w;
    public final ImageView x;
    public boolean y;

    public rla(Context context, boolean z, boolean z2, h8c h8cVar, boolean z3) {
        super(context, h8cVar);
        this.s = new boolean[1];
        this.K = true;
        this.O = new rlb(this);
        this.d.setTypeface(cn.o());
        this.f.setVisibility(8);
        if (z2) {
            fl2 fl2Var = new fl2(21, h8cVar, context);
            this.w = fl2Var;
            fl2Var.b(l8c.v5, l8c.b5, l8c.e7);
            fl2Var.setDrawUnchecked(false);
            fl2Var.setDrawBackgroundAsArc(3);
            boolean z4 = xo6.a0;
            addView(fl2Var, mgf.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 40.0f, 33.0f, z4 ? 39.0f : 0.0f, 0.0f));
            d();
        } else if (z) {
            fl2 fl2Var2 = new fl2(21, h8cVar, context);
            this.w = fl2Var2;
            if (z3) {
                fl2Var2.b(l8c.c7, l8c.d7, l8c.w5);
            } else {
                fl2Var2.b(l8c.v5, l8c.d7, l8c.w5);
            }
            fl2Var2.setDrawUnchecked(true);
            fl2Var2.setDrawBackgroundAsArc(10);
            addView(fl2Var2);
            fl2Var2.a(false, false);
            fl2Var2.setLayoutParams(mgf.d(24, 24.0f, (xo6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
            d();
        } else {
            this.w = null;
        }
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int i = l8c.ld;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        n9c.s(imageView, i, h8cVar, mode);
        addView(imageView, mgf.d(32, 32.0f, (xo6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.menu_phone);
        int i2 = l8c.xi;
        n9c.s(imageView2, i2, h8cVar, mode);
        boolean z5 = xo6.a0;
        addView(imageView2, mgf.d(32, 32.0f, (z5 ? 3 : 5) | 16, z5 ? 52.0f : 12.0f, 0.0f, z5 ? 12.0f : 52.0f, 0.0f));
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_videocall);
        n9c.s(imageView3, i2, h8cVar, mode);
        addView(imageView3, mgf.d(32, 32.0f, (xo6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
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

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.t9));
    }

    @Override // ci0
    public final boolean b() {
        fl2 fl2Var = this.w;
        return fl2Var != null && fl2Var.getDrawUnchecked();
    }

    @Override // ci0
    public final void c(boolean z, boolean z2) {
        fl2 fl2Var = this.w;
        if (fl2Var == null || fl2Var.getVisibility() != 0) {
            return;
        }
        fl2Var.a(z, z2);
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
        alpha.withEndAction((z && this.y) ? null : new Runnable(this) { // from class: pla
            public final /* synthetic */ rla b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b = r2;
                rla rlaVar = this.b;
                switch (b) {
                    case 0:
                        rlaVar.H.setVisibility(8);
                        break;
                    default:
                        rlaVar.J.setVisibility(8);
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
            runnable = new Runnable(this) { // from class: pla
                public final /* synthetic */ rla b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    rla rlaVar = this.b;
                    switch (b2) {
                        case 0:
                            rlaVar.H.setVisibility(8);
                            break;
                        default:
                            rlaVar.J.setVisibility(8);
                            break;
                    }
                }
            };
        }
        alpha2.withEndAction(runnable).start();
    }

    public TL_stories.TL_myBoost getBoost() {
        return this.N;
    }

    public TLRPC.Chat getChat() {
        return this.M;
    }

    public TLRPC.User getUser() {
        return this.L;
    }

    public final void h(int i, TLRPC.Chat chat) {
        String M0;
        this.x.setVisibility(8);
        this.M = chat;
        this.L = null;
        le0 le0Var = this.b;
        le0Var.p(chat);
        int M = cn.M(hh2.c0(chat) ? 12.0f : 20.0f);
        yg0 yg0Var = this.c;
        yg0Var.setRoundRadius(M);
        yg0Var.g(chat, le0Var);
        String str = chat.title;
        ai0 ai0Var = this.d;
        ai0Var.k(str);
        ai0Var.i(null);
        if (i <= 0) {
            i = chat.participants_count;
        }
        boolean V = hh2.V(chat);
        if (i >= 1) {
            M0 = xo6.G(i, V ? "Subscribers" : "Members", new Object[0]);
        } else {
            M0 = xo6.M0(V ? 2131751313 : 2131754872, null);
        }
        setSubtitle(M0);
        n9c.W(this.e, l8c.l5, this.a);
        i(false, i > 200 ? 0.3f : 1.0f);
    }

    public final void i(boolean z, float f) {
        fl2 fl2Var = this.w;
        if (fl2Var != null) {
            if (!z) {
                fl2Var.animate().cancel();
                fl2Var.setAlpha(f);
            } else if (Math.abs(fl2Var.getAlpha() - f) > 0.1d) {
                fl2Var.animate().cancel();
                fl2Var.animate().alpha(f).start();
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

    public void setBoost(TL_stories.TL_myBoost tL_myBoost) {
        this.x.setVisibility(8);
        this.N = tL_myBoost;
        TLRPC.Chat N0 = pq7.v1(hwc.w0).N0(Long.valueOf(-km3.n(tL_myBoost.peer)));
        this.M = N0;
        le0 le0Var = this.b;
        le0Var.p(N0);
        int M = cn.M(20.0f);
        yg0 yg0Var = this.c;
        yg0Var.setRoundRadius(M);
        yg0Var.g(this.M, le0Var);
        String str = this.M.title;
        ai0 ai0Var = this.d;
        ai0Var.k(str);
        int i = l8c.l5;
        h8c h8cVar = this.a;
        p5b p5bVar = this.e;
        n9c.W(p5bVar, i, h8cVar);
        setSubtitle(xo6.a0(null, null, 2131753616, xo6.D0().n0().format(new Date(tL_myBoost.expires * 1000))));
        int i2 = tL_myBoost.cooldown_until_date;
        if (i2 <= 0) {
            ai0Var.setAlpha(1.0f);
            p5bVar.setAlpha(1.0f);
            i(false, 1.0f);
        } else {
            setSubtitle(xo6.a0(null, null, 2131753549, f((i2 * 1000) - System.currentTimeMillis())));
            ai0Var.setAlpha(0.65f);
            p5bVar.setAlpha(0.65f);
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

    public void setUser(TLRPC.User user) {
        this.x.setVisibility(8);
        this.L = user;
        this.M = null;
        le0 le0Var = this.b;
        le0Var.q(user);
        int M = cn.M(20.0f);
        yg0 yg0Var = this.c;
        yg0Var.setRoundRadius(M);
        yg0Var.g(user, le0Var);
        String r = uwc.r(user);
        ai0 ai0Var = this.d;
        ai0Var.k(r);
        boolean[] zArr = this.s;
        zArr[0] = false;
        if (uwc.v(user)) {
            int i = user.bot_active_users;
            if (i > 0) {
                setSubtitle(xo6.H(',', "BotUsers", i));
            } else {
                setSubtitle(xo6.M0(2131753111, null));
            }
        } else {
            setSubtitle(xo6.d0(hwc.w0, user, zArr, null));
        }
        n9c.W(this.e, zArr[0] ? l8c.h5 : l8c.l5, this.a);
        fl2 fl2Var = this.w;
        if (fl2Var != null) {
            fl2Var.setAlpha(1.0f);
        }
        int v0 = l8c.v0(null, l8c.t9, false);
        this.P = v0;
        ai0Var.i(this.O.a(user, v0, false));
    }

    @Override // e8c
    public final void updateColors() {
        rlb rlbVar;
        ai0 ai0Var;
        int v0;
        try {
            if (this.L == null || (rlbVar = this.O) == null || (ai0Var = this.d) == null || (v0 = l8c.v0(null, l8c.t9, false)) == this.P) {
                return;
            }
            this.P = v0;
            rlbVar.a(this.L, v0, false);
            ai0Var.invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
