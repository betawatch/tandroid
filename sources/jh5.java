// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jh5 extends kua {
    public float O0;
    public final /* synthetic */ int P0;
    public final /* synthetic */ mh5 Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh5(mh5 mh5Var, Context context, int i) {
        super(context);
        this.Q0 = mh5Var;
        this.P0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.O0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.O0 = f;
        mh5 mh5Var = this.Q0;
        kua[] kuaVarArr = mh5Var.d;
        if (this.P0 != 4) {
            super.setAlpha((1.0f - kuaVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = kuaVarArr[4].getFullAlpha();
        if (mh5Var.c()) {
            float f2 = mh5Var.f0;
            if (f2 > 0.0f) {
                super.setAlpha(1.0f - f2);
                return;
            }
        }
        if (fullAlpha > 0.0f) {
            super.setAlpha(Math.max(f, fullAlpha));
        } else {
            super.setAlpha(f);
        }
    }

    @Override // kua
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            kua[] kuaVarArr = this.Q0.d;
            if (i >= kuaVarArr.length) {
                return;
            }
            kua kuaVar = kuaVarArr[i];
            kuaVar.setAlpha(kuaVar.getAlpha());
            i++;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (this.P0 == 4 && getFullAlpha() > 0.0f) {
            f = 0.0f;
        }
        super.setTranslationY(f);
    }
}
