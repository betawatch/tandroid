// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ula extends q09 {
    public final /* synthetic */ uoa x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ula(uoa uoaVar, Context context, mbb mbbVar, tla tlaVar) {
        super(context, mbbVar, tlaVar);
        this.x = uoaVar;
    }

    @Override // q09
    public final void b() {
        yla ylaVar;
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.s;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
        invalidate();
        uoa uoaVar = this.x;
        ona[] onaVarArr = uoaVar.n0;
        if (onaVarArr != null) {
            for (ona onaVar : onaVarArr) {
                if (onaVar != null && (ylaVar = onaVar.h) != null) {
                    int paddingTop = ylaVar.getPaddingTop();
                    yla ylaVar2 = onaVar.h;
                    int paddingLeft = ylaVar2.getPaddingLeft();
                    int T = uoaVar.T(onaVar.F);
                    int paddingRight = onaVar.h.getPaddingRight();
                    yla ylaVar3 = onaVar.h;
                    int S = uoaVar.S(uoaVar.s0());
                    ylaVar3.i3 = S;
                    ylaVar2.setPadding(paddingLeft, T, paddingRight, S);
                    int paddingTop2 = paddingTop - onaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        ol.K(onaVar.h, new yka(onaVar, paddingTop2, (byte) 2));
                    }
                }
                if (onaVar != null && onaVar.s != null) {
                    uoaVar.I1(onaVar);
                }
            }
        }
        ul3 ul3Var = uoaVar.S0;
        if (ul3Var != null) {
            ul3Var.setTranslationY(uoaVar.O1);
        }
    }
}
