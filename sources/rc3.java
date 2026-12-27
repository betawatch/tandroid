// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rc3 extends b0c implements k15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rc3(Object obj, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.c = obj;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new rc3((ld3) obj2, p13Var, (byte) 0);
            default:
                return new rc3((v76) obj2, p13Var, (byte) 1);
        }
    }

    @Override // k15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        switch (b) {
            case 0:
                return ((rc3) create((dv4) obj, (p13) obj2)).invokeSuspend(rdeVar);
            default:
                return ((rc3) create((k23) obj, (p13) obj2)).invokeSuspend(rdeVar);
        }
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        l23 l23Var = l23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    q5h.b(obj);
                    this.b = true;
                    if (((ld3) obj2).e(this) == l23Var) {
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
                if (!z2) {
                    q5h.b(obj);
                    cv4 data = ((v76) obj2).c.a.getData();
                    this.b = true;
                    obj = vug.b(data, this);
                    if (obj == l23Var) {
                        return l23Var;
                    }
                } else {
                    if (!z2) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    q5h.b(obj);
                }
                mx7 mx7Var = (mx7) obj;
                return mx7Var != null ? mx7Var.a() : t94.a;
        }
    }
}
