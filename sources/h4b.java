// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class h4b implements as7 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ ly0[] b;

    public h4b(boolean[] zArr, ly0[] ly0VarArr) {
        this.a = zArr;
        this.b = ly0VarArr;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ly0 ly0Var;
        if (i == es7.B3 && this.a[0] && (ly0Var = this.b[0]) != null) {
            ly0Var.dismiss();
        }
    }
}
