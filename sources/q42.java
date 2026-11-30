// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x42 b;
    public final /* synthetic */ am5 c;

    public /* synthetic */ q42(x42 x42Var, am5 am5Var, byte b) {
        this.a = b;
        this.b = x42Var;
        this.c = am5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        am5 am5Var = this.c;
        x42 x42Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((km2) am5Var).w();
                } catch (Exception unused) {
                }
                hl.d3(new q42(x42Var, am5Var, (byte) 1));
                break;
            default:
                x42Var.T(am5Var);
                break;
        }
    }
}
