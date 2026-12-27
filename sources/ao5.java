// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ao5 extends i5b {
    public float R0;
    public final /* synthetic */ int S0;
    public final /* synthetic */ do5 T0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao5(do5 do5Var, Context context, int i) {
        super(context);
        this.T0 = do5Var;
        this.S0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.R0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.R0 = f;
        do5 do5Var = this.T0;
        i5b[] i5bVarArr = do5Var.d;
        if (this.S0 != 4) {
            super.setAlpha((1.0f - i5bVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = i5bVarArr[4].getFullAlpha();
        if (do5Var.c()) {
            float f2 = do5Var.i0;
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

    @Override // i5b
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            i5b[] i5bVarArr = this.T0.d;
            if (i >= i5bVarArr.length) {
                return;
            }
            i5b i5bVar = i5bVarArr[i];
            i5bVar.setAlpha(i5bVar.getAlpha());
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
