// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class spa extends yp {
    public final /* synthetic */ qpa c;
    public final /* synthetic */ qsa d;

    public spa(qsa qsaVar, qpa qpaVar) {
        this.d = qsaVar;
        this.c = qpaVar;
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
    @Override // yp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(int i) {
        qsa qsaVar = this.d;
        int[] iArr = qsaVar.p1;
        fra fraVar = qsaVar.R;
        qpa qpaVar = this.c;
        int i2 = iArr[qsa.m0(qpaVar.F) ? 1 : 0];
        ig9 adapter = qpaVar.h.getAdapter();
        vqa vqaVar = qsaVar.K;
        if (adapter != vqaVar) {
            int C1 = qsaVar.C1(qpaVar.h.getAdapter());
            tpa tpaVar = qpaVar.h;
            if (C1 == -1) {
                if (tpaVar.getAdapter() != fraVar) {
                    i2 = qpaVar.x.J;
                } else if (qpaVar.h.getAdapter() == fraVar && qsaVar.w1[5].a.isEmpty()) {
                    i2 = qpaVar.x.J;
                } else {
                    rpa rpaVar = qpaVar.x;
                    rpaVar.z1();
                    i2 = rpaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, qpaVar.x.J);
    }
}
