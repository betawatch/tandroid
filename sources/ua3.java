// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ua3 extends hob implements rv4 {
    public hg9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ hg9 d;
    public final /* synthetic */ va3 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua3(hg9 hg9Var, va3 va3Var, Object obj, boolean z, dz2 dz2Var) {
        super(2, dz2Var);
        this.d = hg9Var;
        this.e = va3Var;
        this.f = obj;
        this.h = z;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        ua3 ua3Var = new ua3(this.d, this.e, this.f, this.h, dz2Var);
        ua3Var.c = obj;
        return ua3Var;
    }

    @Override // rv4
    public final Object invoke(Object obj, Object obj2) {
        return ((ua3) create((zg4) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zg4 zg4Var;
        hg9 hg9Var;
        byte b = this.b;
        Object obj2 = this.f;
        va3 va3Var = this.e;
        hg9 hg9Var2 = this.d;
        zz2 zz2Var = zz2.a;
        if (b == 0) {
            w6f.b(obj);
            zg4 zg4Var2 = (zg4) this.c;
            yw5 c = va3Var.c();
            this.c = zg4Var2;
            this.a = hg9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != zz2Var) {
                zg4Var = zg4Var2;
                obj = a;
                hg9Var = hg9Var2;
            }
            return zz2Var;
        }
        if (b != 1) {
            if (b != 2) {
                xpb.d("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w6f.b(obj);
            if (this.h) {
                va3Var.h.I(new r83(obj2 != null ? obj2.hashCode() : 0, hg9Var2.a, obj2));
            }
            return mhc.a;
        }
        hg9Var = this.a;
        zg4Var = (zg4) this.c;
        w6f.b(obj);
        hg9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
