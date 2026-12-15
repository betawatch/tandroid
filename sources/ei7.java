// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ei7 implements kv7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ wi7 e;
    public final /* synthetic */ ij7 f;

    /* JADX WARN: Multi-variable type inference failed */
    public ei7(ij7 ij7Var, int i, int i2, int i3, long j, wi7 wi7Var) {
        this.f = ij7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = wi7Var;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ov7.H;
        wi7 wi7Var = this.e;
        int i4 = this.a;
        ij7 ij7Var = this.f;
        int i5 = ov7.G;
        if (i != i5 || ((Integer) objArr[0]).intValue() != i4) {
            if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
                ij7Var.getNotificationCenter().n(this, i5);
                ij7Var.getNotificationCenter().n(this, i3);
                if (wi7Var != null) {
                    wi7Var.a();
                    return;
                }
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[1]).intValue();
        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
        boolean booleanValue2 = ((Boolean) objArr[3]).booleanValue();
        int intValue2 = ((Integer) objArr[4]).intValue();
        byte b = this.b;
        if (intValue >= b / 2 || booleanValue2 || !booleanValue) {
            ij7Var.getNotificationCenter().n(this, i5);
            ij7Var.getNotificationCenter().n(this, i3);
            if (wi7Var != null) {
                wi7Var.m(booleanValue);
                return;
            }
            return;
        }
        int i6 = this.c;
        long j = this.d;
        if (i6 != 0) {
            ij7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            ij7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
    }
}
