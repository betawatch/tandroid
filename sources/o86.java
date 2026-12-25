// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class o86 extends su9 implements o15 {
    public b28 b;
    public ml2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ s86 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o86(v13 v13Var, s86 s86Var) {
        super(2, v13Var);
        this.f = s86Var;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        o86 o86Var = new o86(v13Var, this.f);
        o86Var.e = obj;
        return o86Var;
    }

    @Override // o15
    public final Object invoke(Object obj, Object obj2) {
        return ((o86) create((xpa) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        b28 b;
        b28 b28Var;
        cr6 cr6Var;
        xpa xpaVar;
        byte b2 = this.d;
        r23 r23Var = r23.a;
        if (b2 == 0) {
            blf.b(obj);
            xpa xpaVar2 = (xpa) this.e;
            Object v = this.f.v();
            if (v instanceof ml2) {
                ol2 ol2Var = ((ml2) v).e;
                this.d = (byte) 1;
                xpaVar2.c(ol2Var, this);
                return r23Var;
            }
            if ((v instanceof r16) && (b = ((r16) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                cr6 cr6Var2 = (cr6) f;
                b28Var = b;
                cr6Var = cr6Var2;
                xpaVar = xpaVar2;
                if (!cr6Var.equals(b28Var)) {
                }
            }
        } else if (b2 == 1) {
            blf.b(obj);
        } else {
            if (b2 != 2) {
                qac.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cr6Var = this.c;
            b28Var = this.b;
            xpaVar = (xpa) this.e;
            blf.b(obj);
            cr6Var = cr6Var.g();
            if (!cr6Var.equals(b28Var)) {
                if (cr6Var instanceof ml2) {
                    ml2 ml2Var = (ml2) cr6Var;
                    ol2 ol2Var2 = ml2Var.e;
                    this.e = xpaVar;
                    this.b = b28Var;
                    this.c = ml2Var;
                    this.d = (byte) 2;
                    xpaVar.c(ol2Var2, this);
                    return r23Var;
                }
                cr6Var = cr6Var.g();
                if (!cr6Var.equals(b28Var)) {
                }
            }
        }
        return etc.a;
    }
}
