// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class pa3 extends spb implements ew4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pa3(Object obj, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new pa3((jb3) obj2, qz2Var, (byte) 0);
            default:
                return new pa3((l16) obj2, qz2Var, (byte) 1);
        }
    }

    @Override // ew4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        switch (b) {
            case 0:
                return ((pa3) create((iq4) obj, (qz2) obj2)).invokeSuspend(fjcVar);
            default:
                return ((pa3) create((l03) obj, (qz2) obj2)).invokeSuspend(fjcVar);
        }
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    q8f.b(obj);
                    this.b = true;
                    if (((jb3) obj2).e(this) == m03Var) {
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
                if (!z2) {
                    q8f.b(obj);
                    hq4 data = ((l16) obj2).c.a.getData();
                    this.b = true;
                    obj = uxe.b(data, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (!z2) {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    q8f.b(obj);
                }
                aq7 aq7Var = (aq7) obj;
                return aq7Var != null ? aq7Var.a() : w54.a;
        }
    }
}
