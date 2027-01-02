// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class no5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po5 b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ no5(po5 po5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = po5Var;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        po5 po5Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                po5Var.h.u.remove(po5Var.a.e);
                pm.h3(new no5(po5Var, bool, b2));
                break;
            default:
                boolean booleanValue = bool.booleanValue();
                io5 io5Var = po5Var.a;
                if (!booleanValue) {
                    jq7.f(io5Var.o).k(jq7.b2, io5Var.e, 2);
                    break;
                } else {
                    jq7.f(io5Var.o).k(jq7.a2, io5Var.e, io5Var.p);
                    break;
                }
        }
    }
}
