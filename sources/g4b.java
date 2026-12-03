// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class g4b implements zr7 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ ky0[] b;

    public g4b(boolean[] zArr, ky0[] ky0VarArr) {
        this.a = zArr;
        this.b = ky0VarArr;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ky0 ky0Var;
        if (i == ds7.B3 && this.a[0] && (ky0Var = this.b[0]) != null) {
            ky0Var.dismiss();
        }
    }
}
