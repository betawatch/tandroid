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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mg2 extends oy0 {
    public static final int f2 = -2;
    public final TL_account.TL_connectedBot S1;
    public final TLRPC.User T1;
    public final v41 U1;
    public final LinearLayout V1;
    public final FrameLayout W1;
    public final d51 X1;
    public final d51 Y1;
    public ccc Z1;
    public boolean a2;
    public Boolean b2;
    public int c2;
    public int d2;
    public int e2;

    public mg2(Activity activity, TL_account.TL_connectedBot tL_connectedBot, vf7 vf7Var, kqb kqbVar) {
        super(2, kqbVar, (Context) activity, false);
        this.S1 = tL_connectedBot;
        TLRPC.User X1 = ce7.s1(this.a).X1(Long.valueOf(tL_connectedBot.bot_id));
        this.T1 = X1;
        this.E1 = gl.M(36.0f);
        this.u1 = 0.15f;
        v41 v41Var = new v41(activity, this.a, new ee2(this, (byte) 2), kqbVar);
        this.U1 = v41Var;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = tL_connectedBot.recipients;
        this.a2 = tL_businessBotRecipients.exclude_selected;
        v41Var.i(tL_businessBotRecipients);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.V1 = linearLayout;
        linearLayout.setOrientation(1);
        rb0 rb0Var = new rb0((kqb) null);
        de0 de0Var = new de0(activity);
        de0Var.setRoundRadius(gl.M(40.0f));
        rb0Var.q(X1);
        de0Var.g(X1, rb0Var);
        linearLayout.addView(de0Var, que.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        nrb.X(textView, pqb.G6, kqbVar);
        textView.setGravity(17);
        textView.setTypeface(gl.o());
        textView.setText(cec.r(X1));
        linearLayout.addView(textView, que.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.o1.setTitle(cec.r(X1));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        nrb.X(textView2, pqb.y6, kqbVar);
        ck9.q(textView2, 17, null, 2131745280);
        linearLayout.addView(textView2, que.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = cec.p(X1);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            nrb.X(textView3, pqb.Xc, kqbVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, que.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = pqb.a7;
        s0(pqb.v0(i, this.J0));
        L(i);
        this.c2 = this.H0;
        l99 l99Var = this.n1;
        int i2 = this.u0;
        l99Var.setPadding(i2, 0, i2, gl.M(72.0f));
        this.n1.u1();
        this.n1.setOnItemClickListener(new u(this, (byte) 13));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.W1 = frameLayout;
        frameLayout.setPadding(gl.M(12.0f), gl.M(6.0f), gl.M(12.0f), gl.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{pqb.p1(0.0f, pqb.v0(i, this.J0)), pqb.v0(i, this.J0), pqb.v0(i, this.J0)}));
        d51 d51Var = new d51(kqbVar, activity, true);
        d51Var.setRoundRadius(24);
        this.X1 = d51Var;
        int v0 = pqb.v0(pqb.nk, this.J0);
        this.e2 = v0;
        d51Var.setColor(v0);
        d51Var.setText(sc6.M0(2131743850, null));
        d51Var.setOnClickListener(new c0(this, tL_connectedBot, vf7Var, (byte) 23));
        frameLayout.addView(d51Var, que.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        d51 d51Var2 = new d51(kqbVar, activity, true);
        d51Var2.setRoundRadius(24);
        this.Y1 = d51Var2;
        d51Var2.setText(sc6.M0(2131752758, null));
        d51Var2.setOnClickListener(new ub1((Object) this, (Object) tL_connectedBot, (byte) 21));
        frameLayout.addView(d51Var2, que.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        Z0(false);
        FrameLayout.LayoutParams e = que.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.u0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43.h);
        ic3Var.n(350L);
        this.n1.setItemAnimator(ic3Var);
        ccc cccVar = this.Z1;
        if (cccVar != null) {
            cccVar.O(false);
        }
    }

    @Override // oy0, nx0
    public final boolean D() {
        v41 v41Var = this.U1;
        if (v41Var != null) {
            v41Var.g();
        }
        return false;
    }

    @Override // nx0
    public final boolean E() {
        v41 v41Var = this.U1;
        if (v41Var == null || !v41Var.g()) {
            return this.d0;
        }
        return false;
    }

    @Override // oy0
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.a, 0, true, new t82(this, (byte) 4), this.J0);
        this.Z1 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        return null;
    }

    @Override // oy0
    public final void M0(float f) {
        qoa titleTextView = this.o1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
    }

    public final void Z0(boolean z) {
        final byte b = 1;
        v41 v41Var = this.U1;
        final boolean z2 = v41Var != null && v41Var.g();
        Boolean bool = this.b2;
        if (bool == null || bool.booleanValue() != z2) {
            this.b2 = Boolean.valueOf(z2);
            d51 d51Var = this.Y1;
            d51 d51Var2 = this.X1;
            if (z) {
                d51Var.setVisibility(0);
                ViewPropertyAnimator duration = d51Var.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.8f).scaleY(z2 ? 1.0f : 0.8f).setDuration(320L);
                t43 t43Var = t43.h;
                duration.setInterpolator(t43Var).withEndAction(new Runnable(this) { // from class: lg2
                    public final /* synthetic */ mg2 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r3;
                        boolean z3 = z2;
                        mg2 mg2Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!z3) {
                                    mg2Var.Y1.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z3) {
                                    mg2Var.X1.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
                d51Var2.setVisibility(0);
                d51Var2.animate().alpha(z2 ? 0.0f : 1.0f).scaleX(!z2 ? 1.0f : 0.8f).scaleY(z2 ? 0.8f : 1.0f).setDuration(320L).setInterpolator(t43Var).withEndAction(new Runnable(this) { // from class: lg2
                    public final /* synthetic */ mg2 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        boolean z3 = z2;
                        mg2 mg2Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!z3) {
                                    mg2Var.Y1.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z3) {
                                    mg2Var.X1.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
                return;
            }
            d51Var.setVisibility(z2 ? 0 : 8);
            d51Var.animate().cancel();
            d51Var.setAlpha(z2 ? 1.0f : 0.0f);
            d51Var.setScaleX(z2 ? 1.0f : 0.8f);
            d51Var.setScaleY(z2 ? 1.0f : 0.8f);
            d51Var2.setVisibility(z2 ? (byte) 8 : (byte) 0);
            d51Var2.animate().cancel();
            d51Var2.setAlpha(z2 ? 0.0f : 1.0f);
            d51Var2.setScaleX(!z2 ? 1.0f : 0.8f);
            d51Var2.setScaleY(z2 ? 0.8f : 1.0f);
        }
    }

    @Override // nx0
    public final void p0() {
        int i;
        try {
            super.p0();
            int i2 = pqb.a7;
            int v0 = pqb.v0(i2, this.J0);
            if (v0 != this.d2) {
                this.d2 = v0;
                s0(v0);
                FrameLayout frameLayout = this.W1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{pqb.p1(0.0f, v0), v0, v0}));
                }
            }
            int v02 = pqb.v0(pqb.nk, this.J0);
            d51 d51Var = this.X1;
            if (d51Var != null && v02 != this.e2) {
                this.e2 = v02;
                d51Var.setColor(v02);
            }
            int v03 = pqb.v0(i2, this.J0);
            if (this.G0 >= 0 || (i = this.H0) != this.c2 || v03 == i) {
                return;
            }
            this.H0 = v03;
            this.c2 = v03;
            y0(v03);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
