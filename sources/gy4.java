// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class gy4 extends vy0 {
    public final fy4 h1;
    public ValueAnimator i1;
    public jza j1;
    public Boolean k1;
    public qmc l1;

    public gy4(Context context, rxb rxbVar, String str, float f) {
        super(1, rxbVar, context, false);
        H(-14737633);
        fy4 fy4Var = new fy4(wkc.t0, context, new s83(), f, str);
        this.h1 = fy4Var;
        fy4Var.H.setVisibility(8);
        fy4Var.setMultipleOnClick(false);
        fy4Var.setOnBackClickListener(new dy4(this, (byte) 0));
        fy4Var.setOnSelectListener(new ey4((Object) this, (byte) 0));
        jwa jwaVar = new jwa(context, null);
        this.b = jwaVar;
        int i = this.s0;
        jwaVar.setPadding(i, 0, i, 0);
        this.b.addView(fy4Var);
    }

    @Override // vy0
    public final boolean A() {
        return !this.h1.x;
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        y0(false, new dy4(this, (byte) 1));
        super.dismiss();
    }

    @Override // vy0, android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.h1.h()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        dismiss();
        return true;
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        super.show();
        y0(true, null);
    }

    public final void y0(boolean z, dy4 dy4Var) {
        fy4 fy4Var = this.h1;
        float translationY = fy4Var.getTranslationY();
        float height = z ? 0.0f : (this.b.getHeight() - fy4Var.h()) + (bm.n * 2.5f);
        this.k1 = Boolean.valueOf(z);
        if (z) {
            jza jzaVar = new jza(fy4Var, jza.p, height);
            this.j1 = jzaVar;
            jzaVar.m.a(0.75f);
            this.j1.m.b(350.0f);
            this.j1.a(new el(this, height, dy4Var));
            this.j1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.i1 = ofFloat;
        ofFloat.addUpdateListener(new kd4((Object) this, (byte) 10));
        this.i1.addListener(new v5(this, dy4Var, (byte) 27));
        this.i1.setDuration(450L);
        this.i1.setInterpolator(f73.h);
        this.i1.start();
    }

    public final /* synthetic */ void z0() {
        super.dismiss();
    }
}
