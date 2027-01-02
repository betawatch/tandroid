// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pc7 implements fq7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ gd7 e;
    public final /* synthetic */ rd7 f;

    /* JADX WARN: Multi-variable type inference failed */
    public pc7(rd7 rd7Var, int i, int i2, int i3, long j, gd7 gd7Var) {
        this.f = rd7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = gd7Var;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.H;
        gd7 gd7Var = this.e;
        int i4 = this.a;
        rd7 rd7Var = this.f;
        int i5 = jq7.G;
        if (i != i5 || ((Integer) objArr[0]).intValue() != i4) {
            if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
                rd7Var.getNotificationCenter().n(this, i5);
                rd7Var.getNotificationCenter().n(this, i3);
                if (gd7Var != null) {
                    gd7Var.d();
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
            rd7Var.getNotificationCenter().n(this, i5);
            rd7Var.getNotificationCenter().n(this, i3);
            if (gd7Var != null) {
                gd7Var.w();
                return;
            }
            return;
        }
        int i6 = this.c;
        long j = this.d;
        if (i6 != 0) {
            rd7Var.k3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        } else {
            rd7Var.k3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
        }
    }
}
