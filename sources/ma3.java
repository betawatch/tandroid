// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ma3 extends hnb implements jv4 {
    public cf9 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ cf9 d;
    public final /* synthetic */ na3 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma3(cf9 cf9Var, na3 na3Var, Object obj, boolean z, wy2 wy2Var) {
        super(2, wy2Var);
        this.d = cf9Var;
        this.e = na3Var;
        this.f = obj;
        this.h = z;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        ma3 ma3Var = new ma3(this.d, this.e, this.f, this.h, wy2Var);
        ma3Var.c = obj;
        return ma3Var;
    }

    @Override // jv4
    public final Object invoke(Object obj, Object obj2) {
        return ((ma3) create((sg4) obj, (wy2) obj2)).invokeSuspend(vgc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.b(r2, r8) == r7) goto L15;
     */
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        sg4 sg4Var;
        cf9 cf9Var;
        byte b = this.b;
        Object obj2 = this.f;
        na3 na3Var = this.e;
        cf9 cf9Var2 = this.d;
        sz2 sz2Var = sz2.a;
        if (b == 0) {
            e6f.b(obj);
            sg4 sg4Var2 = (sg4) this.c;
            rv5 c = na3Var.c();
            this.c = sg4Var2;
            this.a = cf9Var2;
            this.b = (byte) 1;
            Object a = c.a(this);
            if (a != sz2Var) {
                sg4Var = sg4Var2;
                obj = a;
                cf9Var = cf9Var2;
            }
            return sz2Var;
        }
        if (b != 1) {
            if (b != 2) {
                xob.c("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e6f.b(obj);
            if (this.h) {
                na3Var.h.J(new j83(obj2 != null ? obj2.hashCode() : 0, cf9Var2.a, obj2));
            }
            return vgc.a;
        }
        cf9Var = this.a;
        sg4Var = (sg4) this.c;
        e6f.b(obj);
        cf9Var.a = ((Number) obj).intValue();
        this.c = null;
        this.a = null;
        this.b = (byte) 2;
    }
}
