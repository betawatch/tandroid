// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c6b implements ut7 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ qy0[] b;

    public c6b(boolean[] zArr, qy0[] qy0VarArr) {
        this.a = zArr;
        this.b = qy0VarArr;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qy0 qy0Var;
        if (i == yt7.D3 && this.a[0] && (qy0Var = this.b[0]) != null) {
            qy0Var.dismiss();
        }
    }
}
