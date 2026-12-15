// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class sa3 extends fqb implements lw4 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa3(jb3 jb3Var, qz2 qz2Var) {
        super(3, qz2Var);
        this.c = jb3Var;
    }

    @Override // lw4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        switch (b) {
            case 0:
                return new sa3((jb3) this.c, (qz2) obj3).invokeSuspend(qjcVar);
            default:
                ((Boolean) obj2).getClass();
                sa3 sa3Var = new sa3(3, (qz2) obj3);
                sa3Var.c = (mg4) obj;
                return sa3Var.invokeSuspend(qjcVar);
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
                    e9f.b(obj);
                    jb3 jb3Var = (jb3) this.c;
                    this.b = true;
                    if (jb3Var.b(this) == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (!z) {
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e9f.b(obj);
                }
                return qjc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        e9f.b(obj);
                        return obj;
                    }
                    vrb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e9f.b(obj);
                mg4 mg4Var = (mg4) this.c;
                this.b = true;
                mg4Var.getClass();
                Object a = mg4.a(mg4Var, this);
                return a == m03Var ? m03Var : a;
        }
    }

    public /* synthetic */ sa3(int i, qz2 qz2Var) {
        super(i, qz2Var);
    }
}
