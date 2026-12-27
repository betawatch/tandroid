// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bya extends xq {
    public final /* synthetic */ zxa c;
    public final /* synthetic */ t0b d;

    public bya(t0b t0bVar, zxa zxaVar) {
        this.d = t0bVar;
        this.c = zxaVar;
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
    @Override // xq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(int i) {
        zxa zxaVar = this.c;
        int i2 = zxaVar.s.J;
        un9 adapter = zxaVar.h.getAdapter();
        t0b t0bVar = this.d;
        n0b n0bVar = t0bVar.n;
        kza kzaVar = t0bVar.H;
        if (adapter != n0bVar) {
            int C1 = t0bVar.C1(zxaVar.h.getAdapter());
            cya cyaVar = zxaVar.h;
            if (C1 == -1) {
                if (cyaVar.getAdapter() != kzaVar) {
                    i2 = zxaVar.s.J;
                } else if (zxaVar.h.getAdapter() == kzaVar && t0bVar.i1[5].a.isEmpty()) {
                    i2 = zxaVar.s.J;
                } else {
                    aya ayaVar = zxaVar.s;
                    ayaVar.z1();
                    i2 = ayaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, zxaVar.s.J);
    }
}
