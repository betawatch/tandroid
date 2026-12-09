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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cba extends qg0 implements fwb {
    public final ImageView E;
    public boolean F;
    public final ImageView G;
    public boolean H;
    public TLRPC.User I;
    public TLRPC.Chat J;
    public TL_stories.TL_myBoost K;
    public final nab L;
    public int M;
    public final boolean[] s;
    public final mi2 w;
    public final ImageView x;
    public boolean y;

    public cba(Context context, boolean z, boolean z2, iwb iwbVar, boolean z3) {
        super(context, iwbVar);
        this.s = new boolean[1];
        this.H = true;
        this.L = new nab(this);
        this.d.setTypeface(bm.o());
        this.f.setVisibility(8);
        if (z2) {
            mi2 mi2Var = new mi2(21, iwbVar, context);
            this.w = mi2Var;
            mi2Var.b(nwb.B5, nwb.h5, nwb.k7);
            mi2Var.setDrawUnchecked(false);
            mi2Var.setDrawBackgroundAsArc(3);
            boolean z4 = kh6.a0;
            addView(mi2Var, k1f.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 40.0f, 33.0f, z4 ? 39.0f : 0.0f, 0.0f));
            d();
        } else if (z) {
            mi2 mi2Var2 = new mi2(21, iwbVar, context);
            this.w = mi2Var2;
            if (z3) {
                mi2Var2.b(nwb.i7, nwb.j7, nwb.C5);
            } else {
                mi2Var2.b(nwb.B5, nwb.j7, nwb.C5);
            }
            mi2Var2.setDrawUnchecked(true);
            mi2Var2.setDrawBackgroundAsArc(10);
            addView(mi2Var2);
            mi2Var2.a(false, false);
            mi2Var2.setLayoutParams(k1f.d(24, 24.0f, (kh6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
            d();
        } else {
            this.w = null;
        }
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int i = nwb.rd;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        lxb.s(imageView, i, iwbVar, mode);
        addView(imageView, k1f.d(32, 32.0f, (kh6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.menu_phone);
        int i2 = nwb.Di;
        lxb.s(imageView2, i2, iwbVar, mode);
        boolean z5 = kh6.a0;
        addView(imageView2, k1f.d(32, 32.0f, (z5 ? 3 : 5) | 16, z5 ? 52.0f : 12.0f, 0.0f, z5 ? 12.0f : 52.0f, 0.0f));
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.G = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_videocall);
        lxb.s(imageView3, i2, iwbVar, mode);
        addView(imageView3, k1f.d(32, 32.0f, (kh6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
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

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.z9));
    }

    @Override // qg0
    public final boolean b() {
        mi2 mi2Var = this.w;
        return mi2Var != null && mi2Var.getDrawUnchecked();
    }

    @Override // qg0
    public final void c(boolean z, boolean z2) {
        mi2 mi2Var = this.w;
        if (mi2Var == null || mi2Var.getVisibility() != 0) {
            return;
        }
        mi2Var.a(z, z2);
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
        alpha.withEndAction((z && this.y) ? null : new Runnable(this) { // from class: aba
            public final /* synthetic */ cba b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b = r2;
                cba cbaVar = this.b;
                switch (b) {
                    case 0:
                        cbaVar.E.setVisibility(8);
                        break;
                    default:
                        cbaVar.G.setVisibility(8);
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
            runnable = new Runnable(this) { // from class: aba
                public final /* synthetic */ cba b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    cba cbaVar = this.b;
                    switch (b2) {
                        case 0:
                            cbaVar.E.setVisibility(8);
                            break;
                        default:
                            cbaVar.G.setVisibility(8);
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
        zc0 zc0Var = this.b;
        zc0Var.p(chat);
        int M = bm.M(we2.c0(chat) ? 12.0f : 20.0f);
        lf0 lf0Var = this.c;
        lf0Var.setRoundRadius(M);
        lf0Var.g(chat, zc0Var);
        String str = chat.title;
        ng0 ng0Var = this.d;
        ng0Var.k(str);
        ng0Var.i(null);
        if (i <= 0) {
            i = chat.participants_count;
        }
        boolean V = we2.V(chat);
        if (i >= 1) {
            M0 = kh6.G(i, V ? "Subscribers" : "Members", new Object[0]);
        } else {
            M0 = kh6.M0(V ? 2131751348 : 2131754872, null);
        }
        setSubtitle(M0);
        lxb.W(this.e, nwb.r5, this.a);
        i(false, i > 200 ? 0.3f : 1.0f);
    }

    public final void i(boolean z, float f) {
        mi2 mi2Var = this.w;
        if (mi2Var != null) {
            if (!z) {
                mi2Var.animate().cancel();
                mi2Var.setAlpha(f);
            } else if (Math.abs(mi2Var.getAlpha() - f) > 0.1d) {
                mi2Var.animate().cancel();
                mi2Var.animate().alpha(f).start();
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
        TLRPC.Chat M0 = xi7.s1(njc.t0).M0(Long.valueOf(-gi3.n(tL_myBoost.peer)));
        this.J = M0;
        zc0 zc0Var = this.b;
        zc0Var.p(M0);
        int M = bm.M(20.0f);
        lf0 lf0Var = this.c;
        lf0Var.setRoundRadius(M);
        lf0Var.g(this.J, zc0Var);
        String str = this.J.title;
        ng0 ng0Var = this.d;
        ng0Var.k(str);
        int i = nwb.r5;
        iwb iwbVar = this.a;
        qua quaVar = this.e;
        lxb.W(quaVar, i, iwbVar);
        setSubtitle(kh6.a0(null, null, 2131753647, kh6.D0().n0().format(new Date(tL_myBoost.expires * 1000))));
        int i2 = tL_myBoost.cooldown_until_date;
        if (i2 <= 0) {
            ng0Var.setAlpha(1.0f);
            quaVar.setAlpha(1.0f);
            i(false, 1.0f);
        } else {
            setSubtitle(kh6.a0(null, null, 2131753580, f((i2 * 1000) - System.currentTimeMillis())));
            ng0Var.setAlpha(0.65f);
            quaVar.setAlpha(0.65f);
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
        zc0 zc0Var = this.b;
        zc0Var.q(user);
        int M = bm.M(20.0f);
        lf0 lf0Var = this.c;
        lf0Var.setRoundRadius(M);
        lf0Var.g(user, zc0Var);
        String r = bkc.r(user);
        ng0 ng0Var = this.d;
        ng0Var.k(r);
        boolean[] zArr = this.s;
        zArr[0] = false;
        if (bkc.v(user)) {
            int i = user.bot_active_users;
            if (i > 0) {
                setSubtitle(kh6.H(',', "BotUsers", i));
            } else {
                setSubtitle(kh6.M0(2131753142, null));
            }
        } else {
            setSubtitle(kh6.d0(njc.t0, user, zArr, null));
        }
        lxb.W(this.e, zArr[0] ? nwb.n5 : nwb.r5, this.a);
        mi2 mi2Var = this.w;
        if (mi2Var != null) {
            mi2Var.setAlpha(1.0f);
        }
        int x0 = nwb.x0(null, nwb.z9, false);
        this.M = x0;
        ng0Var.i(this.L.a(user, x0, false));
    }

    @Override // fwb
    public final void updateColors() {
        nab nabVar;
        ng0 ng0Var;
        int x0;
        try {
            if (this.I == null || (nabVar = this.L) == null || (ng0Var = this.d) == null || (x0 = nwb.x0(null, nwb.z9, false)) == this.M) {
                return;
            }
            this.M = x0;
            nabVar.a(this.I, x0, false);
            ng0Var.invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
