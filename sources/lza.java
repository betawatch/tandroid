// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m2b b;
    public final /* synthetic */ f05 c;

    public /* synthetic */ lza(m2b m2bVar, f05 f05Var, byte b) {
        this.a = b;
        this.b = m2bVar;
        this.c = f05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f05 f05Var = this.c;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                if (f05Var != null) {
                    f05Var.dismiss();
                    m2bVar.M0 = true;
                }
                m2bVar.dismiss();
                break;
            default:
                if (f05Var != null) {
                    f05Var.dismiss();
                    m2bVar.M0 = true;
                }
                m2bVar.dismiss();
                break;
        }
    }
}
