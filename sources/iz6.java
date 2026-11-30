// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class iz6 implements tz6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ iz6(uz6 uz6Var, int i, byte b) {
        this.a = b;
        this.b = uz6Var;
        this.c = i;
    }

    @Override // tz6
    public final void a(by6 by6Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        uz6 uz6Var = this.b;
        switch (b) {
            case 0:
                cz6 cz6Var = uz6Var.j;
                cz6Var.t();
                qi8 qi8Var = cz6Var.t;
                int i3 = p36.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 == 1) {
                        i = 1;
                    } else if (i2 == 2 || i2 == 3) {
                        i = 2;
                    } else {
                        bid.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                qi8Var.n0(i);
                break;
            default:
                cz6 cz6Var2 = uz6Var.j;
                cz6Var2.t();
                qi8 qi8Var2 = cz6Var2.t;
                int i4 = p36.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        kr5.i(ck9.k(i2, "Unrecognized ShuffleMode: "));
                        break;
                    } else {
                        z = true;
                    }
                }
                qi8Var2.v(z);
                break;
        }
    }
}
