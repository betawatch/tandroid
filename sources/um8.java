// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class um8 implements r28 {
    public final /* synthetic */ int a;
    public final /* synthetic */ cxc b;
    public final /* synthetic */ r28[] c;

    public um8(int i, cxc cxcVar, r28[] r28VarArr) {
        this.a = i;
        this.b = cxcVar;
        this.c = r28VarArr;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.y5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                cxc cxcVar = this.b;
                if (cxcVar != null) {
                    cxcVar.a(iArr);
                }
                v28.e().n(this.c[0], i3);
            }
        }
    }
}
