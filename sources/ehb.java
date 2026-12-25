// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ehb implements r28 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ h01[] b;

    public ehb(boolean[] zArr, h01[] h01VarArr) {
        this.a = zArr;
        this.b = h01VarArr;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        h01 h01Var;
        if (i == v28.G3 && this.a[0] && (h01Var = this.b[0]) != null) {
            h01Var.dismiss();
        }
    }
}
