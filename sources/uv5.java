// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uv5 extends dz0 implements ax7 {
    public final TextView[] k1;
    public final TextView l1;
    public final mb6 m1;
    public final yv1 n1;
    public final lc9 o1;
    public final tv5 p1;
    public boolean q1;
    public final ic9 r1;
    public final TextView[] s1;
    public final String t1;

    public uv5(Context context, String str, yv1 yv1Var, ule uleVar) {
        super(1, uleVar, context, false);
        this.k1 = new TextView[2];
        this.s1 = new TextView[2];
        s45 s45Var = new s45(this, (byte) 28);
        this.x0 = false;
        this.w0 = false;
        this.n1 = yv1Var;
        this.t1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        TextView textView = new TextView(context);
        nu8.w(textView, 1, 20.0f);
        int i = yle.d5;
        ane.X(textView, i, uleVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, euh.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        ic9 ic9Var = new ic9(R.raw.import_finish, nm.M(120.0f), nm.M(120.0f), false, null);
        this.r1 = ic9Var;
        ic9Var.F(true);
        lc9 lc9Var = new lc9(context);
        this.o1 = lc9Var;
        lc9Var.setAutoRepeat(true);
        lc9Var.f(R.raw.import_loop, ex7.E1, ex7.E1, null);
        lc9Var.d();
        frameLayout.addView(lc9Var, euh.d(ex7.p2, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        lc9Var.getAnimatedDrawable().O(ex7.H2, s45Var);
        TextView textView2 = new TextView(context);
        this.l1 = textView2;
        nu8.w(textView2, 1, 24.0f);
        ane.X(textView2, i, uleVar);
        frameLayout.addView(textView2, euh.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        mb6 mb6Var = new mb6(getContext());
        this.m1 = mb6Var;
        int i2 = yle.xi;
        mb6Var.setProgressColor(yle.u0(i2, this.K0));
        mb6Var.setBackColor(yle.u0(yle.A5, this.K0));
        frameLayout.addView(mb6Var, euh.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        tv5 tv5Var = new tv5(context);
        View view = new View(context);
        tv5Var.a = view;
        int M = nm.M(4.0f);
        int u0 = yle.u0(i2, uleVar);
        int i3 = yle.zi;
        int u02 = yle.u0(i3, uleVar);
        Drawable h0 = yle.h0(M, M, M, M, u0, u02, u02);
        wme M2 = ane.M(i2);
        wme M3 = ane.M(i3);
        view.setBackground(h0);
        ane.j(view, h0, M2, M3, uleVar);
        tv5Var.addView(view, euh.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        tv5Var.d = linearLayout;
        linearLayout.setOrientation(0);
        tv5Var.addView(linearLayout, euh.e(-2, -2, 17));
        lc9 lc9Var2 = new lc9(context);
        tv5Var.c = lc9Var2;
        int M4 = nm.M(20.0f);
        int i4 = yle.Bi;
        ShapeDrawable I = yle.I(M4, yle.u0(i4, uleVar));
        wme M5 = ane.M(i4);
        lc9Var2.setBackground(I);
        ane.j(lc9Var2, I, M5, null, uleVar);
        lc9Var2.setScaleType(ImageView.ScaleType.CENTER);
        ane.s(lc9Var2, i2, uleVar, PorterDuff.Mode.MULTIPLY);
        lc9Var2.f(R.raw.import_check, 26, 26, null);
        lc9Var2.setScaleX(0.8f);
        lc9Var2.setScaleY(0.8f);
        linearLayout.addView(lc9Var2, euh.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        tv5Var.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        sh4.w(textView3, i4, uleVar, 1, 14.0f);
        linearLayout.addView(textView3, euh.t(-2, -2, 16, 10, 0, 0, 0));
        this.p1 = tv5Var;
        tv5Var.setBackground(null);
        tv5Var.setText(fj6.M0(2131748904, null));
        tv5Var.setVisibility(4);
        view.setOnClickListener(new t35(this, (byte) 15));
        view.setPivotY(nm.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView(tv5Var, euh.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.k1[i5] = new TextView(context);
            this.k1[i5].setTextSize(1, 16.0f);
            this.k1[i5].setTypeface(nm.o());
            ane.X(this.k1[i5], yle.d5, uleVar);
            frameLayout.addView(this.k1[i5], euh.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.s1[i5] = new TextView(context);
            this.s1[i5].setTextSize(1, 14.0f);
            ane.X(this.s1[i5], yle.l5, uleVar);
            this.s1[i5].setGravity(1);
            frameLayout.addView(this.s1[i5], euh.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.s1;
            if (i5 == 0) {
                textViewArr[i5].setText(fj6.M0(2131748889, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.s1[i5].setTranslationY(nm.M(10.0f));
                this.k1[i5].setAlpha(0.0f);
                this.k1[i5].setTranslationY(nm.M(10.0f));
            }
        }
        if (this.n1 != null) {
            textView.setText(fj6.M0(2131748888, null));
            fha A = this.n1.getSendMessagesHelper().A(this.n1.a());
            this.l1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.m1.a(false, A.l / 100.0f);
            this.k1[0].setText(fj6.a0("ImportCount", null, 2131748905, nm.j0(A.i, false, false), nm.j0(A.h, false, false)));
            this.s1[1].setText(fj6.M0(2131748903, null));
            this.k1[1].setText(fj6.M0(2131748902, null));
            this.n1.getNotificationCenter().b(this, ex7.x1);
            return;
        }
        textView.setText(fj6.M0(2131748878, null));
        jha jhaVar = (jha) oha.B(this.a).J.get(str);
        this.l1.setText(String.format("%d%%", Integer.valueOf(jhaVar.j)));
        this.m1.a(false, jhaVar.j / 100.0f);
        this.k1[0].setText(fj6.a0("ImportCount", null, 2131748905, nm.j0(jhaVar.i, false, false), nm.j0(jhaVar.h, false, false)));
        this.s1[1].setText(fj6.M0(2131748883, null));
        this.k1[1].setText(fj6.M0(2131748882, null));
        ex7.f(this.a).b(this, ex7.y1);
    }

    @Override // dz0
    public final void C() {
        super.C();
        yv1 yv1Var = this.n1;
        if (yv1Var != null) {
            yv1Var.getNotificationCenter().n(this, ex7.x1);
        } else {
            ex7.f(this.a).n(this, ex7.y1);
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.x1;
        mb6 mb6Var = this.m1;
        TextView[] textViewArr = this.k1;
        TextView textView = this.l1;
        lc9 lc9Var = this.o1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            yv1 yv1Var = this.n1;
            fha A = yv1Var.getSendMessagesHelper().A(yv1Var.a());
            if (A == null) {
                z0();
                return;
            }
            if (!this.q1 && ((180 - lc9Var.getAnimatedDrawable().e0) * 16.6d) + 3000.0d >= A.p) {
                lc9Var.setAutoRepeat(false);
                this.q1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(fj6.a0("ImportCount", null, 2131748905, nm.j0(A.i, false, false), nm.j0(A.h, false, false)));
            mb6Var.a(true, A.l / 100.0f);
            return;
        }
        if (i == ex7.y1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            jha jhaVar = (jha) oha.B(this.a).J.get(this.t1);
            if (jhaVar == null) {
                z0();
                return;
            }
            if (!this.q1 && ((180 - lc9Var.getAnimatedDrawable().e0) * 16.6d) + 3000.0d >= jhaVar.n) {
                lc9Var.setAutoRepeat(false);
                this.q1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(jhaVar.j)));
            textViewArr[0].setText(fj6.a0("ImportCount", null, 2131748905, nm.j0(jhaVar.i, false, false), nm.j0(jhaVar.h, false, false)));
            mb6Var.a(true, jhaVar.j / 100.0f);
        }
    }

    @Override // dz0
    public final void m0() {
        try {
            super.m0();
            mb6 mb6Var = this.m1;
            if (mb6Var != null) {
                mb6Var.setProgressColor(yle.u0(yle.xi, this.K0));
                mb6Var.setBackColor(yle.u0(yle.A5, this.K0));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void z0() {
        this.q1 = true;
        this.o1.setAutoRepeat(false);
        tv5 tv5Var = this.p1;
        tv5Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(i63.g);
        Property property = View.ALPHA;
        TextView textView = this.l1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, -nm.M(10.0f));
        TextView[] textViewArr = this.s1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property2, -nm.M(10.0f));
        TextView[] textViewArr2 = this.k1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property2, -nm.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.m1, (Property<mb6, Float>) property, 0.0f), ObjectAnimator.ofFloat(tv5Var.d, (Property<LinearLayout, Float>) property2, nm.M(8.0f), 0.0f));
        tv5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        tv5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        tv5Var.c.d();
        animatorSet.start();
    }
}
