// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c18 b;
    public final /* synthetic */ d18 c;

    public /* synthetic */ l08(c18 c18Var, d18 d18Var, byte b) {
        this.a = b;
        this.b = c18Var;
        this.c = d18Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d18 d18Var = this.c;
        c18 c18Var = this.b;
        switch (b) {
            case 0:
                c18Var.F0(d18Var.g);
                break;
            case 1:
                c18Var.F0(d18Var.h);
                break;
            case 2:
                c18Var.F0(d18Var.d);
                break;
            default:
                c18Var.getClass();
                if (!d18Var.j) {
                    d18Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        x08 x08Var = c18Var.b[i].h;
                        if (x08Var != null) {
                            x08Var.j3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
