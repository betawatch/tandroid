// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class pra extends h69 {
    public final /* synthetic */ kua y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pra(kua kuaVar, Context context, nhb nhbVar, ora oraVar, k0c k0cVar) {
        super(context, nhbVar, oraVar, k0cVar);
        this.y = kuaVar;
    }

    @Override // h69
    public final void c() {
        tra traVar;
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.w;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
        invalidate();
        kua kuaVar = this.y;
        gta[] gtaVarArr = kuaVar.V;
        if (gtaVarArr != null) {
            for (gta gtaVar : gtaVarArr) {
                if (gtaVar != null && (traVar = gtaVar.h) != null) {
                    int paddingTop = traVar.getPaddingTop();
                    tra traVar2 = gtaVar.h;
                    int paddingLeft = traVar2.getPaddingLeft();
                    int U = kuaVar.U(gtaVar.y);
                    int paddingRight = gtaVar.h.getPaddingRight();
                    tra traVar3 = gtaVar.h;
                    int T = kuaVar.T(kuaVar.y0());
                    traVar3.i3 = T;
                    traVar2.setPadding(paddingLeft, U, paddingRight, T);
                    int paddingTop2 = paddingTop - gtaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        bm.K(gtaVar.h, new tqa(gtaVar, paddingTop2, (byte) 2));
                    }
                }
                if (gtaVar != null && gtaVar.n != null) {
                    kuaVar.N1(gtaVar);
                }
            }
        }
        rm3 rm3Var = kuaVar.D0;
        if (rm3Var != null) {
            rm3Var.setTranslationY(kuaVar.y1);
        }
    }
}
