// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class c27 implements n27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o27 b;
    public final /* synthetic */ int c;

    public /* synthetic */ c27(o27 o27Var, int i, byte b) {
        this.a = b;
        this.b = o27Var;
        this.c = i;
    }

    @Override // n27
    public final void a(u07 u07Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        o27 o27Var = this.b;
        switch (b) {
            case 0:
                w17 w17Var = o27Var.j;
                w17Var.t();
                ul8 ul8Var = w17Var.t;
                int i3 = l66.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 == 1) {
                        i = 1;
                    } else if (i2 == 2 || i2 == 3) {
                        i = 2;
                    } else {
                        amd.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                ul8Var.n0(i);
                break;
            default:
                w17 w17Var2 = o27Var.j;
                w17Var2.t();
                ul8 ul8Var2 = w17Var2.t;
                int i4 = l66.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        pf6.i(ep9.j(i2, "Unrecognized ShuffleMode: "));
                        break;
                    } else {
                        z = true;
                    }
                }
                ul8Var2.v(z);
                break;
        }
    }
}
