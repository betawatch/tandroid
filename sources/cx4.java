// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class cx4 extends ly0 {
    public final bx4 h1;
    public ValueAnimator i1;
    public nva j1;
    public Boolean k1;
    public qic l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx4(Context context, stb stbVar, String str, float f) {
        super(1, stbVar, context, false);
        byte b = 0;
        H(-14737633);
        bx4 bx4Var = new bx4(ygc.t0, context, new x73(), f, str);
        this.h1 = bx4Var;
        bx4Var.H.setVisibility(8);
        bx4Var.setMultipleOnClick(false);
        bx4Var.setOnBackClickListener(new zw4(this, b));
        bx4Var.setOnSelectListener(new ax4(this, b));
        psa psaVar = new psa(context, null);
        this.b = psaVar;
        int i = this.s0;
        psaVar.setPadding(i, 0, i, 0);
        this.b.addView(bx4Var);
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        y0(false, new zw4(this, (byte) 1));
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

    public final void y0(boolean z, zw4 zw4Var) {
        bx4 bx4Var = this.h1;
        float translationY = bx4Var.getTranslationY();
        float height = z ? 0.0f : (this.b.getHeight() - bx4Var.h()) + (pl.n * 2.5f);
        this.k1 = Boolean.valueOf(z);
        if (z) {
            nva nvaVar = new nva(bx4Var, nva.p, height);
            this.j1 = nvaVar;
            nvaVar.m.a(0.75f);
            this.j1.m.b(350.0f);
            this.j1.a(new sk(this, height, zw4Var));
            this.j1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.i1 = ofFloat;
        ofFloat.addUpdateListener(new yh4((Object) this, (byte) 7));
        this.i1.addListener(new v5(this, zw4Var, (byte) 25));
        this.i1.setDuration(450L);
        this.i1.setInterpolator(k63.h);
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
