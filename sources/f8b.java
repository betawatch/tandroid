// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class f8b implements kv7 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ vy0[] b;

    public f8b(boolean[] zArr, vy0[] vy0VarArr) {
        this.a = zArr;
        this.b = vy0VarArr;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vy0 vy0Var;
        if (i == ov7.D3 && this.a[0] && (vy0Var = this.b[0]) != null) {
            vy0Var.dismiss();
        }
    }
}
