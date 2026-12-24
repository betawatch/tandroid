// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class dib implements f38 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ i01[] b;

    public dib(boolean[] zArr, i01[] i01VarArr) {
        this.a = zArr;
        this.b = i01VarArr;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        i01 i01Var;
        if (i == j38.G3 && this.a[0] && (i01Var = this.b[0]) != null) {
            i01Var.dismiss();
        }
    }
}
