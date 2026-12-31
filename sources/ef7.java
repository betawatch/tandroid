// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ef7 implements ss7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ vf7 e;
    public final /* synthetic */ gg7 f;

    /* JADX WARN: Multi-variable type inference failed */
    public ef7(gg7 gg7Var, int i, int i2, int i3, long j, vf7 vf7Var) {
        this.f = gg7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = vf7Var;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.H;
        vf7 vf7Var = this.e;
        int i4 = this.a;
        gg7 gg7Var = this.f;
        int i5 = ws7.G;
        if (i != i5 || ((Integer) objArr[0]).intValue() != i4) {
            if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
                gg7Var.getNotificationCenter().n(this, i5);
                gg7Var.getNotificationCenter().n(this, i3);
                if (vf7Var != null) {
                    vf7Var.a();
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
            gg7Var.getNotificationCenter().n(this, i5);
            gg7Var.getNotificationCenter().n(this, i3);
            if (vf7Var != null) {
                vf7Var.h();
                return;
            }
            return;
        }
        int i6 = this.c;
        long j = this.d;
        if (i6 != 0) {
            gg7Var.k3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            gg7Var.k3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
    }
}
