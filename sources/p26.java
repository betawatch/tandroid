// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class p26 extends zo9 implements ow4 {
    public dw7 b;
    public ij2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ t26 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p26(nz2 nz2Var, t26 t26Var) {
        super(2, nz2Var);
        this.f = t26Var;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        p26 p26Var = new p26(nz2Var, this.f);
        p26Var.e = obj;
        return p26Var;
    }

    @Override // ow4
    public final Object invoke(Object obj, Object obj2) {
        return ((p26) create((fja) obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        dw7 b;
        dw7 dw7Var;
        dl6 dl6Var;
        fja fjaVar;
        byte b2 = this.d;
        j03 j03Var = j03.a;
        if (b2 == 0) {
            icf.b(obj);
            fja fjaVar2 = (fja) this.e;
            Object v = this.f.v();
            if (v instanceof ij2) {
                kj2 kj2Var = ((ij2) v).e;
                this.d = (byte) 1;
                fjaVar2.c(kj2Var, this);
                return j03Var;
            }
            if ((v instanceof dw5) && (b = ((dw5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                dl6 dl6Var2 = (dl6) f;
                dw7Var = b;
                dl6Var = dl6Var2;
                fjaVar = fjaVar2;
                if (!dl6Var.equals(dw7Var)) {
                }
            }
        } else if (b2 == 1) {
            icf.b(obj);
        } else {
            if (b2 != 2) {
                cub.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dl6Var = this.c;
            dw7Var = this.b;
            fjaVar = (fja) this.e;
            icf.b(obj);
            dl6Var = dl6Var.g();
            if (!dl6Var.equals(dw7Var)) {
                if (dl6Var instanceof ij2) {
                    ij2 ij2Var = (ij2) dl6Var;
                    kj2 kj2Var2 = ij2Var.e;
                    this.e = fjaVar;
                    this.b = dw7Var;
                    this.c = ij2Var;
                    this.d = (byte) 2;
                    fjaVar.c(kj2Var2, this);
                    return j03Var;
                }
                dl6Var = dl6Var.g();
                if (!dl6Var.equals(dw7Var)) {
                }
            }
        }
        return emc.a;
    }
}
