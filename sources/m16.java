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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class m16 extends h01 implements r28 {
    public final TextView[] k1;
    public final TextView l1;
    public final rh6 m1;
    public final wx1 n1;
    public final yi9 o1;
    public final l16 p1;
    public boolean q1;
    public final vi9 r1;
    public final TextView[] s1;
    public final String t1;

    public m16(Context context, String str, wx1 wx1Var, z6c z6cVar) {
        super(1, z6cVar, context, false);
        this.k1 = new TextView[2];
        this.s1 = new TextView[2];
        w85 w85Var = new w85(this, (byte) 28);
        this.x0 = false;
        this.w0 = false;
        this.n1 = wx1Var;
        this.t1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        TextView textView = new TextView(context);
        k09.w(textView, 1, 20.0f);
        int i = d7c.d5;
        f8c.X(textView, i, z6cVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, eff.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        vi9 vi9Var = new vi9(R.raw.import_finish, cn.M(120.0f), cn.M(120.0f), false, null);
        this.r1 = vi9Var;
        vi9Var.F(true);
        yi9 yi9Var = new yi9(context);
        this.o1 = yi9Var;
        yi9Var.setAutoRepeat(true);
        yi9Var.f(R.raw.import_loop, v28.E1, v28.E1, null);
        yi9Var.d();
        frameLayout.addView(yi9Var, eff.d(v28.p2, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        yi9Var.getAnimatedDrawable().O(v28.H2, w85Var);
        TextView textView2 = new TextView(context);
        this.l1 = textView2;
        k09.w(textView2, 1, 24.0f);
        f8c.X(textView2, i, z6cVar);
        frameLayout.addView(textView2, eff.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        rh6 rh6Var = new rh6(getContext());
        this.m1 = rh6Var;
        int i2 = d7c.xi;
        rh6Var.setProgressColor(d7c.u0(i2, this.K0));
        rh6Var.setBackColor(d7c.u0(d7c.A5, this.K0));
        frameLayout.addView(rh6Var, eff.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        l16 l16Var = new l16(context);
        View view = new View(context);
        l16Var.a = view;
        int M = cn.M(4.0f);
        int u0 = d7c.u0(i2, z6cVar);
        int i3 = d7c.zi;
        int u02 = d7c.u0(i3, z6cVar);
        Drawable h0 = d7c.h0(M, M, M, M, u0, u02, u02);
        b8c M2 = f8c.M(i2);
        b8c M3 = f8c.M(i3);
        view.setBackground(h0);
        f8c.j(view, h0, M2, M3, z6cVar);
        l16Var.addView(view, eff.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        l16Var.d = linearLayout;
        linearLayout.setOrientation(0);
        l16Var.addView(linearLayout, eff.e(-2, -2, 17));
        yi9 yi9Var2 = new yi9(context);
        l16Var.c = yi9Var2;
        int M4 = cn.M(20.0f);
        int i4 = d7c.Bi;
        ShapeDrawable I = d7c.I(M4, d7c.u0(i4, z6cVar));
        b8c M5 = f8c.M(i4);
        yi9Var2.setBackground(I);
        f8c.j(yi9Var2, I, M5, null, z6cVar);
        yi9Var2.setScaleType(ImageView.ScaleType.CENTER);
        f8c.s(yi9Var2, i2, z6cVar, PorterDuff.Mode.MULTIPLY);
        yi9Var2.f(R.raw.import_check, 26, 26, null);
        yi9Var2.setScaleX(0.8f);
        yi9Var2.setScaleY(0.8f);
        linearLayout.addView(yi9Var2, eff.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        l16Var.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        pl4.w(textView3, i4, z6cVar, 1, 14.0f);
        linearLayout.addView(textView3, eff.t(-2, -2, 16, 10, 0, 0, 0));
        this.p1 = l16Var;
        l16Var.setBackground(null);
        l16Var.setText(uo6.M0(2131748904, null));
        l16Var.setVisibility(4);
        view.setOnClickListener(new w75(this, (byte) 15));
        view.setPivotY(cn.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView(l16Var, eff.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.k1[i5] = new TextView(context);
            this.k1[i5].setTextSize(1, 16.0f);
            this.k1[i5].setTypeface(cn.o());
            f8c.X(this.k1[i5], d7c.d5, z6cVar);
            frameLayout.addView(this.k1[i5], eff.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.s1[i5] = new TextView(context);
            this.s1[i5].setTextSize(1, 14.0f);
            f8c.X(this.s1[i5], d7c.l5, z6cVar);
            this.s1[i5].setGravity(1);
            frameLayout.addView(this.s1[i5], eff.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.s1;
            if (i5 == 0) {
                textViewArr[i5].setText(uo6.M0(2131748889, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.s1[i5].setTranslationY(cn.M(10.0f));
                this.k1[i5].setAlpha(0.0f);
                this.k1[i5].setTranslationY(cn.M(10.0f));
            }
        }
        if (this.n1 != null) {
            textView.setText(uo6.M0(2131748888, null));
            voa A = this.n1.getSendMessagesHelper().A(this.n1.a());
            this.l1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.m1.a(false, A.l / 100.0f);
            this.k1[0].setText(uo6.a0("ImportCount", null, 2131748905, cn.j0(A.i, false, false), cn.j0(A.h, false, false)));
            this.s1[1].setText(uo6.M0(2131748903, null));
            this.k1[1].setText(uo6.M0(2131748902, null));
            this.n1.getNotificationCenter().b(this, v28.x1);
            return;
        }
        textView.setText(uo6.M0(2131748878, null));
        zoa zoaVar = (zoa) epa.B(this.a).J.get(str);
        this.l1.setText(String.format("%d%%", Integer.valueOf(zoaVar.j)));
        this.m1.a(false, zoaVar.j / 100.0f);
        this.k1[0].setText(uo6.a0("ImportCount", null, 2131748905, cn.j0(zoaVar.i, false, false), cn.j0(zoaVar.h, false, false)));
        this.s1[1].setText(uo6.M0(2131748883, null));
        this.k1[1].setText(uo6.M0(2131748882, null));
        v28.f(this.a).b(this, v28.y1);
    }

    @Override // h01
    public final void D() {
        super.D();
        wx1 wx1Var = this.n1;
        if (wx1Var != null) {
            wx1Var.getNotificationCenter().n(this, v28.x1);
        } else {
            v28.f(this.a).n(this, v28.y1);
        }
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.x1;
        rh6 rh6Var = this.m1;
        TextView[] textViewArr = this.k1;
        TextView textView = this.l1;
        yi9 yi9Var = this.o1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            wx1 wx1Var = this.n1;
            voa A = wx1Var.getSendMessagesHelper().A(wx1Var.a());
            if (A == null) {
                z0();
                return;
            }
            if (!this.q1 && ((180 - yi9Var.getAnimatedDrawable().e0) * 16.6d) + 3000.0d >= A.p) {
                yi9Var.setAutoRepeat(false);
                this.q1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(uo6.a0("ImportCount", null, 2131748905, cn.j0(A.i, false, false), cn.j0(A.h, false, false)));
            rh6Var.a(true, A.l / 100.0f);
            return;
        }
        if (i == v28.y1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            zoa zoaVar = (zoa) epa.B(this.a).J.get(this.t1);
            if (zoaVar == null) {
                z0();
                return;
            }
            if (!this.q1 && ((180 - yi9Var.getAnimatedDrawable().e0) * 16.6d) + 3000.0d >= zoaVar.n) {
                yi9Var.setAutoRepeat(false);
                this.q1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(zoaVar.j)));
            textViewArr[0].setText(uo6.a0("ImportCount", null, 2131748905, cn.j0(zoaVar.i, false, false), cn.j0(zoaVar.h, false, false)));
            rh6Var.a(true, zoaVar.j / 100.0f);
        }
    }

    @Override // h01
    public final void l0() {
        try {
            super.l0();
            rh6 rh6Var = this.m1;
            if (rh6Var != null) {
                rh6Var.setProgressColor(d7c.u0(d7c.xi, this.K0));
                rh6Var.setBackColor(d7c.u0(d7c.A5, this.K0));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void z0() {
        this.q1 = true;
        this.o1.setAutoRepeat(false);
        l16 l16Var = this.p1;
        l16Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(k93.g);
        Property property = View.ALPHA;
        TextView textView = this.l1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, -cn.M(10.0f));
        TextView[] textViewArr = this.s1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property2, -cn.M(10.0f));
        TextView[] textViewArr2 = this.k1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property2, -cn.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.m1, (Property<rh6, Float>) property, 0.0f), ObjectAnimator.ofFloat(l16Var.d, (Property<LinearLayout, Float>) property2, cn.M(8.0f), 0.0f));
        l16Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        l16Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        l16Var.c.d();
        animatorSet.start();
    }
}
