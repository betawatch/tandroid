// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class r57 implements c67 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d67 b;
    public final /* synthetic */ int c;

    public /* synthetic */ r57(d67 d67Var, int i, byte b) {
        this.a = b;
        this.b = d67Var;
        this.c = i;
    }

    @Override // c67
    public final void a(j47 j47Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        d67 d67Var = this.b;
        switch (b) {
            case 0:
                l57 l57Var = d67Var.j;
                l57Var.t();
                sq8 sq8Var = l57Var.t;
                int i3 = m96.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 == 1) {
                        i = 1;
                    } else if (i2 == 2 || i2 == 3) {
                        i = 2;
                    } else {
                        tgg.g("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                sq8Var.n0(i);
                break;
            default:
                l57 l57Var2 = d67Var.j;
                l57Var2.t();
                sq8 sq8Var2 = l57Var2.t;
                int i4 = m96.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        ej6.j(mob.j(i2, "Unrecognized ShuffleMode: "));
                        break;
                    } else {
                        z = true;
                    }
                }
                sq8Var2.v(z);
                break;
        }
    }
}
