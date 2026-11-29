// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dja extends yp {
    public final /* synthetic */ bja c;
    public final /* synthetic */ zla d;

    public dja(zla zlaVar, bja bjaVar) {
        this.d = zlaVar;
        this.c = bjaVar;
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
        zla zlaVar = this.d;
        int[] iArr = zlaVar.p1;
        pka pkaVar = zlaVar.R;
        bja bjaVar = this.c;
        int i2 = iArr[zla.j0(bjaVar.F) ? 1 : 0];
        aa9 adapter = bjaVar.h.getAdapter();
        gka gkaVar = zlaVar.K;
        if (adapter != gkaVar) {
            int x1 = zlaVar.x1(bjaVar.h.getAdapter());
            eja ejaVar = bjaVar.h;
            if (x1 == -1) {
                if (ejaVar.getAdapter() != pkaVar) {
                    i2 = bjaVar.x.J;
                } else if (bjaVar.h.getAdapter() == pkaVar && zlaVar.w1[5].a.isEmpty()) {
                    i2 = bjaVar.x.J;
                } else {
                    cja cjaVar = bjaVar.x;
                    cjaVar.z1();
                    i2 = cjaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, bjaVar.x.J);
    }
}
