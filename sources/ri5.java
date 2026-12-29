// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ri5 extends bwa {
    public float R0;
    public final /* synthetic */ int S0;
    public final /* synthetic */ ui5 T0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri5(ui5 ui5Var, Context context, int i) {
        super(context);
        this.T0 = ui5Var;
        this.S0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.R0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.R0 = f;
        ui5 ui5Var = this.T0;
        bwa[] bwaVarArr = ui5Var.d;
        if (this.S0 != 4) {
            super.setAlpha((1.0f - bwaVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = bwaVarArr[4].getFullAlpha();
        if (ui5Var.c()) {
            float f2 = ui5Var.i0;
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

    @Override // bwa
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            bwa[] bwaVarArr = this.T0.d;
            if (i >= bwaVarArr.length) {
                return;
            }
            bwa bwaVar = bwaVarArr[i];
            bwaVar.setAlpha(bwaVar.getAlpha());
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
