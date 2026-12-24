// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jo5 extends p5b {
    public float R0;
    public final /* synthetic */ int S0;
    public final /* synthetic */ mo5 T0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo5(mo5 mo5Var, Context context, int i) {
        super(context);
        this.T0 = mo5Var;
        this.S0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.R0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.R0 = f;
        mo5 mo5Var = this.T0;
        p5b[] p5bVarArr = mo5Var.d;
        if (this.S0 != 4) {
            super.setAlpha((1.0f - p5bVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = p5bVarArr[4].getFullAlpha();
        if (mo5Var.c()) {
            float f2 = mo5Var.i0;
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

    @Override // p5b
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            p5b[] p5bVarArr = this.T0.d;
            if (i >= p5bVarArr.length) {
                return;
            }
            p5b p5bVar = p5bVarArr[i];
            p5bVar.setAlpha(p5bVar.getAlpha());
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
