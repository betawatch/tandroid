// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class gb7 implements rb7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sb7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ gb7(sb7 sb7Var, int i, byte b) {
        this.a = b;
        this.b = sb7Var;
        this.c = i;
    }

    @Override // rb7
    public final void a(z97 z97Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        sb7 sb7Var = this.b;
        switch (b) {
            case 0:
                ab7 ab7Var = sb7Var.j;
                ab7Var.t();
                kx8 kx8Var = ab7Var.t;
                int i3 = kf6.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 == 1) {
                        i = 1;
                    } else if (i2 == 2 || i2 == 3) {
                        i = 2;
                    } else {
                        rmf.g("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                kx8Var.n0(i);
                break;
            default:
                ab7 ab7Var2 = sb7Var.j;
                ab7Var2.t();
                kx8 kx8Var2 = ab7Var2.t;
                int i4 = kf6.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        po6.j(ayb.i(i2, "Unrecognized ShuffleMode: "));
                        break;
                    } else {
                        z = true;
                    }
                }
                kx8Var2.v(z);
                break;
        }
    }
}
