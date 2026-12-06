// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class s27 implements d37 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e37 b;
    public final /* synthetic */ int c;

    public /* synthetic */ s27(e37 e37Var, int i, byte b) {
        this.a = b;
        this.b = e37Var;
        this.c = i;
    }

    @Override // d37
    public final void a(l17 l17Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        e37 e37Var = this.b;
        switch (b) {
            case 0:
                m27 m27Var = e37Var.j;
                m27Var.t();
                in8 in8Var = m27Var.t;
                int i3 = z66.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 == 1) {
                        i = 1;
                    } else if (i2 == 2 || i2 == 3) {
                        i = 2;
                    } else {
                        vnd.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                in8Var.n0(i);
                break;
            default:
                m27 m27Var2 = e37Var.j;
                m27Var2.t();
                in8 in8Var2 = m27Var2.t;
                int i4 = z66.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        eg6.i(to9.k(i2, "Unrecognized ShuffleMode: "));
                        break;
                    } else {
                        z = true;
                    }
                }
                in8Var2.v(z);
                break;
        }
    }
}
