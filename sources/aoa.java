// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class aoa extends ue9 {
    public final /* synthetic */ qna a;
    public final /* synthetic */ rna b;
    public final /* synthetic */ oqa c;

    public aoa(oqa oqaVar, qna qnaVar, rna rnaVar) {
        this.c = oqaVar;
        this.a = qnaVar;
        this.b = rnaVar;
    }

    @Override // ue9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.e1 = i != 0;
    }

    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        oqa oqaVar = this.c;
        dqa[] dqaVarArr = oqaVar.w1;
        rna rnaVar = this.b;
        qna qnaVar = this.a;
        oqaVar.A(qnaVar, (ce9) recyclerView, rnaVar);
        if (i2 != 0 && ((i4 = oqaVar.n0[0].F) == 0 || i4 == 5)) {
            dqaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = qnaVar.F) == 0 || oqa.m0(i3))) {
            oqa.q1(qnaVar, dqaVarArr, true);
        }
        qnaVar.h.Q0(true);
        if (qnaVar.G != null) {
            qnaVar.invalidate();
        }
    }
}
