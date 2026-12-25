// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gya extends yb9 {
    public final /* synthetic */ a1b y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gya(a1b a1bVar, Context context, job jobVar, fya fyaVar, z6c z6cVar) {
        super(context, jobVar, fyaVar, z6cVar);
        this.y = a1bVar;
    }

    @Override // yb9
    public final void c() {
        kya kyaVar;
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.w;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
        invalidate();
        a1b a1bVar = this.y;
        wza[] wzaVarArr = a1bVar.b0;
        if (wzaVarArr != null) {
            for (wza wzaVar : wzaVarArr) {
                if (wzaVar != null && (kyaVar = wzaVar.h) != null) {
                    int paddingTop = kyaVar.getPaddingTop();
                    kya kyaVar2 = wzaVar.h;
                    int paddingLeft = kyaVar2.getPaddingLeft();
                    int U = a1bVar.U(wzaVar.y);
                    int paddingRight = wzaVar.h.getPaddingRight();
                    kya kyaVar3 = wzaVar.h;
                    int T = a1bVar.T(a1bVar.y0());
                    kyaVar3.l3 = T;
                    kyaVar2.setPadding(paddingLeft, U, paddingRight, T);
                    int paddingTop2 = paddingTop - wzaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        cn.K(wzaVar.h, new jxa(wzaVar, paddingTop2, (byte) 2));
                    }
                }
                if (wzaVar != null && wzaVar.n != null) {
                    a1bVar.N1(wzaVar);
                }
            }
        }
        hq3 hq3Var = a1bVar.G0;
        if (hq3Var != null) {
            hq3Var.setTranslationY(a1bVar.B1);
        }
    }
}
