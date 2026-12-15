// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class iy4 extends vy0 {
    public final hy4 h1;
    public ValueAnimator i1;
    public mza j1;
    public Boolean k1;
    public xmc l1;

    public iy4(Context context, yxb yxbVar, String str, float f) {
        super(1, yxbVar, context, false);
        H(-14737633);
        hy4 hy4Var = new hy4(dlc.t0, context, new s83(), f, str);
        this.h1 = hy4Var;
        hy4Var.H.setVisibility(8);
        hy4Var.setMultipleOnClick(false);
        hy4Var.setOnBackClickListener(new fy4(this, (byte) 0));
        hy4Var.setOnSelectListener(new gy4((Object) this, (byte) 0));
        mwa mwaVar = new mwa(context, null);
        this.b = mwaVar;
        int i = this.s0;
        mwaVar.setPadding(i, 0, i, 0);
        this.b.addView(hy4Var);
    }

    @Override // vy0
    public final boolean A() {
        return !this.h1.x;
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        y0(false, new fy4(this, (byte) 1));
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

    public final void y0(boolean z, fy4 fy4Var) {
        hy4 hy4Var = this.h1;
        float translationY = hy4Var.getTranslationY();
        float height = z ? 0.0f : (this.b.getHeight() - hy4Var.h()) + (bm.n * 2.5f);
        this.k1 = Boolean.valueOf(z);
        if (z) {
            mza mzaVar = new mza(hy4Var, mza.p, height);
            this.j1 = mzaVar;
            mzaVar.m.a(0.75f);
            this.j1.m.b(350.0f);
            this.j1.a(new el(this, height, fy4Var));
            this.j1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.i1 = ofFloat;
        ofFloat.addUpdateListener(new md4((Object) this, (byte) 10));
        this.i1.addListener(new v5(this, fy4Var, (byte) 27));
        this.i1.setDuration(450L);
        this.i1.setInterpolator(f73.h);
        this.i1.start();
    }

    public final /* synthetic */ void z0() {
        super.dismiss();
    }
}
