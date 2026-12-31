// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nt0 implements ss7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ ss7[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ jt0 d;

    public nt0(long j, ss7[] ss7VarArr, int i, jt0 jt0Var) {
        this.a = j;
        this.b = ss7VarArr;
        this.c = i;
        this.d = jt0Var;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bm6 bm6Var;
        int i3 = ws7.y0;
        if (i != i3 || (bm6Var = (bm6) objArr[0]) == null) {
            return;
        }
        long j = this.a;
        if (bm6Var.d(j)) {
            tcd tcdVar = (tcd) bm6Var.f(j);
            ss7[] ss7VarArr = this.b;
            if (ss7VarArr[0] != null) {
                ws7.f(this.c).n(ss7VarArr[0], i3);
                ss7VarArr[0] = null;
            }
            if (!(tcdVar instanceof edd)) {
                tcdVar = null;
            }
            this.d.a(tcdVar);
        }
    }
}
