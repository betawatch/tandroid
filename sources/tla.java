// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tla extends p09 {
    public final /* synthetic */ toa x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tla(toa toaVar, Context context, lbb lbbVar, sla slaVar) {
        super(context, lbbVar, slaVar);
        this.x = toaVar;
    }

    @Override // p09
    public final void b() {
        xla xlaVar;
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.s;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
        invalidate();
        toa toaVar = this.x;
        nna[] nnaVarArr = toaVar.n0;
        if (nnaVarArr != null) {
            for (nna nnaVar : nnaVarArr) {
                if (nnaVar != null && (xlaVar = nnaVar.h) != null) {
                    int paddingTop = xlaVar.getPaddingTop();
                    xla xlaVar2 = nnaVar.h;
                    int paddingLeft = xlaVar2.getPaddingLeft();
                    int T = toaVar.T(nnaVar.F);
                    int paddingRight = nnaVar.h.getPaddingRight();
                    xla xlaVar3 = nnaVar.h;
                    int S = toaVar.S(toaVar.s0());
                    xlaVar3.i3 = S;
                    xlaVar2.setPadding(paddingLeft, T, paddingRight, S);
                    int paddingTop2 = paddingTop - nnaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        ol.K(nnaVar.h, new xka(nnaVar, paddingTop2, (byte) 2));
                    }
                }
                if (nnaVar != null && nnaVar.s != null) {
                    toaVar.I1(nnaVar);
                }
            }
        }
        ul3 ul3Var = toaVar.S0;
        if (ul3Var != null) {
            ul3Var.setTranslationY(toaVar.O1);
        }
    }
}
