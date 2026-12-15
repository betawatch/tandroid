// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class j47 implements t47 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u47 b;
    public final /* synthetic */ int c;

    public /* synthetic */ j47(u47 u47Var, int i, byte b) {
        this.a = b;
        this.b = u47Var;
        this.c = i;
    }

    @Override // t47
    public final void a(a37 a37Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        u47 u47Var = this.b;
        switch (b) {
            case 0:
                d47 d47Var = u47Var.j;
                d47Var.t();
                ip8 ip8Var = d47Var.t;
                int i3 = c96.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 == 1) {
                        i = 1;
                    } else if (i2 == 2 || i2 == 3) {
                        i = 2;
                    } else {
                        jqd.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                ip8Var.n0(i);
                break;
            default:
                d47 d47Var2 = u47Var.j;
                d47Var2.t();
                ip8 ip8Var2 = d47Var2.t;
                int i4 = c96.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        gi6.j(ps9.j(i2, "Unrecognized ShuffleMode: "));
                        break;
                    } else {
                        z = true;
                    }
                }
                ip8Var2.v(z);
                break;
        }
    }
}
