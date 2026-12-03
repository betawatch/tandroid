// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qf5 extends tra {
    public float N0;
    public final /* synthetic */ int O0;
    public final /* synthetic */ tf5 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qf5(tf5 tf5Var, Context context, int i) {
        super(context);
        this.P0 = tf5Var;
        this.O0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.N0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.N0 = f;
        tf5 tf5Var = this.P0;
        tra[] traVarArr = tf5Var.d;
        if (this.O0 != 4) {
            super.setAlpha((1.0f - traVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = traVarArr[4].getFullAlpha();
        if (tf5Var.c()) {
            float f2 = tf5Var.f0;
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

    @Override // tra
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            tra[] traVarArr = this.P0.d;
            if (i >= traVarArr.length) {
                return;
            }
            tra traVar = traVarArr[i];
            traVar.setAlpha(traVar.getAlpha());
            i++;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (this.O0 == 4 && getFullAlpha() > 0.0f) {
            f = 0.0f;
        }
        super.setTranslationY(f);
    }
}
