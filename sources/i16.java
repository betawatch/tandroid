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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class i16 extends d01 implements a38 {
    public final TextView[] k1;
    public final TextView l1;
    public final mh6 m1;
    public final rx1 n1;
    public final tj9 o1;
    public final h16 p1;
    public boolean q1;
    public final qj9 r1;
    public final TextView[] s1;
    public final String t1;

    public i16(Context context, String str, rx1 rx1Var, krd krdVar) {
        super(1, krdVar, context, false);
        this.k1 = new TextView[2];
        this.s1 = new TextView[2];
        lb5 lb5Var = new lb5(this, (byte) 26);
        this.x0 = false;
        this.w0 = false;
        this.n1 = rx1Var;
        this.t1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        TextView textView = new TextView(context);
        g19.w(textView, 1, 20.0f);
        int i = ord.d5;
        qsd.X(textView, i, krdVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, tzg.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        qj9 qj9Var = new qj9(R.raw.import_finish, an.M(120.0f), an.M(120.0f), false, null);
        this.r1 = qj9Var;
        qj9Var.F(true);
        tj9 tj9Var = new tj9(context);
        this.o1 = tj9Var;
        tj9Var.setAutoRepeat(true);
        tj9Var.f(R.raw.import_loop, e38.E1, e38.E1, null);
        tj9Var.d();
        frameLayout.addView(tj9Var, tzg.d(e38.p2, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        tj9Var.getAnimatedDrawable().O(e38.H2, lb5Var);
        TextView textView2 = new TextView(context);
        this.l1 = textView2;
        g19.w(textView2, 1, 24.0f);
        qsd.X(textView2, i, krdVar);
        frameLayout.addView(textView2, tzg.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        mh6 mh6Var = new mh6(getContext());
        this.m1 = mh6Var;
        int i2 = ord.xi;
        mh6Var.setProgressColor(ord.u0(i2, this.K0));
        mh6Var.setBackColor(ord.u0(ord.A5, this.K0));
        frameLayout.addView(mh6Var, tzg.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        h16 h16Var = new h16(context);
        View view = new View(context);
        h16Var.a = view;
        int M = an.M(4.0f);
        int u0 = ord.u0(i2, krdVar);
        int i3 = ord.zi;
        int u02 = ord.u0(i3, krdVar);
        Drawable h0 = ord.h0(M, M, M, M, u0, u02, u02);
        msd M2 = qsd.M(i2);
        msd M3 = qsd.M(i3);
        view.setBackground(h0);
        qsd.j(view, h0, M2, M3, krdVar);
        h16Var.addView(view, tzg.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        h16Var.d = linearLayout;
        linearLayout.setOrientation(0);
        h16Var.addView(linearLayout, tzg.e(-2, -2, 17));
        tj9 tj9Var2 = new tj9(context);
        h16Var.c = tj9Var2;
        int M4 = an.M(20.0f);
        int i4 = ord.Bi;
        ShapeDrawable I = ord.I(M4, ord.u0(i4, krdVar));
        msd M5 = qsd.M(i4);
        tj9Var2.setBackground(I);
        qsd.j(tj9Var2, I, M5, null, krdVar);
        tj9Var2.setScaleType(ImageView.ScaleType.CENTER);
        qsd.s(tj9Var2, i2, krdVar, PorterDuff.Mode.MULTIPLY);
        tj9Var2.f(R.raw.import_check, 26, 26, null);
        tj9Var2.setScaleX(0.8f);
        tj9Var2.setScaleY(0.8f);
        linearLayout.addView(tj9Var2, tzg.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        h16Var.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        kl4.w(textView3, i4, krdVar, 1, 14.0f);
        linearLayout.addView(textView3, tzg.t(-2, -2, 16, 10, 0, 0, 0));
        this.p1 = h16Var;
        h16Var.setBackground(null);
        h16Var.setText(qo6.M0(2131748904, null));
        h16Var.setVisibility(4);
        view.setOnClickListener(new t75(this, (byte) 15));
        view.setPivotY(an.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView(h16Var, tzg.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.k1[i5] = new TextView(context);
            this.k1[i5].setTextSize(1, 16.0f);
            this.k1[i5].setTypeface(an.o());
            qsd.X(this.k1[i5], ord.d5, krdVar);
            frameLayout.addView(this.k1[i5], tzg.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.s1[i5] = new TextView(context);
            this.s1[i5].setTextSize(1, 14.0f);
            qsd.X(this.s1[i5], ord.l5, krdVar);
            this.s1[i5].setGravity(1);
            frameLayout.addView(this.s1[i5], tzg.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.s1;
            if (i5 == 0) {
                textViewArr[i5].setText(qo6.M0(2131748889, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.s1[i5].setTranslationY(an.M(10.0f));
                this.k1[i5].setAlpha(0.0f);
                this.k1[i5].setTranslationY(an.M(10.0f));
            }
        }
        if (this.n1 != null) {
            textView.setText(qo6.M0(2131748888, null));
            npa A = this.n1.getSendMessagesHelper().A(this.n1.a());
            this.l1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.m1.a(false, A.l / 100.0f);
            this.k1[0].setText(qo6.a0("ImportCount", null, 2131748905, an.j0(A.i, false, false), an.j0(A.h, false, false)));
            this.s1[1].setText(qo6.M0(2131748903, null));
            this.k1[1].setText(qo6.M0(2131748902, null));
            this.n1.getNotificationCenter().b(this, e38.x1);
            return;
        }
        textView.setText(qo6.M0(2131748878, null));
        rpa rpaVar = (rpa) wpa.B(this.a).J.get(str);
        this.l1.setText(String.format("%d%%", Integer.valueOf(rpaVar.j)));
        this.m1.a(false, rpaVar.j / 100.0f);
        this.k1[0].setText(qo6.a0("ImportCount", null, 2131748905, an.j0(rpaVar.i, false, false), an.j0(rpaVar.h, false, false)));
        this.s1[1].setText(qo6.M0(2131748883, null));
        this.k1[1].setText(qo6.M0(2131748882, null));
        e38.f(this.a).b(this, e38.y1);
    }

    @Override // d01
    public final void C() {
        super.C();
        rx1 rx1Var = this.n1;
        if (rx1Var != null) {
            rx1Var.getNotificationCenter().n(this, e38.x1);
        } else {
            e38.f(this.a).n(this, e38.y1);
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.x1;
        mh6 mh6Var = this.m1;
        TextView[] textViewArr = this.k1;
        TextView textView = this.l1;
        tj9 tj9Var = this.o1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            rx1 rx1Var = this.n1;
            npa A = rx1Var.getSendMessagesHelper().A(rx1Var.a());
            if (A == null) {
                z0();
                return;
            }
            if (!this.q1 && ((180 - tj9Var.getAnimatedDrawable().e0) * 16.6d) + 3000.0d >= A.p) {
                tj9Var.setAutoRepeat(false);
                this.q1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(qo6.a0("ImportCount", null, 2131748905, an.j0(A.i, false, false), an.j0(A.h, false, false)));
            mh6Var.a(true, A.l / 100.0f);
            return;
        }
        if (i == e38.y1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            rpa rpaVar = (rpa) wpa.B(this.a).J.get(this.t1);
            if (rpaVar == null) {
                z0();
                return;
            }
            if (!this.q1 && ((180 - tj9Var.getAnimatedDrawable().e0) * 16.6d) + 3000.0d >= rpaVar.n) {
                tj9Var.setAutoRepeat(false);
                this.q1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(rpaVar.j)));
            textViewArr[0].setText(qo6.a0("ImportCount", null, 2131748905, an.j0(rpaVar.i, false, false), an.j0(rpaVar.h, false, false)));
            mh6Var.a(true, rpaVar.j / 100.0f);
        }
    }

    @Override // d01
    public final void m0() {
        try {
            super.m0();
            mh6 mh6Var = this.m1;
            if (mh6Var != null) {
                mh6Var.setProgressColor(ord.u0(ord.xi, this.K0));
                mh6Var.setBackColor(ord.u0(ord.A5, this.K0));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void z0() {
        this.q1 = true;
        this.o1.setAutoRepeat(false);
        h16 h16Var = this.p1;
        h16Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(d93.g);
        Property property = View.ALPHA;
        TextView textView = this.l1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, -an.M(10.0f));
        TextView[] textViewArr = this.s1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property2, -an.M(10.0f));
        TextView[] textViewArr2 = this.k1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property2, -an.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.m1, (Property<mh6, Float>) property, 0.0f), ObjectAnimator.ofFloat(h16Var.d, (Property<LinearLayout, Float>) property2, an.M(8.0f), 0.0f));
        h16Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        h16Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        h16Var.c.d();
        animatorSet.start();
    }
}
