// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jg7 implements nt7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ zg7 e;
    public final /* synthetic */ kh7 f;

    /* JADX WARN: Multi-variable type inference failed */
    public jg7(kh7 kh7Var, int i, int i2, int i3, long j, zg7 zg7Var) {
        this.f = kh7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = zg7Var;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.H;
        zg7 zg7Var = this.e;
        int i4 = this.a;
        kh7 kh7Var = this.f;
        int i5 = rt7.G;
        if (i != i5 || ((Integer) objArr[0]).intValue() != i4) {
            if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
                kh7Var.getNotificationCenter().n(this, i5);
                kh7Var.getNotificationCenter().n(this, i3);
                if (zg7Var != null) {
                    zg7Var.a();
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
            kh7Var.getNotificationCenter().n(this, i5);
            kh7Var.getNotificationCenter().n(this, i3);
            if (zg7Var != null) {
                zg7Var.l(booleanValue);
                return;
            }
            return;
        }
        int i6 = this.c;
        long j = this.d;
        if (i6 != 0) {
            kh7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            kh7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
    }
}
