// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class d16 extends tl9 implements rv4 {
    public yt7 b;
    public wi2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ h16 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d16(dz2 dz2Var, h16 h16Var) {
        super(2, dz2Var);
        this.f = h16Var;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        d16 d16Var = new d16(dz2Var, this.f);
        d16Var.e = obj;
        return d16Var;
    }

    @Override // rv4
    public final Object invoke(Object obj, Object obj2) {
        return ((d16) create((yfa) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        yt7 b;
        yt7 yt7Var;
        qj6 qj6Var;
        yfa yfaVar;
        byte b2 = this.d;
        zz2 zz2Var = zz2.a;
        if (b2 == 0) {
            w6f.b(obj);
            yfa yfaVar2 = (yfa) this.e;
            Object v = this.f.v();
            if (v instanceof wi2) {
                yi2 yi2Var = ((wi2) v).e;
                this.d = (byte) 1;
                yfaVar2.c(yi2Var, this);
                return zz2Var;
            }
            if ((v instanceof tu5) && (b = ((tu5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                qj6 qj6Var2 = (qj6) f;
                yt7Var = b;
                qj6Var = qj6Var2;
                yfaVar = yfaVar2;
                if (!qj6Var.equals(yt7Var)) {
                }
            }
        } else if (b2 == 1) {
            w6f.b(obj);
        } else {
            if (b2 != 2) {
                xpb.d("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qj6Var = this.c;
            yt7Var = this.b;
            yfaVar = (yfa) this.e;
            w6f.b(obj);
            qj6Var = qj6Var.g();
            if (!qj6Var.equals(yt7Var)) {
                if (qj6Var instanceof wi2) {
                    wi2 wi2Var = (wi2) qj6Var;
                    yi2 yi2Var2 = wi2Var.e;
                    this.e = yfaVar;
                    this.b = yt7Var;
                    this.c = wi2Var;
                    this.d = (byte) 2;
                    yfaVar.c(yi2Var2, this);
                    return zz2Var;
                }
                qj6Var = qj6Var.g();
                if (!qj6Var.equals(yt7Var)) {
                }
            }
        }
        return mhc.a;
    }
}
