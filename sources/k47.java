// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class k47 implements u47 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v47 b;
    public final /* synthetic */ int c;

    public /* synthetic */ k47(v47 v47Var, int i, byte b) {
        this.a = b;
        this.b = v47Var;
        this.c = i;
    }

    @Override // u47
    public final void a(b37 b37Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                e47 e47Var = v47Var.j;
                e47Var.t();
                jp8 jp8Var = e47Var.t;
                int i3 = d96.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 == 1) {
                        i = 1;
                    } else if (i2 == 2 || i2 == 3) {
                        i = 2;
                    } else {
                        lqd.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                jp8Var.n0(i);
                break;
            default:
                e47 e47Var2 = v47Var.j;
                e47Var2.t();
                jp8 jp8Var2 = e47Var2.t;
                int i4 = d96.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        hi6.j(qs9.j(i2, "Unrecognized ShuffleMode: "));
                        break;
                    } else {
                        z = true;
                    }
                }
                jp8Var2.v(z);
                break;
        }
    }
}
