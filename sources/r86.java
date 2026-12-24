// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class r86 extends sv9 implements q15 {
    public o28 b;
    public ol2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ v86 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r86(x13 x13Var, v86 v86Var) {
        super(2, x13Var);
        this.f = v86Var;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        r86 r86Var = new r86(x13Var, this.f);
        r86Var.e = obj;
        return r86Var;
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        return ((r86) create((xqa) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        o28 b;
        o28 o28Var;
        fr6 fr6Var;
        xqa xqaVar;
        byte b2 = this.d;
        t23 t23Var = t23.a;
        if (b2 == 0) {
            jmf.b(obj);
            xqa xqaVar2 = (xqa) this.e;
            Object v = this.f.v();
            if (v instanceof ol2) {
                ql2 ql2Var = ((ol2) v).e;
                this.d = (byte) 1;
                xqaVar2.c(ql2Var, this);
                return t23Var;
            }
            if ((v instanceof v16) && (b = ((v16) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                fr6 fr6Var2 = (fr6) f;
                o28Var = b;
                fr6Var = fr6Var2;
                xqaVar = xqaVar2;
                if (!fr6Var.equals(o28Var)) {
                }
            }
        } else if (b2 == 1) {
            jmf.b(obj);
        } else {
            if (b2 != 2) {
                w5c.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fr6Var = this.c;
            o28Var = this.b;
            xqaVar = (xqa) this.e;
            jmf.b(obj);
            fr6Var = fr6Var.g();
            if (!fr6Var.equals(o28Var)) {
                if (fr6Var instanceof ol2) {
                    ol2 ol2Var = (ol2) fr6Var;
                    ql2 ql2Var2 = ol2Var.e;
                    this.e = xqaVar;
                    this.b = o28Var;
                    this.c = ol2Var;
                    this.d = (byte) 2;
                    xqaVar.c(ql2Var2, this);
                    return t23Var;
                }
                fr6Var = fr6Var.g();
                if (!fr6Var.equals(o28Var)) {
                }
            }
        }
        return nuc.a;
    }
}
