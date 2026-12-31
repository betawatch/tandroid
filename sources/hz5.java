// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hz5 extends ni9 implements vu4 {
    public cs7 b;
    public gh2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ lz5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz5(hx2 hx2Var, lz5 lz5Var) {
        super(2, hx2Var);
        this.f = lz5Var;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        hz5 hz5Var = new hz5(hx2Var, this.f);
        hz5Var.e = obj;
        return hz5Var;
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        return ((hz5) create((zba) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // ih0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        cs7 b;
        cs7 cs7Var;
        vh6 vh6Var;
        zba zbaVar;
        byte b2 = this.d;
        dy2 dy2Var = dy2.a;
        if (b2 == 0) {
            x7i.b(obj);
            zba zbaVar2 = (zba) this.e;
            Object v = this.f.v();
            if (v instanceof gh2) {
                ih2 ih2Var = ((gh2) v).e;
                this.d = (byte) 1;
                zbaVar2.c(ih2Var, this);
                return dy2Var;
            }
            if ((v instanceof ps5) && (b = ((ps5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                vh6 vh6Var2 = (vh6) f;
                cs7Var = b;
                vh6Var = vh6Var2;
                zbaVar = zbaVar2;
                if (!vh6Var.equals(cs7Var)) {
                }
            }
        } else if (b2 == 1) {
            x7i.b(obj);
        } else {
            if (b2 != 2) {
                une.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vh6Var = this.c;
            cs7Var = this.b;
            zbaVar = (zba) this.e;
            x7i.b(obj);
            vh6Var = vh6Var.g();
            if (!vh6Var.equals(cs7Var)) {
                if (vh6Var instanceof gh2) {
                    gh2 gh2Var = (gh2) vh6Var;
                    ih2 ih2Var2 = gh2Var.e;
                    this.e = zbaVar;
                    this.b = cs7Var;
                    this.c = gh2Var;
                    this.d = (byte) 2;
                    zbaVar.c(ih2Var2, this);
                    return dy2Var;
                }
                vh6Var = vh6Var.g();
                if (!vh6Var.equals(cs7Var)) {
                }
            }
        }
        return fgf.a;
    }
}
