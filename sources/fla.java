// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fla extends yz8 {
    public final /* synthetic */ eoa x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fla(eoa eoaVar, Context context, sab sabVar, ela elaVar) {
        super(context, sabVar, elaVar);
        this.x = eoaVar;
    }

    @Override // yz8
    public final void b() {
        jla jlaVar;
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.s;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
        invalidate();
        eoa eoaVar = this.x;
        zma[] zmaVarArr = eoaVar.n0;
        if (zmaVarArr != null) {
            for (zma zmaVar : zmaVarArr) {
                if (zmaVar != null && (jlaVar = zmaVar.h) != null) {
                    int paddingTop = jlaVar.getPaddingTop();
                    jla jlaVar2 = zmaVar.h;
                    int paddingLeft = jlaVar2.getPaddingLeft();
                    int T = eoaVar.T(zmaVar.F);
                    int paddingRight = zmaVar.h.getPaddingRight();
                    jla jlaVar3 = zmaVar.h;
                    int S = eoaVar.S(eoaVar.s0());
                    jlaVar3.i3 = S;
                    jlaVar2.setPadding(paddingLeft, T, paddingRight, S);
                    int paddingTop2 = paddingTop - zmaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        gl.K(zmaVar.h, new gka(zmaVar, paddingTop2, (byte) 2));
                    }
                }
                if (zmaVar != null && zmaVar.s != null) {
                    eoaVar.I1(zmaVar);
                }
            }
        }
        bl3 bl3Var = eoaVar.S0;
        if (bl3Var != null) {
            bl3Var.setTranslationY(eoaVar.O1);
        }
    }
}
