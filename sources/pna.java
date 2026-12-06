// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pna extends g29 {
    public final /* synthetic */ oqa y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pna(oqa oqaVar, Context context, kdb kdbVar, ona onaVar, nvb nvbVar) {
        super(context, kdbVar, onaVar, nvbVar);
        this.y = oqaVar;
    }

    @Override // g29
    public final void c() {
        tna tnaVar;
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.w;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
        invalidate();
        oqa oqaVar = this.y;
        jpa[] jpaVarArr = oqaVar.n0;
        if (jpaVarArr != null) {
            for (jpa jpaVar : jpaVarArr) {
                if (jpaVar != null && (tnaVar = jpaVar.h) != null) {
                    int paddingTop = tnaVar.getPaddingTop();
                    tna tnaVar2 = jpaVar.h;
                    int paddingLeft = tnaVar2.getPaddingLeft();
                    int V = oqaVar.V(jpaVar.F);
                    int paddingRight = jpaVar.h.getPaddingRight();
                    tna tnaVar3 = jpaVar.h;
                    int U = oqaVar.U(oqaVar.w0());
                    tnaVar3.j3 = U;
                    tnaVar2.setPadding(paddingLeft, V, paddingRight, U);
                    int paddingTop2 = paddingTop - jpaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        ul.K(jpaVar.h, new rma(jpaVar, paddingTop2, (byte) 2));
                    }
                }
                if (jpaVar != null && jpaVar.s != null) {
                    oqaVar.N1(jpaVar);
                }
            }
        }
        am3 am3Var = oqaVar.S0;
        if (am3Var != null) {
            am3Var.setTranslationY(oqaVar.Q1);
        }
    }
}
