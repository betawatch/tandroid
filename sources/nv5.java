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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nv5 extends vy0 implements nv7 {
    public final TextView[] h1;
    public final TextView i1;
    public final db6 j1;
    public final gw1 k1;
    public final gb9 l1;
    public final mv5 m1;
    public boolean n1;
    public final db9 o1;
    public final TextView[] p1;
    public final String q1;

    public nv5(Context context, String str, gw1 gw1Var, yxb yxbVar) {
        super(1, yxbVar, context, false);
        this.h1 = new TextView[2];
        this.p1 = new TextView[2];
        wb5 wb5Var = new wb5(this, (byte) 20);
        this.u0 = false;
        this.t0 = false;
        this.k1 = gw1Var;
        this.q1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        TextView textView = new TextView(context);
        ct8.w(textView, 1, 20.0f);
        int i = cyb.d5;
        ezb.X(textView, i, yxbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, h3f.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        db9 db9Var = new db9(R.raw.import_finish, bm.M(120.0f), bm.M(120.0f), false, null);
        this.o1 = db9Var;
        db9Var.F(true);
        gb9 gb9Var = new gb9(context);
        this.l1 = gb9Var;
        gb9Var.setAutoRepeat(true);
        gb9Var.f(R.raw.import_loop, rv7.E1, rv7.E1, null);
        gb9Var.d();
        frameLayout.addView(gb9Var, h3f.d(rv7.p2, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        gb9Var.getAnimatedDrawable().O(rv7.H2, wb5Var);
        TextView textView2 = new TextView(context);
        this.i1 = textView2;
        ct8.w(textView2, 1, 24.0f);
        ezb.X(textView2, i, yxbVar);
        frameLayout.addView(textView2, h3f.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        db6 db6Var = new db6(getContext());
        this.j1 = db6Var;
        int i2 = cyb.xi;
        db6Var.setProgressColor(cyb.u0(i2, this.H0));
        db6Var.setBackColor(cyb.u0(cyb.A5, this.H0));
        frameLayout.addView(db6Var, h3f.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        mv5 mv5Var = new mv5(context);
        View view = new View(context);
        mv5Var.a = view;
        int M = bm.M(4.0f);
        int u0 = cyb.u0(i2, yxbVar);
        int i3 = cyb.zi;
        int u02 = cyb.u0(i3, yxbVar);
        Drawable g0 = cyb.g0(M, M, M, M, u0, u02, u02);
        azb M2 = ezb.M(i2);
        azb M3 = ezb.M(i3);
        view.setBackground(g0);
        ezb.j(view, g0, M2, M3, yxbVar);
        mv5Var.addView(view, h3f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        mv5Var.d = linearLayout;
        linearLayout.setOrientation(0);
        mv5Var.addView(linearLayout, h3f.e(-2, -2, 17));
        gb9 gb9Var2 = new gb9(context);
        mv5Var.c = gb9Var2;
        int M4 = bm.M(20.0f);
        int i4 = cyb.Bi;
        ShapeDrawable H = cyb.H(M4, cyb.u0(i4, yxbVar));
        azb M5 = ezb.M(i4);
        gb9Var2.setBackground(H);
        ezb.j(gb9Var2, H, M5, null, yxbVar);
        gb9Var2.setScaleType(ImageView.ScaleType.CENTER);
        ezb.s(gb9Var2, i2, yxbVar, PorterDuff.Mode.MULTIPLY);
        gb9Var2.f(R.raw.import_check, 26, 26, null);
        gb9Var2.setScaleX(0.8f);
        gb9Var2.setScaleY(0.8f);
        linearLayout.addView(gb9Var2, h3f.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        mv5Var.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        zu2.s(textView3, i4, yxbVar, 1, 14.0f);
        linearLayout.addView(textView3, h3f.t(-2, -2, 16, 10, 0, 0, 0));
        this.m1 = mv5Var;
        mv5Var.setBackground(null);
        mv5Var.setText(hi6.M0(2131748983, null));
        mv5Var.setVisibility(4);
        view.setOnClickListener(new qg5(this, (byte) 12));
        view.setPivotY(bm.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView(mv5Var, h3f.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.h1[i5] = new TextView(context);
            this.h1[i5].setTextSize(1, 16.0f);
            this.h1[i5].setTypeface(bm.o());
            ezb.X(this.h1[i5], cyb.d5, yxbVar);
            frameLayout.addView(this.h1[i5], h3f.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.p1[i5] = new TextView(context);
            this.p1[i5].setTextSize(1, 14.0f);
            ezb.X(this.p1[i5], cyb.l5, yxbVar);
            this.p1[i5].setGravity(1);
            frameLayout.addView(this.p1[i5], h3f.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.p1;
            if (i5 == 0) {
                textViewArr[i5].setText(hi6.M0(2131748968, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.p1[i5].setTranslationY(bm.M(10.0f));
                this.h1[i5].setAlpha(0.0f);
                this.h1[i5].setTranslationY(bm.M(10.0f));
            }
        }
        if (this.k1 != null) {
            textView.setText(hi6.M0(2131748967, null));
            hga A = this.k1.getSendMessagesHelper().A(this.k1.a());
            this.i1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.j1.a(false, A.l / 100.0f);
            this.h1[0].setText(hi6.a0("ImportCount", null, 2131748984, bm.j0(A.i, false, false), bm.j0(A.h, false, false)));
            this.p1[1].setText(hi6.M0(2131748982, null));
            this.h1[1].setText(hi6.M0(2131748981, null));
            this.k1.getNotificationCenter().b(this, rv7.x1);
            return;
        }
        textView.setText(hi6.M0(2131748957, null));
        lga lgaVar = (lga) qga.B(this.a).G.get(str);
        this.i1.setText(String.format("%d%%", Integer.valueOf(lgaVar.j)));
        this.j1.a(false, lgaVar.j / 100.0f);
        this.h1[0].setText(hi6.a0("ImportCount", null, 2131748984, bm.j0(lgaVar.i, false, false), bm.j0(lgaVar.h, false, false)));
        this.p1[1].setText(hi6.M0(2131748962, null));
        this.h1[1].setText(hi6.M0(2131748961, null));
        rv7.f(this.a).b(this, rv7.y1);
    }

    @Override // vy0
    public final void F() {
        super.F();
        gw1 gw1Var = this.k1;
        if (gw1Var != null) {
            gw1Var.getNotificationCenter().n(this, rv7.x1);
        } else {
            rv7.f(this.a).n(this, rv7.y1);
        }
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.x1;
        db6 db6Var = this.j1;
        TextView[] textViewArr = this.h1;
        TextView textView = this.i1;
        gb9 gb9Var = this.l1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            gw1 gw1Var = this.k1;
            hga A = gw1Var.getSendMessagesHelper().A(gw1Var.a());
            if (A == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - gb9Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= A.p) {
                gb9Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(hi6.a0("ImportCount", null, 2131748984, bm.j0(A.i, false, false), bm.j0(A.h, false, false)));
            db6Var.a(true, A.l / 100.0f);
            return;
        }
        if (i == rv7.y1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            lga lgaVar = (lga) qga.B(this.a).G.get(this.q1);
            if (lgaVar == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - gb9Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= lgaVar.n) {
                gb9Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(lgaVar.j)));
            textViewArr[0].setText(hi6.a0("ImportCount", null, 2131748984, bm.j0(lgaVar.i, false, false), bm.j0(lgaVar.h, false, false)));
            db6Var.a(true, lgaVar.j / 100.0f);
        }
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            db6 db6Var = this.j1;
            if (db6Var != null) {
                db6Var.setProgressColor(cyb.u0(cyb.xi, this.H0));
                db6Var.setBackColor(cyb.u0(cyb.A5, this.H0));
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void y0() {
        this.n1 = true;
        this.l1.setAutoRepeat(false);
        mv5 mv5Var = this.m1;
        mv5Var.setVisibility(0);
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
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], (Property<TextView, Float>) property2, -bm.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], (Property<TextView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.j1, (Property<db6, Float>) property, 0.0f), ObjectAnimator.ofFloat(mv5Var.d, (Property<LinearLayout, Float>) property2, bm.M(8.0f), 0.0f));
        mv5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        mv5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        mv5Var.c.d();
        animatorSet.start();
    }
}
