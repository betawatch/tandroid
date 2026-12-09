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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ru5 extends vy0 implements zu7 {
    public final TextView[] h1;
    public final TextView i1;
    public final ha6 j1;
    public final kw1 k1;
    public final la9 l1;
    public final qu5 m1;
    public boolean n1;
    public final ia9 o1;
    public final TextView[] p1;
    public final String q1;

    public ru5(Context context, String str, kw1 kw1Var, iwb iwbVar) {
        super(1, iwbVar, context, false);
        this.h1 = new TextView[2];
        this.p1 = new TextView[2];
        k75 k75Var = new k75(this, (byte) 21);
        this.u0 = false;
        this.t0 = false;
        this.k1 = kw1Var;
        this.q1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        TextView textView = new TextView(context);
        js8.v(textView, 1, 20.0f);
        int i = nwb.j5;
        lxb.X(textView, i, iwbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, k1f.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        ia9 ia9Var = new ia9(R.raw.import_finish, bm.M(120.0f), bm.M(120.0f), false, null);
        this.o1 = ia9Var;
        ia9Var.F(true);
        la9 la9Var = new la9(context);
        this.l1 = la9Var;
        la9Var.setAutoRepeat(true);
        la9Var.f(R.raw.import_loop, dv7.E1, dv7.E1, null);
        la9Var.d();
        frameLayout.addView(la9Var, k1f.d(dv7.p2, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        la9Var.getAnimatedDrawable().O(dv7.H2, k75Var);
        TextView textView2 = new TextView(context);
        this.i1 = textView2;
        js8.v(textView2, 1, 24.0f);
        lxb.X(textView2, i, iwbVar);
        frameLayout.addView(textView2, k1f.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        ha6 ha6Var = new ha6(getContext());
        this.j1 = ha6Var;
        int i2 = nwb.Di;
        ha6Var.setProgressColor(nwb.w0(i2, this.H0));
        ha6Var.setBackColor(nwb.w0(nwb.G5, this.H0));
        frameLayout.addView(ha6Var, k1f.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        qu5 qu5Var = new qu5(context);
        View view = new View(context);
        qu5Var.a = view;
        int M = bm.M(4.0f);
        int w0 = nwb.w0(i2, iwbVar);
        int i3 = nwb.Fi;
        int w02 = nwb.w0(i3, iwbVar);
        Drawable i0 = nwb.i0(M, M, M, M, w0, w02, w02);
        hxb M2 = lxb.M(i2);
        hxb M3 = lxb.M(i3);
        view.setBackground(i0);
        lxb.j(view, i0, M2, M3, iwbVar);
        qu5Var.addView(view, k1f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        qu5Var.d = linearLayout;
        linearLayout.setOrientation(0);
        qu5Var.addView(linearLayout, k1f.e(-2, -2, 17));
        la9 la9Var2 = new la9(context);
        qu5Var.c = la9Var2;
        int M4 = bm.M(20.0f);
        int i4 = nwb.Hi;
        ShapeDrawable K = nwb.K(M4, nwb.w0(i4, iwbVar));
        hxb M5 = lxb.M(i4);
        la9Var2.setBackground(K);
        lxb.j(la9Var2, K, M5, null, iwbVar);
        la9Var2.setScaleType(ImageView.ScaleType.CENTER);
        lxb.s(la9Var2, i2, iwbVar, PorterDuff.Mode.MULTIPLY);
        la9Var2.f(R.raw.import_check, 26, 26, null);
        la9Var2.setScaleX(0.8f);
        la9Var2.setScaleY(0.8f);
        linearLayout.addView(la9Var2, k1f.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        qu5Var.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        bh4.w(textView3, i4, iwbVar, 1, 14.0f);
        linearLayout.addView(textView3, k1f.t(-2, -2, 16, 10, 0, 0, 0));
        this.m1 = qu5Var;
        qu5Var.setBackground(null);
        qu5Var.setText(kh6.M0(2131749000, null));
        qu5Var.setVisibility(4);
        view.setOnClickListener(new tf5(this, (byte) 11));
        view.setPivotY(bm.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView(qu5Var, k1f.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.h1[i5] = new TextView(context);
            this.h1[i5].setTextSize(1, 16.0f);
            this.h1[i5].setTypeface(bm.o());
            lxb.X(this.h1[i5], nwb.j5, iwbVar);
            frameLayout.addView(this.h1[i5], k1f.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.p1[i5] = new TextView(context);
            this.p1[i5].setTextSize(1, 14.0f);
            lxb.X(this.p1[i5], nwb.r5, iwbVar);
            this.p1[i5].setGravity(1);
            frameLayout.addView(this.p1[i5], k1f.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.p1;
            if (i5 == 0) {
                textViewArr[i5].setText(kh6.M0(2131748985, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.p1[i5].setTranslationY(bm.M(10.0f));
                this.h1[i5].setAlpha(0.0f);
                this.h1[i5].setTranslationY(bm.M(10.0f));
            }
        }
        if (this.k1 != null) {
            textView.setText(kh6.M0(2131748984, null));
            hfa A = this.k1.getSendMessagesHelper().A(this.k1.a());
            this.i1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.j1.a(false, A.l / 100.0f);
            this.h1[0].setText(kh6.a0("ImportCount", null, 2131749001, bm.j0(A.i, false, false), bm.j0(A.h, false, false)));
            this.p1[1].setText(kh6.M0(2131748999, null));
            this.h1[1].setText(kh6.M0(2131748998, null));
            this.k1.getNotificationCenter().b(this, dv7.x1);
            return;
        }
        textView.setText(kh6.M0(2131748974, null));
        lfa lfaVar = (lfa) qfa.B(this.a).G.get(str);
        this.i1.setText(String.format("%d%%", Integer.valueOf(lfaVar.j)));
        this.j1.a(false, lfaVar.j / 100.0f);
        this.h1[0].setText(kh6.a0("ImportCount", null, 2131749001, bm.j0(lfaVar.i, false, false), bm.j0(lfaVar.h, false, false)));
        this.p1[1].setText(kh6.M0(2131748979, null));
        this.h1[1].setText(kh6.M0(2131748978, null));
        dv7.f(this.a).b(this, dv7.y1);
    }

    @Override // vy0
    public final void F() {
        super.F();
        kw1 kw1Var = this.k1;
        if (kw1Var != null) {
            kw1Var.getNotificationCenter().n(this, dv7.x1);
        } else {
            dv7.f(this.a).n(this, dv7.y1);
        }
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.x1;
        ha6 ha6Var = this.j1;
        TextView[] textViewArr = this.h1;
        TextView textView = this.i1;
        la9 la9Var = this.l1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            kw1 kw1Var = this.k1;
            hfa A = kw1Var.getSendMessagesHelper().A(kw1Var.a());
            if (A == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - la9Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= A.p) {
                la9Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(kh6.a0("ImportCount", null, 2131749001, bm.j0(A.i, false, false), bm.j0(A.h, false, false)));
            ha6Var.a(true, A.l / 100.0f);
            return;
        }
        if (i == dv7.y1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            lfa lfaVar = (lfa) qfa.B(this.a).G.get(this.q1);
            if (lfaVar == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - la9Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= lfaVar.n) {
                la9Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(lfaVar.j)));
            textViewArr[0].setText(kh6.a0("ImportCount", null, 2131749001, bm.j0(lfaVar.i, false, false), bm.j0(lfaVar.h, false, false)));
            ha6Var.a(true, lfaVar.j / 100.0f);
        }
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            ha6 ha6Var = this.j1;
            if (ha6Var != null) {
                ha6Var.setProgressColor(nwb.w0(nwb.Di, this.H0));
                ha6Var.setBackColor(nwb.w0(nwb.G5, this.H0));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void y0() {
        this.n1 = true;
        this.l1.setAutoRepeat(false);
        qu5 qu5Var = this.m1;
        qu5Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(t63.g);
        Property property = View.ALPHA;
        TextView textView = this.i1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, -bm.M(10.0f));
        TextView[] textViewArr = this.p1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property2, -bm.M(10.0f));
        TextView[] textViewArr2 = this.h1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property2, -bm.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.j1, (Property<ha6, Float>) property, 0.0f), ObjectAnimator.ofFloat(qu5Var.d, (Property<LinearLayout, Float>) property2, bm.M(8.0f), 0.0f));
        qu5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        qu5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        qu5Var.c.d();
        animatorSet.start();
    }
}
