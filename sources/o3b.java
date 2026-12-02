// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
