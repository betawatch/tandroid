// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ap7 implements r28 {
    public final /* synthetic */ int a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ rp7 e;
    public final /* synthetic */ cq7 f;

    /* JADX WARN: Multi-variable type inference failed */
    public ap7(cq7 cq7Var, int i, int i2, int i3, long j, rp7 rp7Var) {
        this.f = cq7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = rp7Var;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.H;
        rp7 rp7Var = this.e;
        int i4 = this.a;
        cq7 cq7Var = this.f;
        int i5 = v28.G;
        if (i != i5 || ((Integer) objArr[0]).intValue() != i4) {
            if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
                cq7Var.getNotificationCenter().n(this, i5);
                cq7Var.getNotificationCenter().n(this, i3);
                if (rp7Var != null) {
                    rp7Var.a();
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
            cq7Var.getNotificationCenter().n(this, i5);
            cq7Var.getNotificationCenter().n(this, i3);
            if (rp7Var != null) {
                rp7Var.f(booleanValue);
                return;
            }
            return;
        }
        int i6 = this.c;
        long j = this.d;
        if (i6 != 0) {
            cq7Var.m3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            cq7Var.m3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
    }
}
