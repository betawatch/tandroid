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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mq5 extends ny0 implements fq7 {
    public final TextView[] k1;
    public final TextView l1;
    public final w56 m1;
    public final ku1 n1;
    public final p39 o1;
    public final lq5 p1;
    public boolean q1;
    public final n39 r1;
    public final TextView[] s1;
    public final String t1;

    public mq5(Context context, String str, ku1 ku1Var, ave aveVar) {
        super(1, aveVar, context, false);
        this.k1 = new TextView[2];
        this.s1 = new TextView[2];
        c55 c55Var = new c55(this, (byte) 24);
        this.x0 = false;
        this.w0 = false;
        this.n1 = ku1Var;
        this.t1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        TextView textView = new TextView(context);
        qm8.w(textView, 1, 20.0f);
        int i = eve.d5;
        fwe.X(textView, i, aveVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, f2i.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        n39 n39Var = new n39(R.raw.import_finish, pm.M(120.0f), pm.M(120.0f), false, null);
        this.r1 = n39Var;
        n39Var.F(true);
        p39 p39Var = new p39(context);
        this.o1 = p39Var;
        p39Var.setAutoRepeat(true);
        p39Var.f(R.raw.import_loop, jq7.E1, jq7.E1, null);
        p39Var.d();
        frameLayout.addView(p39Var, f2i.d(jq7.p2, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        p39Var.getAnimatedDrawable().O(jq7.H2, c55Var);
        TextView textView2 = new TextView(context);
        this.l1 = textView2;
        qm8.w(textView2, 1, 24.0f);
        fwe.X(textView2, i, aveVar);
        frameLayout.addView(textView2, f2i.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        w56 w56Var = new w56(getContext());
        this.m1 = w56Var;
        int i2 = eve.xi;
        w56Var.setProgressColor(eve.u0(i2, this.K0));
        w56Var.setBackColor(eve.u0(eve.A5, this.K0));
        frameLayout.addView(w56Var, f2i.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        lq5 lq5Var = new lq5(context);
        View view = new View(context);
        lq5Var.a = view;
        int M = pm.M(4.0f);
        int u0 = eve.u0(i2, aveVar);
        int i3 = eve.zi;
        int u02 = eve.u0(i3, aveVar);
        Drawable h0 = eve.h0(M, M, M, M, u0, u02, u02);
        bwe M2 = fwe.M(i2);
        bwe M3 = fwe.M(i3);
        view.setBackground(h0);
        fwe.j(view, h0, M2, M3, aveVar);
        lq5Var.addView(view, f2i.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        lq5Var.d = linearLayout;
        linearLayout.setOrientation(0);
        lq5Var.addView(linearLayout, f2i.e(-2, -2, 17));
        p39 p39Var2 = new p39(context);
        lq5Var.c = p39Var2;
        int M4 = pm.M(20.0f);
        int i4 = eve.Bi;
        ShapeDrawable I = eve.I(M4, eve.u0(i4, aveVar));
        bwe M5 = fwe.M(i4);
        p39Var2.setBackground(I);
        fwe.j(p39Var2, I, M5, null, aveVar);
        p39Var2.setScaleType(ImageView.ScaleType.CENTER);
        fwe.s(p39Var2, i2, aveVar, PorterDuff.Mode.MULTIPLY);
        p39Var2.f(R.raw.import_check, 26, 26, null);
        p39Var2.setScaleX(0.8f);
        p39Var2.setScaleY(0.8f);
        linearLayout.addView(p39Var2, f2i.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        lq5Var.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        vd4.x(textView3, i4, aveVar, 1, 14.0f);
        linearLayout.addView(textView3, f2i.t(-2, -2, 16, 10, 0, 0, 0));
        this.p1 = lq5Var;
        lq5Var.setBackground(null);
        lq5Var.setText(md6.M0(2131748904, null));
        lq5Var.setVisibility(4);
        view.setOnClickListener(new gz4(this, (byte) 15));
        view.setPivotY(pm.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView(lq5Var, f2i.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.k1[i5] = new TextView(context);
            this.k1[i5].setTextSize(1, 16.0f);
            this.k1[i5].setTypeface(pm.o());
            fwe.X(this.k1[i5], eve.d5, aveVar);
            frameLayout.addView(this.k1[i5], f2i.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.s1[i5] = new TextView(context);
            this.s1[i5].setTextSize(1, 14.0f);
            fwe.X(this.s1[i5], eve.l5, aveVar);
            this.s1[i5].setGravity(1);
            frameLayout.addView(this.s1[i5], f2i.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.s1;
            if (i5 == 0) {
                textViewArr[i5].setText(md6.M0(2131748889, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.s1[i5].setTranslationY(pm.M(10.0f));
                this.k1[i5].setAlpha(0.0f);
                this.k1[i5].setTranslationY(pm.M(10.0f));
            }
        }
        if (this.n1 != null) {
            textView.setText(md6.M0(2131748888, null));
            n6a A = this.n1.getSendMessagesHelper().A(this.n1.a());
            this.l1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.m1.a(false, A.l / 100.0f);
            this.k1[0].setText(md6.a0("ImportCount", null, 2131748905, pm.j0(A.i, false, false), pm.j0(A.h, false, false)));
            this.s1[1].setText(md6.M0(2131748903, null));
            this.k1[1].setText(md6.M0(2131748902, null));
            this.n1.getNotificationCenter().b(this, jq7.x1);
            return;
        }
        textView.setText(md6.M0(2131748878, null));
        p6a p6aVar = (p6a) u6a.B(this.a).J.get(str);
        this.l1.setText(String.format("%d%%", Integer.valueOf(p6aVar.j)));
        this.m1.a(false, p6aVar.j / 100.0f);
        this.k1[0].setText(md6.a0("ImportCount", null, 2131748905, pm.j0(p6aVar.i, false, false), pm.j0(p6aVar.h, false, false)));
        this.s1[1].setText(md6.M0(2131748883, null));
        this.k1[1].setText(md6.M0(2131748882, null));
        jq7.f(this.a).b(this, jq7.y1);
    }

    @Override // ny0
    public final void C() {
        super.C();
        ku1 ku1Var = this.n1;
        if (ku1Var != null) {
            ku1Var.getNotificationCenter().n(this, jq7.x1);
        } else {
            jq7.f(this.a).n(this, jq7.y1);
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.x1;
        w56 w56Var = this.m1;
        TextView[] textViewArr = this.k1;
        TextView textView = this.l1;
        p39 p39Var = this.o1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            ku1 ku1Var = this.n1;
            n6a A = ku1Var.getSendMessagesHelper().A(ku1Var.a());
            if (A == null) {
                z0();
                return;
            }
            if (!this.q1 && ((180 - p39Var.getAnimatedDrawable().e0) * 16.6d) + 3000.0d >= A.p) {
                p39Var.setAutoRepeat(false);
                this.q1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(md6.a0("ImportCount", null, 2131748905, pm.j0(A.i, false, false), pm.j0(A.h, false, false)));
            w56Var.a(true, A.l / 100.0f);
            return;
        }
        if (i == jq7.y1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            p6a p6aVar = (p6a) u6a.B(this.a).J.get(this.t1);
            if (p6aVar == null) {
                z0();
                return;
            }
            if (!this.q1 && ((180 - p39Var.getAnimatedDrawable().e0) * 16.6d) + 3000.0d >= p6aVar.n) {
                p39Var.setAutoRepeat(false);
                this.q1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(p6aVar.j)));
            textViewArr[0].setText(md6.a0("ImportCount", null, 2131748905, pm.j0(p6aVar.i, false, false), pm.j0(p6aVar.h, false, false)));
            w56Var.a(true, p6aVar.j / 100.0f);
        }
    }

    @Override // ny0
    public final void m0() {
        try {
            super.m0();
            w56 w56Var = this.m1;
            if (w56Var != null) {
                w56Var.setProgressColor(eve.u0(eve.xi, this.K0));
                w56Var.setBackColor(eve.u0(eve.A5, this.K0));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void z0() {
        this.q1 = true;
        this.o1.setAutoRepeat(false);
        lq5 lq5Var = this.p1;
        lq5Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(q33.g);
        Property property = View.ALPHA;
        TextView textView = this.l1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, -pm.M(10.0f));
        TextView[] textViewArr = this.s1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property2, -pm.M(10.0f));
        TextView[] textViewArr2 = this.k1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property2, -pm.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.m1, (Property<w56, Float>) property, 0.0f), ObjectAnimator.ofFloat(lq5Var.d, (Property<LinearLayout, Float>) property2, pm.M(8.0f), 0.0f));
        lq5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        lq5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        lq5Var.c.d();
        animatorSet.start();
    }
}
