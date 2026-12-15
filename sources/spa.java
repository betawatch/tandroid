// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class spa extends o49 {
    public final /* synthetic */ tsa y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public spa(tsa tsaVar, Context context, tfb tfbVar, rpa rpaVar, cyb cybVar) {
        super(context, tfbVar, rpaVar, cybVar);
        this.y = tsaVar;
    }

    @Override // o49
    public final void c() {
        wpa wpaVar;
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.w;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
        invalidate();
        tsa tsaVar = this.y;
        nra[] nraVarArr = tsaVar.n0;
        if (nraVarArr != null) {
            for (nra nraVar : nraVarArr) {
                if (nraVar != null && (wpaVar = nraVar.h) != null) {
                    int paddingTop = wpaVar.getPaddingTop();
                    wpa wpaVar2 = nraVar.h;
                    int paddingLeft = wpaVar2.getPaddingLeft();
                    int V = tsaVar.V(nraVar.F);
                    int paddingRight = nraVar.h.getPaddingRight();
                    wpa wpaVar3 = nraVar.h;
                    int U = tsaVar.U(tsaVar.w0());
                    wpaVar3.j3 = U;
                    wpaVar2.setPadding(paddingLeft, V, paddingRight, U);
                    int paddingTop2 = paddingTop - nraVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        bm.K(nraVar.h, new voa(nraVar, paddingTop2, (byte) 2));
                    }
                }
                if (nraVar != null && nraVar.s != null) {
                    tsaVar.N1(nraVar);
                }
            }
        }
        rm3 rm3Var = tsaVar.S0;
        if (rm3Var != null) {
            rm3Var.setTranslationY(tsaVar.Q1);
        }
    }
}
