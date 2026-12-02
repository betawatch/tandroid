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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class a8a extends sf0 implements xsb {
    public final ImageView E;
    public boolean F;
    public final ImageView G;
    public boolean H;
    public TLRPC.User I;
    public TLRPC.Chat J;
    public TL_stories.TL_myBoost K;
    public final c7b L;
    public int M;
    public final boolean[] s;
    public final qh2 w;
    public final ImageView x;
    public boolean y;

    public a8a(Context context, boolean z, boolean z2, atb atbVar, boolean z3) {
        super(context, atbVar);
        this.s = new boolean[1];
        this.H = true;
        this.L = new c7b(this);
        this.d.setTypeface(gl.o());
        this.f.setVisibility(8);
        if (z2) {
            qh2 qh2Var = new qh2(21, atbVar, context);
            this.w = qh2Var;
            qh2Var.b(etb.B5, etb.h5, etb.k7);
            qh2Var.setDrawUnchecked(false);
            qh2Var.setDrawBackgroundAsArc(3);
            boolean z4 = ue6.a0;
            addView(qh2Var, vxe.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 40.0f, 33.0f, z4 ? 39.0f : 0.0f, 0.0f));
            d();
        } else if (z) {
            qh2 qh2Var2 = new qh2(21, atbVar, context);
            this.w = qh2Var2;
            if (z3) {
                qh2Var2.b(etb.i7, etb.j7, etb.C5);
            } else {
                qh2Var2.b(etb.B5, etb.j7, etb.C5);
            }
            qh2Var2.setDrawUnchecked(true);
            qh2Var2.setDrawBackgroundAsArc(10);
            addView(qh2Var2);
            qh2Var2.a(false, false);
            qh2Var2.setLayoutParams(vxe.d(24, 24.0f, (ue6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
            d();
        } else {
            this.w = null;
        }
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int i = etb.rd;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cub.s(imageView, i, atbVar, mode);
        addView(imageView, vxe.d(32, 32.0f, (ue6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.menu_phone);
        int i2 = etb.Fi;
        cub.s(imageView2, i2, atbVar, mode);
        boolean z5 = ue6.a0;
        addView(imageView2, vxe.d(32, 32.0f, (z5 ? 3 : 5) | 16, z5 ? 52.0f : 12.0f, 0.0f, z5 ? 12.0f : 52.0f, 0.0f));
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.G = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_videocall);
        cub.s(imageView3, i2, atbVar, mode);
        addView(imageView3, vxe.d(32, 32.0f, (ue6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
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

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.z9));
    }

    @Override // sf0
    public final boolean b() {
        qh2 qh2Var = this.w;
        return qh2Var != null && qh2Var.getDrawUnchecked();
    }

    @Override // sf0
    public final void c(boolean z, boolean z2) {
        qh2 qh2Var = this.w;
        if (qh2Var == null || qh2Var.getVisibility() != 0) {
            return;
        }
        qh2Var.a(z, z2);
    }

    public final void g(boolean z, boolean z2) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        float f = 0.0f;
        ImageView imageView = this.E;
        ImageView imageView2 = this.G;
        if (!z2) {
            imageView.animate().cancel();
            imageView.setAlpha((z && this.y) ? 1.0f : 0.0f);
            imageView.setVisibility((z && this.y) ? 0 : 8);
            imageView2.animate().cancel();
            if (z && this.F) {
                f = 1.0f;
            }
            imageView2.setAlpha(f);
            imageView2.setVisibility((z && this.F) ? (byte) 0 : (byte) 8);
            return;
        }
        imageView.setVisibility(0);
        ViewPropertyAnimator alpha = imageView.animate().alpha((z && this.y) ? 1.0f : 0.0f);
        Runnable runnable = null;
        alpha.withEndAction((z && this.y) ? null : new Runnable(this) { // from class: y7a
            public final /* synthetic */ a8a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b = r2;
                a8a a8aVar = this.b;
                switch (b) {
                    case 0:
                        a8aVar.E.setVisibility(8);
                        break;
                    default:
                        a8aVar.G.setVisibility(8);
                        break;
                }
            }
        }).start();
        imageView2.setVisibility(0);
        ViewPropertyAnimator animate = imageView2.animate();
        if (z && this.F) {
            f = 1.0f;
        }
        ViewPropertyAnimator alpha2 = animate.alpha(f);
        if (!z || !this.F) {
            final byte b = 1;
            runnable = new Runnable(this) { // from class: y7a
                public final /* synthetic */ a8a b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    a8a a8aVar = this.b;
                    switch (b2) {
                        case 0:
                            a8aVar.E.setVisibility(8);
                            break;
                        default:
                            a8aVar.G.setVisibility(8);
                            break;
                    }
                }
            };
        }
        alpha2.withEndAction(runnable).start();
    }

    public TL_stories.TL_myBoost getBoost() {
        return this.K;
    }

    public TLRPC.Chat getChat() {
        return this.J;
    }

    public TLRPC.User getUser() {
        return this.I;
    }

    public final void h(int i, TLRPC.Chat chat) {
        String M0;
        this.x.setVisibility(8);
        this.J = chat;
        this.I = null;
        bc0 bc0Var = this.b;
        bc0Var.p(chat);
        int M = gl.M(ae2.c0(chat) ? 12.0f : 20.0f);
        ne0 ne0Var = this.c;
        ne0Var.setRoundRadius(M);
        ne0Var.g(chat, bc0Var);
        String str = chat.title;
        pf0 pf0Var = this.d;
        pf0Var.k(str);
        pf0Var.i(null);
        if (i <= 0) {
            i = chat.participants_count;
        }
        boolean V = ae2.V(chat);
        if (i >= 1) {
            M0 = ue6.G(i, V ? "Subscribers" : "Members", new Object[0]);
        } else {
            M0 = ue6.M0(V ? 2131751347 : 2131754872, null);
        }
        setSubtitle(M0);
        cub.W(this.e, etb.r5, this.a);
        i(false, i > 200 ? 0.3f : 1.0f);
    }

    public final void i(boolean z, float f) {
        qh2 qh2Var = this.w;
        if (qh2Var != null) {
            if (!z) {
                qh2Var.animate().cancel();
                qh2Var.setAlpha(f);
            } else if (Math.abs(qh2Var.getAlpha() - f) > 0.1d) {
                qh2Var.animate().cancel();
                qh2Var.animate().alpha(f).start();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.L.a.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.a.b();
    }

    public void setBoost(TL_stories.TL_myBoost tL_myBoost) {
        this.x.setVisibility(8);
        this.K = tL_myBoost;
        TLRPC.Chat M0 = fg7.s1(dgc.t0).M0(Long.valueOf(-bh3.n(tL_myBoost.peer)));
        this.J = M0;
        bc0 bc0Var = this.b;
        bc0Var.p(M0);
        int M = gl.M(20.0f);
        ne0 ne0Var = this.c;
        ne0Var.setRoundRadius(M);
        ne0Var.g(this.J, bc0Var);
        String str = this.J.title;
        pf0 pf0Var = this.d;
        pf0Var.k(str);
        int i = etb.r5;
        atb atbVar = this.a;
        era eraVar = this.e;
        cub.W(eraVar, i, atbVar);
        setSubtitle(ue6.a0(null, null, 2131753646, ue6.D0().n0().format(new Date(tL_myBoost.expires * 1000))));
        int i2 = tL_myBoost.cooldown_until_date;
        if (i2 <= 0) {
            pf0Var.setAlpha(1.0f);
            eraVar.setAlpha(1.0f);
            i(false, 1.0f);
        } else {
            setSubtitle(ue6.a0(null, null, 2131753579, f((i2 * 1000) - System.currentTimeMillis())));
            pf0Var.setAlpha(0.65f);
            eraVar.setAlpha(0.65f);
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
        this.I = user;
        this.J = null;
        bc0 bc0Var = this.b;
        bc0Var.q(user);
        int M = gl.M(20.0f);
        ne0 ne0Var = this.c;
        ne0Var.setRoundRadius(M);
        ne0Var.g(user, bc0Var);
        String r = rgc.r(user);
        pf0 pf0Var = this.d;
        pf0Var.k(r);
        boolean[] zArr = this.s;
        zArr[0] = false;
        if (rgc.v(user)) {
            int i = user.bot_active_users;
            if (i > 0) {
                setSubtitle(ue6.H(',', "BotUsers", i));
            } else {
                setSubtitle(ue6.M0(2131753141, null));
            }
        } else {
            setSubtitle(ue6.d0(dgc.t0, user, zArr, null));
        }
        cub.W(this.e, zArr[0] ? etb.n5 : etb.r5, this.a);
        qh2 qh2Var = this.w;
        if (qh2Var != null) {
            qh2Var.setAlpha(1.0f);
        }
        int w0 = etb.w0(null, etb.z9, false);
        this.M = w0;
        pf0Var.i(this.L.a(user, w0, false));
    }

    @Override // xsb
    public final void updateColors() {
        c7b c7bVar;
        pf0 pf0Var;
        int w0;
        try {
            if (this.I == null || (c7bVar = this.L) == null || (pf0Var = this.d) == null || (w0 = etb.w0(null, etb.z9, false)) == this.M) {
                return;
            }
            this.M = w0;
            c7bVar.a(this.I, w0, false);
            pf0Var.invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
