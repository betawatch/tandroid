// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h77 b;

    public /* synthetic */ t67(h77 h77Var, byte b) {
        this.a = b;
        this.b = h77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        h77 h77Var = this.b;
        switch (b) {
            case 0:
                h77Var.l();
                break;
            case 1:
                h77Var.getClass();
                vna.f(false);
                vna vnaVar = h77Var.l0;
                if (vnaVar != null) {
                    vnaVar.b(h77Var.I);
                }
                pm.h3(new t67(h77Var, b2));
                break;
            case 2:
                vna.f(false);
                vna vnaVar2 = h77Var.l0;
                if (vnaVar2 != null) {
                    vnaVar2.b(h77Var.I);
                }
                pm.h3(new t67(h77Var, (byte) 3));
                break;
            default:
                h77Var.k();
                break;
        }
    }
}
