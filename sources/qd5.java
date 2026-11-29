// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qd5 extends yoa {
    public float N0;
    public final /* synthetic */ int O0;
    public final /* synthetic */ td5 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd5(td5 td5Var, Context context, int i) {
        super(context);
        this.P0 = td5Var;
        this.O0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.N0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.N0 = f;
        td5 td5Var = this.P0;
        yoa[] yoaVarArr = td5Var.d;
        if (this.O0 != 4) {
            super.setAlpha((1.0f - yoaVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = yoaVarArr[4].getFullAlpha();
        if (td5Var.c()) {
            float f2 = td5Var.f0;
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

    @Override // yoa
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            yoa[] yoaVarArr = this.P0.d;
            if (i >= yoaVarArr.length) {
                return;
            }
            yoa yoaVar = yoaVarArr[i];
            yoaVar.setAlpha(yoaVar.getAlpha());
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
