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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qu5 extends vy0 implements nu7 {
    public final TextView[] h1;
    public final TextView i1;
    public final fa6 j1;
    public final hw1 k1;
    public final ca9 l1;
    public final pu5 m1;
    public boolean n1;
    public final z99 o1;
    public final TextView[] p1;
    public final String q1;

    public qu5(Context context, String str, hw1 hw1Var, ewb ewbVar) {
        super(1, ewbVar, context, false);
        this.h1 = new TextView[2];
        this.p1 = new TextView[2];
        cb5 cb5Var = new cb5(this, (byte) 19);
        this.u0 = false;
        this.t0 = false;
        this.k1 = hw1Var;
        this.q1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        TextView textView = new TextView(context);
        zr8.v(textView, 1, 20.0f);
        int i = jwb.j5;
        hxb.X(textView, i, ewbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, b1f.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        z99 z99Var = new z99(R.raw.import_finish, am.M(120.0f), am.M(120.0f), false, null);
        this.o1 = z99Var;
        z99Var.F(true);
        ca9 ca9Var = new ca9(context);
        this.l1 = ca9Var;
        ca9Var.setAutoRepeat(true);
        ca9Var.f(R.raw.import_loop, ru7.E1, ru7.E1, null);
        ca9Var.d();
        frameLayout.addView(ca9Var, b1f.d(ru7.p2, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        ca9Var.getAnimatedDrawable().O(ru7.H2, cb5Var);
        TextView textView2 = new TextView(context);
        this.i1 = textView2;
        zr8.v(textView2, 1, 24.0f);
        hxb.X(textView2, i, ewbVar);
        frameLayout.addView(textView2, b1f.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        fa6 fa6Var = new fa6(getContext());
        this.j1 = fa6Var;
        int i2 = jwb.Di;
        fa6Var.setProgressColor(jwb.w0(i2, this.H0));
        fa6Var.setBackColor(jwb.w0(jwb.G5, this.H0));
        frameLayout.addView(fa6Var, b1f.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        pu5 pu5Var = new pu5(context);
        View view = new View(context);
        pu5Var.a = view;
        int M = am.M(4.0f);
        int w0 = jwb.w0(i2, ewbVar);
        int i3 = jwb.Fi;
        int w02 = jwb.w0(i3, ewbVar);
        Drawable i0 = jwb.i0(M, M, M, M, w0, w02, w02);
        dxb M2 = hxb.M(i2);
        dxb M3 = hxb.M(i3);
        view.setBackground(i0);
        hxb.j(view, i0, M2, M3, ewbVar);
        pu5Var.addView(view, b1f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        pu5Var.d = linearLayout;
        linearLayout.setOrientation(0);
        pu5Var.addView(linearLayout, b1f.e(-2, -2, 17));
        ca9 ca9Var2 = new ca9(context);
        pu5Var.c = ca9Var2;
        int M4 = am.M(20.0f);
        int i4 = jwb.Hi;
        ShapeDrawable K = jwb.K(M4, jwb.w0(i4, ewbVar));
        dxb M5 = hxb.M(i4);
        ca9Var2.setBackground(K);
        hxb.j(ca9Var2, K, M5, null, ewbVar);
        ca9Var2.setScaleType(ImageView.ScaleType.CENTER);
        hxb.s(ca9Var2, i2, ewbVar, PorterDuff.Mode.MULTIPLY);
        ca9Var2.f(R.raw.import_check, 26, 26, null);
        ca9Var2.setScaleX(0.8f);
        ca9Var2.setScaleY(0.8f);
        linearLayout.addView(ca9Var2, b1f.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        pu5Var.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        ah4.w(textView3, i4, ewbVar, 1, 14.0f);
        linearLayout.addView(textView3, b1f.t(-2, -2, 16, 10, 0, 0, 0));
        this.m1 = pu5Var;
        pu5Var.setBackground(null);
        pu5Var.setText(jh6.M0(2131748992, null));
        pu5Var.setVisibility(4);
        view.setOnClickListener(new tf5(this, (byte) 12));
        view.setPivotY(am.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView(pu5Var, b1f.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.h1[i5] = new TextView(context);
            this.h1[i5].setTextSize(1, 16.0f);
            this.h1[i5].setTypeface(am.o());
            hxb.X(this.h1[i5], jwb.j5, ewbVar);
            frameLayout.addView(this.h1[i5], b1f.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.p1[i5] = new TextView(context);
            this.p1[i5].setTextSize(1, 14.0f);
            hxb.X(this.p1[i5], jwb.r5, ewbVar);
            this.p1[i5].setGravity(1);
            frameLayout.addView(this.p1[i5], b1f.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.p1;
            if (i5 == 0) {
                textViewArr[i5].setText(jh6.M0(2131748977, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.p1[i5].setTranslationY(am.M(10.0f));
                this.h1[i5].setAlpha(0.0f);
                this.h1[i5].setTranslationY(am.M(10.0f));
            }
        }
        if (this.k1 != null) {
            textView.setText(jh6.M0(2131748976, null));
            zea A = this.k1.getSendMessagesHelper().A(this.k1.a());
            this.i1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.j1.a(false, A.l / 100.0f);
            this.h1[0].setText(jh6.a0("ImportCount", null, 2131748993, am.j0(A.i, false, false), am.j0(A.h, false, false)));
            this.p1[1].setText(jh6.M0(2131748991, null));
            this.h1[1].setText(jh6.M0(2131748990, null));
            this.k1.getNotificationCenter().b(this, ru7.x1);
            return;
        }
        textView.setText(jh6.M0(2131748966, null));
        dfa dfaVar = (dfa) ifa.B(this.a).G.get(str);
        this.i1.setText(String.format("%d%%", Integer.valueOf(dfaVar.j)));
        this.j1.a(false, dfaVar.j / 100.0f);
        this.h1[0].setText(jh6.a0("ImportCount", null, 2131748993, am.j0(dfaVar.i, false, false), am.j0(dfaVar.h, false, false)));
        this.p1[1].setText(jh6.M0(2131748971, null));
        this.h1[1].setText(jh6.M0(2131748970, null));
        ru7.f(this.a).b(this, ru7.y1);
    }

    @Override // vy0
    public final void E() {
        super.E();
        hw1 hw1Var = this.k1;
        if (hw1Var != null) {
            hw1Var.getNotificationCenter().n(this, ru7.x1);
        } else {
            ru7.f(this.a).n(this, ru7.y1);
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.x1;
        fa6 fa6Var = this.j1;
        TextView[] textViewArr = this.h1;
        TextView textView = this.i1;
        ca9 ca9Var = this.l1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            hw1 hw1Var = this.k1;
            zea A = hw1Var.getSendMessagesHelper().A(hw1Var.a());
            if (A == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - ca9Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= A.p) {
                ca9Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(jh6.a0("ImportCount", null, 2131748993, am.j0(A.i, false, false), am.j0(A.h, false, false)));
            fa6Var.a(true, A.l / 100.0f);
            return;
        }
        if (i == ru7.y1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            dfa dfaVar = (dfa) ifa.B(this.a).G.get(this.q1);
            if (dfaVar == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - ca9Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= dfaVar.n) {
                ca9Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(dfaVar.j)));
            textViewArr[0].setText(jh6.a0("ImportCount", null, 2131748993, am.j0(dfaVar.i, false, false), am.j0(dfaVar.h, false, false)));
            fa6Var.a(true, dfaVar.j / 100.0f);
        }
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            fa6 fa6Var = this.j1;
            if (fa6Var != null) {
                fa6Var.setProgressColor(jwb.w0(jwb.Di, this.H0));
                fa6Var.setBackColor(jwb.w0(jwb.G5, this.H0));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void y0() {
        this.n1 = true;
        this.l1.setAutoRepeat(false);
        pu5 pu5Var = this.m1;
        pu5Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(r63.g);
        Property property = View.ALPHA;
        TextView textView = this.i1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, -am.M(10.0f));
        TextView[] textViewArr = this.p1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property2, -am.M(10.0f));
        TextView[] textViewArr2 = this.h1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property2, -am.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.j1, (Property<fa6, Float>) property, 0.0f), ObjectAnimator.ofFloat(pu5Var.d, (Property<LinearLayout, Float>) property2, am.M(8.0f), 0.0f));
        pu5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        pu5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        pu5Var.c.d();
        animatorSet.start();
    }
}
