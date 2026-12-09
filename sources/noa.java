// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class noa extends xp {
    public final /* synthetic */ loa c;
    public final /* synthetic */ kra d;

    public noa(kra kraVar, loa loaVar) {
        this.d = kraVar;
        this.c = loaVar;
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
        kra kraVar = this.d;
        int[] iArr = kraVar.p1;
        zpa zpaVar = kraVar.R;
        loa loaVar = this.c;
        int i2 = iArr[kra.m0(loaVar.F) ? 1 : 0];
        mf9 adapter = loaVar.h.getAdapter();
        qpa qpaVar = kraVar.K;
        if (adapter != qpaVar) {
            int C1 = kraVar.C1(loaVar.h.getAdapter());
            ooa ooaVar = loaVar.h;
            if (C1 == -1) {
                if (ooaVar.getAdapter() != zpaVar) {
                    i2 = loaVar.x.J;
                } else if (loaVar.h.getAdapter() == zpaVar && kraVar.w1[5].a.isEmpty()) {
                    i2 = loaVar.x.J;
                } else {
                    moa moaVar = loaVar.x;
                    moaVar.z1();
                    i2 = moaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, loaVar.x.J);
    }
}
