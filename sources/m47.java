// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class m47 implements w47 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x47 b;
    public final /* synthetic */ int c;

    public /* synthetic */ m47(x47 x47Var, int i, byte b) {
        this.a = b;
        this.b = x47Var;
        this.c = i;
    }

    @Override // w47
    public final void a(d37 d37Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        x47 x47Var = this.b;
        switch (b) {
            case 0:
                g47 g47Var = x47Var.j;
                g47Var.t();
                lp8 lp8Var = g47Var.t;
                int i3 = f96.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 == 1) {
                        i = 1;
                    } else if (i2 == 2 || i2 == 3) {
                        i = 2;
                    } else {
                        nqd.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                lp8Var.n0(i);
                break;
            default:
                g47 g47Var2 = x47Var.j;
                g47Var2.t();
                lp8 lp8Var2 = g47Var2.t;
                int i4 = f96.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        ji6.j(ss9.j(i2, "Unrecognized ShuffleMode: "));
                        break;
                    } else {
                        z = true;
                    }
                }
                lp8Var2.v(z);
                break;
        }
    }
}
