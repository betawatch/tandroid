// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bd7 implements ap7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ rd7 e;
    public final /* synthetic */ ce7 f;

    /* JADX WARN: Multi-variable type inference failed */
    public bd7(ce7 ce7Var, int i, int i2, int i3, long j, rd7 rd7Var) {
        this.f = ce7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = rd7Var;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.H;
        rd7 rd7Var = this.e;
        int i4 = this.a;
        ce7 ce7Var = this.f;
        int i5 = ep7.G;
        if (i != i5 || ((Integer) objArr[0]).intValue() != i4) {
            if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
                ce7Var.getNotificationCenter().n(this, i5);
                ce7Var.getNotificationCenter().n(this, i3);
                if (rd7Var != null) {
                    rd7Var.a();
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
            ce7Var.getNotificationCenter().n(this, i5);
            ce7Var.getNotificationCenter().n(this, i3);
            if (rd7Var != null) {
                rd7Var.l(booleanValue);
                return;
            }
            return;
        }
        int i6 = this.c;
        long j = this.d;
        if (i6 != 0) {
            ce7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            ce7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
    }
}
