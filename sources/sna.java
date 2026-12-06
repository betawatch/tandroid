// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sna extends qp {
    public final /* synthetic */ qna c;
    public final /* synthetic */ oqa d;

    public sna(oqa oqaVar, qna qnaVar) {
        this.d = oqaVar;
        this.c = qnaVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        if (r4.getAdapter().d(r9) != 2) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0020, code lost:
    
        if (r4.d(r9) == 2) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x003c, code lost:
    
        r1 = 1;
     */
    @Override // qp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(int i) {
        oqa oqaVar = this.d;
        int[] iArr = oqaVar.p1;
        epa epaVar = oqaVar.R;
        qna qnaVar = this.c;
        int i2 = iArr[oqa.m0(qnaVar.F) ? 1 : 0];
        ie9 adapter = qnaVar.h.getAdapter();
        voa voaVar = oqaVar.K;
        if (adapter != voaVar) {
            int C1 = oqaVar.C1(qnaVar.h.getAdapter());
            tna tnaVar = qnaVar.h;
            if (C1 == -1) {
                if (tnaVar.getAdapter() != epaVar) {
                    i2 = qnaVar.x.J;
                } else if (qnaVar.h.getAdapter() == epaVar && oqaVar.w1[5].a.isEmpty()) {
                    i2 = qnaVar.x.J;
                } else {
                    rna rnaVar = qnaVar.x;
                    rnaVar.z1();
                    i2 = rnaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, qnaVar.x.J);
    }
}
