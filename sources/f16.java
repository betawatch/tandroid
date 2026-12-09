// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class f16 extends bm9 implements tv4 {
    public ku7 b;
    public wi2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ j16 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f16(gz2 gz2Var, j16 j16Var) {
        super(2, gz2Var);
        this.f = j16Var;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        f16 f16Var = new f16(gz2Var, this.f);
        f16Var.e = obj;
        return f16Var;
    }

    @Override // tv4
    public final Object invoke(Object obj, Object obj2) {
        return ((f16) create((gga) obj, (gz2) obj2)).invokeSuspend(whc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ku7 b;
        ku7 ku7Var;
        rj6 rj6Var;
        gga ggaVar;
        byte b2 = this.d;
        c03 c03Var = c03.a;
        if (b2 == 0) {
            f7f.b(obj);
            gga ggaVar2 = (gga) this.e;
            Object v = this.f.v();
            if (v instanceof wi2) {
                yi2 yi2Var = ((wi2) v).e;
                this.d = (byte) 1;
                ggaVar2.c(yi2Var, this);
                return c03Var;
            }
            if ((v instanceof uu5) && (b = ((uu5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                rj6 rj6Var2 = (rj6) f;
                ku7Var = b;
                rj6Var = rj6Var2;
                ggaVar = ggaVar2;
                if (!rj6Var.equals(ku7Var)) {
                }
            }
        } else if (b2 == 1) {
            f7f.b(obj);
        } else {
            if (b2 != 2) {
                bqb.d("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rj6Var = this.c;
            ku7Var = this.b;
            ggaVar = (gga) this.e;
            f7f.b(obj);
            rj6Var = rj6Var.g();
            if (!rj6Var.equals(ku7Var)) {
                if (rj6Var instanceof wi2) {
                    wi2 wi2Var = (wi2) rj6Var;
                    yi2 yi2Var2 = wi2Var.e;
                    this.e = ggaVar;
                    this.b = ku7Var;
                    this.c = wi2Var;
                    this.d = (byte) 2;
                    ggaVar.c(yi2Var2, this);
                    return c03Var;
                }
                rj6Var = rj6Var.g();
                if (!rj6Var.equals(ku7Var)) {
                }
            }
        }
        return whc.a;
    }
}
