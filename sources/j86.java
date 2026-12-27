// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class j86 extends nv9 implements k15 {
    public j28 b;
    public fl2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ n86 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j86(p13 p13Var, n86 n86Var) {
        super(2, p13Var);
        this.f = n86Var;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        j86 j86Var = new j86(p13Var, this.f);
        j86Var.e = obj;
        return j86Var;
    }

    @Override // k15
    public final Object invoke(Object obj, Object obj2) {
        return ((j86) create((pqa) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        j28 b;
        j28 j28Var;
        yq6 yq6Var;
        pqa pqaVar;
        byte b2 = this.d;
        l23 l23Var = l23.a;
        if (b2 == 0) {
            q5h.b(obj);
            pqa pqaVar2 = (pqa) this.e;
            Object v = this.f.v();
            if (v instanceof fl2) {
                hl2 hl2Var = ((fl2) v).e;
                this.d = (byte) 1;
                pqaVar2.c(hl2Var, this);
                return l23Var;
            }
            if ((v instanceof n16) && (b = ((n16) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                yq6 yq6Var2 = (yq6) f;
                j28Var = b;
                yq6Var = yq6Var2;
                pqaVar = pqaVar2;
                if (!yq6Var.equals(j28Var)) {
                }
            }
        } else if (b2 == 1) {
            q5h.b(obj);
        } else {
            if (b2 != 2) {
                dld.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yq6Var = this.c;
            j28Var = this.b;
            pqaVar = (pqa) this.e;
            q5h.b(obj);
            yq6Var = yq6Var.g();
            if (!yq6Var.equals(j28Var)) {
                if (yq6Var instanceof fl2) {
                    fl2 fl2Var = (fl2) yq6Var;
                    hl2 hl2Var2 = fl2Var.e;
                    this.e = pqaVar;
                    this.b = j28Var;
                    this.c = fl2Var;
                    this.d = (byte) 2;
                    pqaVar.c(hl2Var2, this);
                    return l23Var;
                }
                yq6Var = yq6Var.g();
                if (!yq6Var.equals(j28Var)) {
                }
            }
        }
        return rde.a;
    }
}
