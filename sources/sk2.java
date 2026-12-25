// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sk2 extends j11 {
    public static final int e2 = -2;
    public final TL_account.TL_connectedBot R1;
    public final TLRPC.User S1;
    public final s71 T1;
    public final LinearLayout U1;
    public final FrameLayout V1;
    public final d81 W1;
    public final d81 X1;
    public jtc Y1;
    public boolean Z1;
    public Boolean a2;
    public int b2;
    public int c2;
    public int d2;

    public sk2(Activity activity, TL_account.TL_connectedBot tL_connectedBot, pr7 pr7Var, z6c z6cVar) {
        super(2, z6cVar, (Context) activity, false);
        this.R1 = tL_connectedBot;
        TLRPC.User b2 = cq7.w1(this.a).b2(Long.valueOf(tL_connectedBot.bot_id));
        this.S1 = b2;
        this.D1 = cn.M(36.0f);
        this.t1 = 0.15f;
        s71 s71Var = new s71(activity, this.a, new dd2(this, (byte) 6), z6cVar);
        this.T1 = s71Var;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = tL_connectedBot.recipients;
        this.Z1 = tL_businessBotRecipients.exclude_selected;
        s71Var.i(tL_businessBotRecipients);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        le0 le0Var = new le0((z6c) null);
        yg0 yg0Var = new yg0(activity);
        yg0Var.setRoundRadius(cn.M(40.0f));
        le0Var.q(b2);
        yg0Var.g(b2, le0Var);
        linearLayout.addView(yg0Var, eff.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        f8c.X(textView, d7c.A6, z6cVar);
        textView.setGravity(17);
        textView.setTypeface(cn.o());
        textView.setText(lvc.r(b2));
        linearLayout.addView(textView, eff.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.n1.setTitle(lvc.r(b2));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        f8c.X(textView2, d7c.s6, z6cVar);
        hd9.p(textView2, 17, null, 2131745116);
        linearLayout.addView(textView2, eff.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = lvc.p(b2);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            f8c.X(textView3, d7c.Rc, z6cVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, eff.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = d7c.U6;
        o0(d7c.u0(i, this.K0));
        H(i);
        this.b2 = this.I0;
        un9 un9Var = this.m1;
        int i2 = this.v0;
        un9Var.setPadding(i2, 0, i2, cn.M(72.0f));
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, (byte) 14));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        frameLayout.setPadding(cn.M(12.0f), cn.M(6.0f), cn.M(12.0f), cn.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{d7c.q1(0.0f, d7c.u0(i, this.K0)), d7c.u0(i, this.K0), d7c.u0(i, this.K0)}));
        d81 d81Var = new d81(z6cVar, activity, true);
        d81Var.setRoundRadius(24);
        this.W1 = d81Var;
        int u0 = d7c.u0(d7c.fk, this.K0);
        this.d2 = u0;
        d81Var.setColor(u0);
        d81Var.setText(uo6.M0(2131743654, null));
        d81Var.setOnClickListener(new b0(this, tL_connectedBot, pr7Var, (byte) 23));
        frameLayout.addView(d81Var, eff.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        d81 d81Var2 = new d81(z6cVar, activity, true);
        d81Var2.setRoundRadius(24);
        this.X1 = d81Var2;
        d81Var2.setText(uo6.M0(2131752728, null));
        d81Var2.setOnClickListener(new te1((Object) this, (Object) tL_connectedBot, (byte) 21));
        frameLayout.addView(d81Var2, eff.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        U0(false);
        FrameLayout.LayoutParams e = eff.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.v0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        rh3Var.o(k93.h);
        rh3Var.n(350L);
        this.m1.setItemAnimator(rh3Var);
        jtc jtcVar = this.Y1;
        if (jtcVar != null) {
            jtcVar.O(false);
        }
    }

    @Override // j11, h01
    public final boolean A() {
        s71 s71Var = this.T1;
        if (s71Var != null) {
            s71Var.g();
        }
        return false;
    }

    @Override // h01
    public final boolean B() {
        s71 s71Var = this.T1;
        if (s71Var == null || !s71Var.g()) {
            return this.f0;
        }
        return false;
    }

    @Override // j11
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(un9Var, getContext(), this.a, 0, true, new nc2(this, (byte) 4), this.K0);
        this.Y1 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override // j11
    public final CharSequence F0() {
        return null;
    }

    @Override // j11
    public final void H0(float f) {
        q4b titleTextView = this.n1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
    }

    public final void U0(boolean z) {
        final byte b = 1;
        s71 s71Var = this.T1;
        final boolean z2 = s71Var != null && s71Var.g();
        Boolean bool = this.a2;
        if (bool == null || bool.booleanValue() != z2) {
            this.a2 = Boolean.valueOf(z2);
            d81 d81Var = this.X1;
            d81 d81Var2 = this.W1;
            if (z) {
                d81Var.setVisibility(0);
                ViewPropertyAnimator duration = d81Var.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.8f).scaleY(z2 ? 1.0f : 0.8f).setDuration(320L);
                k93 k93Var = k93.h;
                duration.setInterpolator(k93Var).withEndAction(new Runnable(this) { // from class: rk2
                    public final /* synthetic */ sk2 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r3;
                        boolean z3 = z2;
                        sk2 sk2Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!z3) {
                                    sk2Var.X1.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z3) {
                                    sk2Var.W1.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
                d81Var2.setVisibility(0);
                d81Var2.animate().alpha(z2 ? 0.0f : 1.0f).scaleX(!z2 ? 1.0f : 0.8f).scaleY(z2 ? 0.8f : 1.0f).setDuration(320L).setInterpolator(k93Var).withEndAction(new Runnable(this) { // from class: rk2
                    public final /* synthetic */ sk2 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        boolean z3 = z2;
                        sk2 sk2Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!z3) {
                                    sk2Var.X1.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z3) {
                                    sk2Var.W1.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
                return;
            }
            d81Var.setVisibility(z2 ? 0 : 8);
            d81Var.animate().cancel();
            d81Var.setAlpha(z2 ? 1.0f : 0.0f);
            d81Var.setScaleX(z2 ? 1.0f : 0.8f);
            d81Var.setScaleY(z2 ? 1.0f : 0.8f);
            d81Var2.setVisibility(z2 ? (byte) 8 : (byte) 0);
            d81Var2.animate().cancel();
            d81Var2.setAlpha(z2 ? 0.0f : 1.0f);
            d81Var2.setScaleX(!z2 ? 1.0f : 0.8f);
            d81Var2.setScaleY(z2 ? 0.8f : 1.0f);
        }
    }

    @Override // h01
    public final void l0() {
        int i;
        try {
            super.l0();
            int i2 = d7c.U6;
            int u0 = d7c.u0(i2, this.K0);
            if (u0 != this.c2) {
                this.c2 = u0;
                o0(u0);
                FrameLayout frameLayout = this.V1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{d7c.q1(0.0f, u0), u0, u0}));
                }
            }
            int u02 = d7c.u0(d7c.fk, this.K0);
            d81 d81Var = this.W1;
            if (d81Var != null && u02 != this.d2) {
                this.d2 = u02;
                d81Var.setColor(u02);
            }
            int u03 = d7c.u0(i2, this.K0);
            if (this.H0 >= 0 || (i = this.I0) != this.b2 || u03 == i) {
                return;
            }
            this.I0 = u03;
            this.b2 = u03;
            t0(u03);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
