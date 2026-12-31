// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class t17 implements f27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g27 b;
    public final /* synthetic */ int c;

    public /* synthetic */ t17(g27 g27Var, int i, byte b) {
        this.a = b;
        this.b = g27Var;
        this.c = i;
    }

    @Override // f27
    public final void a(l07 l07Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        g27 g27Var = this.b;
        switch (b) {
            case 0:
                n17 n17Var = g27Var.j;
                n17Var.t();
                yl8 yl8Var = n17Var.t;
                int i3 = b66.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 == 1) {
                        i = 1;
                    } else if (i2 == 2 || i2 == 3) {
                        i = 2;
                    } else {
                        log.g("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                yl8Var.n0(i);
                break;
            default:
                n17 n17Var2 = g27Var.j;
                n17Var2.t();
                yl8 yl8Var2 = n17Var2.t;
                int i4 = b66.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        qf6.j(loa.k(i2, "Unrecognized ShuffleMode: "));
                        break;
                    } else {
                        z = true;
                    }
                }
                yl8Var2.v(z);
                break;
        }
    }
}
