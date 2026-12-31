// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sf5 extends kpa {
    public float R0;
    public final /* synthetic */ int S0;
    public final /* synthetic */ vf5 T0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf5(vf5 vf5Var, Context context, int i) {
        super(context);
        this.T0 = vf5Var;
        this.S0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.R0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.R0 = f;
        vf5 vf5Var = this.T0;
        kpa[] kpaVarArr = vf5Var.d;
        if (this.S0 != 4) {
            super.setAlpha((1.0f - kpaVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = kpaVarArr[4].getFullAlpha();
        if (vf5Var.c()) {
            float f2 = vf5Var.i0;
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

    @Override // kpa
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            kpa[] kpaVarArr = this.T0.d;
            if (i >= kpaVarArr.length) {
                return;
            }
            kpa kpaVar = kpaVarArr[i];
            kpaVar.setAlpha(kpaVar.getAlpha());
            i++;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (this.S0 == 4 && getFullAlpha() > 0.0f) {
            f = 0.0f;
        }
        super.setTranslationY(f);
    }
}
