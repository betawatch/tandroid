// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gi5 extends vva {
    public float O0;
    public final /* synthetic */ int P0;
    public final /* synthetic */ ji5 Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi5(ji5 ji5Var, Context context, int i) {
        super(context);
        this.Q0 = ji5Var;
        this.P0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.O0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.O0 = f;
        ji5 ji5Var = this.Q0;
        vva[] vvaVarArr = ji5Var.d;
        if (this.P0 != 4) {
            super.setAlpha((1.0f - vvaVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = vvaVarArr[4].getFullAlpha();
        if (ji5Var.c()) {
            float f2 = ji5Var.f0;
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

    @Override // vva
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            vva[] vvaVarArr = this.Q0.d;
            if (i >= vvaVarArr.length) {
                return;
            }
            vva vvaVar = vvaVarArr[i];
            vvaVar.setAlpha(vvaVar.getAlpha());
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
