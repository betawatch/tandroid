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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sv5 extends dz0 implements uv7 {
    public final TextView[] k1;
    public final TextView l1;
    public final ib6 m1;
    public final yv1 n1;
    public final sa9 o1;
    public final rv5 p1;
    public boolean q1;
    public final pa9 r1;
    public final TextView[] s1;
    public final String t1;

    public sv5(Context context, String str, yv1 yv1Var, wie wieVar) {
        super(1, wieVar, context, false);
        this.k1 = new TextView[2];
        this.s1 = new TextView[2];
        r45 r45Var = new r45(this, (byte) 28);
        this.x0 = false;
        this.w0 = false;
        this.n1 = yv1Var;
        this.t1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        TextView textView = new TextView(context);
        vs8.w(textView, 1, 20.0f);
        int i = aje.d5;
        cke.X(textView, i, wieVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, nqh.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        pa9 pa9Var = new pa9(R.raw.import_finish, nm.M(120.0f), nm.M(120.0f), false, null);
        this.r1 = pa9Var;
        pa9Var.F(true);
        sa9 sa9Var = new sa9(context);
        this.o1 = sa9Var;
        sa9Var.setAutoRepeat(true);
        sa9Var.f(R.raw.import_loop, yv7.E1, yv7.E1, null);
        sa9Var.d();
        frameLayout.addView(sa9Var, nqh.d(yv7.p2, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        sa9Var.getAnimatedDrawable().O(yv7.H2, r45Var);
        TextView textView2 = new TextView(context);
        this.l1 = textView2;
        vs8.w(textView2, 1, 24.0f);
        cke.X(textView2, i, wieVar);
        frameLayout.addView(textView2, nqh.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        ib6 ib6Var = new ib6(getContext());
        this.m1 = ib6Var;
        int i2 = aje.xi;
        ib6Var.setProgressColor(aje.u0(i2, this.K0));
        ib6Var.setBackColor(aje.u0(aje.A5, this.K0));
        frameLayout.addView(ib6Var, nqh.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        rv5 rv5Var = new rv5(context);
        View view = new View(context);
        rv5Var.a = view;
        int M = nm.M(4.0f);
        int u0 = aje.u0(i2, wieVar);
        int i3 = aje.zi;
        int u02 = aje.u0(i3, wieVar);
        Drawable h0 = aje.h0(M, M, M, M, u0, u02, u02);
        yje M2 = cke.M(i2);
        yje M3 = cke.M(i3);
        view.setBackground(h0);
        cke.j(view, h0, M2, M3, wieVar);
        rv5Var.addView(view, nqh.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        rv5Var.d = linearLayout;
        linearLayout.setOrientation(0);
        rv5Var.addView(linearLayout, nqh.e(-2, -2, 17));
        sa9 sa9Var2 = new sa9(context);
        rv5Var.c = sa9Var2;
        int M4 = nm.M(20.0f);
        int i4 = aje.Bi;
        ShapeDrawable I = aje.I(M4, aje.u0(i4, wieVar));
        yje M5 = cke.M(i4);
        sa9Var2.setBackground(I);
        cke.j(sa9Var2, I, M5, null, wieVar);
        sa9Var2.setScaleType(ImageView.ScaleType.CENTER);
        cke.s(sa9Var2, i2, wieVar, PorterDuff.Mode.MULTIPLY);
        sa9Var2.f(R.raw.import_check, 26, 26, null);
        sa9Var2.setScaleX(0.8f);
        sa9Var2.setScaleY(0.8f);
        linearLayout.addView(sa9Var2, nqh.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        rv5Var.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        rh4.w(textView3, i4, wieVar, 1, 14.0f);
        linearLayout.addView(textView3, nqh.t(-2, -2, 16, 10, 0, 0, 0));
        this.p1 = rv5Var;
        rv5Var.setBackground(null);
        rv5Var.setText(ki6.M0(2131748904, null));
        rv5Var.setVisibility(4);
        view.setOnClickListener(new s35(this, (byte) 15));
        view.setPivotY(nm.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView(rv5Var, nqh.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.k1[i5] = new TextView(context);
            this.k1[i5].setTextSize(1, 16.0f);
            this.k1[i5].setTypeface(nm.o());
            cke.X(this.k1[i5], aje.d5, wieVar);
            frameLayout.addView(this.k1[i5], nqh.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.s1[i5] = new TextView(context);
            this.s1[i5].setTextSize(1, 14.0f);
            cke.X(this.s1[i5], aje.l5, wieVar);
            this.s1[i5].setGravity(1);
            frameLayout.addView(this.s1[i5], nqh.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.s1;
            if (i5 == 0) {
                textViewArr[i5].setText(ki6.M0(2131748889, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.s1[i5].setTranslationY(nm.M(10.0f));
                this.k1[i5].setAlpha(0.0f);
                this.k1[i5].setTranslationY(nm.M(10.0f));
            }
        }
        if (this.n1 != null) {
            textView.setText(ki6.M0(2131748888, null));
            mfa A = this.n1.getSendMessagesHelper().A(this.n1.a());
            this.l1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.m1.a(false, A.l / 100.0f);
            this.k1[0].setText(ki6.a0("ImportCount", null, 2131748905, nm.j0(A.i, false, false), nm.j0(A.h, false, false)));
            this.s1[1].setText(ki6.M0(2131748903, null));
            this.k1[1].setText(ki6.M0(2131748902, null));
            this.n1.getNotificationCenter().b(this, yv7.x1);
            return;
        }
        textView.setText(ki6.M0(2131748878, null));
        qfa qfaVar = (qfa) vfa.B(this.a).J.get(str);
        this.l1.setText(String.format("%d%%", Integer.valueOf(qfaVar.j)));
        this.m1.a(false, qfaVar.j / 100.0f);
        this.k1[0].setText(ki6.a0("ImportCount", null, 2131748905, nm.j0(qfaVar.i, false, false), nm.j0(qfaVar.h, false, false)));
        this.s1[1].setText(ki6.M0(2131748883, null));
        this.k1[1].setText(ki6.M0(2131748882, null));
        yv7.f(this.a).b(this, yv7.y1);
    }

    @Override // dz0
    public final void C() {
        super.C();
        yv1 yv1Var = this.n1;
        if (yv1Var != null) {
            yv1Var.getNotificationCenter().n(this, yv7.x1);
        } else {
            yv7.f(this.a).n(this, yv7.y1);
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.x1;
        ib6 ib6Var = this.m1;
        TextView[] textViewArr = this.k1;
        TextView textView = this.l1;
        sa9 sa9Var = this.o1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            yv1 yv1Var = this.n1;
            mfa A = yv1Var.getSendMessagesHelper().A(yv1Var.a());
            if (A == null) {
                z0();
                return;
            }
            if (!this.q1 && ((180 - sa9Var.getAnimatedDrawable().e0) * 16.6d) + 3000.0d >= A.p) {
                sa9Var.setAutoRepeat(false);
                this.q1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(ki6.a0("ImportCount", null, 2131748905, nm.j0(A.i, false, false), nm.j0(A.h, false, false)));
            ib6Var.a(true, A.l / 100.0f);
            return;
        }
        if (i == yv7.y1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            qfa qfaVar = (qfa) vfa.B(this.a).J.get(this.t1);
            if (qfaVar == null) {
                z0();
                return;
            }
            if (!this.q1 && ((180 - sa9Var.getAnimatedDrawable().e0) * 16.6d) + 3000.0d >= qfaVar.n) {
                sa9Var.setAutoRepeat(false);
                this.q1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(qfaVar.j)));
            textViewArr[0].setText(ki6.a0("ImportCount", null, 2131748905, nm.j0(qfaVar.i, false, false), nm.j0(qfaVar.h, false, false)));
            ib6Var.a(true, qfaVar.j / 100.0f);
        }
    }

    @Override // dz0
    public final void m0() {
        try {
            super.m0();
            ib6 ib6Var = this.m1;
            if (ib6Var != null) {
                ib6Var.setProgressColor(aje.u0(aje.xi, this.K0));
                ib6Var.setBackColor(aje.u0(aje.A5, this.K0));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void z0() {
        this.q1 = true;
        this.o1.setAutoRepeat(false);
        rv5 rv5Var = this.p1;
        rv5Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(h63.g);
        Property property = View.ALPHA;
        TextView textView = this.l1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, -nm.M(10.0f));
        TextView[] textViewArr = this.s1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property2, -nm.M(10.0f));
        TextView[] textViewArr2 = this.k1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property2, -nm.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.m1, (Property<ib6, Float>) property, 0.0f), ObjectAnimator.ofFloat(rv5Var.d, (Property<LinearLayout, Float>) property2, nm.M(8.0f), 0.0f));
        rv5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        rv5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        rv5Var.c.d();
        animatorSet.start();
    }
}
