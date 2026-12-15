// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class mf8 implements kv7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ qmc b;
    public final /* synthetic */ kv7[] c;

    public mf8(int i, qmc qmcVar, kv7[] kv7VarArr) {
        this.a = i;
        this.b = qmcVar;
        this.c = kv7VarArr;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ov7.u5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                qmc qmcVar = this.b;
                if (qmcVar != null) {
                    qmcVar.a(iArr);
                }
                ov7.e().n(this.c[0], i3);
            }
        }
    }
}
