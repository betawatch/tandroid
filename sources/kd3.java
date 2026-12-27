// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kd3 extends b0c implements k15 {
    public xp9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ xp9 d;
    public final /* synthetic */ ld3 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd3(xp9 xp9Var, ld3 ld3Var, Object obj, boolean z, p13 p13Var) {
        super(2, p13Var);
        this.d = xp9Var;
        this.e = ld3Var;
        this.f = obj;
        this.h = z;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        kd3 kd3Var = new kd3(this.d, this.e, this.f, this.h, p13Var);
        kd3Var.c = obj;
        return kd3Var;
    }

    @Override // k15
    public final Object invoke(Object obj, Object obj2) {
        return ((kd3) create((cm4) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        cm4 cm4Var;
        xp9 xp9Var;
        byte b = this.b;
        Object obj2 = this.f;
        ld3 ld3Var = this.e;
        xp9 xp9Var2 = this.d;
        l23 l23Var = l23.a;
        if (b == 0) {
            q5h.b(obj);
            cm4 cm4Var2 = (cm4) this.c;
            b46 c = ld3Var.c();
            this.c = cm4Var2;
            this.a = xp9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != l23Var) {
                cm4Var = cm4Var2;
                obj = a;
                xp9Var = xp9Var2;
            }
            return l23Var;
        }
        if (b != 1) {
            if (b != 2) {
                dld.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            q5h.b(obj);
            if (this.h) {
                ld3Var.h.d1(new hb3(obj2 != null ? obj2.hashCode() : 0, xp9Var2.a, obj2));
            }
            return rde.a;
        }
        xp9Var = this.a;
        cm4Var = (cm4) this.c;
        q5h.b(obj);
        xp9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
