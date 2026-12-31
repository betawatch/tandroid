// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uja extends j09 {
    public final /* synthetic */ tla y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uja(tla tlaVar, Context context, h8b h8bVar, sca scaVar, wue wueVar) {
        super(context, h8bVar, scaVar, wueVar);
        this.y = tlaVar;
    }

    @Override // j09
    public final void c() {
        yja yjaVar;
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.w;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
        invalidate();
        tla tlaVar = this.y;
        wka[] wkaVarArr = tlaVar.b0;
        if (wkaVarArr != null) {
            for (wka wkaVar : wkaVarArr) {
                if (wkaVar != null && (yjaVar = wkaVar.h) != null) {
                    int paddingTop = yjaVar.getPaddingTop();
                    yja yjaVar2 = wkaVar.h;
                    int paddingLeft = yjaVar2.getPaddingLeft();
                    int V = tlaVar.V(wkaVar.y);
                    int paddingRight = wkaVar.h.getPaddingRight();
                    yja yjaVar3 = wkaVar.h;
                    int U = tlaVar.U(tlaVar.z0());
                    yjaVar3.l3 = U;
                    yjaVar2.setPadding(paddingLeft, V, paddingRight, U);
                    int paddingTop2 = paddingTop - wkaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        pm.K(wkaVar.h, new zia(wkaVar, paddingTop2, (byte) 2));
                    }
                }
                if (wkaVar != null && wkaVar.n != null) {
                    tlaVar.O1(wkaVar);
                }
            }
        }
        ml3 ml3Var = tlaVar.G0;
        if (ml3Var != null) {
            ml3Var.setTranslationY(tlaVar.B1);
        }
    }
}
