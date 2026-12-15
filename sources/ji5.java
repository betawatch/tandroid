// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ji5 extends yva {
    public float O0;
    public final /* synthetic */ int P0;
    public final /* synthetic */ mi5 Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji5(mi5 mi5Var, Context context, int i) {
        super(context);
        this.Q0 = mi5Var;
        this.P0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.O0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.O0 = f;
        mi5 mi5Var = this.Q0;
        yva[] yvaVarArr = mi5Var.d;
        if (this.P0 != 4) {
            super.setAlpha((1.0f - yvaVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = yvaVarArr[4].getFullAlpha();
        if (mi5Var.c()) {
            float f2 = mi5Var.f0;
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

    @Override // yva
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            yva[] yvaVarArr = this.Q0.d;
            if (i >= yvaVarArr.length) {
                return;
            }
            yva yvaVar = yvaVarArr[i];
            yvaVar.setAlpha(yvaVar.getAlpha());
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
