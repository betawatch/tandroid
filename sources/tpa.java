// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tpa extends yp {
    public final /* synthetic */ rpa c;
    public final /* synthetic */ rsa d;

    public tpa(rsa rsaVar, rpa rpaVar) {
        this.d = rsaVar;
        this.c = rpaVar;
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
        rsa rsaVar = this.d;
        int[] iArr = rsaVar.p1;
        gra graVar = rsaVar.R;
        rpa rpaVar = this.c;
        int i2 = iArr[rsa.m0(rpaVar.F) ? 1 : 0];
        jg9 adapter = rpaVar.h.getAdapter();
        wqa wqaVar = rsaVar.K;
        if (adapter != wqaVar) {
            int C1 = rsaVar.C1(rpaVar.h.getAdapter());
            upa upaVar = rpaVar.h;
            if (C1 == -1) {
                if (upaVar.getAdapter() != graVar) {
                    i2 = rpaVar.x.J;
                } else if (rpaVar.h.getAdapter() == graVar && rsaVar.w1[5].a.isEmpty()) {
                    i2 = rpaVar.x.J;
                } else {
                    spa spaVar = rpaVar.x;
                    spaVar.z1();
                    i2 = spaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, rpaVar.x.J);
    }
}
