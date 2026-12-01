// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class o3b implements kr7 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ yx0[] b;

    public o3b(boolean[] zArr, yx0[] yx0VarArr) {
        this.a = zArr;
        this.b = yx0VarArr;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yx0 yx0Var;
        if (i == or7.B3 && this.a[0] && (yx0Var = this.b[0]) != null) {
            yx0Var.dismiss();
        }
    }
}
