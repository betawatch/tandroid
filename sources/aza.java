// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class aza extends xq {
    public final /* synthetic */ yya c;
    public final /* synthetic */ s1b d;

    public aza(s1b s1bVar, yya yyaVar) {
        this.d = s1bVar;
        this.c = yyaVar;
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
        yya yyaVar = this.c;
        int i2 = yyaVar.s.J;
        to9 adapter = yyaVar.h.getAdapter();
        s1b s1bVar = this.d;
        m1b m1bVar = s1bVar.n;
        j0b j0bVar = s1bVar.H;
        if (adapter != m1bVar) {
            int C1 = s1bVar.C1(yyaVar.h.getAdapter());
            bza bzaVar = yyaVar.h;
            if (C1 == -1) {
                if (bzaVar.getAdapter() != j0bVar) {
                    i2 = yyaVar.s.J;
                } else if (yyaVar.h.getAdapter() == j0bVar && s1bVar.i1[5].a.isEmpty()) {
                    i2 = yyaVar.s.J;
                } else {
                    zya zyaVar = yyaVar.s;
                    zyaVar.z1();
                    i2 = zyaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, yyaVar.s.J);
    }
}
