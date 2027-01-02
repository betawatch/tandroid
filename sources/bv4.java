// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class bv4 extends ny0 {
    public final av4 k1;
    public ValueAnimator l1;
    public eoa m1;
    public Boolean n1;
    public xjf o1;

    public bv4(Context context, ave aveVar, String str, float f) {
        super(1, aveVar, context, false);
        E(-14737633);
        av4 av4Var = new av4(yhf.w0, context, new e53(), f, str);
        this.k1 = av4Var;
        av4Var.K.setVisibility(8);
        av4Var.setMultipleOnClick(false);
        av4Var.setOnBackClickListener(new yu4(this, (byte) 0));
        av4Var.setOnSelectListener(new zu4((Object) this, (byte) 0));
        gla glaVar = new gla(context, null);
        this.b = glaVar;
        int i = this.v0;
        glaVar.setPadding(i, 0, i, 0);
        this.b.addView(av4Var);
    }

    public final /* synthetic */ void A0() {
        super.dismiss();
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        z0(false, new yu4(this, (byte) 1));
        super.dismiss();
    }

    @Override // ny0, android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.k1.h()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        dismiss();
        return true;
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        z0(true, null);
    }

    @Override // ny0
    public final boolean z() {
        return !this.k1.x;
    }

    public final void z0(boolean z, yu4 yu4Var) {
        av4 av4Var = this.k1;
        float translationY = av4Var.getTranslationY();
        float height = z ? 0.0f : (this.b.getHeight() - av4Var.h()) + (pm.n * 2.5f);
        this.n1 = Boolean.valueOf(z);
        if (z) {
            eoa eoaVar = new eoa(av4Var, eoa.p, height);
            this.m1 = eoaVar;
            eoaVar.m.a(0.75f);
            this.m1.m.b(350.0f);
            this.m1.a(new sl(this, height, yu4Var));
            this.m1.h();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
        this.l1 = ofFloat;
        ofFloat.addUpdateListener(new v94((Object) this, (byte) 12));
        this.l1.addListener(new w5((Object) this, (Object) yu4Var, (byte) 27));
        this.l1.setDuration(450L);
        this.l1.setInterpolator(q33.h);
        this.l1.start();
    }
}
