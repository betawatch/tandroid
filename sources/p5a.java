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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class p5a extends if0 implements hqb {
    public final ImageView E;
    public boolean F;
    public final ImageView G;
    public boolean H;
    public TLRPC.User I;
    public TLRPC.Chat J;
    public TL_stories.TL_myBoost K;
    public final q4b L;
    public int M;
    public final boolean[] s;
    public final xg2 w;
    public final ImageView x;
    public boolean y;

    public p5a(Context context, boolean z, boolean z2, kqb kqbVar, boolean z3) {
        super(context, kqbVar);
        this.s = new boolean[1];
        this.H = true;
        this.L = new q4b(this);
        this.d.setTypeface(gl.o());
        this.f.setVisibility(8);
        if (z2) {
            xg2 xg2Var = new xg2(21, kqbVar, context);
            this.w = xg2Var;
            xg2Var.b(pqb.B5, pqb.h5, pqb.k7);
            xg2Var.setDrawUnchecked(false);
            xg2Var.setDrawBackgroundAsArc(3);
            boolean z4 = sc6.a0;
            addView(xg2Var, que.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 40.0f, 33.0f, z4 ? 39.0f : 0.0f, 0.0f));
            d();
        } else if (z) {
            xg2 xg2Var2 = new xg2(21, kqbVar, context);
            this.w = xg2Var2;
            if (z3) {
                xg2Var2.b(pqb.i7, pqb.j7, pqb.C5);
            } else {
                xg2Var2.b(pqb.B5, pqb.j7, pqb.C5);
            }
            xg2Var2.setDrawUnchecked(true);
            xg2Var2.setDrawBackgroundAsArc(10);
            addView(xg2Var2);
            xg2Var2.a(false, false);
            xg2Var2.setLayoutParams(que.d(24, 24.0f, (sc6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
            d();
        } else {
            this.w = null;
        }
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int i = pqb.rd;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        nrb.s(imageView, i, kqbVar, mode);
        addView(imageView, que.d(32, 32.0f, (sc6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.menu_phone);
        int i2 = pqb.Fi;
        nrb.s(imageView2, i2, kqbVar, mode);
        boolean z5 = sc6.a0;
        addView(imageView2, que.d(32, 32.0f, (z5 ? 3 : 5) | 16, z5 ? 52.0f : 12.0f, 0.0f, z5 ? 12.0f : 52.0f, 0.0f));
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.G = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_videocall);
        nrb.s(imageView3, i2, kqbVar, mode);
        addView(imageView3, que.d(32, 32.0f, (sc6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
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

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.z9));
    }

    @Override // if0
    public final boolean b() {
        xg2 xg2Var = this.w;
        return xg2Var != null && xg2Var.getDrawUnchecked();
    }

    @Override // if0
    public final void c(boolean z, boolean z2) {
        xg2 xg2Var = this.w;
        if (xg2Var == null || xg2Var.getVisibility() != 0) {
            return;
        }
        xg2Var.a(z, z2);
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
        alpha.withEndAction((z && this.y) ? null : new Runnable(this) { // from class: n5a
            public final /* synthetic */ p5a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b = r2;
                p5a p5aVar = this.b;
                switch (b) {
                    case 0:
                        p5aVar.E.setVisibility(8);
                        break;
                    default:
                        p5aVar.G.setVisibility(8);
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
            runnable = new Runnable(this) { // from class: n5a
                public final /* synthetic */ p5a b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    p5a p5aVar = this.b;
                    switch (b2) {
                        case 0:
                            p5aVar.E.setVisibility(8);
                            break;
                        default:
                            p5aVar.G.setVisibility(8);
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
        rb0 rb0Var = this.b;
        rb0Var.p(chat);
        int M = gl.M(fd2.c0(chat) ? 12.0f : 20.0f);
        de0 de0Var = this.c;
        de0Var.setRoundRadius(M);
        de0Var.g(chat, rb0Var);
        String str = chat.title;
        ff0 ff0Var = this.d;
        ff0Var.k(str);
        ff0Var.i(null);
        if (i <= 0) {
            i = chat.participants_count;
        }
        boolean V = fd2.V(chat);
        if (i >= 1) {
            M0 = sc6.G(i, V ? "Subscribers" : "Members", new Object[0]);
        } else {
            M0 = sc6.M0(V ? 2131751347 : 2131754872, null);
        }
        setSubtitle(M0);
        nrb.W(this.e, pqb.r5, this.a);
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
        TLRPC.Chat M0 = ce7.s1(pdc.t0).M0(Long.valueOf(-fg3.n(tL_myBoost.peer)));
        this.J = M0;
        rb0 rb0Var = this.b;
        rb0Var.p(M0);
        int M = gl.M(20.0f);
        de0 de0Var = this.c;
        de0Var.setRoundRadius(M);
        de0Var.g(this.J, rb0Var);
        String str = this.J.title;
        ff0 ff0Var = this.d;
        ff0Var.k(str);
        int i = pqb.r5;
        kqb kqbVar = this.a;
        qoa qoaVar = this.e;
        nrb.W(qoaVar, i, kqbVar);
        setSubtitle(sc6.a0(null, null, 2131753646, sc6.D0().n0().format(new Date(tL_myBoost.expires * 1000))));
        int i2 = tL_myBoost.cooldown_until_date;
        if (i2 <= 0) {
            ff0Var.setAlpha(1.0f);
            qoaVar.setAlpha(1.0f);
            i(false, 1.0f);
        } else {
            setSubtitle(sc6.a0(null, null, 2131753579, f((i2 * 1000) - System.currentTimeMillis())));
            ff0Var.setAlpha(0.65f);
            qoaVar.setAlpha(0.65f);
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
        rb0 rb0Var = this.b;
        rb0Var.q(user);
        int M = gl.M(20.0f);
        de0 de0Var = this.c;
        de0Var.setRoundRadius(M);
        de0Var.g(user, rb0Var);
        String r = cec.r(user);
        ff0 ff0Var = this.d;
        ff0Var.k(r);
        boolean[] zArr = this.s;
        zArr[0] = false;
        if (cec.v(user)) {
            int i = user.bot_active_users;
            if (i > 0) {
                setSubtitle(sc6.H(',', "BotUsers", i));
            } else {
                setSubtitle(sc6.M0(2131753141, null));
            }
        } else {
            setSubtitle(sc6.d0(pdc.t0, user, zArr, null));
        }
        nrb.W(this.e, zArr[0] ? pqb.n5 : pqb.r5, this.a);
        xg2 xg2Var = this.w;
        if (xg2Var != null) {
            xg2Var.setAlpha(1.0f);
        }
        int w0 = pqb.w0(null, pqb.z9, false);
        this.M = w0;
        ff0Var.i(this.L.a(user, w0, false));
    }

    @Override // hqb
    public final void updateColors() {
        q4b q4bVar;
        ff0 ff0Var;
        int w0;
        try {
            if (this.I == null || (q4bVar = this.L) == null || (ff0Var = this.d) == null || (w0 = pqb.w0(null, pqb.z9, false)) == this.M) {
                return;
            }
            this.M = w0;
            q4bVar.a(this.I, w0, false);
            ff0Var.invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
