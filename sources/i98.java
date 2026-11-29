// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class i98 implements kp7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ rfc b;
    public final /* synthetic */ kp7[] c;

    public i98(int i, rfc rfcVar, kp7[] kp7VarArr) {
        this.a = i;
        this.b = rfcVar;
        this.c = kp7VarArr;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.s5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                rfc rfcVar = this.b;
                if (rfcVar != null) {
                    rfcVar.a(iArr);
                }
                op7.e().n(this.c[0], i3);
            }
        }
    }
}
