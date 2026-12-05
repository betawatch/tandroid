// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class m27 implements x27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y27 b;
    public final /* synthetic */ int c;

    public /* synthetic */ m27(y27 y27Var, int i, byte b) {
        this.a = b;
        this.b = y27Var;
        this.c = i;
    }

    @Override // x27
    public final void a(f17 f17Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        y27 y27Var = this.b;
        switch (b) {
            case 0:
                g27 g27Var = y27Var.j;
                g27Var.t();
                bn8 bn8Var = g27Var.t;
                int i3 = u66.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 == 1) {
                        i = 1;
                    } else if (i2 == 2 || i2 == 3) {
                        i = 2;
                    } else {
                        qnd.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                bn8Var.n0(i);
                break;
            default:
                g27 g27Var2 = y27Var.j;
                g27Var2.t();
                bn8 bn8Var2 = g27Var2.t;
                int i4 = u66.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        zf6.i(io9.j(i2, "Unrecognized ShuffleMode: "));
                        break;
                    } else {
                        z = true;
                    }
                }
                bn8Var2.v(z);
                break;
        }
    }
}
