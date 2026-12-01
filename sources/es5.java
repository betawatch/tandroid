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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class es5 extends yx0 implements jr7 {
    public final TextView[] h1;
    public final TextView i1;
    public final r76 j1;
    public final ov1 k1;
    public final u69 l1;
    public final ds5 m1;
    public boolean n1;
    public final r69 o1;
    public final TextView[] p1;
    public final String q1;

    public es5(Context context, String str, ov1 ov1Var, ysb ysbVar) {
        super(1, ysbVar, context, false);
        this.h1 = new TextView[2];
        this.p1 = new TextView[2];
        kc5 kc5Var = new kc5(this, (byte) 15);
        this.u0 = false;
        this.t0 = false;
        this.k1 = ov1Var;
        this.q1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        TextView textView = new TextView(context);
        yo8.v(textView, 1, 20.0f);
        int i = ctb.j5;
        aub.X(textView, i, ysbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, uxe.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        r69 r69Var = new r69(R.raw.import_finish, gl.M(120.0f), gl.M(120.0f), false, null);
        this.o1 = r69Var;
        r69Var.E(true);
        u69 u69Var = new u69(context);
        this.l1 = u69Var;
        u69Var.setAutoRepeat(true);
        u69Var.f(R.raw.import_loop, nr7.E1, nr7.E1, null);
        u69Var.d();
        frameLayout.addView(u69Var, uxe.d(nr7.p2, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        u69Var.getAnimatedDrawable().N(nr7.H2, kc5Var);
        TextView textView2 = new TextView(context);
        this.i1 = textView2;
        yo8.v(textView2, 1, 24.0f);
        aub.X(textView2, i, ysbVar);
        frameLayout.addView(textView2, uxe.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        r76 r76Var = new r76(getContext());
        this.j1 = r76Var;
        int i2 = ctb.Fi;
        r76Var.setProgressColor(ctb.v0(i2, this.H0));
        r76Var.setBackColor(ctb.v0(ctb.G5, this.H0));
        frameLayout.addView(r76Var, uxe.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        ds5 ds5Var = new ds5(context);
        View view = new View(context);
        ds5Var.a = view;
        int M = gl.M(4.0f);
        int v0 = ctb.v0(i2, ysbVar);
        int i3 = ctb.Hi;
        int v02 = ctb.v0(i3, ysbVar);
        Drawable i0 = ctb.i0(M, M, M, M, v0, v02, v02);
        wtb M2 = aub.M(i2);
        wtb M3 = aub.M(i3);
        view.setBackground(i0);
        aub.j(view, i0, M2, M3, ysbVar);
        ds5Var.addView(view, uxe.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        ds5Var.d = linearLayout;
        linearLayout.setOrientation(0);
        ds5Var.addView(linearLayout, uxe.e(-2, -2, 17));
        u69 u69Var2 = new u69(context);
        ds5Var.c = u69Var2;
        int M4 = gl.M(20.0f);
        int i4 = ctb.Ji;
        ShapeDrawable K = ctb.K(M4, ctb.v0(i4, ysbVar));
        wtb M5 = aub.M(i4);
        u69Var2.setBackground(K);
        aub.j(u69Var2, K, M5, null, ysbVar);
        u69Var2.setScaleType(ImageView.ScaleType.CENTER);
        aub.s(u69Var2, i2, ysbVar, PorterDuff.Mode.MULTIPLY);
        u69Var2.f(R.raw.import_check, 26, 26, null);
        u69Var2.setScaleX(0.8f);
        u69Var2.setScaleY(0.8f);
        linearLayout.addView(u69Var2, uxe.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        ds5Var.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        of4.x(textView3, i4, ysbVar, 1, 14.0f);
        linearLayout.addView(textView3, uxe.t(-2, -2, 16, 10, 0, 0, 0));
        this.m1 = ds5Var;
        ds5Var.setBackground(null);
        ds5Var.setText(ve6.M0(2131749008, null));
        ds5Var.setVisibility(4);
        view.setOnClickListener(new td5(this, (byte) 9));
        view.setPivotY(gl.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView(ds5Var, uxe.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.h1[i5] = new TextView(context);
            this.h1[i5].setTextSize(1, 16.0f);
            this.h1[i5].setTypeface(gl.o());
            aub.X(this.h1[i5], ctb.j5, ysbVar);
            frameLayout.addView(this.h1[i5], uxe.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.p1[i5] = new TextView(context);
            this.p1[i5].setTextSize(1, 14.0f);
            aub.X(this.p1[i5], ctb.r5, ysbVar);
            this.p1[i5].setGravity(1);
            frameLayout.addView(this.p1[i5], uxe.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.p1;
            if (i5 == 0) {
                textViewArr[i5].setText(ve6.M0(2131748993, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.p1[i5].setTranslationY(gl.M(10.0f));
                this.h1[i5].setAlpha(0.0f);
                this.h1[i5].setTranslationY(gl.M(10.0f));
            }
        }
        if (this.k1 != null) {
            textView.setText(ve6.M0(2131748992, null));
            eca A = this.k1.getSendMessagesHelper().A(this.k1.a());
            this.i1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.j1.a(false, A.l / 100.0f);
            this.h1[0].setText(ve6.a0("ImportCount", null, 2131749009, gl.j0(A.i, false, false), gl.j0(A.h, false, false)));
            this.p1[1].setText(ve6.M0(2131749007, null));
            this.h1[1].setText(ve6.M0(2131749006, null));
            this.k1.getNotificationCenter().b(this, nr7.v1);
            return;
        }
        textView.setText(ve6.M0(2131748982, null));
        ica icaVar = (ica) nca.B(this.a).G.get(str);
        this.i1.setText(String.format("%d%%", Integer.valueOf(icaVar.j)));
        this.j1.a(false, icaVar.j / 100.0f);
        this.h1[0].setText(ve6.a0("ImportCount", null, 2131749009, gl.j0(icaVar.i, false, false), gl.j0(icaVar.h, false, false)));
        this.p1[1].setText(ve6.M0(2131748987, null));
        this.h1[1].setText(ve6.M0(2131748986, null));
        nr7.f(this.a).b(this, nr7.w1);
    }

    @Override // yx0
    public final void F() {
        super.F();
        ov1 ov1Var = this.k1;
        if (ov1Var != null) {
            ov1Var.getNotificationCenter().n(this, nr7.v1);
        } else {
            nr7.f(this.a).n(this, nr7.w1);
        }
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.v1;
        r76 r76Var = this.j1;
        TextView[] textViewArr = this.h1;
        TextView textView = this.i1;
        u69 u69Var = this.l1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            ov1 ov1Var = this.k1;
            eca A = ov1Var.getSendMessagesHelper().A(ov1Var.a());
            if (A == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - u69Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= A.p) {
                u69Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(ve6.a0("ImportCount", null, 2131749009, gl.j0(A.i, false, false), gl.j0(A.h, false, false)));
            r76Var.a(true, A.l / 100.0f);
            return;
        }
        if (i == nr7.w1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            ica icaVar = (ica) nca.B(this.a).G.get(this.q1);
            if (icaVar == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - u69Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= icaVar.n) {
                u69Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(icaVar.j)));
            textViewArr[0].setText(ve6.a0("ImportCount", null, 2131749009, gl.j0(icaVar.i, false, false), gl.j0(icaVar.h, false, false)));
            r76Var.a(true, icaVar.j / 100.0f);
        }
    }

    @Override // yx0
    public final void l0() {
        try {
            super.l0();
            r76 r76Var = this.j1;
            if (r76Var != null) {
                r76Var.setProgressColor(ctb.v0(ctb.Fi, this.H0));
                r76Var.setBackColor(ctb.v0(ctb.G5, this.H0));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void y0() {
        this.n1 = true;
        this.l1.setAutoRepeat(false);
        ds5 ds5Var = this.m1;
        ds5Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(q53.g);
        Property property = View.ALPHA;
        TextView textView = this.i1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, -gl.M(10.0f));
        TextView[] textViewArr = this.p1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property2, -gl.M(10.0f));
        TextView[] textViewArr2 = this.h1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property2, -gl.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.j1, (Property<r76, Float>) property, 0.0f), ObjectAnimator.ofFloat(ds5Var.d, (Property<LinearLayout, Float>) property2, gl.M(8.0f), 0.0f));
        ds5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        ds5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        ds5Var.c.d();
        animatorSet.start();
    }
}
