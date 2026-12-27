// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class h86 extends ou9 implements j15 {
    public v18 b;
    public el2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ l86 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h86(o13 o13Var, l86 l86Var) {
        super(2, o13Var);
        this.f = l86Var;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        h86 h86Var = new h86(o13Var, this.f);
        h86Var.e = obj;
        return h86Var;
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        return ((h86) create((qpa) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        v18 b;
        v18 v18Var;
        wq6 wq6Var;
        qpa qpaVar;
        byte b2 = this.d;
        k23 k23Var = k23.a;
        if (b2 == 0) {
            c4h.b(obj);
            qpa qpaVar2 = (qpa) this.e;
            Object v = this.f.v();
            if (v instanceof el2) {
                gl2 gl2Var = ((el2) v).e;
                this.d = (byte) 1;
                qpaVar2.c(gl2Var, this);
                return k23Var;
            }
            if ((v instanceof l16) && (b = ((l16) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                wq6 wq6Var2 = (wq6) f;
                v18Var = b;
                wq6Var = wq6Var2;
                qpaVar = qpaVar2;
                if (!wq6Var.equals(v18Var)) {
                }
            }
        } else if (b2 == 1) {
            c4h.b(obj);
        } else {
            if (b2 != 2) {
                ujd.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wq6Var = this.c;
            v18Var = this.b;
            qpaVar = (qpa) this.e;
            c4h.b(obj);
            wq6Var = wq6Var.g();
            if (!wq6Var.equals(v18Var)) {
                if (wq6Var instanceof el2) {
                    el2 el2Var = (el2) wq6Var;
                    gl2 gl2Var2 = el2Var.e;
                    this.e = qpaVar;
                    this.b = v18Var;
                    this.c = el2Var;
                    this.d = (byte) 2;
                    qpaVar.c(gl2Var2, this);
                    return k23Var;
                }
                wq6Var = wq6Var.g();
                if (!wq6Var.equals(v18Var)) {
                }
            }
        }
        return fce.a;
    }
}
