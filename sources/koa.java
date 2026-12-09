// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class koa extends r39 {
    public final /* synthetic */ kra y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public koa(kra kraVar, Context context, geb gebVar, joa joaVar, iwb iwbVar) {
        super(context, gebVar, joaVar, iwbVar);
        this.y = kraVar;
    }

    @Override // r39
    public final void c() {
        ooa ooaVar;
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.w;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
        invalidate();
        kra kraVar = this.y;
        eqa[] eqaVarArr = kraVar.n0;
        if (eqaVarArr != null) {
            for (eqa eqaVar : eqaVarArr) {
                if (eqaVar != null && (ooaVar = eqaVar.h) != null) {
                    int paddingTop = ooaVar.getPaddingTop();
                    ooa ooaVar2 = eqaVar.h;
                    int paddingLeft = ooaVar2.getPaddingLeft();
                    int V = kraVar.V(eqaVar.F);
                    int paddingRight = eqaVar.h.getPaddingRight();
                    ooa ooaVar3 = eqaVar.h;
                    int U = kraVar.U(kraVar.w0());
                    ooaVar3.j3 = U;
                    ooaVar2.setPadding(paddingLeft, V, paddingRight, U);
                    int paddingTop2 = paddingTop - eqaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        bm.K(eqaVar.h, new nna(eqaVar, paddingTop2, (byte) 2));
                    }
                }
                if (eqaVar != null && eqaVar.s != null) {
                    kraVar.N1(eqaVar);
                }
            }
        }
        em3 em3Var = kraVar.S0;
        if (em3Var != null) {
            em3Var.setTranslationY(kraVar.Q1);
        }
    }
}
