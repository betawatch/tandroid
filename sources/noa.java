// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class noa extends x39 {
    public final /* synthetic */ uqa y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public noa(uqa uqaVar, Context context, sdb sdbVar, ewf ewfVar, wie wieVar) {
        super(context, sdbVar, ewfVar, wieVar);
        this.y = uqaVar;
    }

    @Override // x39
    public final void c() {
        roa roaVar;
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.w;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
        invalidate();
        uqa uqaVar = this.y;
        spa[] spaVarArr = uqaVar.b0;
        if (spaVarArr != null) {
            for (spa spaVar : spaVarArr) {
                if (spaVar != null && (roaVar = spaVar.h) != null) {
                    int paddingTop = roaVar.getPaddingTop();
                    roa roaVar2 = spaVar.h;
                    int paddingLeft = roaVar2.getPaddingLeft();
                    int V = uqaVar.V(spaVar.y);
                    int paddingRight = spaVar.h.getPaddingRight();
                    roa roaVar3 = spaVar.h;
                    int U = uqaVar.U(uqaVar.z0());
                    roaVar3.l3 = U;
                    roaVar2.setPadding(paddingLeft, V, paddingRight, U);
                    int paddingTop2 = paddingTop - spaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        nm.K(spaVar.h, new qna(spaVar, paddingTop2, (byte) 2));
                    }
                }
                if (spaVar != null && spaVar.n != null) {
                    uqaVar.O1(spaVar);
                }
            }
        }
        cn3 cn3Var = uqaVar.G0;
        if (cn3Var != null) {
            cn3Var.setTranslationY(uqaVar.B1);
        }
    }
}
