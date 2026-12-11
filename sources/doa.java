// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class doa extends g39 {
    public final /* synthetic */ era y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public doa(era eraVar, Context context, beb bebVar, coa coaVar, ewb ewbVar) {
        super(context, bebVar, coaVar, ewbVar);
        this.y = eraVar;
    }

    @Override // g39
    public final void c() {
        hoa hoaVar;
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.w;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
        invalidate();
        era eraVar = this.y;
        ypa[] ypaVarArr = eraVar.n0;
        if (ypaVarArr != null) {
            for (ypa ypaVar : ypaVarArr) {
                if (ypaVar != null && (hoaVar = ypaVar.h) != null) {
                    int paddingTop = hoaVar.getPaddingTop();
                    hoa hoaVar2 = ypaVar.h;
                    int paddingLeft = hoaVar2.getPaddingLeft();
                    int V = eraVar.V(ypaVar.F);
                    int paddingRight = ypaVar.h.getPaddingRight();
                    hoa hoaVar3 = ypaVar.h;
                    int U = eraVar.U(eraVar.w0());
                    hoaVar3.j3 = U;
                    hoaVar2.setPadding(paddingLeft, V, paddingRight, U);
                    int paddingTop2 = paddingTop - ypaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        am.K(ypaVar.h, new gna(ypaVar, paddingTop2, (byte) 2));
                    }
                }
                if (ypaVar != null && ypaVar.s != null) {
                    eraVar.N1(ypaVar);
                }
            }
        }
        dm3 dm3Var = eraVar.S0;
        if (dm3Var != null) {
            dm3Var.setTranslationY(eraVar.Q1);
        }
    }
}
