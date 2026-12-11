// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class goa extends xp {
    public final /* synthetic */ eoa c;
    public final /* synthetic */ era d;

    public goa(era eraVar, eoa eoaVar) {
        this.d = eraVar;
        this.c = eoaVar;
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
    @Override // xp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(int i) {
        era eraVar = this.d;
        int[] iArr = eraVar.p1;
        tpa tpaVar = eraVar.R;
        eoa eoaVar = this.c;
        int i2 = iArr[era.m0(eoaVar.F) ? 1 : 0];
        df9 adapter = eoaVar.h.getAdapter();
        jpa jpaVar = eraVar.K;
        if (adapter != jpaVar) {
            int C1 = eraVar.C1(eoaVar.h.getAdapter());
            hoa hoaVar = eoaVar.h;
            if (C1 == -1) {
                if (hoaVar.getAdapter() != tpaVar) {
                    i2 = eoaVar.x.J;
                } else if (eoaVar.h.getAdapter() == tpaVar && eraVar.w1[5].a.isEmpty()) {
                    i2 = eoaVar.x.J;
                } else {
                    foa foaVar = eoaVar.x;
                    foaVar.z1();
                    i2 = foaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, eoaVar.x.J);
    }
}
