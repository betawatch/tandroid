// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gna extends lp {
    public final /* synthetic */ ena c;
    public final /* synthetic */ bqa d;

    public gna(bqa bqaVar, ena enaVar) {
        this.d = bqaVar;
        this.c = enaVar;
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
    @Override // lp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(int i) {
        bqa bqaVar = this.d;
        int[] iArr = bqaVar.p1;
        soa soaVar = bqaVar.R;
        ena enaVar = this.c;
        int i2 = iArr[bqa.m0(enaVar.F) ? 1 : 0];
        yd9 adapter = enaVar.h.getAdapter();
        joa joaVar = bqaVar.K;
        if (adapter != joaVar) {
            int C1 = bqaVar.C1(enaVar.h.getAdapter());
            hna hnaVar = enaVar.h;
            if (C1 == -1) {
                if (hnaVar.getAdapter() != soaVar) {
                    i2 = enaVar.x.J;
                } else if (enaVar.h.getAdapter() == soaVar && bqaVar.w1[5].a.isEmpty()) {
                    i2 = enaVar.x.J;
                } else {
                    fna fnaVar = enaVar.x;
                    fnaVar.z1();
                    i2 = fnaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, enaVar.x.J);
    }
}
