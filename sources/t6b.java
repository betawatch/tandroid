// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class t6b implements nu7 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ vy0[] b;

    public t6b(boolean[] zArr, vy0[] vy0VarArr) {
        this.a = zArr;
        this.b = vy0VarArr;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vy0 vy0Var;
        if (i == ru7.D3 && this.a[0] && (vy0Var = this.b[0]) != null) {
            vy0Var.dismiss();
        }
    }
}
