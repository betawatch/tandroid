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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ni2 extends wz0 {
    public static final int b2 = -2;
    public final TL_account.TL_connectedBot O1;
    public final TLRPC.User P1;
    public final d61 Q1;
    public final LinearLayout R1;
    public final FrameLayout S1;
    public final o61 T1;
    public final o61 U1;
    public tjc V1;
    public boolean W1;
    public Boolean X1;
    public int Y1;
    public int Z1;
    public int a2;

    public ni2(Activity activity, TL_account.TL_connectedBot tL_connectedBot, ki7 ki7Var, ayb aybVar) {
        super(2, aybVar, (Context) activity, false);
        this.O1 = tL_connectedBot;
        TLRPC.User X1 = mj7.s1(this.a).X1(Long.valueOf(tL_connectedBot.bot_id));
        this.P1 = X1;
        this.A1 = bm.M(36.0f);
        this.q1 = 0.15f;
        d61 d61Var = new d61(activity, this.a, new pe2(this, (byte) 4), aybVar);
        this.Q1 = d61Var;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = tL_connectedBot.recipients;
        this.W1 = tL_businessBotRecipients.exclude_selected;
        d61Var.i(tL_businessBotRecipients);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.R1 = linearLayout;
        linearLayout.setOrientation(1);
        ad0 ad0Var = new ad0((ayb) null);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(40.0f));
        ad0Var.q(X1);
        mf0Var.g(X1, ad0Var);
        linearLayout.addView(mf0Var, j3f.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        gzb.X(textView, eyb.A6, aybVar);
        textView.setGravity(17);
        textView.setTypeface(bm.o());
        textView.setText(tlc.r(X1));
        linearLayout.addView(textView, j3f.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.k1.setTitle(tlc.r(X1));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        gzb.X(textView2, eyb.s6, aybVar);
        qs9.p(textView2, 17, null, 2131745194);
        linearLayout.addView(textView2, j3f.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = tlc.p(X1);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            gzb.X(textView3, eyb.Rc, aybVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, j3f.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = eyb.U6;
        o0(eyb.u0(i, this.H0));
        I(i);
        this.Y1 = this.F0;
        eg9 eg9Var = this.j1;
        int i2 = this.s0;
        eg9Var.setPadding(i2, 0, i2, bm.M(72.0f));
        this.j1.y1();
        this.j1.setOnItemClickListener(new u(this, (byte) 13));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        frameLayout.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eyb.p1(0.0f, eyb.u0(i, this.H0)), eyb.u0(i, this.H0), eyb.u0(i, this.H0)}));
        o61 o61Var = new o61(aybVar, activity, true);
        o61Var.setRoundRadius(24);
        this.T1 = o61Var;
        int u0 = eyb.u0(eyb.fk, this.H0);
        this.a2 = u0;
        o61Var.setColor(u0);
        o61Var.setText(ii6.M0(2131743761, null));
        o61Var.setOnClickListener(new c0(this, tL_connectedBot, ki7Var, (byte) 23));
        frameLayout.addView(o61Var, j3f.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        o61 o61Var2 = new o61(aybVar, activity, true);
        o61Var2.setRoundRadius(24);
        this.U1 = o61Var2;
        o61Var2.setText(ii6.M0(2131752760, null));
        o61Var2.setOnClickListener(new fd1((Object) this, (Object) tL_connectedBot, (byte) 21));
        frameLayout.addView(o61Var2, j3f.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        T0(false);
        FrameLayout.LayoutParams e = j3f.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.s0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        tjc tjcVar = this.V1;
        if (tjcVar != null) {
            tjcVar.O(false);
        }
    }

    @Override // wz0, vy0
    public final boolean A() {
        d61 d61Var = this.Q1;
        if (d61Var != null) {
            d61Var.g();
        }
        return false;
    }

    @Override // vy0
    public final boolean B() {
        d61 d61Var = this.Q1;
        if (d61Var == null || !d61Var.g()) {
            return this.c0;
        }
        return false;
    }

    @Override // wz0
    public final dg9 B0(eg9 eg9Var) {
        tjc tjcVar = new tjc(eg9Var, getContext(), this.a, 0, true, new la2(this, (byte) 4), this.H0);
        this.V1 = tjcVar;
        tjcVar.r = false;
        return tjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return null;
    }

    @Override // wz0
    public final void G0(float f) {
        wva titleTextView = this.k1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
    }

    public final void T0(boolean z) {
        final byte b = 1;
        d61 d61Var = this.Q1;
        final boolean z2 = d61Var != null && d61Var.g();
        Boolean bool = this.X1;
        if (bool == null || bool.booleanValue() != z2) {
            this.X1 = Boolean.valueOf(z2);
            o61 o61Var = this.U1;
            o61 o61Var2 = this.T1;
            if (z) {
                o61Var.setVisibility(0);
                ViewPropertyAnimator duration = o61Var.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.8f).scaleY(z2 ? 1.0f : 0.8f).setDuration(320L);
                f73 f73Var = f73.h;
                duration.setInterpolator(f73Var).withEndAction(new Runnable(this) { // from class: mi2
                    public final /* synthetic */ ni2 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = r3;
                        boolean z3 = z2;
                        ni2 ni2Var = this.b;
                        switch (b3) {
                            case 0:
                                if (!z3) {
                                    ni2Var.U1.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z3) {
                                    ni2Var.T1.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
                o61Var2.setVisibility(0);
                o61Var2.animate().alpha(z2 ? 0.0f : 1.0f).scaleX(!z2 ? 1.0f : 0.8f).scaleY(z2 ? 0.8f : 1.0f).setDuration(320L).setInterpolator(f73Var).withEndAction(new Runnable(this) { // from class: mi2
                    public final /* synthetic */ ni2 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        boolean z3 = z2;
                        ni2 ni2Var = this.b;
                        switch (b3) {
                            case 0:
                                if (!z3) {
                                    ni2Var.U1.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z3) {
                                    ni2Var.T1.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
                return;
            }
            o61Var.setVisibility(z2 ? 0 : 8);
            o61Var.animate().cancel();
            o61Var.setAlpha(z2 ? 1.0f : 0.0f);
            o61Var.setScaleX(z2 ? 1.0f : 0.8f);
            o61Var.setScaleY(z2 ? 1.0f : 0.8f);
            o61Var2.setVisibility(z2 ? (byte) 8 : (byte) 0);
            o61Var2.animate().cancel();
            o61Var2.setAlpha(z2 ? 0.0f : 1.0f);
            o61Var2.setScaleX(!z2 ? 1.0f : 0.8f);
            o61Var2.setScaleY(z2 ? 0.8f : 1.0f);
        }
    }

    @Override // vy0
    public final void l0() {
        int i;
        try {
            super.l0();
            int i2 = eyb.U6;
            int u0 = eyb.u0(i2, this.H0);
            if (u0 != this.Z1) {
                this.Z1 = u0;
                o0(u0);
                FrameLayout frameLayout = this.S1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eyb.p1(0.0f, u0), u0, u0}));
                }
            }
            int u02 = eyb.u0(eyb.fk, this.H0);
            o61 o61Var = this.T1;
            if (o61Var != null && u02 != this.a2) {
                this.a2 = u02;
                o61Var.setColor(u02);
            }
            int u03 = eyb.u0(i2, this.H0);
            if (this.E0 >= 0 || (i = this.F0) != this.Y1 || u03 == i) {
                return;
            }
            this.F0 = u03;
            this.Y1 = u03;
            t0(u03);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
