// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ry5 extends aj9 implements hu4 {
    public uq7 b;
    public ai2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ vy5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry5(dy2 dy2Var, vy5 vy5Var) {
        super(2, dy2Var);
        this.f = vy5Var;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        ry5 ry5Var = new ry5(dy2Var, this.f);
        ry5Var.e = obj;
        return ry5Var;
    }

    @Override // hu4
    public final Object invoke(Object obj, Object obj2) {
        return ((ry5) create((dda) obj, (dy2) obj2)).invokeSuspend(jec.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        uq7 b;
        uq7 uq7Var;
        ch6 ch6Var;
        dda ddaVar;
        byte b2 = this.d;
        zy2 zy2Var = zy2.a;
        if (b2 == 0) {
            l3f.b(obj);
            dda ddaVar2 = (dda) this.e;
            Object v = this.f.v();
            if (v instanceof ai2) {
                ci2 ci2Var = ((ai2) v).e;
                this.d = (byte) 1;
                ddaVar2.c(ci2Var, this);
                return zy2Var;
            }
            if ((v instanceof hs5) && (b = ((hs5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                ch6 ch6Var2 = (ch6) f;
                uq7Var = b;
                ch6Var = ch6Var2;
                ddaVar = ddaVar2;
                if (!ch6Var.equals(uq7Var)) {
                }
            }
        } else if (b2 == 1) {
            l3f.b(obj);
        } else {
            if (b2 != 2) {
                qmb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ch6Var = this.c;
            uq7Var = this.b;
            ddaVar = (dda) this.e;
            l3f.b(obj);
            ch6Var = ch6Var.g();
            if (!ch6Var.equals(uq7Var)) {
                if (ch6Var instanceof ai2) {
                    ai2 ai2Var = (ai2) ch6Var;
                    ci2 ci2Var2 = ai2Var.e;
                    this.e = ddaVar;
                    this.b = uq7Var;
                    this.c = ai2Var;
                    this.d = (byte) 2;
                    ddaVar.c(ci2Var2, this);
                    return zy2Var;
                }
                ch6Var = ch6Var.g();
                if (!ch6Var.equals(uq7Var)) {
                }
            }
        }
        return jec.a;
    }
}
