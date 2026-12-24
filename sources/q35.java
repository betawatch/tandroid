// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class q35 extends i01 {
    public final p35 k1;
    public ValueAnimator l1;
    public g9b m1;
    public Boolean n1;
    public kyc o1;

    public q35(Context context, h8c h8cVar, String str, float f) {
        super(1, h8cVar, context, false);
        F(-14737633);
        p35 p35Var = new p35(hwc.w0, context, new cb3(), f, str);
        this.k1 = p35Var;
        p35Var.K.setVisibility(8);
        p35Var.setMultipleOnClick(false);
        p35Var.setOnBackClickListener(new n35(this, (byte) 0));
        p35Var.setOnSelectListener(new o35((Object) this, (byte) 0));
        i6b i6bVar = new i6b(context, null);
        this.b = i6bVar;
        int i = this.v0;
        i6bVar.setPadding(i, 0, i, 0);
        this.b.addView(p35Var);
    }

    @Override // i01
    public final boolean A() {
        return !this.k1.x;
    }

    public final /* synthetic */ void A0() {
        super.dismiss();
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        z0(false, new n35(this, (byte) 1));
        super.dismiss();
    }

    @Override // i01, android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.k1.h()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        dismiss();
        return true;
    }

    @Override // i01, android.app.Dialog
    public final void show() {
        super.show();
        z0(true, null);
    }

    public final void z0(boolean z, n35 n35Var) {
        p35 p35Var = this.k1;
        float translationY = p35Var.getTranslationY();
        float height = z ? 0.0f : (this.b.getHeight() - p35Var.h()) + (cn.n * 2.5f);
        this.n1 = Boolean.valueOf(z);
        if (z) {
            g9b g9bVar = new g9b(p35Var, g9b.p, height);
            this.m1 = g9bVar;
            g9bVar.m.a(0.75f);
            this.m1.m.b(350.0f);
            this.m1.a(new fm(this, height, n35Var));
            this.m1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.l1 = ofFloat;
        ofFloat.addUpdateListener(new nh4((Object) this, (byte) 12));
        this.l1.addListener(new v5((Object) this, (Object) n35Var, (byte) 27));
        this.l1.setDuration(450L);
        this.l1.setInterpolator(m93.h);
        this.l1.start();
    }
}
