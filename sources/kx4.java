// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class kx4 extends ly0 {
    public final jx4 h1;
    public ValueAnimator i1;
    public axa j1;
    public Boolean k1;
    public fkc l1;

    public kx4(Context context, hvb hvbVar, String str, float f) {
        super(1, hvbVar, context, false);
        G(-14737633);
        jx4 jx4Var = new jx4(nic.t0, context, new w73(), f, str);
        this.h1 = jx4Var;
        jx4Var.H.setVisibility(8);
        jx4Var.setMultipleOnClick(false);
        jx4Var.setOnBackClickListener(new hx4(this, (byte) 0));
        jx4Var.setOnSelectListener(new ix4((Object) this, (byte) 0));
        bua buaVar = new bua(context, null);
        this.b = buaVar;
        int i = this.s0;
        buaVar.setPadding(i, 0, i, 0);
        this.b.addView(jx4Var);
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        y0(false, new hx4(this, (byte) 1));
        super.dismiss();
    }

    @Override // ly0, android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.h1.h()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        dismiss();
        return true;
    }

    @Override // ly0, android.app.Dialog
    public final void show() {
        super.show();
        y0(true, null);
    }

    public final void y0(boolean z, hx4 hx4Var) {
        jx4 jx4Var = this.h1;
        float translationY = jx4Var.getTranslationY();
        float height = z ? 0.0f : (this.b.getHeight() - jx4Var.h()) + (pl.n * 2.5f);
        this.k1 = Boolean.valueOf(z);
        if (z) {
            axa axaVar = new axa(jx4Var, axa.p, height);
            this.j1 = axaVar;
            axaVar.m.a(0.75f);
            this.j1.m.b(350.0f);
            this.j1.a(new sk(this, height, hx4Var));
            this.j1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.i1 = ofFloat;
        ofFloat.addUpdateListener(new zb4((Object) this, (byte) 11));
        this.i1.addListener(new v5(this, hx4Var, (byte) 25));
        this.i1.setDuration(450L);
        this.i1.setInterpolator(j63.h);
        this.i1.start();
    }

    @Override // ly0
    public final boolean z() {
        return !this.h1.x;
    }

    public final /* synthetic */ void z0() {
        super.dismiss();
    }
}
