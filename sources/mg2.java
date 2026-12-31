// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mg2 extends sz0 {
    public static final int e2 = -2;
    public final hub R1;
    public final s8d S1;
    public final z51 T1;
    public final LinearLayout U1;
    public final FrameLayout V1;
    public final k61 W1;
    public final k61 X1;
    public kgf Y1;
    public boolean Z1;
    public Boolean a2;
    public int b2;
    public int c2;
    public int d2;

    public mg2(Activity activity, hub hubVar, uh7 uh7Var, wue wueVar) {
        super(2, wueVar, (Context) activity, false);
        this.R1 = hubVar;
        s8d b2 = gg7.w1(this.a).b2(Long.valueOf(hubVar.bot_id));
        this.S1 = b2;
        this.D1 = pm.M(36.0f);
        this.t1 = 0.15f;
        z51 z51Var = new z51(activity, this.a, new p92(this, (byte) 6), wueVar);
        this.T1 = z51Var;
        jnb jnbVar = hubVar.recipients;
        this.Z1 = jnbVar.exclude_selected;
        z51Var.i(jnbVar);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        nd0 nd0Var = new nd0((wue) null);
        wf0 wf0Var = new wf0(activity);
        wf0Var.setRoundRadius(pm.M(40.0f));
        nd0Var.p(b2);
        wf0Var.g(b2, nd0Var);
        linearLayout.addView(wf0Var, g2i.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        bwe.X(textView, ave.A6, wueVar);
        textView.setGravity(17);
        textView.setTypeface(pm.o());
        textView.setText(iif.r(b2));
        linearLayout.addView(textView, g2i.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.n1.setTitle(iif.r(b2));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        bwe.X(textView2, ave.s6, wueVar);
        dd8.o(textView2, 17, null, 2131745083);
        linearLayout.addView(textView2, g2i.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = iif.p(b2);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            bwe.X(textView3, ave.Rc, wueVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, g2i.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = ave.U6;
        o0(ave.u0(i, this.K0));
        F(i);
        this.b2 = this.I0;
        rb9 rb9Var = this.m1;
        int i2 = this.v0;
        rb9Var.setPadding(i2, 0, i2, pm.M(72.0f));
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, (byte) 14));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        frameLayout.setPadding(pm.M(12.0f), pm.M(6.0f), pm.M(12.0f), pm.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ave.q1(0.0f, ave.u0(i, this.K0)), ave.u0(i, this.K0), ave.u0(i, this.K0)}));
        k61 k61Var = new k61(wueVar, activity, true);
        k61Var.setRoundRadius(24);
        this.W1 = k61Var;
        int u0 = ave.u0(ave.fk, this.K0);
        this.d2 = u0;
        k61Var.setColor(u0);
        k61Var.setText(rf6.M0(2131743618, null));
        k61Var.setOnClickListener(new b0(this, hubVar, uh7Var, (byte) 23));
        frameLayout.addView(k61Var, g2i.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        k61 k61Var2 = new k61(wueVar, activity, true);
        k61Var2.setRoundRadius(24);
        this.X1 = k61Var2;
        k61Var2.setText(rf6.M0(2131752728, null));
        k61Var2.setOnClickListener(new sc1((Object) this, (Object) hubVar, (byte) 20));
        frameLayout.addView(k61Var2, g2i.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        U0(false);
        FrameLayout.LayoutParams e = g2i.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.v0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.m1.setItemAnimator(ad3Var);
        kgf kgfVar = this.Y1;
        if (kgfVar != null) {
            kgfVar.O(false);
        }
    }

    @Override // sy0
    public final boolean A() {
        z51 z51Var = this.T1;
        if (z51Var == null || !z51Var.g()) {
            return this.f0;
        }
        return false;
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, true, new z82(this, (byte) 4), this.K0);
        this.Y1 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override // sz0
    public final CharSequence E0() {
        return null;
    }

    @Override // sz0
    public final void H0(float f) {
        kpa titleTextView = this.n1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
    }

    public final void U0(boolean z) {
        final byte b = 1;
        z51 z51Var = this.T1;
        final boolean z2 = z51Var != null && z51Var.g();
        Boolean bool = this.a2;
        if (bool == null || bool.booleanValue() != z2) {
            this.a2 = Boolean.valueOf(z2);
            k61 k61Var = this.X1;
            k61 k61Var2 = this.W1;
            if (z) {
                k61Var.setVisibility(0);
                ViewPropertyAnimator duration = k61Var.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.8f).scaleY(z2 ? 1.0f : 0.8f).setDuration(320L);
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
                                    mg2Var.X1.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z3) {
                                    mg2Var.W1.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
                k61Var2.setVisibility(0);
                k61Var2.animate().alpha(z2 ? 0.0f : 1.0f).scaleX(!z2 ? 1.0f : 0.8f).scaleY(z2 ? 0.8f : 1.0f).setDuration(320L).setInterpolator(t43Var).withEndAction(new Runnable(this) { // from class: lg2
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
                                    mg2Var.X1.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z3) {
                                    mg2Var.W1.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
                return;
            }
            k61Var.setVisibility(z2 ? 0 : 8);
            k61Var.animate().cancel();
            k61Var.setAlpha(z2 ? 1.0f : 0.0f);
            k61Var.setScaleX(z2 ? 1.0f : 0.8f);
            k61Var.setScaleY(z2 ? 1.0f : 0.8f);
            k61Var2.setVisibility(z2 ? (byte) 8 : (byte) 0);
            k61Var2.animate().cancel();
            k61Var2.setAlpha(z2 ? 0.0f : 1.0f);
            k61Var2.setScaleX(!z2 ? 1.0f : 0.8f);
            k61Var2.setScaleY(z2 ? 0.8f : 1.0f);
        }
    }

    @Override // sy0
    public final void l0() {
        int i;
        try {
            super.l0();
            int i2 = ave.U6;
            int u0 = ave.u0(i2, this.K0);
            if (u0 != this.c2) {
                this.c2 = u0;
                o0(u0);
                FrameLayout frameLayout = this.V1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ave.q1(0.0f, u0), u0, u0}));
                }
            }
            int u02 = ave.u0(ave.fk, this.K0);
            k61 k61Var = this.W1;
            if (k61Var != null && u02 != this.d2) {
                this.d2 = u02;
                k61Var.setColor(u02);
            }
            int u03 = ave.u0(i2, this.K0);
            if (this.H0 >= 0 || (i = this.I0) != this.b2 || u03 == i) {
                return;
            }
            this.I0 = u03;
            this.b2 = u03;
            t0(u03);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // sz0, sy0
    public final boolean z() {
        z51 z51Var = this.T1;
        if (z51Var != null) {
            z51Var.g();
        }
        return false;
    }
}
