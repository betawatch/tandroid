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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jla extends zh0 implements hrd {
    public final ImageView H;
    public boolean I;
    public final ImageView J;
    public boolean K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public TL_stories.TL_myBoost N;
    public final klb O;
    public int P;
    public final boolean[] s;
    public final wk2 w;
    public final ImageView x;
    public boolean y;

    public jla(Context context, boolean z, boolean z2, krd krdVar, boolean z3) {
        super(context, krdVar);
        this.s = new boolean[1];
        this.K = true;
        this.O = new klb(this);
        this.d.setTypeface(an.o());
        this.f.setVisibility(8);
        if (z2) {
            wk2 wk2Var = new wk2(21, krdVar, context);
            this.w = wk2Var;
            wk2Var.b(ord.v5, ord.b5, ord.e7);
            wk2Var.setDrawUnchecked(false);
            wk2Var.setDrawBackgroundAsArc(3);
            boolean z4 = qo6.a0;
            addView(wk2Var, tzg.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 40.0f, 33.0f, z4 ? 39.0f : 0.0f, 0.0f));
            d();
        } else if (z) {
            wk2 wk2Var2 = new wk2(21, krdVar, context);
            this.w = wk2Var2;
            if (z3) {
                wk2Var2.b(ord.c7, ord.d7, ord.w5);
            } else {
                wk2Var2.b(ord.v5, ord.d7, ord.w5);
            }
            wk2Var2.setDrawUnchecked(true);
            wk2Var2.setDrawBackgroundAsArc(10);
            addView(wk2Var2);
            wk2Var2.a(false, false);
            wk2Var2.setLayoutParams(tzg.d(24, 24.0f, (qo6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
            d();
        } else {
            this.w = null;
        }
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int i = ord.ld;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qsd.s(imageView, i, krdVar, mode);
        addView(imageView, tzg.d(32, 32.0f, (qo6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.menu_phone);
        int i2 = ord.xi;
        qsd.s(imageView2, i2, krdVar, mode);
        boolean z5 = qo6.a0;
        addView(imageView2, tzg.d(32, 32.0f, (z5 ? 3 : 5) | 16, z5 ? 52.0f : 12.0f, 0.0f, z5 ? 12.0f : 52.0f, 0.0f));
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_videocall);
        qsd.s(imageView3, i2, krdVar, mode);
        addView(imageView3, tzg.d(32, 32.0f, (qo6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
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

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.t9));
    }

    @Override // zh0
    public final boolean b() {
        wk2 wk2Var = this.w;
        return wk2Var != null && wk2Var.getDrawUnchecked();
    }

    @Override // zh0
    public final void c(boolean z, boolean z2) {
        wk2 wk2Var = this.w;
        if (wk2Var == null || wk2Var.getVisibility() != 0) {
            return;
        }
        wk2Var.a(z, z2);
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
        alpha.withEndAction((z && this.y) ? null : new Runnable(this) { // from class: hla
            public final /* synthetic */ jla b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b = r2;
                jla jlaVar = this.b;
                switch (b) {
                    case 0:
                        jlaVar.H.setVisibility(8);
                        break;
                    default:
                        jlaVar.J.setVisibility(8);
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
            runnable = new Runnable(this) { // from class: hla
                public final /* synthetic */ jla b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    jla jlaVar = this.b;
                    switch (b2) {
                        case 0:
                            jlaVar.H.setVisibility(8);
                            break;
                        default:
                            jlaVar.J.setVisibility(8);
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
        je0 je0Var = this.b;
        je0Var.p(chat);
        int M = an.M(yg2.c0(chat) ? 12.0f : 20.0f);
        vg0 vg0Var = this.c;
        vg0Var.setRoundRadius(M);
        vg0Var.g(chat, je0Var);
        String str = chat.title;
        xh0 xh0Var = this.d;
        xh0Var.k(str);
        xh0Var.i(null);
        if (i <= 0) {
            i = chat.participants_count;
        }
        boolean V = yg2.V(chat);
        if (i >= 1) {
            M0 = qo6.G(i, V ? "Subscribers" : "Members", new Object[0]);
        } else {
            M0 = qo6.M0(V ? 2131751313 : 2131754872, null);
        }
        setSubtitle(M0);
        qsd.W(this.e, ord.l5, this.a);
        i(false, i > 200 ? 0.3f : 1.0f);
    }

    public final void i(boolean z, float f) {
        wk2 wk2Var = this.w;
        if (wk2Var != null) {
            if (!z) {
                wk2Var.animate().cancel();
                wk2Var.setAlpha(f);
            } else if (Math.abs(wk2Var.getAlpha() - f) > 0.1d) {
                wk2Var.animate().cancel();
                wk2Var.animate().alpha(f).start();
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
        TLRPC.Chat O0 = kq7.w1(mfe.w0).O0(Long.valueOf(-dm3.n(tL_myBoost.peer)));
        this.M = O0;
        je0 je0Var = this.b;
        je0Var.p(O0);
        int M = an.M(20.0f);
        vg0 vg0Var = this.c;
        vg0Var.setRoundRadius(M);
        vg0Var.g(this.M, je0Var);
        String str = this.M.title;
        xh0 xh0Var = this.d;
        xh0Var.k(str);
        int i = ord.l5;
        krd krdVar = this.a;
        i5b i5bVar = this.e;
        qsd.W(i5bVar, i, krdVar);
        setSubtitle(qo6.a0(null, null, 2131753616, qo6.D0().n0().format(new Date(tL_myBoost.expires * 1000))));
        int i2 = tL_myBoost.cooldown_until_date;
        if (i2 <= 0) {
            xh0Var.setAlpha(1.0f);
            i5bVar.setAlpha(1.0f);
            i(false, 1.0f);
        } else {
            setSubtitle(qo6.a0(null, null, 2131753549, f((i2 * 1000) - System.currentTimeMillis())));
            xh0Var.setAlpha(0.65f);
            i5bVar.setAlpha(0.65f);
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
        je0 je0Var = this.b;
        je0Var.q(user);
        int M = an.M(20.0f);
        vg0 vg0Var = this.c;
        vg0Var.setRoundRadius(M);
        vg0Var.g(user, je0Var);
        String r = zfe.r(user);
        xh0 xh0Var = this.d;
        xh0Var.k(r);
        boolean[] zArr = this.s;
        zArr[0] = false;
        if (zfe.v(user)) {
            int i = user.bot_active_users;
            if (i > 0) {
                setSubtitle(qo6.H(',', "BotUsers", i));
            } else {
                setSubtitle(qo6.M0(2131753111, null));
            }
        } else {
            setSubtitle(qo6.d0(mfe.w0, user, zArr, null));
        }
        qsd.W(this.e, zArr[0] ? ord.h5 : ord.l5, this.a);
        wk2 wk2Var = this.w;
        if (wk2Var != null) {
            wk2Var.setAlpha(1.0f);
        }
        int v0 = ord.v0(null, ord.t9, false);
        this.P = v0;
        xh0Var.i(this.O.a(user, v0, false));
    }

    @Override // hrd
    public final void updateColors() {
        klb klbVar;
        xh0 xh0Var;
        int v0;
        try {
            if (this.L == null || (klbVar = this.O) == null || (xh0Var = this.d) == null || (v0 = ord.v0(null, ord.t9, false)) == this.P) {
                return;
            }
            this.P = v0;
            klbVar.a(this.L, v0, false);
            xh0Var.invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
