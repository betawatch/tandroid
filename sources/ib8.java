// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ib8 implements jr7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ shc b;
    public final /* synthetic */ jr7[] c;

    public ib8(int i, shc shcVar, jr7[] jr7VarArr) {
        this.a = i;
        this.b = shcVar;
        this.c = jr7VarArr;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.s5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                shc shcVar = this.b;
                if (shcVar != null) {
                    shcVar.a(iArr);
                }
                nr7.e().n(this.c[0], i3);
            }
        }
    }
}
