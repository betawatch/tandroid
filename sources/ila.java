// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ila extends xo {
    public final /* synthetic */ gla c;
    public final /* synthetic */ foa d;

    public ila(foa foaVar, gla glaVar) {
        this.d = foaVar;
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
        foa foaVar = this.d;
        int[] iArr = foaVar.p1;
        uma umaVar = foaVar.R;
        gla glaVar = this.c;
        int i2 = iArr[foa.j0(glaVar.F) ? 1 : 0];
        cc9 adapter = glaVar.h.getAdapter();
        lma lmaVar = foaVar.K;
        if (adapter != lmaVar) {
            int x1 = foaVar.x1(glaVar.h.getAdapter());
            jla jlaVar = glaVar.h;
            if (x1 == -1) {
                if (jlaVar.getAdapter() != umaVar) {
                    i2 = glaVar.x.J;
                } else if (glaVar.h.getAdapter() == umaVar && foaVar.w1[5].a.isEmpty()) {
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
