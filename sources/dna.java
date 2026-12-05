// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dna extends x19 {
    public final /* synthetic */ bqa y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dna(bqa bqaVar, Context context, bdb bdbVar, cna cnaVar) {
        super(context, bdbVar, cnaVar);
        this.y = bqaVar;
    }

    @Override // x19
    public final void c() {
        hna hnaVar;
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.w;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
        invalidate();
        bqa bqaVar = this.y;
        xoa[] xoaVarArr = bqaVar.n0;
        if (xoaVarArr != null) {
            for (xoa xoaVar : xoaVarArr) {
                if (xoaVar != null && (hnaVar = xoaVar.h) != null) {
                    int paddingTop = hnaVar.getPaddingTop();
                    hna hnaVar2 = xoaVar.h;
                    int paddingLeft = hnaVar2.getPaddingLeft();
                    int V = bqaVar.V(xoaVar.F);
                    int paddingRight = xoaVar.h.getPaddingRight();
                    hna hnaVar3 = xoaVar.h;
                    int U = bqaVar.U(bqaVar.w0());
                    hnaVar3.i3 = U;
                    hnaVar2.setPadding(paddingLeft, V, paddingRight, U);
                    int paddingTop2 = paddingTop - xoaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        pl.K(xoaVar.h, new fma(xoaVar, paddingTop2, (byte) 2));
                    }
                }
                if (xoaVar != null && xoaVar.s != null) {
                    bqaVar.N1(xoaVar);
                }
            }
        }
        ul3 ul3Var = bqaVar.S0;
        if (ul3Var != null) {
            ul3Var.setTranslationY(bqaVar.Q1);
        }
    }
}
