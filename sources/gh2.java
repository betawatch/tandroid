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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class gh2 extends zy0 {
    public static final int b2 = -2;
    public final TL_account.TL_connectedBot O1;
    public final TLRPC.User P1;
    public final g51 Q1;
    public final LinearLayout R1;
    public final FrameLayout S1;
    public final o51 T1;
    public final o51 U1;
    public qec V1;
    public boolean W1;
    public Boolean X1;
    public int Y1;
    public int Z1;
    public int a2;

    public gh2(Activity activity, TL_account.TL_connectedBot tL_connectedBot, xh7 xh7Var, atb atbVar) {
        super(2, atbVar, (Context) activity, false);
        this.O1 = tL_connectedBot;
        TLRPC.User X1 = fg7.s1(this.a).X1(Long.valueOf(tL_connectedBot.bot_id));
        this.P1 = X1;
        this.A1 = gl.M(36.0f);
        this.q1 = 0.15f;
        g51 g51Var = new g51(activity, this.a, new od2(this, (byte) 4), atbVar);
        this.Q1 = g51Var;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = tL_connectedBot.recipients;
        this.W1 = tL_businessBotRecipients.exclude_selected;
        g51Var.i(tL_businessBotRecipients);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.R1 = linearLayout;
        linearLayout.setOrientation(1);
        bc0 bc0Var = new bc0((atb) null);
        ne0 ne0Var = new ne0(activity);
        ne0Var.setRoundRadius(gl.M(40.0f));
        bc0Var.q(X1);
        ne0Var.g(X1, bc0Var);
        linearLayout.addView(ne0Var, vxe.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        cub.X(textView, etb.G6, atbVar);
        textView.setGravity(17);
        textView.setTypeface(gl.o());
        textView.setText(rgc.r(X1));
        linearLayout.addView(textView, vxe.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.k1.setTitle(rgc.r(X1));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        cub.X(textView2, etb.y6, atbVar);
        nm9.p(textView2, 17, null, 2131745275);
        linearLayout.addView(textView2, vxe.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = rgc.p(X1);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            cub.X(textView3, etb.Xc, atbVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, vxe.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = etb.a7;
        o0(etb.v0(i, this.H0));
        I(i);
        this.Y1 = this.F0;
        ub9 ub9Var = this.j1;
        int i2 = this.s0;
        ub9Var.setPadding(i2, 0, i2, gl.M(72.0f));
        this.j1.x1();
        this.j1.setOnItemClickListener(new u(this, (byte) 13));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        frameLayout.setPadding(gl.M(12.0f), gl.M(6.0f), gl.M(12.0f), gl.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{etb.p1(0.0f, etb.v0(i, this.H0)), etb.v0(i, this.H0), etb.v0(i, this.H0)}));
        o51 o51Var = new o51(atbVar, activity, true);
        o51Var.setRoundRadius(24);
        this.T1 = o51Var;
        int v0 = etb.v0(etb.nk, this.H0);
        this.a2 = v0;
        o51Var.setColor(v0);
        o51Var.setText(ue6.M0(2131743845, null));
        o51Var.setOnClickListener(new c0(this, tL_connectedBot, xh7Var, (byte) 23));
        frameLayout.addView(o51Var, vxe.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        o51 o51Var2 = new o51(atbVar, activity, true);
        o51Var2.setRoundRadius(24);
        this.U1 = o51Var2;
        o51Var2.setText(ue6.M0(2131752758, null));
        o51Var2.setOnClickListener(new fc1((Object) this, (Object) tL_connectedBot, (byte) 21));
        frameLayout.addView(o51Var2, vxe.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        T0(false);
        FrameLayout.LayoutParams e = vxe.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.s0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        qec qecVar = this.V1;
        if (qecVar != null) {
            qecVar.O(false);
        }
    }

    @Override // zy0, yx0
    public final boolean A() {
        g51 g51Var = this.Q1;
        if (g51Var != null) {
            g51Var.g();
        }
        return false;
    }

    @Override // zy0
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(ub9Var, getContext(), this.a, 0, true, new o92(this, (byte) 4), this.H0);
        this.V1 = qecVar;
        qecVar.r = false;
        return qecVar;
    }

    @Override // yx0
    public final boolean C() {
        g51 g51Var = this.Q1;
        if (g51Var == null || !g51Var.g()) {
            return this.c0;
        }
        return false;
    }

    @Override // zy0
    public final CharSequence E0() {
        return null;
    }

    @Override // zy0
    public final void G0(float f) {
        era titleTextView = this.k1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
    }

    public final void T0(boolean z) {
        final byte b = 1;
        g51 g51Var = this.Q1;
        final boolean z2 = g51Var != null && g51Var.g();
        Boolean bool = this.X1;
        if (bool == null || bool.booleanValue() != z2) {
            this.X1 = Boolean.valueOf(z2);
            o51 o51Var = this.U1;
            o51 o51Var2 = this.T1;
            if (z) {
                o51Var.setVisibility(0);
                ViewPropertyAnimator duration = o51Var.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.8f).scaleY(z2 ? 1.0f : 0.8f).setDuration(320L);
                q53 q53Var = q53.h;
                duration.setInterpolator(q53Var).withEndAction(new Runnable(this) { // from class: fh2
                    public final /* synthetic */ gh2 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = r3;
                        boolean z3 = z2;
                        gh2 gh2Var = this.b;
                        switch (b3) {
                            case 0:
                                if (!z3) {
                                    gh2Var.U1.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z3) {
                                    gh2Var.T1.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
                o51Var2.setVisibility(0);
                o51Var2.animate().alpha(z2 ? 0.0f : 1.0f).scaleX(!z2 ? 1.0f : 0.8f).scaleY(z2 ? 0.8f : 1.0f).setDuration(320L).setInterpolator(q53Var).withEndAction(new Runnable(this) { // from class: fh2
                    public final /* synthetic */ gh2 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        boolean z3 = z2;
                        gh2 gh2Var = this.b;
                        switch (b3) {
                            case 0:
                                if (!z3) {
                                    gh2Var.U1.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z3) {
                                    gh2Var.T1.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
                return;
            }
            o51Var.setVisibility(z2 ? 0 : 8);
            o51Var.animate().cancel();
            o51Var.setAlpha(z2 ? 1.0f : 0.0f);
            o51Var.setScaleX(z2 ? 1.0f : 0.8f);
            o51Var.setScaleY(z2 ? 1.0f : 0.8f);
            o51Var2.setVisibility(z2 ? (byte) 8 : (byte) 0);
            o51Var2.animate().cancel();
            o51Var2.setAlpha(z2 ? 0.0f : 1.0f);
            o51Var2.setScaleX(!z2 ? 1.0f : 0.8f);
            o51Var2.setScaleY(z2 ? 0.8f : 1.0f);
        }
    }

    @Override // yx0
    public final void l0() {
        int i;
        try {
            super.l0();
            int i2 = etb.a7;
            int v0 = etb.v0(i2, this.H0);
            if (v0 != this.Z1) {
                this.Z1 = v0;
                o0(v0);
                FrameLayout frameLayout = this.S1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{etb.p1(0.0f, v0), v0, v0}));
                }
            }
            int v02 = etb.v0(etb.nk, this.H0);
            o51 o51Var = this.T1;
            if (o51Var != null && v02 != this.a2) {
                this.a2 = v02;
                o51Var.setColor(v02);
            }
            int v03 = etb.v0(i2, this.H0);
            if (this.E0 >= 0 || (i = this.F0) != this.Y1 || v03 == i) {
                return;
            }
            this.F0 = v03;
            this.Y1 = v03;
            t0(v03);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
