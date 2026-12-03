// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class lz5 extends qj9 implements av4 {
    public lr7 b;
    public ni2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ pz5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz5(wy2 wy2Var, pz5 pz5Var) {
        super(2, wy2Var);
        this.f = pz5Var;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        lz5 lz5Var = new lz5(wy2Var, this.f);
        lz5Var.e = obj;
        return lz5Var;
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        return ((lz5) create((tda) obj, (wy2) obj2)).invokeSuspend(gfc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        lr7 b;
        lr7 lr7Var;
        wh6 wh6Var;
        tda tdaVar;
        byte b2 = this.d;
        sz2 sz2Var = sz2.a;
        if (b2 == 0) {
            k4f.b(obj);
            tda tdaVar2 = (tda) this.e;
            Object v = this.f.v();
            if (v instanceof ni2) {
                pi2 pi2Var = ((ni2) v).e;
                this.d = (byte) 1;
                tdaVar2.c(pi2Var, this);
                return sz2Var;
            }
            if ((v instanceof bt5) && (b = ((bt5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                wh6 wh6Var2 = (wh6) f;
                lr7Var = b;
                wh6Var = wh6Var2;
                tdaVar = tdaVar2;
                if (!wh6Var.equals(lr7Var)) {
                }
            }
        } else if (b2 == 1) {
            k4f.b(obj);
        } else {
            if (b2 != 2) {
                knb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wh6Var = this.c;
            lr7Var = this.b;
            tdaVar = (tda) this.e;
            k4f.b(obj);
            wh6Var = wh6Var.g();
            if (!wh6Var.equals(lr7Var)) {
                if (wh6Var instanceof ni2) {
                    ni2 ni2Var = (ni2) wh6Var;
                    pi2 pi2Var2 = ni2Var.e;
                    this.e = tdaVar;
                    this.b = lr7Var;
                    this.c = ni2Var;
                    this.d = (byte) 2;
                    tdaVar.c(pi2Var2, this);
                    return sz2Var;
                }
                wh6Var = wh6Var.g();
                if (!wh6Var.equals(lr7Var)) {
                }
            }
        }
        return gfc.a;
    }
}
