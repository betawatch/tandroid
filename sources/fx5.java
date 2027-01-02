// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fx5 extends se9 implements bt4 {
    public op7 b;
    public lg2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ jx5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx5(iw2 iw2Var, jx5 jx5Var) {
        super(2, iw2Var);
        this.f = jx5Var;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        fx5 fx5Var = new fx5(iw2Var, this.f);
        fx5Var.e = obj;
        return fx5Var;
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        return ((fx5) create((m7a) obj, (iw2) obj2)).invokeSuspend(egf.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // hh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        op7 b;
        op7 op7Var;
        qf6 qf6Var;
        m7a m7aVar;
        byte b2 = this.d;
        dx2 dx2Var = dx2.a;
        if (b2 == 0) {
            d8i.b(obj);
            m7a m7aVar2 = (m7a) this.e;
            Object v = this.f.v();
            if (v instanceof lg2) {
                ng2 ng2Var = ((lg2) v).e;
                this.d = (byte) 1;
                m7aVar2.c(ng2Var, this);
                return dx2Var;
            }
            if ((v instanceof rq5) && (b = ((rq5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                qf6 qf6Var2 = (qf6) f;
                op7Var = b;
                qf6Var = qf6Var2;
                m7aVar = m7aVar2;
                if (!qf6Var.equals(op7Var)) {
                }
            }
        } else if (b2 == 1) {
            d8i.b(obj);
        } else {
            if (b2 != 2) {
                fce.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qf6Var = this.c;
            op7Var = this.b;
            m7aVar = (m7a) this.e;
            d8i.b(obj);
            qf6Var = qf6Var.g();
            if (!qf6Var.equals(op7Var)) {
                if (qf6Var instanceof lg2) {
                    lg2 lg2Var = (lg2) qf6Var;
                    ng2 ng2Var2 = lg2Var.e;
                    this.e = m7aVar;
                    this.b = op7Var;
                    this.c = lg2Var;
                    this.d = (byte) 2;
                    m7aVar.c(ng2Var2, this);
                    return dx2Var;
                }
                qf6Var = qf6Var.g();
                if (!qf6Var.equals(op7Var)) {
                }
            }
        }
        return egf.a;
    }
}
