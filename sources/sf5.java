// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class sf5 extends ura {
    public float N0;
    public final /* synthetic */ int O0;
    public final /* synthetic */ vf5 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf5(vf5 vf5Var, Context context, int i) {
        super(context);
        this.P0 = vf5Var;
        this.O0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.N0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.N0 = f;
        vf5 vf5Var = this.P0;
        ura[] uraVarArr = vf5Var.d;
        if (this.O0 != 4) {
            super.setAlpha((1.0f - uraVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = uraVarArr[4].getFullAlpha();
        if (vf5Var.c()) {
            float f2 = vf5Var.f0;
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

    @Override // ura
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            ura[] uraVarArr = this.P0.d;
            if (i >= uraVarArr.length) {
                return;
            }
            ura uraVar = uraVarArr[i];
            uraVar.setAlpha(uraVar.getAlpha());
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
