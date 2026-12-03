// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class mz5 extends qj9 implements bv4 {
    public lr7 b;
    public oi2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ qz5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz5(xy2 xy2Var, qz5 qz5Var) {
        super(2, xy2Var);
        this.f = qz5Var;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        mz5 mz5Var = new mz5(xy2Var, this.f);
        mz5Var.e = obj;
        return mz5Var;
    }

    @Override // bv4
    public final Object invoke(Object obj, Object obj2) {
        return ((mz5) create((tda) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        lr7 b;
        lr7 lr7Var;
        xh6 xh6Var;
        tda tdaVar;
        byte b2 = this.d;
        tz2 tz2Var = tz2.a;
        if (b2 == 0) {
            j4f.b(obj);
            tda tdaVar2 = (tda) this.e;
            Object v = this.f.v();
            if (v instanceof oi2) {
                qi2 qi2Var = ((oi2) v).e;
                this.d = (byte) 1;
                tdaVar2.c(qi2Var, this);
                return tz2Var;
            }
            if ((v instanceof ct5) && (b = ((ct5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                xh6 xh6Var2 = (xh6) f;
                lr7Var = b;
                xh6Var = xh6Var2;
                tdaVar = tdaVar2;
                if (!xh6Var.equals(lr7Var)) {
                }
            }
        } else if (b2 == 1) {
            j4f.b(obj);
        } else {
            if (b2 != 2) {
                knb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xh6Var = this.c;
            lr7Var = this.b;
            tdaVar = (tda) this.e;
            j4f.b(obj);
            xh6Var = xh6Var.g();
            if (!xh6Var.equals(lr7Var)) {
                if (xh6Var instanceof oi2) {
                    oi2 oi2Var = (oi2) xh6Var;
                    qi2 qi2Var2 = oi2Var.e;
                    this.e = tdaVar;
                    this.b = lr7Var;
                    this.c = oi2Var;
                    this.d = (byte) 2;
                    tdaVar.c(qi2Var2, this);
                    return tz2Var;
                }
                xh6Var = xh6Var.g();
                if (!xh6Var.equals(lr7Var)) {
                }
            }
        }
        return gfc.a;
    }
}
