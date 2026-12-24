// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ui5 extends xxa {
    public float O0;
    public final /* synthetic */ int P0;
    public final /* synthetic */ xi5 Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui5(xi5 xi5Var, Context context, int i) {
        super(context);
        this.Q0 = xi5Var;
        this.P0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.O0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.O0 = f;
        xi5 xi5Var = this.Q0;
        xxa[] xxaVarArr = xi5Var.d;
        if (this.P0 != 4) {
            super.setAlpha((1.0f - xxaVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = xxaVarArr[4].getFullAlpha();
        if (xi5Var.c()) {
            float f2 = xi5Var.f0;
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

    @Override // xxa
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            xxa[] xxaVarArr = this.Q0.d;
            if (i >= xxaVarArr.length) {
                return;
            }
            xxa xxaVar = xxaVarArr[i];
            xxaVar.setAlpha(xxaVar.getAlpha());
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
