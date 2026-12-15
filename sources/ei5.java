// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ei5 extends sva {
    public float O0;
    public final /* synthetic */ int P0;
    public final /* synthetic */ hi5 Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei5(hi5 hi5Var, Context context, int i) {
        super(context);
        this.Q0 = hi5Var;
        this.P0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.O0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.O0 = f;
        hi5 hi5Var = this.Q0;
        sva[] svaVarArr = hi5Var.d;
        if (this.P0 != 4) {
            super.setAlpha((1.0f - svaVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = svaVarArr[4].getFullAlpha();
        if (hi5Var.c()) {
            float f2 = hi5Var.f0;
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

    @Override // sva
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            sva[] svaVarArr = this.Q0.d;
            if (i >= svaVarArr.length) {
                return;
            }
            sva svaVar = svaVarArr[i];
            svaVar.setAlpha(svaVar.getAlpha());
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
