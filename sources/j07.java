// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j07 implements u07 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v07 b;
    public final /* synthetic */ int c;

    public /* synthetic */ j07(v07 v07Var, int i, byte b) {
        this.a = b;
        this.b = v07Var;
        this.c = i;
    }

    @Override // u07
    public final void a(cz6 cz6Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        v07 v07Var = this.b;
        switch (b) {
            case 0:
                d07 d07Var = v07Var.j;
                d07Var.t();
                yj8 yj8Var = d07Var.t;
                int i3 = s46.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 == 1) {
                        i = 1;
                    } else if (i2 == 2 || i2 == 3) {
                        i = 2;
                    } else {
                        xjd.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                yj8Var.n0(i);
                break;
            default:
                d07 d07Var2 = v07Var.j;
                d07Var2.t();
                yj8 yj8Var2 = d07Var2.t;
                int i4 = s46.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        wd6.i(jl9.j(i2, "Unrecognized ShuffleMode: "));
                        break;
                    } else {
                        z = true;
                    }
                }
                yj8Var2.v(z);
                break;
        }
    }
}
