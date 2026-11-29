// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class kx5 extends zg9 implements kt4 {
    public vo7 b;
    public fi2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ ox5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kx5(fy2 fy2Var, ox5 ox5Var) {
        super(2, fy2Var);
        this.f = ox5Var;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        kx5 kx5Var = new kx5(fy2Var, this.f);
        kx5Var.e = obj;
        return kx5Var;
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        return ((kx5) create((zaa) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // qg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        vo7 b;
        vo7 vo7Var;
        uf6 uf6Var;
        zaa zaaVar;
        byte b2 = this.d;
        bz2 bz2Var = bz2.a;
        if (b2 == 0) {
            w0f.b(obj);
            zaa zaaVar2 = (zaa) this.e;
            Object v = this.f.v();
            if (v instanceof fi2) {
                hi2 hi2Var = ((fi2) v).e;
                this.d = (byte) 1;
                zaaVar2.c(hi2Var, this);
                return bz2Var;
            }
            if ((v instanceof cr5) && (b = ((cr5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                uf6 uf6Var2 = (uf6) f;
                vo7Var = b;
                uf6Var = uf6Var2;
                zaaVar = zaaVar2;
                if (!uf6Var.equals(vo7Var)) {
                }
            }
        } else if (b2 == 1) {
            w0f.b(obj);
        } else {
            if (b2 != 2) {
                okb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            uf6Var = this.c;
            vo7Var = this.b;
            zaaVar = (zaa) this.e;
            w0f.b(obj);
            uf6Var = uf6Var.g();
            if (!uf6Var.equals(vo7Var)) {
                if (uf6Var instanceof fi2) {
                    fi2 fi2Var = (fi2) uf6Var;
                    hi2 hi2Var2 = fi2Var.e;
                    this.e = zaaVar;
                    this.b = vo7Var;
                    this.c = fi2Var;
                    this.d = (byte) 2;
                    zaaVar.c(hi2Var2, this);
                    return bz2Var;
                }
                uf6Var = uf6Var.g();
                if (!uf6Var.equals(vo7Var)) {
                }
            }
        }
        return icc.a;
    }
}
