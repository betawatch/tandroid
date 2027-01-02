// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kt0 implements fq7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ fq7[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ gt0 d;

    public kt0(long j, fq7[] fq7VarArr, int i, gt0 gt0Var) {
        this.a = j;
        this.b = fq7VarArr;
        this.c = i;
        this.d = gt0Var;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xj6 xj6Var;
        int i3 = jq7.y0;
        if (i != i3 || (xj6Var = (xj6) objArr[0]) == null) {
            return;
        }
        long j = this.a;
        if (xj6Var.d(j)) {
            xcd xcdVar = (xcd) xj6Var.f(j);
            fq7[] fq7VarArr = this.b;
            if (fq7VarArr[0] != null) {
                jq7.f(this.c).n(fq7VarArr[0], i3);
                fq7VarArr[0] = null;
            }
            if (!(xcdVar instanceof hdd)) {
                xcdVar = null;
            }
            this.d.a(xcdVar);
        }
    }
}
