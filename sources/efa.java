// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class efa extends ax8 {
    public final /* synthetic */ yga y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public efa(yga ygaVar, Context context, c3b c3bVar, f8a f8aVar, ave aveVar) {
        super(context, c3bVar, f8aVar, aveVar);
        this.y = ygaVar;
    }

    @Override // ax8
    public final void c() {
        ifa ifaVar;
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.w;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
        invalidate();
        yga ygaVar = this.y;
        ega[] egaVarArr = ygaVar.b0;
        if (egaVarArr != null) {
            for (ega egaVar : egaVarArr) {
                if (egaVar != null && (ifaVar = egaVar.h) != null) {
                    int paddingTop = ifaVar.getPaddingTop();
                    ifa ifaVar2 = egaVar.h;
                    int paddingLeft = ifaVar2.getPaddingLeft();
                    int V = ygaVar.V(egaVar.y);
                    int paddingRight = egaVar.h.getPaddingRight();
                    ifa ifaVar3 = egaVar.h;
                    int U = ygaVar.U(ygaVar.z0());
                    ifaVar3.l3 = U;
                    ifaVar2.setPadding(paddingLeft, V, paddingRight, U);
                    int paddingTop2 = paddingTop - egaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        pm.K(egaVar.h, new jea(egaVar, paddingTop2, (byte) 2));
                    }
                }
                if (egaVar != null && egaVar.n != null) {
                    ygaVar.O1(egaVar);
                }
            }
        }
        gk3 gk3Var = ygaVar.G0;
        if (gk3Var != null) {
            gk3Var.setTranslationY(ygaVar.B1);
        }
    }
}
