// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class np7 implements f38 {
    public final /* synthetic */ int a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ eq7 e;
    public final /* synthetic */ pq7 f;

    /* JADX WARN: Multi-variable type inference failed */
    public np7(pq7 pq7Var, int i, int i2, int i3, long j, eq7 eq7Var) {
        this.f = pq7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = eq7Var;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.H;
        eq7 eq7Var = this.e;
        int i4 = this.a;
        pq7 pq7Var = this.f;
        int i5 = j38.G;
        if (i != i5 || ((Integer) objArr[0]).intValue() != i4) {
            if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
                pq7Var.getNotificationCenter().n(this, i5);
                pq7Var.getNotificationCenter().n(this, i3);
                if (eq7Var != null) {
                    eq7Var.a();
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
            pq7Var.getNotificationCenter().n(this, i5);
            pq7Var.getNotificationCenter().n(this, i3);
            if (eq7Var != null) {
                eq7Var.f(booleanValue);
                return;
            }
            return;
        }
        int i6 = this.c;
        long j = this.d;
        if (i6 != 0) {
            pq7Var.l3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            pq7Var.l3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
    }
}
