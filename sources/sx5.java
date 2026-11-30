// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sx5 extends wh9 implements kt4 {
    public sp7 b;
    public hh2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ wx5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx5(kx2 kx2Var, wx5 wx5Var) {
        super(2, kx2Var);
        this.f = wx5Var;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        sx5 sx5Var = new sx5(kx2Var, this.f);
        sx5Var.e = obj;
        return sx5Var;
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        return ((sx5) create((zba) obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        sp7 b;
        sp7 sp7Var;
        eg6 eg6Var;
        zba zbaVar;
        byte b2 = this.d;
        gy2 gy2Var = gy2.a;
        if (b2 == 0) {
            e2f.b(obj);
            zba zbaVar2 = (zba) this.e;
            Object v = this.f.v();
            if (v instanceof hh2) {
                jh2 jh2Var = ((hh2) v).e;
                this.d = (byte) 1;
                zbaVar2.c(jh2Var, this);
                return gy2Var;
            }
            if ((v instanceof kr5) && (b = ((kr5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                eg6 eg6Var2 = (eg6) f;
                sp7Var = b;
                eg6Var = eg6Var2;
                zbaVar = zbaVar2;
                if (!eg6Var.equals(sp7Var)) {
                }
            }
        } else if (b2 == 1) {
            e2f.b(obj);
        } else {
            if (b2 != 2) {
                llb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            eg6Var = this.c;
            sp7Var = this.b;
            zbaVar = (zba) this.e;
            e2f.b(obj);
            eg6Var = eg6Var.g();
            if (!eg6Var.equals(sp7Var)) {
                if (eg6Var instanceof hh2) {
                    hh2 hh2Var = (hh2) eg6Var;
                    jh2 jh2Var2 = hh2Var.e;
                    this.e = zbaVar;
                    this.b = sp7Var;
                    this.c = hh2Var;
                    this.d = (byte) 2;
                    zbaVar.c(jh2Var2, this);
                    return gy2Var;
                }
                eg6Var = eg6Var.g();
                if (!eg6Var.equals(sp7Var)) {
                }
            }
        }
        return edc.a;
    }
}
