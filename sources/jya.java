// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jya extends zq {
    public final /* synthetic */ hya c;
    public final /* synthetic */ a1b d;

    public jya(a1b a1bVar, hya hyaVar) {
        this.d = a1bVar;
        this.c = hyaVar;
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
    @Override // zq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(int i) {
        hya hyaVar = this.c;
        int i2 = hyaVar.s.J;
        zn9 adapter = hyaVar.h.getAdapter();
        a1b a1bVar = this.d;
        u0b u0bVar = a1bVar.n;
        rza rzaVar = a1bVar.H;
        if (adapter != u0bVar) {
            int C1 = a1bVar.C1(hyaVar.h.getAdapter());
            kya kyaVar = hyaVar.h;
            if (C1 == -1) {
                if (kyaVar.getAdapter() != rzaVar) {
                    i2 = hyaVar.s.J;
                } else if (hyaVar.h.getAdapter() == rzaVar && a1bVar.i1[5].a.isEmpty()) {
                    i2 = hyaVar.s.J;
                } else {
                    iya iyaVar = hyaVar.s;
                    iyaVar.z1();
                    i2 = iyaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, hyaVar.s.J);
    }
}
