// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jza extends zq {
    public final /* synthetic */ hza c;
    public final /* synthetic */ a2b d;

    public jza(a2b a2bVar, hza hzaVar) {
        this.d = a2bVar;
        this.c = hzaVar;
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
        hza hzaVar = this.c;
        int i2 = hzaVar.s.J;
        zo9 adapter = hzaVar.h.getAdapter();
        a2b a2bVar = this.d;
        u1b u1bVar = a2bVar.n;
        r0b r0bVar = a2bVar.H;
        if (adapter != u1bVar) {
            int C1 = a2bVar.C1(hzaVar.h.getAdapter());
            kza kzaVar = hzaVar.h;
            if (C1 == -1) {
                if (kzaVar.getAdapter() != r0bVar) {
                    i2 = hzaVar.s.J;
                } else if (hzaVar.h.getAdapter() == r0bVar && a2bVar.i1[5].a.isEmpty()) {
                    i2 = hzaVar.s.J;
                } else {
                    iza izaVar = hzaVar.s;
                    izaVar.z1();
                    i2 = izaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, hzaVar.s.J);
    }
}
