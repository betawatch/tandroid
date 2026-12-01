// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ila extends xo {
    public final /* synthetic */ gla c;
    public final /* synthetic */ eoa d;

    public ila(eoa eoaVar, gla glaVar) {
        this.d = eoaVar;
        this.c = glaVar;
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
    @Override // xo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(int i) {
        eoa eoaVar = this.d;
        int[] iArr = eoaVar.p1;
        uma umaVar = eoaVar.R;
        gla glaVar = this.c;
        int i2 = iArr[eoa.j0(glaVar.F) ? 1 : 0];
        bc9 adapter = glaVar.h.getAdapter();
        lma lmaVar = eoaVar.K;
        if (adapter != lmaVar) {
            int x1 = eoaVar.x1(glaVar.h.getAdapter());
            jla jlaVar = glaVar.h;
            if (x1 == -1) {
                if (jlaVar.getAdapter() != umaVar) {
                    i2 = glaVar.x.J;
                } else if (glaVar.h.getAdapter() == umaVar && eoaVar.w1[5].a.isEmpty()) {
                    i2 = glaVar.x.J;
                } else {
                    hla hlaVar = glaVar.x;
                    hlaVar.z1();
                    i2 = hlaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, glaVar.x.J);
    }
}
