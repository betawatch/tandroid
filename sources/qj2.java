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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qj2 extends k01 {
    public static final int e2 = -2;
    public final TL_account.TL_connectedBot R1;
    public final TLRPC.User S1;
    public final u61 T1;
    public final LinearLayout U1;
    public final FrameLayout V1;
    public final f71 W1;
    public final f71 X1;
    public ksc Y1;
    public boolean Z1;
    public Boolean a2;
    public int b2;
    public int c2;
    public int d2;

    public qj2(Activity activity, TL_account.TL_connectedBot tL_connectedBot, do7 do7Var, f6c f6cVar) {
        super(2, f6cVar, (Context) activity, false);
        this.R1 = tL_connectedBot;
        TLRPC.User X1 = ep7.s1(this.a).X1(Long.valueOf(tL_connectedBot.bot_id));
        this.S1 = X1;
        this.D1 = cm.M(36.0f);
        this.t1 = 0.15f;
        u61 u61Var = new u61(activity, this.a, new og2(this, (byte) 3), f6cVar);
        this.T1 = u61Var;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients = tL_connectedBot.recipients;
        this.Z1 = tL_businessBotRecipients.exclude_selected;
        u61Var.i(tL_businessBotRecipients);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        ld0 ld0Var = new ld0((f6c) null);
        xf0 xf0Var = new xf0(activity);
        xf0Var.setRoundRadius(cm.M(40.0f));
        ld0Var.q(X1);
        xf0Var.g(X1, ld0Var);
        linearLayout.addView(xf0Var, zdf.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        m7c.X(textView, j6c.A6, f6cVar);
        textView.setGravity(17);
        textView.setTypeface(cm.o());
        textView.setText(muc.r(X1));
        linearLayout.addView(textView, zdf.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.n1.setTitle(muc.r(X1));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        m7c.X(textView2, j6c.s6, f6cVar);
        le9.q(textView2, 17, null, 2131745158);
        linearLayout.addView(textView2, zdf.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = muc.p(X1);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            m7c.X(textView3, j6c.Rc, f6cVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, zdf.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = j6c.U6;
        n0(j6c.u0(i, this.K0));
        G(i);
        this.b2 = this.I0;
        bn9 bn9Var = this.m1;
        int i2 = this.v0;
        bn9Var.setPadding(i2, 0, i2, cm.M(72.0f));
        this.m1.y1();
        this.m1.setOnItemClickListener(new t(this, (byte) 13));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        frameLayout.setPadding(cm.M(12.0f), cm.M(6.0f), cm.M(12.0f), cm.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j6c.p1(0.0f, j6c.u0(i, this.K0)), j6c.u0(i, this.K0), j6c.u0(i, this.K0)}));
        f71 f71Var = new f71(f6cVar, activity, true);
        f71Var.setRoundRadius(24);
        this.W1 = f71Var;
        int u0 = j6c.u0(j6c.fk, this.K0);
        this.d2 = u0;
        f71Var.setColor(u0);
        f71Var.setText(on6.M0(2131743725, null));
        f71Var.setOnClickListener(new b0(this, tL_connectedBot, do7Var, (byte) 23));
        frameLayout.addView(f71Var, zdf.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        f71 f71Var2 = new f71(f6cVar, activity, true);
        f71Var2.setRoundRadius(24);
        this.X1 = f71Var2;
        f71Var2.setText(on6.M0(2131752760, null));
        f71Var2.setOnClickListener(new wd1((Object) this, (Object) tL_connectedBot, (byte) 21));
        frameLayout.addView(f71Var2, zdf.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        T0(false);
        FrameLayout.LayoutParams e = zdf.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.v0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        this.m1.setItemAnimator(pg3Var);
        ksc kscVar = this.Y1;
        if (kscVar != null) {
            kscVar.O(false);
        }
    }

    @Override // jz0
    public final boolean A() {
        u61 u61Var = this.T1;
        if (u61Var == null || !u61Var.g()) {
            return this.f0;
        }
        return false;
    }

    @Override // k01
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, 0, true, new ob2(this, (byte) 4), this.K0);
        this.Y1 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override // k01
    public final CharSequence E0() {
        return null;
    }

    @Override // k01
    public final void G0(float f) {
        t3b titleTextView = this.n1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
    }

    public final void T0(boolean z) {
        final byte b = 1;
        u61 u61Var = this.T1;
        final boolean z2 = u61Var != null && u61Var.g();
        Boolean bool = this.a2;
        if (bool == null || bool.booleanValue() != z2) {
            this.a2 = Boolean.valueOf(z2);
            f71 f71Var = this.X1;
            f71 f71Var2 = this.W1;
            if (z) {
                f71Var.setVisibility(0);
                ViewPropertyAnimator duration = f71Var.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.8f).scaleY(z2 ? 1.0f : 0.8f).setDuration(320L);
                i83 i83Var = i83.h;
                duration.setInterpolator(i83Var).withEndAction(new Runnable(this) { // from class: pj2
                    public final /* synthetic */ qj2 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r3;
                        boolean z3 = z2;
                        qj2 qj2Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!z3) {
                                    qj2Var.X1.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z3) {
                                    qj2Var.W1.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
                f71Var2.setVisibility(0);
                f71Var2.animate().alpha(z2 ? 0.0f : 1.0f).scaleX(!z2 ? 1.0f : 0.8f).scaleY(z2 ? 0.8f : 1.0f).setDuration(320L).setInterpolator(i83Var).withEndAction(new Runnable(this) { // from class: pj2
                    public final /* synthetic */ qj2 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        boolean z3 = z2;
                        qj2 qj2Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!z3) {
                                    qj2Var.X1.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z3) {
                                    qj2Var.W1.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
                return;
            }
            f71Var.setVisibility(z2 ? 0 : 8);
            f71Var.animate().cancel();
            f71Var.setAlpha(z2 ? 1.0f : 0.0f);
            f71Var.setScaleX(z2 ? 1.0f : 0.8f);
            f71Var.setScaleY(z2 ? 1.0f : 0.8f);
            f71Var2.setVisibility(z2 ? (byte) 8 : (byte) 0);
            f71Var2.animate().cancel();
            f71Var2.setAlpha(z2 ? 0.0f : 1.0f);
            f71Var2.setScaleX(!z2 ? 1.0f : 0.8f);
            f71Var2.setScaleY(z2 ? 0.8f : 1.0f);
        }
    }

    @Override // jz0
    public final void k0() {
        int i;
        try {
            super.k0();
            int i2 = j6c.U6;
            int u0 = j6c.u0(i2, this.K0);
            if (u0 != this.c2) {
                this.c2 = u0;
                n0(u0);
                FrameLayout frameLayout = this.V1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j6c.p1(0.0f, u0), u0, u0}));
                }
            }
            int u02 = j6c.u0(j6c.fk, this.K0);
            f71 f71Var = this.W1;
            if (f71Var != null && u02 != this.d2) {
                this.d2 = u02;
                f71Var.setColor(u02);
            }
            int u03 = j6c.u0(i2, this.K0);
            if (this.H0 >= 0 || (i = this.I0) != this.b2 || u03 == i) {
                return;
            }
            this.I0 = u03;
            this.b2 = u03;
            s0(u03);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // k01, jz0
    public final boolean z() {
        u61 u61Var = this.T1;
        if (u61Var != null) {
            u61Var.g();
        }
        return false;
    }
}
