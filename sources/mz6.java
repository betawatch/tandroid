// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class mz6 implements xz6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yz6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ mz6(yz6 yz6Var, int i, byte b) {
        this.a = b;
        this.b = yz6Var;
        this.c = i;
    }

    @Override // xz6
    public final void a(ey6 ey6Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        yz6 yz6Var = this.b;
        switch (b) {
            case 0:
                gz6 gz6Var = yz6Var.j;
                gz6Var.t();
                ej8 ej8Var = gz6Var.t;
                int i3 = w36.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 == 1) {
                        i = 1;
                    } else if (i2 == 2 || i2 == 3) {
                        i = 2;
                    } else {
                        dog.g("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                ej8Var.n0(i);
                break;
            default:
                gz6 gz6Var2 = yz6Var.j;
                gz6Var2.t();
                ej8 ej8Var2 = gz6Var2.t;
                int i4 = w36.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        ld6.l(dja.j(i2, "Unrecognized ShuffleMode: "));
                        break;
                    } else {
                        z = true;
                    }
                }
                ej8Var2.v(z);
                break;
        }
    }
}
