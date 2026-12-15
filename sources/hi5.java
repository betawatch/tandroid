// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hi5 extends wva {
    public float O0;
    public final /* synthetic */ int P0;
    public final /* synthetic */ ki5 Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi5(ki5 ki5Var, Context context, int i) {
        super(context);
        this.Q0 = ki5Var;
        this.P0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.O0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.O0 = f;
        ki5 ki5Var = this.Q0;
        wva[] wvaVarArr = ki5Var.d;
        if (this.P0 != 4) {
            super.setAlpha((1.0f - wvaVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = wvaVarArr[4].getFullAlpha();
        if (ki5Var.c()) {
            float f2 = ki5Var.f0;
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

    @Override // wva
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            wva[] wvaVarArr = this.Q0.d;
            if (i >= wvaVarArr.length) {
                return;
            }
            wva wvaVar = wvaVarArr[i];
            wvaVar.setAlpha(wvaVar.getAlpha());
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
