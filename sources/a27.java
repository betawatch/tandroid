// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class a27 implements l27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m27 b;
    public final /* synthetic */ int c;

    public /* synthetic */ a27(m27 m27Var, int i, byte b) {
        this.a = b;
        this.b = m27Var;
        this.c = i;
    }

    @Override // l27
    public final void a(t07 t07Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        m27 m27Var = this.b;
        switch (b) {
            case 0:
                u17 u17Var = m27Var.j;
                u17Var.t();
                tl8 tl8Var = u17Var.t;
                int i3 = j66.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 == 1) {
                        i = 1;
                    } else if (i2 == 2 || i2 == 3) {
                        i = 2;
                    } else {
                        amd.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                tl8Var.n0(i);
                break;
            default:
                u17 u17Var2 = m27Var.j;
                u17Var2.t();
                tl8 tl8Var2 = u17Var2.t;
                int i4 = j66.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        nf6.i(cn9.k(i2, "Unrecognized ShuffleMode: "));
                        break;
                    } else {
                        z = true;
                    }
                }
                tl8Var2.v(z);
                break;
        }
    }
}
