// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pw5 extends pg9 implements ft4 {
    public lo7 b;
    public gh2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ tw5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw5(ix2 ix2Var, tw5 tw5Var) {
        super(2, ix2Var);
        this.f = tw5Var;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        pw5 pw5Var = new pw5(ix2Var, this.f);
        pw5Var.e = obj;
        return pw5Var;
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        return ((pw5) create((taa) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        lo7 b;
        lo7 lo7Var;
        ze6 ze6Var;
        taa taaVar;
        byte b2 = this.d;
        ey2 ey2Var = ey2.a;
        if (b2 == 0) {
            k0f.b(obj);
            taa taaVar2 = (taa) this.e;
            Object v = this.f.v();
            if (v instanceof gh2) {
                ih2 ih2Var = ((gh2) v).e;
                this.d = (byte) 1;
                taaVar2.c(ih2Var, this);
                return ey2Var;
            }
            if ((v instanceof gq5) && (b = ((gq5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                ze6 ze6Var2 = (ze6) f;
                lo7Var = b;
                ze6Var = ze6Var2;
                taaVar = taaVar2;
                if (!ze6Var.equals(lo7Var)) {
                }
            }
        } else if (b2 == 1) {
            k0f.b(obj);
        } else {
            if (b2 != 2) {
                wtb.i("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ze6Var = this.c;
            lo7Var = this.b;
            taaVar = (taa) this.e;
            k0f.b(obj);
            ze6Var = ze6Var.g();
            if (!ze6Var.equals(lo7Var)) {
                if (ze6Var instanceof gh2) {
                    gh2 gh2Var = (gh2) ze6Var;
                    ih2 ih2Var2 = gh2Var.e;
                    this.e = taaVar;
                    this.b = lo7Var;
                    this.c = gh2Var;
                    this.d = (byte) 2;
                    taaVar.c(ih2Var2, this);
                    return ey2Var;
                }
                ze6Var = ze6Var.g();
                if (!ze6Var.equals(lo7Var)) {
                }
            }
        }
        return xbc.a;
    }
}
