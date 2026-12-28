// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pi5 extends hua {
    public float R0;
    public final /* synthetic */ int S0;
    public final /* synthetic */ si5 T0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi5(si5 si5Var, Context context, int i) {
        super(context);
        this.T0 = si5Var;
        this.S0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.R0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.R0 = f;
        si5 si5Var = this.T0;
        hua[] huaVarArr = si5Var.d;
        if (this.S0 != 4) {
            super.setAlpha((1.0f - huaVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = huaVarArr[4].getFullAlpha();
        if (si5Var.c()) {
            float f2 = si5Var.i0;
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

    @Override // hua
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            hua[] huaVarArr = this.T0.d;
            if (i >= huaVarArr.length) {
                return;
            }
            hua huaVar = huaVarArr[i];
            huaVar.setAlpha(huaVar.getAlpha());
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
