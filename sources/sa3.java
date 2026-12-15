// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class sa3 extends zpb implements iw4 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa3(jb3 jb3Var, qz2 qz2Var) {
        super(3, qz2Var);
        this.c = jb3Var;
    }

    @Override // iw4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        switch (b) {
            case 0:
                return new sa3((jb3) this.c, (qz2) obj3).invokeSuspend(mjcVar);
            default:
                ((Boolean) obj2).getClass();
                sa3 sa3Var = new sa3(3, (qz2) obj3);
                sa3Var.c = (lg4) obj;
                return sa3Var.invokeSuspend(mjcVar);
        }
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    a9f.b(obj);
                    jb3 jb3Var = (jb3) this.c;
                    this.b = true;
                    if (jb3Var.b(this) == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (!z) {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a9f.b(obj);
                }
                return mjc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        a9f.b(obj);
                        return obj;
                    }
                    prb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                a9f.b(obj);
                lg4 lg4Var = (lg4) this.c;
                this.b = true;
                lg4Var.getClass();
                Object a = lg4.a(lg4Var, this);
                return a == m03Var ? m03Var : a;
        }
    }

    public /* synthetic */ sa3(int i, qz2 qz2Var) {
        super(i, qz2Var);
    }
}
