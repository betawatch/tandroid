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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qv5 extends vy0 implements qv7 {
    public final TextView[] h1;
    public final TextView i1;
    public final gb6 j1;
    public final gw1 k1;
    public final jb9 l1;
    public final pv5 m1;
    public boolean n1;
    public final gb9 o1;
    public final TextView[] p1;
    public final String q1;

    public qv5(Context context, String str, gw1 gw1Var, cyb cybVar) {
        super(1, cybVar, context, false);
        this.h1 = new TextView[2];
        this.p1 = new TextView[2];
        ra5 ra5Var = new ra5(this, (byte) 21);
        this.u0 = false;
        this.t0 = false;
        this.k1 = gw1Var;
        this.q1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        TextView textView = new TextView(context);
        ft8.w(textView, 1, 20.0f);
        int i = gyb.d5;
        izb.X(textView, i, cybVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, l3f.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        gb9 gb9Var = new gb9(R.raw.import_finish, bm.M(120.0f), bm.M(120.0f), false, null);
        this.o1 = gb9Var;
        gb9Var.F(true);
        jb9 jb9Var = new jb9(context);
        this.l1 = jb9Var;
        jb9Var.setAutoRepeat(true);
        jb9Var.f(R.raw.import_loop, uv7.E1, uv7.E1, null);
        jb9Var.d();
        frameLayout.addView(jb9Var, l3f.d(uv7.p2, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        jb9Var.getAnimatedDrawable().O(uv7.H2, ra5Var);
        TextView textView2 = new TextView(context);
        this.i1 = textView2;
        ft8.w(textView2, 1, 24.0f);
        izb.X(textView2, i, cybVar);
        frameLayout.addView(textView2, l3f.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        gb6 gb6Var = new gb6(getContext());
        this.j1 = gb6Var;
        int i2 = gyb.xi;
        gb6Var.setProgressColor(gyb.u0(i2, this.H0));
        gb6Var.setBackColor(gyb.u0(gyb.A5, this.H0));
        frameLayout.addView(gb6Var, l3f.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        pv5 pv5Var = new pv5(context);
        View view = new View(context);
        pv5Var.a = view;
        int M = bm.M(4.0f);
        int u0 = gyb.u0(i2, cybVar);
        int i3 = gyb.zi;
        int u02 = gyb.u0(i3, cybVar);
        Drawable g0 = gyb.g0(M, M, M, M, u0, u02, u02);
        ezb M2 = izb.M(i2);
        ezb M3 = izb.M(i3);
        view.setBackground(g0);
        izb.j(view, g0, M2, M3, cybVar);
        pv5Var.addView(view, l3f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        pv5Var.d = linearLayout;
        linearLayout.setOrientation(0);
        pv5Var.addView(linearLayout, l3f.e(-2, -2, 17));
        jb9 jb9Var2 = new jb9(context);
        pv5Var.c = jb9Var2;
        int M4 = bm.M(20.0f);
        int i4 = gyb.Bi;
        ShapeDrawable H = gyb.H(M4, gyb.u0(i4, cybVar));
        ezb M5 = izb.M(i4);
        jb9Var2.setBackground(H);
        izb.j(jb9Var2, H, M5, null, cybVar);
        jb9Var2.setScaleType(ImageView.ScaleType.CENTER);
        izb.s(jb9Var2, i2, cybVar, PorterDuff.Mode.MULTIPLY);
        jb9Var2.f(R.raw.import_check, 26, 26, null);
        jb9Var2.setScaleX(0.8f);
        jb9Var2.setScaleY(0.8f);
        linearLayout.addView(jb9Var2, l3f.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        pv5Var.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        zu2.s(textView3, i4, cybVar, 1, 14.0f);
        linearLayout.addView(textView3, l3f.t(-2, -2, 16, 10, 0, 0, 0));
        this.m1 = pv5Var;
        pv5Var.setBackground(null);
        pv5Var.setText(ki6.M0(2131748983, null));
        pv5Var.setVisibility(4);
        view.setOnClickListener(new tg5(this, (byte) 12));
        view.setPivotY(bm.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView(pv5Var, l3f.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.h1[i5] = new TextView(context);
            this.h1[i5].setTextSize(1, 16.0f);
            this.h1[i5].setTypeface(bm.o());
            izb.X(this.h1[i5], gyb.d5, cybVar);
            frameLayout.addView(this.h1[i5], l3f.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.p1[i5] = new TextView(context);
            this.p1[i5].setTextSize(1, 14.0f);
            izb.X(this.p1[i5], gyb.l5, cybVar);
            this.p1[i5].setGravity(1);
            frameLayout.addView(this.p1[i5], l3f.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.p1;
            if (i5 == 0) {
                textViewArr[i5].setText(ki6.M0(2131748968, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.p1[i5].setTranslationY(bm.M(10.0f));
                this.h1[i5].setAlpha(0.0f);
                this.h1[i5].setTranslationY(bm.M(10.0f));
            }
        }
        if (this.k1 != null) {
            textView.setText(ki6.M0(2131748967, null));
            kga A = this.k1.getSendMessagesHelper().A(this.k1.a());
            this.i1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.j1.a(false, A.l / 100.0f);
            this.h1[0].setText(ki6.a0("ImportCount", null, 2131748984, bm.j0(A.i, false, false), bm.j0(A.h, false, false)));
            this.p1[1].setText(ki6.M0(2131748982, null));
            this.h1[1].setText(ki6.M0(2131748981, null));
            this.k1.getNotificationCenter().b(this, uv7.x1);
            return;
        }
        textView.setText(ki6.M0(2131748957, null));
        oga ogaVar = (oga) tga.B(this.a).G.get(str);
        this.i1.setText(String.format("%d%%", Integer.valueOf(ogaVar.j)));
        this.j1.a(false, ogaVar.j / 100.0f);
        this.h1[0].setText(ki6.a0("ImportCount", null, 2131748984, bm.j0(ogaVar.i, false, false), bm.j0(ogaVar.h, false, false)));
        this.p1[1].setText(ki6.M0(2131748962, null));
        this.h1[1].setText(ki6.M0(2131748961, null));
        uv7.f(this.a).b(this, uv7.y1);
    }

    @Override // vy0
    public final void F() {
        super.F();
        gw1 gw1Var = this.k1;
        if (gw1Var != null) {
            gw1Var.getNotificationCenter().n(this, uv7.x1);
        } else {
            uv7.f(this.a).n(this, uv7.y1);
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = uv7.x1;
        gb6 gb6Var = this.j1;
        TextView[] textViewArr = this.h1;
        TextView textView = this.i1;
        jb9 jb9Var = this.l1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            gw1 gw1Var = this.k1;
            kga A = gw1Var.getSendMessagesHelper().A(gw1Var.a());
            if (A == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - jb9Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= A.p) {
                jb9Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(ki6.a0("ImportCount", null, 2131748984, bm.j0(A.i, false, false), bm.j0(A.h, false, false)));
            gb6Var.a(true, A.l / 100.0f);
            return;
        }
        if (i == uv7.y1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            oga ogaVar = (oga) tga.B(this.a).G.get(this.q1);
            if (ogaVar == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - jb9Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= ogaVar.n) {
                jb9Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(ogaVar.j)));
            textViewArr[0].setText(ki6.a0("ImportCount", null, 2131748984, bm.j0(ogaVar.i, false, false), bm.j0(ogaVar.h, false, false)));
            gb6Var.a(true, ogaVar.j / 100.0f);
        }
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            gb6 gb6Var = this.j1;
            if (gb6Var != null) {
                gb6Var.setProgressColor(gyb.u0(gyb.xi, this.H0));
                gb6Var.setBackColor(gyb.u0(gyb.A5, this.H0));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void y0() {
        this.n1 = true;
        this.l1.setAutoRepeat(false);
        pv5 pv5Var = this.m1;
        pv5Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(f73.g);
        Property property = View.ALPHA;
        TextView textView = this.i1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property2, -bm.M(10.0f));
        TextView[] textViewArr = this.p1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property2, -bm.M(10.0f));
        TextView[] textViewArr2 = this.h1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property2, -bm.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.j1, (Property<gb6, Float>) property, 0.0f), ObjectAnimator.ofFloat(pv5Var.d, (Property<LinearLayout, Float>) property2, bm.M(8.0f), 0.0f));
        pv5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        pv5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        pv5Var.c.d();
        animatorSet.start();
    }
}
