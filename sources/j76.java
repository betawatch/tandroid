// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class j76 extends bu9 implements l05 {
    public a18 b;
    public lk2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ n76 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j76(v03 v03Var, n76 n76Var) {
        super(2, v03Var);
        this.f = n76Var;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        j76 j76Var = new j76(v03Var, this.f);
        j76Var.e = obj;
        return j76Var;
    }

    @Override // l05
    public final Object invoke(Object obj, Object obj2) {
        return ((j76) create((gpa) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // jh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        a18 b;
        a18 a18Var;
        wp6 wp6Var;
        gpa gpaVar;
        byte b2 = this.d;
        r13 r13Var = r13.a;
        if (b2 == 0) {
            wjf.b(obj);
            gpa gpaVar2 = (gpa) this.e;
            Object v = this.f.v();
            if (v instanceof lk2) {
                nk2 nk2Var = ((lk2) v).e;
                this.d = (byte) 1;
                gpaVar2.c(nk2Var, this);
                return r13Var;
            }
            if ((v instanceof o06) && (b = ((o06) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                wp6 wp6Var2 = (wp6) f;
                a18Var = b;
                wp6Var = wp6Var2;
                gpaVar = gpaVar2;
                if (!wp6Var.equals(a18Var)) {
                }
            }
        } else if (b2 == 1) {
            wjf.b(obj);
        } else {
            if (b2 != 2) {
                wzb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wp6Var = this.c;
            a18Var = this.b;
            gpaVar = (gpa) this.e;
            wjf.b(obj);
            wp6Var = wp6Var.g();
            if (!wp6Var.equals(a18Var)) {
                if (wp6Var instanceof lk2) {
                    lk2 lk2Var = (lk2) wp6Var;
                    nk2 nk2Var2 = lk2Var.e;
                    this.e = gpaVar;
                    this.b = a18Var;
                    this.c = lk2Var;
                    this.d = (byte) 2;
                    gpaVar.c(nk2Var2, this);
                    return r13Var;
                }
                wp6Var = wp6Var.g();
                if (!wp6Var.equals(a18Var)) {
                }
            }
        }
        return fsc.a;
    }
}
