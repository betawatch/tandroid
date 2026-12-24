// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c18 b;
    public final /* synthetic */ int c;

    public /* synthetic */ b08(c18 c18Var, int i, byte b) {
        this.a = b;
        this.b = c18Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x08 x08Var;
        byte b = this.a;
        int i = this.c;
        c18 c18Var = this.b;
        switch (b) {
            case 0:
                c18Var.e2(i);
                break;
            case 1:
                if (!c18Var.h && (x08Var = c18Var.b[i].h) != null) {
                    x08Var.post(new b08(c18Var, i, (byte) 2));
                    break;
                }
                break;
            case 2:
                c18Var.H1(i);
                break;
            case 3:
                c18Var.J1(i);
                c18Var.H1(i);
                c18Var.e2(i);
                break;
            default:
                c18Var.J1(i);
                c18Var.H1(i);
                c18Var.m2();
                c18Var.j2(i, false);
                break;
        }
    }
}
