// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class sa3 extends spb implements gw4 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa3(jb3 jb3Var, qz2 qz2Var) {
        super(3, qz2Var);
        this.c = jb3Var;
    }

    @Override // gw4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        switch (b) {
            case 0:
                return new sa3((jb3) this.c, (qz2) obj3).invokeSuspend(fjcVar);
            default:
                ((Boolean) obj2).getClass();
                sa3 sa3Var = new sa3(3, (qz2) obj3);
                sa3Var.c = (jg4) obj;
                return sa3Var.invokeSuspend(fjcVar);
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
                    q8f.b(obj);
                    jb3 jb3Var = (jb3) this.c;
                    this.b = true;
                    if (jb3Var.b(this) == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (!z) {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    q8f.b(obj);
                }
                return fjc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        q8f.b(obj);
                        return obj;
                    }
                    irb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q8f.b(obj);
                jg4 jg4Var = (jg4) this.c;
                this.b = true;
                jg4Var.getClass();
                Object a = jg4.a(jg4Var, this);
                return a == m03Var ? m03Var : a;
        }
    }

    public /* synthetic */ sa3(int i, qz2 qz2Var) {
        super(i, qz2Var);
    }
}
