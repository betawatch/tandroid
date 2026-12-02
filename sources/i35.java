// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class i35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r04 b;
    public final /* synthetic */ int c;

    public /* synthetic */ i35(r04 r04Var, int i, byte b) {
        this.a = b;
        this.b = r04Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        r04 r04Var = this.b;
        switch (b) {
            case 0:
                g07 g07Var = ((k35) ((no3) r04Var.f).d).d;
                if (g07Var != null) {
                    g07Var.j(i);
                    break;
                }
                break;
            default:
                g07 g07Var2 = ((k35) ((no3) r04Var.f).d).d;
                if (g07Var2 != null) {
                    g07Var2.k(i);
                    break;
                }
                break;
        }
    }
}
