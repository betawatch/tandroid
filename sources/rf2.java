// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rf2 extends nz0 {
    public static final int e2 = -2;
    public final npb R1;
    public final w8d S1;
    public final t51 T1;
    public final LinearLayout U1;
    public final FrameLayout V1;
    public final e61 W1;
    public final e61 X1;
    public jgf Y1;
    public boolean Z1;
    public Boolean a2;
    public int b2;
    public int c2;
    public int d2;

    public rf2(Activity activity, npb npbVar, ff7 ff7Var, ave aveVar) {
        super(2, aveVar, (Context) activity, false);
        this.R1 = npbVar;
        w8d b2 = rd7.w1(this.a).b2(Long.valueOf(npbVar.bot_id));
        this.S1 = b2;
        this.D1 = pm.M(36.0f);
        this.t1 = 0.15f;
        t51 t51Var = new t51(activity, this.a, new w82(this, (byte) 6), aveVar);
        this.T1 = t51Var;
        aib aibVar = npbVar.recipients;
        this.Z1 = aibVar.exclude_selected;
        t51Var.i(aibVar);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        md0 md0Var = new md0((ave) null);
        vf0 vf0Var = new vf0(activity);
        vf0Var.setRoundRadius(pm.M(40.0f));
        md0Var.p(b2);
        vf0Var.h(b2, md0Var);
        linearLayout.addView(vf0Var, f2i.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        fwe.X(textView, eve.A6, aveVar);
        textView.setGravity(17);
        textView.setTypeface(pm.o());
        textView.setText(hif.r(b2));
        linearLayout.addView(textView, f2i.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.n1.setTitle(hif.r(b2));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        fwe.X(textView2, eve.s6, aveVar);
        s98.o(textView2, 17, null, 2131745083);
        linearLayout.addView(textView2, f2i.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = hif.p(b2);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            fwe.X(textView3, eve.Rc, aveVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, f2i.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = eve.U6;
        p0(eve.u0(i, this.K0));
        G(i);
        this.b2 = this.I0;
        a89 a89Var = this.m1;
        int i2 = this.v0;
        a89Var.setPadding(i2, 0, i2, pm.M(72.0f));
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, (byte) 14));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        frameLayout.setPadding(pm.M(12.0f), pm.M(6.0f), pm.M(12.0f), pm.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eve.q1(0.0f, eve.u0(i, this.K0)), eve.u0(i, this.K0), eve.u0(i, this.K0)}));
        e61 e61Var = new e61(aveVar, activity, true);
        e61Var.setRoundRadius(24);
        this.W1 = e61Var;
        int u0 = eve.u0(eve.fk, this.K0);
        this.d2 = u0;
        e61Var.setColor(u0);
        e61Var.setText(md6.M0(2131743556, null));
        e61Var.setOnClickListener(new b0(this, npbVar, ff7Var, (byte) 23));
        frameLayout.addView(e61Var, f2i.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        e61 e61Var2 = new e61(aveVar, activity, true);
        e61Var2.setRoundRadius(24);
        this.X1 = e61Var2;
        e61Var2.setText(md6.M0(2131752728, null));
        e61Var2.setOnClickListener(new mc1((Object) this, (Object) npbVar, (byte) 20));
        frameLayout.addView(e61Var2, f2i.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        U0(false);
        FrameLayout.LayoutParams e = f2i.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.v0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        this.m1.setItemAnimator(wb3Var);
        jgf jgfVar = this.Y1;
        if (jgfVar != null) {
            jgfVar.O(false);
        }
    }

    @Override // ny0
    public final boolean A() {
        t51 t51Var = this.T1;
        if (t51Var == null || !t51Var.g()) {
            return this.f0;
        }
        return false;
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.a, 0, true, new i82(this, (byte) 4), this.K0);
        this.Y1 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return null;
    }

    @Override // nz0
    public final void H0(float f) {
        nka titleTextView = this.n1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
    }

    public final void U0(boolean z) {
        final byte b = 1;
        t51 t51Var = this.T1;
        final boolean z2 = t51Var != null && t51Var.g();
        Boolean bool = this.a2;
        if (bool == null || bool.booleanValue() != z2) {
            this.a2 = Boolean.valueOf(z2);
            e61 e61Var = this.X1;
            e61 e61Var2 = this.W1;
            if (z) {
                e61Var.setVisibility(0);
                ViewPropertyAnimator duration = e61Var.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.8f).scaleY(z2 ? 1.0f : 0.8f).setDuration(320L);
                q33 q33Var = q33.h;
                duration.setInterpolator(q33Var).withEndAction(new Runnable(this) { // from class: qf2
                    public final /* synthetic */ rf2 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r3;
                        boolean z3 = z2;
                        rf2 rf2Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!z3) {
                                    rf2Var.X1.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z3) {
                                    rf2Var.W1.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
                e61Var2.setVisibility(0);
                e61Var2.animate().alpha(z2 ? 0.0f : 1.0f).scaleX(!z2 ? 1.0f : 0.8f).scaleY(z2 ? 0.8f : 1.0f).setDuration(320L).setInterpolator(q33Var).withEndAction(new Runnable(this) { // from class: qf2
                    public final /* synthetic */ rf2 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        boolean z3 = z2;
                        rf2 rf2Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!z3) {
                                    rf2Var.X1.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z3) {
                                    rf2Var.W1.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
                return;
            }
            e61Var.setVisibility(z2 ? 0 : 8);
            e61Var.animate().cancel();
            e61Var.setAlpha(z2 ? 1.0f : 0.0f);
            e61Var.setScaleX(z2 ? 1.0f : 0.8f);
            e61Var.setScaleY(z2 ? 1.0f : 0.8f);
            e61Var2.setVisibility(z2 ? (byte) 8 : (byte) 0);
            e61Var2.animate().cancel();
            e61Var2.setAlpha(z2 ? 0.0f : 1.0f);
            e61Var2.setScaleX(!z2 ? 1.0f : 0.8f);
            e61Var2.setScaleY(z2 ? 0.8f : 1.0f);
        }
    }

    @Override // ny0
    public final void m0() {
        int i;
        try {
            super.m0();
            int i2 = eve.U6;
            int u0 = eve.u0(i2, this.K0);
            if (u0 != this.c2) {
                this.c2 = u0;
                p0(u0);
                FrameLayout frameLayout = this.V1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eve.q1(0.0f, u0), u0, u0}));
                }
            }
            int u02 = eve.u0(eve.fk, this.K0);
            e61 e61Var = this.W1;
            if (e61Var != null && u02 != this.d2) {
                this.d2 = u02;
                e61Var.setColor(u02);
            }
            int u03 = eve.u0(i2, this.K0);
            if (this.H0 >= 0 || (i = this.I0) != this.b2 || u03 == i) {
                return;
            }
            this.I0 = u03;
            this.b2 = u03;
            u0(u03);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // nz0, ny0
    public final boolean z() {
        t51 t51Var = this.T1;
        if (t51Var != null) {
            t51Var.g();
        }
        return false;
    }
}
