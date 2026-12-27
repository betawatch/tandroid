// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class uc3 extends b0c implements m15 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc3(ld3 ld3Var, p13 p13Var) {
        super(3, p13Var);
        this.c = ld3Var;
    }

    @Override // m15
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        rde rdeVar = rde.a;
        switch (b) {
            case 0:
                return new uc3((ld3) this.c, (p13) obj3).invokeSuspend(rdeVar);
            default:
                ((Boolean) obj2).getClass();
                uc3 uc3Var = new uc3(3, (p13) obj3);
                uc3Var.c = (xk4) obj;
                return uc3Var.invokeSuspend(rdeVar);
        }
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        l23 l23Var = l23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    q5h.b(obj);
                    ld3 ld3Var = (ld3) this.c;
                    this.b = true;
                    if (ld3Var.b(this) == l23Var) {
                        return l23Var;
                    }
                } else {
                    if (!z) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    q5h.b(obj);
                }
                return rde.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        q5h.b(obj);
                        return obj;
                    }
                    dld.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q5h.b(obj);
                xk4 xk4Var = (xk4) this.c;
                this.b = true;
                xk4Var.getClass();
                Object a = xk4.a(xk4Var, this);
                return a == l23Var ? l23Var : a;
        }
    }

    public /* synthetic */ uc3(int i, p13 p13Var) {
        super(i, p13Var);
    }
}
