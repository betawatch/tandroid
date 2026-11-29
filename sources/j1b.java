// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class j1b implements kp7 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ my0[] b;

    public j1b(boolean[] zArr, my0[] my0VarArr) {
        this.a = zArr;
        this.b = my0VarArr;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        my0 my0Var;
        if (i == op7.B3 && this.a[0] && (my0Var = this.b[0]) != null) {
            my0Var.dismiss();
        }
    }
}
