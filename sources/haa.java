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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class haa extends lg0 implements kvb {
    public final ImageView E;
    public boolean F;
    public final ImageView G;
    public boolean H;
    public TLRPC.User I;
    public TLRPC.Chat J;
    public TL_stories.TL_myBoost K;
    public final r9b L;
    public int M;
    public final boolean[] s;
    public final ii2 w;
    public final ImageView x;
    public boolean y;

    public haa(Context context, boolean z, boolean z2, nvb nvbVar, boolean z3) {
        super(context, nvbVar);
        this.s = new boolean[1];
        this.H = true;
        this.L = new r9b(this);
        this.d.setTypeface(ul.o());
        this.f.setVisibility(8);
        if (z2) {
            ii2 ii2Var = new ii2(21, nvbVar, context);
            this.w = ii2Var;
            ii2Var.b(svb.B5, svb.h5, svb.k7);
            ii2Var.setDrawUnchecked(false);
            ii2Var.setDrawBackgroundAsArc(3);
            boolean z4 = fg6.a0;
            addView(ii2Var, n0f.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 40.0f, 33.0f, z4 ? 39.0f : 0.0f, 0.0f));
            d();
        } else if (z) {
            ii2 ii2Var2 = new ii2(21, nvbVar, context);
            this.w = ii2Var2;
            if (z3) {
                ii2Var2.b(svb.i7, svb.j7, svb.C5);
            } else {
                ii2Var2.b(svb.B5, svb.j7, svb.C5);
            }
            ii2Var2.setDrawUnchecked(true);
            ii2Var2.setDrawBackgroundAsArc(10);
            addView(ii2Var2);
            ii2Var2.a(false, false);
            ii2Var2.setLayoutParams(n0f.d(24, 24.0f, (fg6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
            d();
        } else {
            this.w = null;
        }
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int i = svb.rd;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qwb.s(imageView, i, nvbVar, mode);
        addView(imageView, n0f.d(32, 32.0f, (fg6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.menu_phone);
        int i2 = svb.Di;
        qwb.s(imageView2, i2, nvbVar, mode);
        boolean z5 = fg6.a0;
        addView(imageView2, n0f.d(32, 32.0f, (z5 ? 3 : 5) | 16, z5 ? 52.0f : 12.0f, 0.0f, z5 ? 12.0f : 52.0f, 0.0f));
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.G = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_videocall);
        qwb.s(imageView3, i2, nvbVar, mode);
        addView(imageView3, n0f.d(32, 32.0f, (fg6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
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

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.z9));
    }

    @Override // lg0
    public final boolean b() {
        ii2 ii2Var = this.w;
        return ii2Var != null && ii2Var.getDrawUnchecked();
    }

    @Override // lg0
    public final void c(boolean z, boolean z2) {
        ii2 ii2Var = this.w;
        if (ii2Var == null || ii2Var.getVisibility() != 0) {
            return;
        }
        ii2Var.a(z, z2);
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
        alpha.withEndAction((z && this.y) ? null : new Runnable(this) { // from class: faa
            public final /* synthetic */ haa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b = r2;
                haa haaVar = this.b;
                switch (b) {
                    case 0:
                        haaVar.E.setVisibility(8);
                        break;
                    default:
                        haaVar.G.setVisibility(8);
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
            runnable = new Runnable(this) { // from class: faa
                public final /* synthetic */ haa b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    haa haaVar = this.b;
                    switch (b2) {
                        case 0:
                            haaVar.E.setVisibility(8);
                            break;
                        default:
                            haaVar.G.setVisibility(8);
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
        uc0 uc0Var = this.b;
        uc0Var.p(chat);
        int M = ul.M(se2.c0(chat) ? 12.0f : 20.0f);
        gf0 gf0Var = this.c;
        gf0Var.setRoundRadius(M);
        gf0Var.g(chat, uc0Var);
        String str = chat.title;
        ig0 ig0Var = this.d;
        ig0Var.k(str);
        ig0Var.i(null);
        if (i <= 0) {
            i = chat.participants_count;
        }
        boolean V = se2.V(chat);
        if (i >= 1) {
            M0 = fg6.G(i, V ? "Subscribers" : "Members", new Object[0]);
        } else {
            M0 = fg6.M0(V ? 2131751348 : 2131754872, null);
        }
        setSubtitle(M0);
        qwb.W(this.e, svb.r5, this.a);
        i(false, i > 200 ? 0.3f : 1.0f);
    }

    public final void i(boolean z, float f) {
        ii2 ii2Var = this.w;
        if (ii2Var != null) {
            if (!z) {
                ii2Var.animate().cancel();
                ii2Var.setAlpha(f);
            } else if (Math.abs(ii2Var.getAlpha() - f) > 0.1d) {
                ii2Var.animate().cancel();
                ii2Var.animate().alpha(f).start();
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
        TLRPC.Chat M0 = qh7.s1(uic.t0).M0(Long.valueOf(-ai3.n(tL_myBoost.peer)));
        this.J = M0;
        uc0 uc0Var = this.b;
        uc0Var.p(M0);
        int M = ul.M(20.0f);
        gf0 gf0Var = this.c;
        gf0Var.setRoundRadius(M);
        gf0Var.g(this.J, uc0Var);
        String str = this.J.title;
        ig0 ig0Var = this.d;
        ig0Var.k(str);
        int i = svb.r5;
        nvb nvbVar = this.a;
        tta ttaVar = this.e;
        qwb.W(ttaVar, i, nvbVar);
        setSubtitle(fg6.a0(null, null, 2131753647, fg6.D0().n0().format(new Date(tL_myBoost.expires * 1000))));
        int i2 = tL_myBoost.cooldown_until_date;
        if (i2 <= 0) {
            ig0Var.setAlpha(1.0f);
            ttaVar.setAlpha(1.0f);
            i(false, 1.0f);
        } else {
            setSubtitle(fg6.a0(null, null, 2131753580, f((i2 * 1000) - System.currentTimeMillis())));
            ig0Var.setAlpha(0.65f);
            ttaVar.setAlpha(0.65f);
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
        uc0 uc0Var = this.b;
        uc0Var.q(user);
        int M = ul.M(20.0f);
        gf0 gf0Var = this.c;
        gf0Var.setRoundRadius(M);
        gf0Var.g(user, uc0Var);
        String r = ijc.r(user);
        ig0 ig0Var = this.d;
        ig0Var.k(r);
        boolean[] zArr = this.s;
        zArr[0] = false;
        if (ijc.v(user)) {
            int i = user.bot_active_users;
            if (i > 0) {
                setSubtitle(fg6.H(',', "BotUsers", i));
            } else {
                setSubtitle(fg6.M0(2131753142, null));
            }
        } else {
            setSubtitle(fg6.d0(uic.t0, user, zArr, null));
        }
        qwb.W(this.e, zArr[0] ? svb.n5 : svb.r5, this.a);
        ii2 ii2Var = this.w;
        if (ii2Var != null) {
            ii2Var.setAlpha(1.0f);
        }
        int x0 = svb.x0(null, svb.z9, false);
        this.M = x0;
        ig0Var.i(this.L.a(user, x0, false));
    }

    @Override // kvb
    public final void updateColors() {
        r9b r9bVar;
        ig0 ig0Var;
        int x0;
        try {
            if (this.I == null || (r9bVar = this.L) == null || (ig0Var = this.d) == null || (x0 = svb.x0(null, svb.z9, false)) == this.M) {
                return;
            }
            this.M = x0;
            r9bVar.a(this.I, x0, false);
            ig0Var.invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
