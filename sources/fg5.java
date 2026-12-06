// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fg5 extends tta {
    public float O0;
    public final /* synthetic */ int P0;
    public final /* synthetic */ ig5 Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg5(ig5 ig5Var, Context context, int i) {
        super(context);
        this.Q0 = ig5Var;
        this.P0 = i;
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.O0;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.O0 = f;
        ig5 ig5Var = this.Q0;
        tta[] ttaVarArr = ig5Var.d;
        if (this.P0 != 4) {
            super.setAlpha((1.0f - ttaVarArr[4].getFullAlpha()) * f);
            return;
        }
        float fullAlpha = ttaVarArr[4].getFullAlpha();
        if (ig5Var.c()) {
            float f2 = ig5Var.f0;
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

    @Override // tta
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            tta[] ttaVarArr = this.Q0.d;
            if (i >= ttaVarArr.length) {
                return;
            }
            tta ttaVar = ttaVarArr[i];
            ttaVar.setAlpha(ttaVar.getAlpha());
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
