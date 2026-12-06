// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pg7 implements ut7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ fh7 e;
    public final /* synthetic */ qh7 f;

    /* JADX WARN: Multi-variable type inference failed */
    public pg7(qh7 qh7Var, int i, int i2, int i3, long j, fh7 fh7Var) {
        this.f = qh7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = fh7Var;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.H;
        fh7 fh7Var = this.e;
        int i4 = this.a;
        qh7 qh7Var = this.f;
        int i5 = yt7.G;
        if (i != i5 || ((Integer) objArr[0]).intValue() != i4) {
            if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
                qh7Var.getNotificationCenter().n(this, i5);
                qh7Var.getNotificationCenter().n(this, i3);
                if (fh7Var != null) {
                    fh7Var.a();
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
            qh7Var.getNotificationCenter().n(this, i5);
            qh7Var.getNotificationCenter().n(this, i3);
            if (fh7Var != null) {
                fh7Var.m(booleanValue);
                return;
            }
            return;
        }
        int i6 = this.c;
        long j = this.d;
        if (i6 != 0) {
            qh7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            qh7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
    }
}
