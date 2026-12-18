// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cn5 extends t3b {
    public float R0;
    public final /* synthetic */ int S0;
    public final /* synthetic */ fn5 T0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn5(fn5 fn5Var, Context context, int i) {
        super(context);
        this.T0 = fn5Var;
        this.S0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.R0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.R0 = f;
        fn5 fn5Var = this.T0;
        t3b[] t3bVarArr = fn5Var.d;
        if (this.S0 != 4) {
            super.setAlpha((1.0f - t3bVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = t3bVarArr[4].getFullAlpha();
        if (fn5Var.c()) {
            float f2 = fn5Var.i0;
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

    @Override // t3b
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            t3b[] t3bVarArr = this.T0.d;
            if (i >= t3bVarArr.length) {
                return;
            }
            t3b t3bVar = t3bVarArr[i];
            t3bVar.setAlpha(t3bVar.getAlpha());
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
