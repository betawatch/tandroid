// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class kz5 extends pj9 implements zu4 {
    public kr7 b;
    public ni2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ oz5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz5(wy2 wy2Var, oz5 oz5Var) {
        super(2, wy2Var);
        this.f = oz5Var;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        kz5 kz5Var = new kz5(wy2Var, this.f);
        kz5Var.e = obj;
        return kz5Var;
    }

    @Override // zu4
    public final Object invoke(Object obj, Object obj2) {
        return ((kz5) create((sda) obj, (wy2) obj2)).invokeSuspend(ffc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        kr7 b;
        kr7 kr7Var;
        vh6 vh6Var;
        sda sdaVar;
        byte b2 = this.d;
        sz2 sz2Var = sz2.a;
        if (b2 == 0) {
            j4f.b(obj);
            sda sdaVar2 = (sda) this.e;
            Object v = this.f.v();
            if (v instanceof ni2) {
                pi2 pi2Var = ((ni2) v).e;
                this.d = (byte) 1;
                sdaVar2.c(pi2Var, this);
                return sz2Var;
            }
            if ((v instanceof at5) && (b = ((at5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                vh6 vh6Var2 = (vh6) f;
                kr7Var = b;
                vh6Var = vh6Var2;
                sdaVar = sdaVar2;
                if (!vh6Var.equals(kr7Var)) {
                }
            }
        } else if (b2 == 1) {
            j4f.b(obj);
        } else {
            if (b2 != 2) {
                jnb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vh6Var = this.c;
            kr7Var = this.b;
            sdaVar = (sda) this.e;
            j4f.b(obj);
            vh6Var = vh6Var.g();
            if (!vh6Var.equals(kr7Var)) {
                if (vh6Var instanceof ni2) {
                    ni2 ni2Var = (ni2) vh6Var;
                    pi2 pi2Var2 = ni2Var.e;
                    this.e = sdaVar;
                    this.b = kr7Var;
                    this.c = ni2Var;
                    this.d = (byte) 2;
                    sdaVar.c(pi2Var2, this);
                    return sz2Var;
                }
                vh6Var = vh6Var.g();
                if (!vh6Var.equals(kr7Var)) {
                }
            }
        }
        return ffc.a;
    }
}
