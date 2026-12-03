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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class o8a extends fg0 implements otb {
    public final ImageView E;
    public boolean F;
    public final ImageView G;
    public boolean H;
    public TLRPC.User I;
    public TLRPC.Chat J;
    public TL_stories.TL_myBoost K;
    public final u7b L;
    public int M;
    public final boolean[] s;
    public final di2 w;
    public final ImageView x;
    public boolean y;

    public o8a(Context context, boolean z, boolean z2, rtb rtbVar, boolean z3) {
        super(context, rtbVar);
        this.s = new boolean[1];
        this.H = true;
        this.L = new u7b(this);
        this.d.setTypeface(ol.o());
        this.f.setVisibility(8);
        if (z2) {
            di2 di2Var = new di2(21, rtbVar, context);
            this.w = di2Var;
            di2Var.b(wtb.B5, wtb.h5, wtb.k7);
            di2Var.setDrawUnchecked(false);
            di2Var.setDrawBackgroundAsArc(3);
            boolean z4 = of6.a0;
            addView(di2Var, sye.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 40.0f, 33.0f, z4 ? 39.0f : 0.0f, 0.0f));
            d();
        } else if (z) {
            di2 di2Var2 = new di2(21, rtbVar, context);
            this.w = di2Var2;
            if (z3) {
                di2Var2.b(wtb.i7, wtb.j7, wtb.C5);
            } else {
                di2Var2.b(wtb.B5, wtb.j7, wtb.C5);
            }
            di2Var2.setDrawUnchecked(true);
            di2Var2.setDrawBackgroundAsArc(10);
            addView(di2Var2);
            di2Var2.a(false, false);
            di2Var2.setLayoutParams(sye.d(24, 24.0f, (of6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
            d();
        } else {
            this.w = null;
        }
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int i = wtb.rd;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(imageView, i, rtbVar, mode);
        addView(imageView, sye.d(32, 32.0f, (of6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.menu_phone);
        int i2 = wtb.Fi;
        uub.s(imageView2, i2, rtbVar, mode);
        boolean z5 = of6.a0;
        addView(imageView2, sye.d(32, 32.0f, (z5 ? 3 : 5) | 16, z5 ? 52.0f : 12.0f, 0.0f, z5 ? 12.0f : 52.0f, 0.0f));
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.G = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.menu_videocall);
        uub.s(imageView3, i2, rtbVar, mode);
        addView(imageView3, sye.d(32, 32.0f, (of6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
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

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.z9));
    }

    @Override // fg0
    public final boolean b() {
        di2 di2Var = this.w;
        return di2Var != null && di2Var.getDrawUnchecked();
    }

    @Override // fg0
    public final void c(boolean z, boolean z2) {
        di2 di2Var = this.w;
        if (di2Var == null || di2Var.getVisibility() != 0) {
            return;
        }
        di2Var.a(z, z2);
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
        alpha.withEndAction((z && this.y) ? null : new Runnable(this) { // from class: m8a
            public final /* synthetic */ o8a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b = r2;
                o8a o8aVar = this.b;
                switch (b) {
                    case 0:
                        o8aVar.E.setVisibility(8);
                        break;
                    default:
                        o8aVar.G.setVisibility(8);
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
            runnable = new Runnable(this) { // from class: m8a
                public final /* synthetic */ o8a b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    o8a o8aVar = this.b;
                    switch (b2) {
                        case 0:
                            o8aVar.E.setVisibility(8);
                            break;
                        default:
                            o8aVar.G.setVisibility(8);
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
        oc0 oc0Var = this.b;
        oc0Var.p(chat);
        int M = ol.M(ne2.c0(chat) ? 12.0f : 20.0f);
        af0 af0Var = this.c;
        af0Var.setRoundRadius(M);
        af0Var.g(chat, oc0Var);
        String str = chat.title;
        cg0 cg0Var = this.d;
        cg0Var.k(str);
        cg0Var.i(null);
        if (i <= 0) {
            i = chat.participants_count;
        }
        boolean V = ne2.V(chat);
        if (i >= 1) {
            M0 = of6.G(i, V ? "Subscribers" : "Members", new Object[0]);
        } else {
            M0 = of6.M0(V ? 2131751347 : 2131754872, null);
        }
        setSubtitle(M0);
        uub.W(this.e, wtb.r5, this.a);
        i(false, i > 200 ? 0.3f : 1.0f);
    }

    public final void i(boolean z, float f) {
        di2 di2Var = this.w;
        if (di2Var != null) {
            if (!z) {
                di2Var.animate().cancel();
                di2Var.setAlpha(f);
            } else if (Math.abs(di2Var.getAlpha() - f) > 0.1d) {
                di2Var.animate().cancel();
                di2Var.animate().alpha(f).start();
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
        TLRPC.Chat M0 = yg7.s1(xgc.t0).M0(Long.valueOf(-uh3.n(tL_myBoost.peer)));
        this.J = M0;
        oc0 oc0Var = this.b;
        oc0Var.p(M0);
        int M = ol.M(20.0f);
        af0 af0Var = this.c;
        af0Var.setRoundRadius(M);
        af0Var.g(this.J, oc0Var);
        String str = this.J.title;
        cg0 cg0Var = this.d;
        cg0Var.k(str);
        int i = wtb.r5;
        rtb rtbVar = this.a;
        tra traVar = this.e;
        uub.W(traVar, i, rtbVar);
        setSubtitle(of6.a0(null, null, 2131753646, of6.D0().n0().format(new Date(tL_myBoost.expires * 1000))));
        int i2 = tL_myBoost.cooldown_until_date;
        if (i2 <= 0) {
            cg0Var.setAlpha(1.0f);
            traVar.setAlpha(1.0f);
            i(false, 1.0f);
        } else {
            setSubtitle(of6.a0(null, null, 2131753579, f((i2 * 1000) - System.currentTimeMillis())));
            cg0Var.setAlpha(0.65f);
            traVar.setAlpha(0.65f);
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
        oc0 oc0Var = this.b;
        oc0Var.q(user);
        int M = ol.M(20.0f);
        af0 af0Var = this.c;
        af0Var.setRoundRadius(M);
        af0Var.g(user, oc0Var);
        String r = lhc.r(user);
        cg0 cg0Var = this.d;
        cg0Var.k(r);
        boolean[] zArr = this.s;
        zArr[0] = false;
        if (lhc.v(user)) {
            int i = user.bot_active_users;
            if (i > 0) {
                setSubtitle(of6.H(',', "BotUsers", i));
            } else {
                setSubtitle(of6.M0(2131753141, null));
            }
        } else {
            setSubtitle(of6.d0(xgc.t0, user, zArr, null));
        }
        uub.W(this.e, zArr[0] ? wtb.n5 : wtb.r5, this.a);
        di2 di2Var = this.w;
        if (di2Var != null) {
            di2Var.setAlpha(1.0f);
        }
        int w0 = wtb.w0(null, wtb.z9, false);
        this.M = w0;
        cg0Var.i(this.L.a(user, w0, false));
    }

    @Override // otb
    public final void updateColors() {
        u7b u7bVar;
        cg0 cg0Var;
        int w0;
        try {
            if (this.I == null || (u7bVar = this.L) == null || (cg0Var = this.d) == null || (w0 = wtb.w0(null, wtb.z9, false)) == this.M) {
                return;
            }
            this.M = w0;
            u7bVar.a(this.I, w0, false);
            cg0Var.invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
