// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class sra extends yp {
    public final /* synthetic */ qra c;
    public final /* synthetic */ kua d;

    public sra(kua kuaVar, qra qraVar) {
        this.d = kuaVar;
        this.c = qraVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r3.getAdapter().d(r9) != 2) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x001a, code lost:
    
        if (r3.d(r9) == 2) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0036, code lost:
    
        r1 = 1;
     */
    @Override // yp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(int i) {
        qra qraVar = this.c;
        int i2 = qraVar.s.J;
        gi9 adapter = qraVar.h.getAdapter();
        kua kuaVar = this.d;
        eua euaVar = kuaVar.n;
        bta btaVar = kuaVar.E;
        if (adapter != euaVar) {
            int C1 = kuaVar.C1(qraVar.h.getAdapter());
            tra traVar = qraVar.h;
            if (C1 == -1) {
                if (traVar.getAdapter() != btaVar) {
                    i2 = qraVar.s.J;
                } else if (qraVar.h.getAdapter() == btaVar && kuaVar.f1[5].a.isEmpty()) {
                    i2 = qraVar.s.J;
                } else {
                    rra rraVar = qraVar.s;
                    rraVar.z1();
                    i2 = rraVar.R.get(i);
                }
            }
        }
        return Math.min(i2, qraVar.s.J);
    }
}
