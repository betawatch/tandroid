// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class hd8 implements nt7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ fkc b;
    public final /* synthetic */ nt7[] c;

    public hd8(int i, fkc fkcVar, nt7[] nt7VarArr) {
        this.a = i;
        this.b = fkcVar;
        this.c = nt7VarArr;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.u5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                fkc fkcVar = this.b;
                if (fkcVar != null) {
                    fkcVar.a(iArr);
                }
                rt7.e().n(this.c[0], i3);
            }
        }
    }
}
