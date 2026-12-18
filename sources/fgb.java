// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fgb implements r18 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ jz0[] b;

    public fgb(boolean[] zArr, jz0[] jz0VarArr) {
        this.a = zArr;
        this.b = jz0VarArr;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jz0 jz0Var;
        if (i == v18.D3 && this.a[0] && (jz0Var = this.b[0]) != null) {
            jz0Var.dismiss();
        }
    }
}
