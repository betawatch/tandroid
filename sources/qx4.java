// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class qx4 extends qy0 {
    public final px4 h1;
    public ValueAnimator i1;
    public jxa j1;
    public Boolean k1;
    public mkc l1;

    public qx4(Context context, nvb nvbVar, String str, float f) {
        super(1, nvbVar, context, false);
        G(-14737633);
        px4 px4Var = new px4(uic.t0, context, new b83(), f, str);
        this.h1 = px4Var;
        px4Var.H.setVisibility(8);
        px4Var.setMultipleOnClick(false);
        px4Var.setOnBackClickListener(new nx4(this, (byte) 0));
        px4Var.setOnSelectListener(new ox4((Object) this, (byte) 0));
        kua kuaVar = new kua(context, null);
        this.b = kuaVar;
        int i = this.s0;
        kuaVar.setPadding(i, 0, i, 0);
        this.b.addView(px4Var);
    }

    @Override // qy0
    public final boolean A() {
        return !this.h1.x;
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        y0(false, new nx4(this, (byte) 1));
        super.dismiss();
    }

    @Override // qy0, android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.h1.h()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        dismiss();
        return true;
    }

    @Override // qy0, android.app.Dialog
    public final void show() {
        super.show();
        y0(true, null);
    }

    public final void y0(boolean z, nx4 nx4Var) {
        px4 px4Var = this.h1;
        float translationY = px4Var.getTranslationY();
        float height = z ? 0.0f : (this.b.getHeight() - px4Var.h()) + (ul.n * 2.5f);
        this.k1 = Boolean.valueOf(z);
        if (z) {
            jxa jxaVar = new jxa(px4Var, jxa.p, height);
            this.j1 = jxaVar;
            jxaVar.m.a(0.75f);
            this.j1.m.b(350.0f);
            this.j1.a(new yk(this, height, nx4Var));
            this.j1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.i1 = ofFloat;
        ofFloat.addUpdateListener(new dc4((Object) this, (byte) 11));
        this.i1.addListener(new v5(this, nx4Var, (byte) 26));
        this.i1.setDuration(450L);
        this.i1.setInterpolator(n63.h);
        this.i1.start();
    }

    public final /* synthetic */ void z0() {
        super.dismiss();
    }
}
