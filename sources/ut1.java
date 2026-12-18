// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ut1 extends f87 {
    public final /* synthetic */ zw1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut1(zw1 zw1Var, xs1 xs1Var, at1 at1Var) {
        super(xs1Var, at1Var);
        this.l = zw1Var;
    }

    @Override // f87
    public final void e(int i) {
        if (this.l.wb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
