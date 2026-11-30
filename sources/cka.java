// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cka extends yo {
    public final /* synthetic */ aka c;
    public final /* synthetic */ yma d;

    public cka(yma ymaVar, aka akaVar) {
        this.d = ymaVar;
        this.c = akaVar;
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
    @Override // yo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(int i) {
        yma ymaVar = this.d;
        int[] iArr = ymaVar.p1;
        ola olaVar = ymaVar.R;
        aka akaVar = this.c;
        int i2 = iArr[yma.j0(akaVar.F) ? 1 : 0];
        xa9 adapter = akaVar.h.getAdapter();
        fla flaVar = ymaVar.K;
        if (adapter != flaVar) {
            int x1 = ymaVar.x1(akaVar.h.getAdapter());
            dka dkaVar = akaVar.h;
            if (x1 == -1) {
                if (dkaVar.getAdapter() != olaVar) {
                    i2 = akaVar.x.J;
                } else if (akaVar.h.getAdapter() == olaVar && ymaVar.w1[5].a.isEmpty()) {
                    i2 = akaVar.x.J;
                } else {
                    bka bkaVar = akaVar.x;
                    bkaVar.z1();
                    i2 = bkaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, akaVar.x.J);
    }
}
