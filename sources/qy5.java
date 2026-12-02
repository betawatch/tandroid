// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class qy5 extends aj9 implements gu4 {
    public vq7 b;
    public ai2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ uy5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy5(dy2 dy2Var, uy5 uy5Var) {
        super(2, dy2Var);
        this.f = uy5Var;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        qy5 qy5Var = new qy5(dy2Var, this.f);
        qy5Var.e = obj;
        return qy5Var;
    }

    @Override // gu4
    public final Object invoke(Object obj, Object obj2) {
        return ((qy5) create((eda) obj, (dy2) obj2)).invokeSuspend(lec.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        vq7 b;
        vq7 vq7Var;
        bh6 bh6Var;
        eda edaVar;
        byte b2 = this.d;
        zy2 zy2Var = zy2.a;
        if (b2 == 0) {
            m3f.b(obj);
            eda edaVar2 = (eda) this.e;
            Object v = this.f.v();
            if (v instanceof ai2) {
                ci2 ci2Var = ((ai2) v).e;
                this.d = (byte) 1;
                edaVar2.c(ci2Var, this);
                return zy2Var;
            }
            if ((v instanceof gs5) && (b = ((gs5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                bh6 bh6Var2 = (bh6) f;
                vq7Var = b;
                bh6Var = bh6Var2;
                edaVar = edaVar2;
                if (!bh6Var.equals(vq7Var)) {
                }
            }
        } else if (b2 == 1) {
            m3f.b(obj);
        } else {
            if (b2 != 2) {
                rmb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bh6Var = this.c;
            vq7Var = this.b;
            edaVar = (eda) this.e;
            m3f.b(obj);
            bh6Var = bh6Var.g();
            if (!bh6Var.equals(vq7Var)) {
                if (bh6Var instanceof ai2) {
                    ai2 ai2Var = (ai2) bh6Var;
                    ci2 ci2Var2 = ai2Var.e;
                    this.e = edaVar;
                    this.b = vq7Var;
                    this.c = ai2Var;
                    this.d = (byte) 2;
                    edaVar.c(ci2Var2, this);
                    return zy2Var;
                }
                bh6Var = bh6Var.g();
                if (!bh6Var.equals(vq7Var)) {
                }
            }
        }
        return lec.a;
    }
}
