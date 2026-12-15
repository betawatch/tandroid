// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class mpa extends i49 {
    public final /* synthetic */ nsa y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mpa(nsa nsaVar, Context context, nfb nfbVar, lpa lpaVar, rxb rxbVar) {
        super(context, nfbVar, lpaVar, rxbVar);
        this.y = nsaVar;
    }

    @Override // i49
    public final void c() {
        qpa qpaVar;
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.w;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
        invalidate();
        nsa nsaVar = this.y;
        gra[] graVarArr = nsaVar.n0;
        if (graVarArr != null) {
            for (gra graVar : graVarArr) {
                if (graVar != null && (qpaVar = graVar.h) != null) {
                    int paddingTop = qpaVar.getPaddingTop();
                    qpa qpaVar2 = graVar.h;
                    int paddingLeft = qpaVar2.getPaddingLeft();
                    int V = nsaVar.V(graVar.F);
                    int paddingRight = graVar.h.getPaddingRight();
                    qpa qpaVar3 = graVar.h;
                    int U = nsaVar.U(nsaVar.w0());
                    qpaVar3.j3 = U;
                    qpaVar2.setPadding(paddingLeft, V, paddingRight, U);
                    int paddingTop2 = paddingTop - graVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        bm.K(graVar.h, new poa(graVar, paddingTop2, (byte) 2));
                    }
                }
                if (graVar != null && graVar.s != null) {
                    nsaVar.N1(graVar);
                }
            }
        }
        qm3 qm3Var = nsaVar.S0;
        if (qm3Var != null) {
            qm3Var.setTranslationY(nsaVar.Q1);
        }
    }
}
