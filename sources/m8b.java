// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class m8b implements qv7 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ vy0[] b;

    public m8b(boolean[] zArr, vy0[] vy0VarArr) {
        this.a = zArr;
        this.b = vy0VarArr;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vy0 vy0Var;
        if (i == uv7.D3 && this.a[0] && (vy0Var = this.b[0]) != null) {
            vy0Var.dismiss();
        }
    }
}
