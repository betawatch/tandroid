// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tia extends mx8 {
    public final /* synthetic */ sla x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tia(sla slaVar, Context context, h8b h8bVar, sia siaVar) {
        super(context, h8bVar, siaVar);
        this.x = slaVar;
    }

    @Override // mx8
    public final void b() {
        xia xiaVar;
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.s;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
        invalidate();
        sla slaVar = this.x;
        nka[] nkaVarArr = slaVar.n0;
        if (nkaVarArr != null) {
            for (nka nkaVar : nkaVarArr) {
                if (nkaVar != null && (xiaVar = nkaVar.h) != null) {
                    int paddingTop = xiaVar.getPaddingTop();
                    xia xiaVar2 = nkaVar.h;
                    int paddingLeft = xiaVar2.getPaddingLeft();
                    int T = slaVar.T(nkaVar.F);
                    int paddingRight = nkaVar.h.getPaddingRight();
                    xia xiaVar3 = nkaVar.h;
                    int S = slaVar.S(slaVar.s0());
                    xiaVar3.i3 = S;
                    xiaVar2.setPadding(paddingLeft, T, paddingRight, S);
                    int paddingTop2 = paddingTop - nkaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        gl.K(nkaVar.h, new vha(nkaVar, paddingTop2, (byte) 2));
                    }
                }
                if (nkaVar != null && nkaVar.s != null) {
                    slaVar.I1(nkaVar);
                }
            }
        }
        gk3 gk3Var = slaVar.S0;
        if (gk3Var != null) {
            gk3Var.setTranslationY(slaVar.O1);
        }
    }
}
