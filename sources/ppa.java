// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ppa extends yp {
    public final /* synthetic */ npa c;
    public final /* synthetic */ nsa d;

    public ppa(nsa nsaVar, npa npaVar) {
        this.d = nsaVar;
        this.c = npaVar;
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
        nsa nsaVar = this.d;
        int[] iArr = nsaVar.p1;
        bra braVar = nsaVar.R;
        npa npaVar = this.c;
        int i2 = iArr[nsa.m0(npaVar.F) ? 1 : 0];
        fg9 adapter = npaVar.h.getAdapter();
        sqa sqaVar = nsaVar.K;
        if (adapter != sqaVar) {
            int C1 = nsaVar.C1(npaVar.h.getAdapter());
            qpa qpaVar = npaVar.h;
            if (C1 == -1) {
                if (qpaVar.getAdapter() != braVar) {
                    i2 = npaVar.x.J;
                } else if (npaVar.h.getAdapter() == braVar && nsaVar.w1[5].a.isEmpty()) {
                    i2 = npaVar.x.J;
                } else {
                    opa opaVar = npaVar.x;
                    opaVar.z1();
                    i2 = opaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, npaVar.x.J);
    }
}
