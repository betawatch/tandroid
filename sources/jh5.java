// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jh5 extends qua {
    public float O0;
    public final /* synthetic */ int P0;
    public final /* synthetic */ mh5 Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh5(mh5 mh5Var, Context context, int i) {
        super(context);
        this.Q0 = mh5Var;
        this.P0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.O0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.O0 = f;
        mh5 mh5Var = this.Q0;
        qua[] quaVarArr = mh5Var.d;
        if (this.P0 != 4) {
            super.setAlpha((1.0f - quaVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = quaVarArr[4].getFullAlpha();
        if (mh5Var.c()) {
            float f2 = mh5Var.f0;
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

    @Override // qua
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            qua[] quaVarArr = this.Q0.d;
            if (i >= quaVarArr.length) {
                return;
            }
            qua quaVar = quaVarArr[i];
            quaVar.setAlpha(quaVar.getAlpha());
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
