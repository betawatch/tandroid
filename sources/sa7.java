// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class sa7 implements db7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eb7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ sa7(eb7 eb7Var, int i, byte b) {
        this.a = b;
        this.b = eb7Var;
        this.c = i;
    }

    @Override // db7
    public final void a(l97 l97Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        eb7 eb7Var = this.b;
        switch (b) {
            case 0:
                ma7 ma7Var = eb7Var.j;
                ma7Var.t();
                kw8 kw8Var = ma7Var.t;
                int i3 = if6.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 == 1) {
                        i = 1;
                    } else if (i2 == 2 || i2 == 3) {
                        i = 2;
                    } else {
                        flf.g("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                kw8Var.n0(i);
                break;
            default:
                ma7 ma7Var2 = eb7Var.j;
                ma7Var2.t();
                kw8 kw8Var2 = ma7Var2.t;
                int i4 = if6.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        no6.j(uwb.i(i2, "Unrecognized ShuffleMode: "));
                        break;
                    } else {
                        z = true;
                    }
                }
                kw8Var2.v(z);
                break;
        }
    }
}
