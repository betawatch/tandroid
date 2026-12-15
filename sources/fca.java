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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fca extends qg0 implements zxb {
    public final ImageView E;
    public boolean F;
    public final ImageView G;
    public boolean H;
    public TLRPC.User I;
    public TLRPC.Chat J;
    public TL_stories.TL_myBoost K;
    public final bcb L;
    public int M;
    public final boolean[] s;
    public final yi2 w;
    public final ImageView x;
    public boolean y;

    public fca(Context context, boolean z, boolean z2, cyb cybVar, boolean z3) {
        super(context, cybVar);
        this.s = new boolean[1];
        this.H = true;
        this.L = new bcb(this);
        this.d.setTypeface(bm.o());
        this.f.setVisibility(8);
        if (z2) {
            yi2 yi2Var = new yi2(21, cybVar, context);
            this.w = yi2Var;
            yi2Var.b(gyb.v5, gyb.b5, gyb.e7);
            yi2Var.setDrawUnchecked(false);
            yi2Var.setDrawBackgroundAsArc(3);
            boolean z4 = ki6.a0;
            addView(yi2Var, l3f.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 40.0f, 33.0f, z4 ? 39.0f : 0.0f, 0.0f));
            d();
        } else if (z) {
            yi2 yi2Var2 = new yi2(21, cybVar, context);
            this.w = yi2Var2;
            if (z3) {
                yi2Var2.b(gyb.c7, gyb.d7, gyb.w5);
            } else {
                yi2Var2.b(gyb.v5, gyb.d7, gyb.w5);
            }
            yi2Var2.setDrawUnchecked(true);
            yi2Var2.setDrawBackgroundAsArc(10);
            addView(yi2Var2);
            yi2Var2.a(false, false);
            yi2Var2.setLayoutParams(l3f.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
            d();
        } else {
            this.w = null;
        }
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int i = gyb.ld;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        izb.s(imageView, i, cybVar, mode);
        addView(imageView, l3f.d(32, 32.0f, (ki6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.menu_phone);
        int i2 = gyb.xi;
        izb.s(imageView2, i2, cybVar, mode);
        boolean z5 = ki6.a0;
        addView(imageView2, l3f.d(32, 32.0f, (z5 ? 3 : 5) | 16, z5 ? 52.0f : 12.0f, 0.0f, z5 ? 12.0f : 52.0f, 0.0f));
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.G = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_videocall);
        izb.s(imageView3, i2, cybVar, mode);
        addView(imageView3, l3f.d(32, 32.0f, (ki6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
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

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.t9));
    }

    @Override // qg0
    public final boolean b() {
        yi2 yi2Var = this.w;
        return yi2Var != null && yi2Var.getDrawUnchecked();
    }

    @Override // qg0
    public final void c(boolean z, boolean z2) {
        yi2 yi2Var = this.w;
        if (yi2Var == null || yi2Var.getVisibility() != 0) {
            return;
        }
        yi2Var.a(z, z2);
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
        alpha.withEndAction((z && this.y) ? null : new Runnable(this) { // from class: dca
            public final /* synthetic */ fca b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b = r2;
                fca fcaVar = this.b;
                switch (b) {
                    case 0:
                        fcaVar.E.setVisibility(8);
                        break;
                    default:
                        fcaVar.G.setVisibility(8);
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
            runnable = new Runnable(this) { // from class: dca
                public final /* synthetic */ fca b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    fca fcaVar = this.b;
                    switch (b2) {
                        case 0:
                            fcaVar.E.setVisibility(8);
                            break;
                        default:
                            fcaVar.G.setVisibility(8);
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
        ad0 ad0Var = this.b;
        ad0Var.p(chat);
        int M = bm.M(bf2.c0(chat) ? 12.0f : 20.0f);
        mf0 mf0Var = this.c;
        mf0Var.setRoundRadius(M);
        mf0Var.g(chat, ad0Var);
        String str = chat.title;
        og0 og0Var = this.d;
        og0Var.k(str);
        og0Var.i(null);
        if (i <= 0) {
            i = chat.participants_count;
        }
        boolean V = bf2.V(chat);
        if (i >= 1) {
            M0 = ki6.G(i, V ? "Subscribers" : "Members", new Object[0]);
        } else {
            M0 = ki6.M0(V ? 2131751349 : 2131754872, null);
        }
        setSubtitle(M0);
        izb.W(this.e, gyb.l5, this.a);
        i(false, i > 200 ? 0.3f : 1.0f);
    }

    public final void i(boolean z, float f) {
        yi2 yi2Var = this.w;
        if (yi2Var != null) {
            if (!z) {
                yi2Var.animate().cancel();
                yi2Var.setAlpha(f);
            } else if (Math.abs(yi2Var.getAlpha() - f) > 0.1d) {
                yi2Var.animate().cancel();
                yi2Var.animate().alpha(f).start();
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
        TLRPC.Chat M0 = oj7.s1(ilc.t0).M0(Long.valueOf(-si3.n(tL_myBoost.peer)));
        this.J = M0;
        ad0 ad0Var = this.b;
        ad0Var.p(M0);
        int M = bm.M(20.0f);
        mf0 mf0Var = this.c;
        mf0Var.setRoundRadius(M);
        mf0Var.g(this.J, ad0Var);
        String str = this.J.title;
        og0 og0Var = this.d;
        og0Var.k(str);
        int i = gyb.l5;
        cyb cybVar = this.a;
        yva yvaVar = this.e;
        izb.W(yvaVar, i, cybVar);
        setSubtitle(ki6.a0(null, null, 2131753648, ki6.D0().n0().format(new Date(tL_myBoost.expires * 1000))));
        int i2 = tL_myBoost.cooldown_until_date;
        if (i2 <= 0) {
            og0Var.setAlpha(1.0f);
            yvaVar.setAlpha(1.0f);
            i(false, 1.0f);
        } else {
            setSubtitle(ki6.a0(null, null, 2131753581, f((i2 * 1000) - System.currentTimeMillis())));
            og0Var.setAlpha(0.65f);
            yvaVar.setAlpha(0.65f);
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
        ad0 ad0Var = this.b;
        ad0Var.q(user);
        int M = bm.M(20.0f);
        mf0 mf0Var = this.c;
        mf0Var.setRoundRadius(M);
        mf0Var.g(user, ad0Var);
        String r = wlc.r(user);
        og0 og0Var = this.d;
        og0Var.k(r);
        boolean[] zArr = this.s;
        zArr[0] = false;
        if (wlc.v(user)) {
            int i = user.bot_active_users;
            if (i > 0) {
                setSubtitle(ki6.H(',', "BotUsers", i));
            } else {
                setSubtitle(ki6.M0(2131753143, null));
            }
        } else {
            setSubtitle(ki6.d0(ilc.t0, user, zArr, null));
        }
        izb.W(this.e, zArr[0] ? gyb.h5 : gyb.l5, this.a);
        yi2 yi2Var = this.w;
        if (yi2Var != null) {
            yi2Var.setAlpha(1.0f);
        }
        int v0 = gyb.v0(null, gyb.t9, false);
        this.M = v0;
        og0Var.i(this.L.a(user, v0, false));
    }

    @Override // zxb
    public final void updateColors() {
        bcb bcbVar;
        og0 og0Var;
        int v0;
        try {
            if (this.I == null || (bcbVar = this.L) == null || (og0Var = this.d) == null || (v0 = gyb.v0(null, gyb.t9, false)) == this.M) {
                return;
            }
            this.M = v0;
            bcbVar.a(this.I, v0, false);
            og0Var.invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
