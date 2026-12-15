// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class c26 extends an9 implements hw4 {
    public yu7 b;
    public ij2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ g26 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c26(qz2 qz2Var, g26 g26Var) {
        super(2, qz2Var);
        this.f = g26Var;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        c26 c26Var = new c26(qz2Var, this.f);
        c26Var.e = obj;
        return c26Var;
    }

    @Override // hw4
    public final Object invoke(Object obj, Object obj2) {
        return ((c26) create((hha) obj, (qz2) obj2)).invokeSuspend(ojc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        yu7 b;
        yu7 yu7Var;
        pk6 pk6Var;
        hha hhaVar;
        byte b2 = this.d;
        m03 m03Var = m03.a;
        if (b2 == 0) {
            c9f.b(obj);
            hha hhaVar2 = (hha) this.e;
            Object v = this.f.v();
            if (v instanceof ij2) {
                kj2 kj2Var = ((ij2) v).e;
                this.d = (byte) 1;
                hhaVar2.c(kj2Var, this);
                return m03Var;
            }
            if ((v instanceof rv5) && (b = ((rv5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                pk6 pk6Var2 = (pk6) f;
                yu7Var = b;
                pk6Var = pk6Var2;
                hhaVar = hhaVar2;
                if (!pk6Var.equals(yu7Var)) {
                }
            }
        } else if (b2 == 1) {
            c9f.b(obj);
        } else {
            if (b2 != 2) {
                trb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            pk6Var = this.c;
            yu7Var = this.b;
            hhaVar = (hha) this.e;
            c9f.b(obj);
            pk6Var = pk6Var.g();
            if (!pk6Var.equals(yu7Var)) {
                if (pk6Var instanceof ij2) {
                    ij2 ij2Var = (ij2) pk6Var;
                    kj2 kj2Var2 = ij2Var.e;
                    this.e = hhaVar;
                    this.b = yu7Var;
                    this.c = ij2Var;
                    this.d = (byte) 2;
                    hhaVar.c(kj2Var2, this);
                    return m03Var;
                }
                pk6Var = pk6Var.g();
                if (!pk6Var.equals(yu7Var)) {
                }
            }
        }
        return ojc.a;
    }
}
