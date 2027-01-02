// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class qb1 implements dt4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qb1(zk7 zk7Var, yk7 yk7Var) {
        this.a = (byte) 1;
        this.b = zk7Var;
    }

    @Override // dt4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        egf egfVar = egf.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((z1) obj4).invoke((Throwable) obj);
                break;
            case 1:
                zk7 zk7Var = (zk7) obj4;
                zk7.h.set(zk7Var, null);
                zk7Var.f(null);
                break;
            default:
                ((t3a) obj4).b();
                break;
        }
        return egfVar;
    }

    public /* synthetic */ qb1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
