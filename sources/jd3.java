// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jd3 extends uyb implements j15 {
    public yo9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ yo9 d;
    public final /* synthetic */ kd3 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd3(yo9 yo9Var, kd3 kd3Var, Object obj, boolean z, o13 o13Var) {
        super(2, o13Var);
        this.d = yo9Var;
        this.e = kd3Var;
        this.f = obj;
        this.h = z;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        jd3 jd3Var = new jd3(this.d, this.e, this.f, this.h, o13Var);
        jd3Var.c = obj;
        return jd3Var;
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        return ((jd3) create((bm4) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        bm4 bm4Var;
        yo9 yo9Var;
        byte b = this.b;
        Object obj2 = this.f;
        kd3 kd3Var = this.e;
        yo9 yo9Var2 = this.d;
        k23 k23Var = k23.a;
        if (b == 0) {
            c4h.b(obj);
            bm4 bm4Var2 = (bm4) this.c;
            z36 c = kd3Var.c();
            this.c = bm4Var2;
            this.a = yo9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != k23Var) {
                bm4Var = bm4Var2;
                obj = a;
                yo9Var = yo9Var2;
            }
            return k23Var;
        }
        if (b != 1) {
            if (b != 2) {
                ujd.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c4h.b(obj);
            if (this.h) {
                kd3Var.h.c1(new gb3(obj2 != null ? obj2.hashCode() : 0, yo9Var2.a, obj2));
            }
            return fce.a;
        }
        yo9Var = this.a;
        bm4Var = (bm4) this.c;
        c4h.b(obj);
        yo9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
