// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class h4b implements as7 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ ky0[] b;

    public h4b(boolean[] zArr, ky0[] ky0VarArr) {
        this.a = zArr;
        this.b = ky0VarArr;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ky0 ky0Var;
        if (i == es7.B3 && this.a[0] && (ky0Var = this.b[0]) != null) {
            ky0Var.dismiss();
        }
    }
}
