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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nt5 extends qy0 implements ut7 {
    public final TextView[] h1;
    public final TextView i1;
    public final b96 j1;
    public final gw1 k1;
    public final g99 l1;
    public final mt5 m1;
    public boolean n1;
    public final d99 o1;
    public final TextView[] p1;
    public final String q1;

    public nt5(Context context, String str, gw1 gw1Var, nvb nvbVar) {
        super(1, nvbVar, context, false);
        this.h1 = new TextView[2];
        this.p1 = new TextView[2];
        dd5 dd5Var = new dd5(this, (byte) 17);
        this.u0 = false;
        this.t0 = false;
        this.k1 = gw1Var;
        this.q1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        TextView textView = new TextView(context);
        er8.v(textView, 1, 20.0f);
        int i = svb.j5;
        qwb.X(textView, i, nvbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, n0f.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        d99 d99Var = new d99(R.raw.import_finish, ul.M(120.0f), ul.M(120.0f), false, null);
        this.o1 = d99Var;
        d99Var.F(true);
        g99 g99Var = new g99(context);
        this.l1 = g99Var;
        g99Var.setAutoRepeat(true);
        g99Var.f(R.raw.import_loop, yt7.E1, yt7.E1, null);
        g99Var.d();
        frameLayout.addView(g99Var, n0f.d(yt7.p2, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        g99Var.getAnimatedDrawable().O(yt7.H2, dd5Var);
        TextView textView2 = new TextView(context);
        this.i1 = textView2;
        er8.v(textView2, 1, 24.0f);
        qwb.X(textView2, i, nvbVar);
        frameLayout.addView(textView2, n0f.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        b96 b96Var = new b96(getContext());
        this.j1 = b96Var;
        int i2 = svb.Di;
        b96Var.setProgressColor(svb.w0(i2, this.H0));
        b96Var.setBackColor(svb.w0(svb.G5, this.H0));
        frameLayout.addView(b96Var, n0f.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        mt5 mt5Var = new mt5(context);
        View view = new View(context);
        mt5Var.a = view;
        int M = ul.M(4.0f);
        int w0 = svb.w0(i2, nvbVar);
        int i3 = svb.Fi;
        int w02 = svb.w0(i3, nvbVar);
        Drawable i0 = svb.i0(M, M, M, M, w0, w02, w02);
        mwb M2 = qwb.M(i2);
        mwb M3 = qwb.M(i3);
        view.setBackground(i0);
        qwb.j(view, i0, M2, M3, nvbVar);
        mt5Var.addView(view, n0f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        mt5Var.d = linearLayout;
        linearLayout.setOrientation(0);
        mt5Var.addView(linearLayout, n0f.e(-2, -2, 17));
        g99 g99Var2 = new g99(context);
        mt5Var.c = g99Var2;
        int M4 = ul.M(20.0f);
        int i4 = svb.Hi;
        ShapeDrawable K = svb.K(M4, svb.w0(i4, nvbVar));
        mwb M5 = qwb.M(i4);
        g99Var2.setBackground(K);
        qwb.j(g99Var2, K, M5, null, nvbVar);
        g99Var2.setScaleType(ImageView.ScaleType.CENTER);
        qwb.s(g99Var2, i2, nvbVar, PorterDuff.Mode.MULTIPLY);
        g99Var2.f(R.raw.import_check, 26, 26, null);
        g99Var2.setScaleX(0.8f);
        g99Var2.setScaleY(0.8f);
        linearLayout.addView(g99Var2, n0f.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        mt5Var.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        xg4.w(textView3, i4, nvbVar, 1, 14.0f);
        linearLayout.addView(textView3, n0f.t(-2, -2, 16, 10, 0, 0, 0));
        this.m1 = mt5Var;
        mt5Var.setBackground(null);
        mt5Var.setText(fg6.M0(2131749009, null));
        mt5Var.setVisibility(4);
        view.setOnClickListener(new bf5(this, (byte) 9));
        view.setPivotY(ul.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView(mt5Var, n0f.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.h1[i5] = new TextView(context);
            this.h1[i5].setTextSize(1, 16.0f);
            this.h1[i5].setTypeface(ul.o());
            qwb.X(this.h1[i5], svb.j5, nvbVar);
            frameLayout.addView(this.h1[i5], n0f.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.p1[i5] = new TextView(context);
            this.p1[i5].setTextSize(1, 14.0f);
            qwb.X(this.p1[i5], svb.r5, nvbVar);
            this.p1[i5].setGravity(1);
            frameLayout.addView(this.p1[i5], n0f.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.p1;
            if (i5 == 0) {
                textViewArr[i5].setText(fg6.M0(2131748994, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.p1[i5].setTranslationY(ul.M(10.0f));
                this.h1[i5].setAlpha(0.0f);
                this.h1[i5].setTranslationY(ul.M(10.0f));
            }
        }
        if (this.k1 != null) {
            textView.setText(fg6.M0(2131748993, null));
            mea A = this.k1.getSendMessagesHelper().A(this.k1.a());
            this.i1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.j1.a(false, A.l / 100.0f);
            this.h1[0].setText(fg6.a0("ImportCount", null, 2131749010, ul.j0(A.i, false, false), ul.j0(A.h, false, false)));
            this.p1[1].setText(fg6.M0(2131749008, null));
            this.h1[1].setText(fg6.M0(2131749007, null));
            this.k1.getNotificationCenter().b(this, yt7.x1);
            return;
        }
        textView.setText(fg6.M0(2131748983, null));
        qea qeaVar = (qea) vea.B(this.a).G.get(str);
        this.i1.setText(String.format("%d%%", Integer.valueOf(qeaVar.j)));
        this.j1.a(false, qeaVar.j / 100.0f);
        this.h1[0].setText(fg6.a0("ImportCount", null, 2131749010, ul.j0(qeaVar.i, false, false), ul.j0(qeaVar.h, false, false)));
        this.p1[1].setText(fg6.M0(2131748988, null));
        this.h1[1].setText(fg6.M0(2131748987, null));
        yt7.f(this.a).b(this, yt7.y1);
    }

    @Override // qy0
    public final void E() {
        super.E();
        gw1 gw1Var = this.k1;
        if (gw1Var != null) {
            gw1Var.getNotificationCenter().n(this, yt7.x1);
        } else {
            yt7.f(this.a).n(this, yt7.y1);
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.x1;
        b96 b96Var = this.j1;
        TextView[] textViewArr = this.h1;
        TextView textView = this.i1;
        g99 g99Var = this.l1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            gw1 gw1Var = this.k1;
            mea A = gw1Var.getSendMessagesHelper().A(gw1Var.a());
            if (A == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - g99Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= A.p) {
                g99Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(fg6.a0("ImportCount", null, 2131749010, ul.j0(A.i, false, false), ul.j0(A.h, false, false)));
            b96Var.a(true, A.l / 100.0f);
            return;
        }
        if (i == yt7.y1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            qea qeaVar = (qea) vea.B(this.a).G.get(this.q1);
            if (qeaVar == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - g99Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= qeaVar.n) {
                g99Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(qeaVar.j)));
            textViewArr[0].setText(fg6.a0("ImportCount", null, 2131749010, ul.j0(qeaVar.i, false, false), ul.j0(qeaVar.h, false, false)));
            b96Var.a(true, qeaVar.j / 100.0f);
        }
    }

    @Override // qy0
    public final void l0() {
        try {
            super.l0();
            b96 b96Var = this.j1;
            if (b96Var != null) {
                b96Var.setProgressColor(svb.w0(svb.Di, this.H0));
                b96Var.setBackColor(svb.w0(svb.G5, this.H0));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void y0() {
        this.n1 = true;
        this.l1.setAutoRepeat(false);
        mt5 mt5Var = this.m1;
        mt5Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(n63.g);
        Property property = View.ALPHA;
        TextView textView = this.i1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, -ul.M(10.0f));
        TextView[] textViewArr = this.p1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property2, -ul.M(10.0f));
        TextView[] textViewArr2 = this.h1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property2, -ul.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.j1, (Property<b96, Float>) property, 0.0f), ObjectAnimator.ofFloat(mt5Var.d, (Property<LinearLayout, Float>) property2, ul.M(8.0f), 0.0f));
        mt5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        mt5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        mt5Var.c.d();
        animatorSet.start();
    }
}
