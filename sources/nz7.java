// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class nz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o08 b;
    public final /* synthetic */ int c;

    public /* synthetic */ nz7(o08 o08Var, int i, byte b) {
        this.a = b;
        this.b = o08Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j08 j08Var;
        byte b = this.a;
        int i = this.c;
        o08 o08Var = this.b;
        switch (b) {
            case 0:
                o08Var.e2(i);
                break;
            case 1:
                if (!o08Var.h && (j08Var = o08Var.b[i].h) != null) {
                    j08Var.post(new nz7(o08Var, i, (byte) 2));
                    break;
                }
                break;
            case 2:
                o08Var.H1(i);
                break;
            case 3:
                o08Var.J1(i);
                o08Var.H1(i);
                o08Var.e2(i);
                break;
            default:
                o08Var.J1(i);
                o08Var.H1(i);
                o08Var.m2();
                o08Var.j2(i, false);
                break;
        }
    }
}
