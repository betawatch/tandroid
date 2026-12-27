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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g16 extends d01 implements m28 {
    public final TextView[] k1;
    public final TextView l1;
    public final kh6 m1;
    public final qx1 n1;
    public final ti9 o1;
    public final f16 p1;
    public boolean q1;
    public final qi9 r1;
    public final TextView[] s1;
    public final String t1;

    public g16(Context context, String str, qx1 qx1Var, bqd bqdVar) {
        super(1, bqdVar, context, false);
        this.k1 = new TextView[2];
        this.s1 = new TextView[2];
        kb5 kb5Var = new kb5(this, (byte) 26);
        this.x0 = false;
        this.w0 = false;
        this.n1 = qx1Var;
        this.t1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        TextView textView = new TextView(context);
        g09.w(textView, 1, 20.0f);
        int i = fqd.d5;
        hrd.X(textView, i, bqdVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, hyg.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        qi9 qi9Var = new qi9(R.raw.import_finish, an.M(120.0f), an.M(120.0f), false, null);
        this.r1 = qi9Var;
        qi9Var.F(true);
        ti9 ti9Var = new ti9(context);
        this.o1 = ti9Var;
        ti9Var.setAutoRepeat(true);
        ti9Var.f(R.raw.import_loop, q28.E1, q28.E1, null);
        ti9Var.d();
        frameLayout.addView(ti9Var, hyg.d(q28.p2, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        ti9Var.getAnimatedDrawable().O(q28.H2, kb5Var);
        TextView textView2 = new TextView(context);
        this.l1 = textView2;
        g09.w(textView2, 1, 24.0f);
        hrd.X(textView2, i, bqdVar);
        frameLayout.addView(textView2, hyg.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        kh6 kh6Var = new kh6(getContext());
        this.m1 = kh6Var;
        int i2 = fqd.xi;
        kh6Var.setProgressColor(fqd.u0(i2, this.K0));
        kh6Var.setBackColor(fqd.u0(fqd.A5, this.K0));
        frameLayout.addView(kh6Var, hyg.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        f16 f16Var = new f16(context);
        View view = new View(context);
        f16Var.a = view;
        int M = an.M(4.0f);
        int u0 = fqd.u0(i2, bqdVar);
        int i3 = fqd.zi;
        int u02 = fqd.u0(i3, bqdVar);
        Drawable h0 = fqd.h0(M, M, M, M, u0, u02, u02);
        drd M2 = hrd.M(i2);
        drd M3 = hrd.M(i3);
        view.setBackground(h0);
        hrd.j(view, h0, M2, M3, bqdVar);
        f16Var.addView(view, hyg.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        f16Var.d = linearLayout;
        linearLayout.setOrientation(0);
        f16Var.addView(linearLayout, hyg.e(-2, -2, 17));
        ti9 ti9Var2 = new ti9(context);
        f16Var.c = ti9Var2;
        int M4 = an.M(20.0f);
        int i4 = fqd.Bi;
        ShapeDrawable I = fqd.I(M4, fqd.u0(i4, bqdVar));
        drd M5 = hrd.M(i4);
        ti9Var2.setBackground(I);
        hrd.j(ti9Var2, I, M5, null, bqdVar);
        ti9Var2.setScaleType(ImageView.ScaleType.CENTER);
        hrd.s(ti9Var2, i2, bqdVar, PorterDuff.Mode.MULTIPLY);
        ti9Var2.f(R.raw.import_check, 26, 26, null);
        ti9Var2.setScaleX(0.8f);
        ti9Var2.setScaleY(0.8f);
        linearLayout.addView(ti9Var2, hyg.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        f16Var.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        jl4.w(textView3, i4, bqdVar, 1, 14.0f);
        linearLayout.addView(textView3, hyg.t(-2, -2, 16, 10, 0, 0, 0));
        this.p1 = f16Var;
        f16Var.setBackground(null);
        f16Var.setText(oo6.M0(2131748904, null));
        f16Var.setVisibility(4);
        view.setOnClickListener(new s75(this, (byte) 15));
        view.setPivotY(an.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView(f16Var, hyg.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.k1[i5] = new TextView(context);
            this.k1[i5].setTextSize(1, 16.0f);
            this.k1[i5].setTypeface(an.o());
            hrd.X(this.k1[i5], fqd.d5, bqdVar);
            frameLayout.addView(this.k1[i5], hyg.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.s1[i5] = new TextView(context);
            this.s1[i5].setTextSize(1, 14.0f);
            hrd.X(this.s1[i5], fqd.l5, bqdVar);
            this.s1[i5].setGravity(1);
            frameLayout.addView(this.s1[i5], hyg.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.s1;
            if (i5 == 0) {
                textViewArr[i5].setText(oo6.M0(2131748889, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.s1[i5].setTranslationY(an.M(10.0f));
                this.k1[i5].setAlpha(0.0f);
                this.k1[i5].setTranslationY(an.M(10.0f));
            }
        }
        if (this.n1 != null) {
            textView.setText(oo6.M0(2131748888, null));
            ooa A = this.n1.getSendMessagesHelper().A(this.n1.a());
            this.l1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.m1.a(false, A.l / 100.0f);
            this.k1[0].setText(oo6.a0("ImportCount", null, 2131748905, an.j0(A.i, false, false), an.j0(A.h, false, false)));
            this.s1[1].setText(oo6.M0(2131748903, null));
            this.k1[1].setText(oo6.M0(2131748902, null));
            this.n1.getNotificationCenter().b(this, q28.x1);
            return;
        }
        textView.setText(oo6.M0(2131748878, null));
        soa soaVar = (soa) xoa.B(this.a).J.get(str);
        this.l1.setText(String.format("%d%%", Integer.valueOf(soaVar.j)));
        this.m1.a(false, soaVar.j / 100.0f);
        this.k1[0].setText(oo6.a0("ImportCount", null, 2131748905, an.j0(soaVar.i, false, false), an.j0(soaVar.h, false, false)));
        this.s1[1].setText(oo6.M0(2131748883, null));
        this.k1[1].setText(oo6.M0(2131748882, null));
        q28.f(this.a).b(this, q28.y1);
    }

    @Override // d01
    public final void C() {
        super.C();
        qx1 qx1Var = this.n1;
        if (qx1Var != null) {
            qx1Var.getNotificationCenter().n(this, q28.x1);
        } else {
            q28.f(this.a).n(this, q28.y1);
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = q28.x1;
        kh6 kh6Var = this.m1;
        TextView[] textViewArr = this.k1;
        TextView textView = this.l1;
        ti9 ti9Var = this.o1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            qx1 qx1Var = this.n1;
            ooa A = qx1Var.getSendMessagesHelper().A(qx1Var.a());
            if (A == null) {
                z0();
                return;
            }
            if (!this.q1 && ((180 - ti9Var.getAnimatedDrawable().e0) * 16.6d) + 3000.0d >= A.p) {
                ti9Var.setAutoRepeat(false);
                this.q1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(oo6.a0("ImportCount", null, 2131748905, an.j0(A.i, false, false), an.j0(A.h, false, false)));
            kh6Var.a(true, A.l / 100.0f);
            return;
        }
        if (i == q28.y1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            soa soaVar = (soa) xoa.B(this.a).J.get(this.t1);
            if (soaVar == null) {
                z0();
                return;
            }
            if (!this.q1 && ((180 - ti9Var.getAnimatedDrawable().e0) * 16.6d) + 3000.0d >= soaVar.n) {
                ti9Var.setAutoRepeat(false);
                this.q1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(soaVar.j)));
            textViewArr[0].setText(oo6.a0("ImportCount", null, 2131748905, an.j0(soaVar.i, false, false), an.j0(soaVar.h, false, false)));
            kh6Var.a(true, soaVar.j / 100.0f);
        }
    }

    @Override // d01
    public final void m0() {
        try {
            super.m0();
            kh6 kh6Var = this.m1;
            if (kh6Var != null) {
                kh6Var.setProgressColor(fqd.u0(fqd.xi, this.K0));
                kh6Var.setBackColor(fqd.u0(fqd.A5, this.K0));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void z0() {
        this.q1 = true;
        this.o1.setAutoRepeat(false);
        f16 f16Var = this.p1;
        f16Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(c93.g);
        Property property = View.ALPHA;
        TextView textView = this.l1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, -an.M(10.0f));
        TextView[] textViewArr = this.s1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property2, -an.M(10.0f));
        TextView[] textViewArr2 = this.k1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property2, -an.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.m1, (Property<kh6, Float>) property, 0.0f), ObjectAnimator.ofFloat(f16Var.d, (Property<LinearLayout, Float>) property2, an.M(8.0f), 0.0f));
        f16Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        f16Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        f16Var.c.d();
        animatorSet.start();
    }
}
