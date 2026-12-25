// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fo5 extends q4b {
    public float R0;
    public final /* synthetic */ int S0;
    public final /* synthetic */ io5 T0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo5(io5 io5Var, Context context, int i) {
        super(context);
        this.T0 = io5Var;
        this.S0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.R0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.R0 = f;
        io5 io5Var = this.T0;
        q4b[] q4bVarArr = io5Var.d;
        if (this.S0 != 4) {
            super.setAlpha((1.0f - q4bVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = q4bVarArr[4].getFullAlpha();
        if (io5Var.c()) {
            float f2 = io5Var.i0;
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

    @Override // q4b
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            q4b[] q4bVarArr = this.T0.d;
            if (i >= q4bVarArr.length) {
                return;
            }
            q4b q4bVar = q4bVarArr[i];
            q4bVar.setAlpha(q4bVar.getAlpha());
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
