// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sxa extends zp {
    public final /* synthetic */ qxa c;
    public final /* synthetic */ m0b d;

    public sxa(m0b m0bVar, qxa qxaVar) {
        this.d = m0bVar;
        this.c = qxaVar;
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
    @Override // zp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(int i) {
        qxa qxaVar = this.c;
        int i2 = qxaVar.s.J;
        gn9 adapter = qxaVar.h.getAdapter();
        m0b m0bVar = this.d;
        g0b g0bVar = m0bVar.n;
        bza bzaVar = m0bVar.H;
        if (adapter != g0bVar) {
            int B1 = m0bVar.B1(qxaVar.h.getAdapter());
            txa txaVar = qxaVar.h;
            if (B1 == -1) {
                if (txaVar.getAdapter() != bzaVar) {
                    i2 = qxaVar.s.J;
                } else if (qxaVar.h.getAdapter() == bzaVar && m0bVar.g1[5].a.isEmpty()) {
                    i2 = qxaVar.s.J;
                } else {
                    rxa rxaVar = qxaVar.s;
                    rxaVar.z1();
                    i2 = rxaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, qxaVar.s.J);
    }
}
