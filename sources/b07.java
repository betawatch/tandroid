// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class b07 implements m07 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n07 b;
    public final /* synthetic */ int c;

    public /* synthetic */ b07(n07 n07Var, int i, byte b) {
        this.a = b;
        this.b = n07Var;
        this.c = i;
    }

    @Override // m07
    public final void a(uy6 uy6Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        n07 n07Var = this.b;
        switch (b) {
            case 0:
                vz6 vz6Var = n07Var.j;
                vz6Var.t();
                zi8 zi8Var = vz6Var.t;
                int i3 = k46.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 == 1) {
                        i = 1;
                    } else if (i2 == 2 || i2 == 3) {
                        i = 2;
                    } else {
                        rid.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                zi8Var.n0(i);
                break;
            default:
                vz6 vz6Var2 = n07Var.j;
                vz6Var2.t();
                zi8 zi8Var2 = vz6Var2.t;
                int i4 = k46.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        no5.i(mk9.k(i2, "Unrecognized ShuffleMode: "));
                        break;
                    } else {
                        z = true;
                    }
                }
                zi8Var2.v(z);
                break;
        }
    }
}
