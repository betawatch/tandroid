// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class pf8 implements nv7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ xmc b;
    public final /* synthetic */ nv7[] c;

    public pf8(int i, xmc xmcVar, nv7[] nv7VarArr) {
        this.a = i;
        this.b = xmcVar;
        this.c = nv7VarArr;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.u5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                xmc xmcVar = this.b;
                if (xmcVar != null) {
                    xmcVar.a(iArr);
                }
                rv7.e().n(this.c[0], i3);
            }
        }
    }
}
