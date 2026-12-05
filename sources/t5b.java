// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class t5b implements nt7 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ ly0[] b;

    public t5b(boolean[] zArr, ly0[] ly0VarArr) {
        this.a = zArr;
        this.b = ly0VarArr;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ly0 ly0Var;
        if (i == rt7.D3 && this.a[0] && (ly0Var = this.b[0]) != null) {
            ly0Var.dismiss();
        }
    }
}
