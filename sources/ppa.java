// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ppa extends l49 {
    public final /* synthetic */ qsa y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ppa(qsa qsaVar, Context context, qfb qfbVar, opa opaVar, yxb yxbVar) {
        super(context, qfbVar, opaVar, yxbVar);
        this.y = qsaVar;
    }

    @Override // l49
    public final void c() {
        tpa tpaVar;
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.w;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
        invalidate();
        qsa qsaVar = this.y;
        kra[] kraVarArr = qsaVar.n0;
        if (kraVarArr != null) {
            for (kra kraVar : kraVarArr) {
                if (kraVar != null && (tpaVar = kraVar.h) != null) {
                    int paddingTop = tpaVar.getPaddingTop();
                    tpa tpaVar2 = kraVar.h;
                    int paddingLeft = tpaVar2.getPaddingLeft();
                    int V = qsaVar.V(kraVar.F);
                    int paddingRight = kraVar.h.getPaddingRight();
                    tpa tpaVar3 = kraVar.h;
                    int U = qsaVar.U(qsaVar.w0());
                    tpaVar3.j3 = U;
                    tpaVar2.setPadding(paddingLeft, V, paddingRight, U);
                    int paddingTop2 = paddingTop - kraVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        bm.K(kraVar.h, new soa(kraVar, paddingTop2, (byte) 2));
                    }
                }
                if (kraVar != null && kraVar.s != null) {
                    qsaVar.N1(kraVar);
                }
            }
        }
        rm3 rm3Var = qsaVar.S0;
        if (rm3Var != null) {
            rm3Var.setTranslationY(qsaVar.Q1);
        }
    }
}
