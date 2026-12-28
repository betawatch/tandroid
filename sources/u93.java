// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class u93 extends dob implements kx4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u93(Object obj, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new u93((oa3) obj2, uy2Var, (byte) 0);
            default:
                return new u93((d26) obj2, uy2Var, (byte) 1);
        }
    }

    @Override // kx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        switch (b) {
            case 0:
                return ((u93) create((fr4) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            default:
                return ((u93) create((pz2) obj, (uy2) obj2)).invokeSuspend(j4fVar);
        }
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        qz2 qz2Var = qz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    gwh.b(obj);
                    this.b = true;
                    if (((oa3) obj2).e(this) == qz2Var) {
                        return qz2Var;
                    }
                } else {
                    if (!z) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gwh.b(obj);
                }
                return j4f.a;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    gwh.b(obj);
                    er4 data = ((d26) obj2).c.a.getData();
                    this.b = true;
                    obj = slh.b(data, this);
                    if (obj == qz2Var) {
                        return qz2Var;
                    }
                } else {
                    if (!z2) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gwh.b(obj);
                }
                iq7 iq7Var = (iq7) obj;
                return iq7Var != null ? iq7Var.a() : d64.a;
        }
    }
}
