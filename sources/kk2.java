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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kk2 extends e11 {
    public static final int e2 = -2;
    public final TL_account.TL_connectedBot R1;
    public final TLRPC.User S1;
    public final n71 T1;
    public final LinearLayout U1;
    public final FrameLayout V1;
    public final y71 W1;
    public final y71 X1;
    public kce Y1;
    public boolean Z1;
    public Boolean a2;
    public int b2;
    public int c2;
    public int d2;

    public kk2(Activity activity, TL_account.TL_connectedBot tL_connectedBot, jr7 jr7Var, bqd bqdVar) {
        super(2, bqdVar, (Context) activity, false);
        this.R1 = tL_connectedBot;
        TLRPC.User b2 = wp7.w1(this.a).b2(Long.valueOf(tL_connectedBot.bot_id));
        this.S1 = b2;
        this.D1 = an.M(36.0f);
        this.t1 = 0.15f;
        n71 n71Var = new n71(activity, this.a, new wc2(this, (byte) 6), bqdVar);
        this.T1 = n71Var;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = tL_connectedBot.recipients;
        this.Z1 = tL_businessBotRecipients.exclude_selected;
        n71Var.i(tL_businessBotRecipients);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        je0 je0Var = new je0((bqd) null);
        vg0 vg0Var = new vg0(activity);
        vg0Var.setRoundRadius(an.M(40.0f));
        je0Var.q(b2);
        vg0Var.g(b2, je0Var);
        linearLayout.addView(vg0Var, hyg.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        hrd.X(textView, fqd.A6, bqdVar);
        textView.setGravity(17);
        textView.setTypeface(an.o());
        textView.setText(nee.r(b2));
        linearLayout.addView(textView, hyg.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.n1.setTitle(nee.r(b2));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        hrd.X(textView2, fqd.s6, bqdVar);
        dd9.p(textView2, 17, null, 2131745116);
        linearLayout.addView(textView2, hyg.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = nee.p(b2);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            hrd.X(textView3, fqd.Rc, bqdVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, hyg.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = fqd.U6;
        p0(fqd.u0(i, this.K0));
        G(i);
        this.b2 = this.I0;
        pn9 pn9Var = this.m1;
        int i2 = this.v0;
        pn9Var.setPadding(i2, 0, i2, an.M(72.0f));
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, (byte) 14));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        frameLayout.setPadding(an.M(12.0f), an.M(6.0f), an.M(12.0f), an.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fqd.q1(0.0f, fqd.u0(i, this.K0)), fqd.u0(i, this.K0), fqd.u0(i, this.K0)}));
        y71 y71Var = new y71(bqdVar, activity, true);
        y71Var.setRoundRadius(24);
        this.W1 = y71Var;
        int u0 = fqd.u0(fqd.fk, this.K0);
        this.d2 = u0;
        y71Var.setColor(u0);
        y71Var.setText(oo6.M0(2131743654, null));
        y71Var.setOnClickListener(new b0(this, tL_connectedBot, jr7Var, (byte) 23));
        frameLayout.addView(y71Var, hyg.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        y71 y71Var2 = new y71(bqdVar, activity, true);
        y71Var2.setRoundRadius(24);
        this.X1 = y71Var2;
        y71Var2.setText(oo6.M0(2131752728, null));
        y71Var2.setOnClickListener(new oe1((Object) this, (Object) tL_connectedBot, (byte) 21));
        frameLayout.addView(y71Var2, hyg.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        U0(false);
        FrameLayout.LayoutParams e = hyg.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.v0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93.h);
        kh3Var.n(350L);
        this.m1.setItemAnimator(kh3Var);
        kce kceVar = this.Y1;
        if (kceVar != null) {
            kceVar.O(false);
        }
    }

    @Override // d01
    public final boolean A() {
        n71 n71Var = this.T1;
        if (n71Var == null || !n71Var.g()) {
            return this.f0;
        }
        return false;
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(pn9Var, getContext(), this.a, 0, true, new gc2(this, (byte) 4), this.K0);
        this.Y1 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return null;
    }

    @Override // e11
    public final void H0(float f) {
        j4b titleTextView = this.n1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
    }

    public final void U0(boolean z) {
        final byte b = 1;
        n71 n71Var = this.T1;
        final boolean z2 = n71Var != null && n71Var.g();
        Boolean bool = this.a2;
        if (bool == null || bool.booleanValue() != z2) {
            this.a2 = Boolean.valueOf(z2);
            y71 y71Var = this.X1;
            y71 y71Var2 = this.W1;
            if (z) {
                y71Var.setVisibility(0);
                ViewPropertyAnimator duration = y71Var.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.8f).scaleY(z2 ? 1.0f : 0.8f).setDuration(320L);
                c93 c93Var = c93.h;
                duration.setInterpolator(c93Var).withEndAction(new Runnable(this) { // from class: jk2
                    public final /* synthetic */ kk2 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r3;
                        boolean z3 = z2;
                        kk2 kk2Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!z3) {
                                    kk2Var.X1.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z3) {
                                    kk2Var.W1.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
                y71Var2.setVisibility(0);
                y71Var2.animate().alpha(z2 ? 0.0f : 1.0f).scaleX(!z2 ? 1.0f : 0.8f).scaleY(z2 ? 0.8f : 1.0f).setDuration(320L).setInterpolator(c93Var).withEndAction(new Runnable(this) { // from class: jk2
                    public final /* synthetic */ kk2 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        boolean z3 = z2;
                        kk2 kk2Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!z3) {
                                    kk2Var.X1.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z3) {
                                    kk2Var.W1.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
                return;
            }
            y71Var.setVisibility(z2 ? 0 : 8);
            y71Var.animate().cancel();
            y71Var.setAlpha(z2 ? 1.0f : 0.0f);
            y71Var.setScaleX(z2 ? 1.0f : 0.8f);
            y71Var.setScaleY(z2 ? 1.0f : 0.8f);
            y71Var2.setVisibility(z2 ? (byte) 8 : (byte) 0);
            y71Var2.animate().cancel();
            y71Var2.setAlpha(z2 ? 0.0f : 1.0f);
            y71Var2.setScaleX(!z2 ? 1.0f : 0.8f);
            y71Var2.setScaleY(z2 ? 0.8f : 1.0f);
        }
    }

    @Override // d01
    public final void m0() {
        int i;
        try {
            super.m0();
            int i2 = fqd.U6;
            int u0 = fqd.u0(i2, this.K0);
            if (u0 != this.c2) {
                this.c2 = u0;
                p0(u0);
                FrameLayout frameLayout = this.V1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fqd.q1(0.0f, u0), u0, u0}));
                }
            }
            int u02 = fqd.u0(fqd.fk, this.K0);
            y71 y71Var = this.W1;
            if (y71Var != null && u02 != this.d2) {
                this.d2 = u02;
                y71Var.setColor(u02);
            }
            int u03 = fqd.u0(i2, this.K0);
            if (this.H0 >= 0 || (i = this.I0) != this.b2 || u03 == i) {
                return;
            }
            this.I0 = u03;
            this.b2 = u03;
            u0(u03);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // e11, d01
    public final boolean z() {
        n71 n71Var = this.T1;
        if (n71Var != null) {
            n71Var.g();
        }
        return false;
    }
}
