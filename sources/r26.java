// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class r26 extends hm9 implements kx4 {
    public ev7 b;
    public si2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ v26 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r26(uy2 uy2Var, v26 v26Var) {
        super(2, uy2Var);
        this.f = v26Var;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        r26 r26Var = new r26(uy2Var, this.f);
        r26Var.e = obj;
        return r26Var;
    }

    @Override // kx4
    public final Object invoke(Object obj, Object obj2) {
        return ((r26) create((mga) obj, (uy2) obj2)).invokeSuspend(j4f.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ev7 b;
        ev7 ev7Var;
        rk6 rk6Var;
        mga mgaVar;
        byte b2 = this.d;
        qz2 qz2Var = qz2.a;
        if (b2 == 0) {
            gwh.b(obj);
            mga mgaVar2 = (mga) this.e;
            Object v = this.f.v();
            if (v instanceof si2) {
                ui2 ui2Var = ((si2) v).e;
                this.d = (byte) 1;
                mgaVar2.c(ui2Var, this);
                return qz2Var;
            }
            if ((v instanceof xv5) && (b = ((xv5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                rk6 rk6Var2 = (rk6) f;
                ev7Var = b;
                rk6Var = rk6Var2;
                mgaVar = mgaVar2;
                if (!rk6Var.equals(ev7Var)) {
                }
            }
        } else if (b2 == 1) {
            gwh.b(obj);
        } else {
            if (b2 != 2) {
                vce.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rk6Var = this.c;
            ev7Var = this.b;
            mgaVar = (mga) this.e;
            gwh.b(obj);
            rk6Var = rk6Var.g();
            if (!rk6Var.equals(ev7Var)) {
                if (rk6Var instanceof si2) {
                    si2 si2Var = (si2) rk6Var;
                    ui2 ui2Var2 = si2Var.e;
                    this.e = mgaVar;
                    this.b = ev7Var;
                    this.c = si2Var;
                    this.d = (byte) 2;
                    mgaVar.c(ui2Var2, this);
                    return qz2Var;
                }
                rk6Var = rk6Var.g();
                if (!rk6Var.equals(ev7Var)) {
                }
            }
        }
        return j4f.a;
    }
}
