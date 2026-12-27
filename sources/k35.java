// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class k35 extends d01 {
    public final j35 k1;
    public ValueAnimator l1;
    public a8b m1;
    public Boolean n1;
    public ege o1;

    public k35(Context context, bqd bqdVar, String str, float f) {
        super(1, bqdVar, context, false);
        E(-14737633);
        j35 j35Var = new j35(aee.w0, context, new ta3(), f, str);
        this.k1 = j35Var;
        j35Var.K.setVisibility(8);
        j35Var.setMultipleOnClick(false);
        j35Var.setOnBackClickListener(new h35(this, (byte) 0));
        j35Var.setOnSelectListener(new i35((Object) this, (byte) 0));
        c5b c5bVar = new c5b(context, null);
        this.b = c5bVar;
        int i = this.v0;
        c5bVar.setPadding(i, 0, i, 0);
        this.b.addView(j35Var);
    }

    public final /* synthetic */ void A0() {
        super.dismiss();
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        z0(false, new h35(this, (byte) 1));
        super.dismiss();
    }

    @Override // d01, android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.k1.h()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        dismiss();
        return true;
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        z0(true, null);
    }

    @Override // d01
    public final boolean z() {
        return !this.k1.x;
    }

    public final void z0(boolean z, h35 h35Var) {
        j35 j35Var = this.k1;
        float translationY = j35Var.getTranslationY();
        float height = z ? 0.0f : (this.b.getHeight() - j35Var.h()) + (an.n * 2.5f);
        this.n1 = Boolean.valueOf(z);
        if (z) {
            a8b a8bVar = new a8b(j35Var, a8b.p, height);
            this.m1 = a8bVar;
            a8bVar.m.a(0.75f);
            this.m1.m.b(350.0f);
            this.m1.a(new dm(this, height, h35Var));
            this.m1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.l1 = ofFloat;
        ofFloat.addUpdateListener(new fh4((Object) this, (byte) 12));
        this.l1.addListener(new v5((Object) this, (Object) h35Var, (byte) 27));
        this.l1.setDuration(450L);
        this.l1.setInterpolator(c93.h);
        this.l1.start();
    }
}
