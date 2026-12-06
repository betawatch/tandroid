// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class b06 extends hl9 implements ov4 {
    public ft7 b;
    public si2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ f06 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b06(bz2 bz2Var, f06 f06Var) {
        super(2, bz2Var);
        this.f = f06Var;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        b06 b06Var = new b06(bz2Var, this.f);
        b06Var.e = obj;
        return b06Var;
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        return ((b06) create((lfa) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // tg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ft7 b;
        ft7 ft7Var;
        mi6 mi6Var;
        lfa lfaVar;
        byte b2 = this.d;
        xz2 xz2Var = xz2.a;
        if (b2 == 0) {
            i6f.b(obj);
            lfa lfaVar2 = (lfa) this.e;
            Object v = this.f.v();
            if (v instanceof si2) {
                ui2 ui2Var = ((si2) v).e;
                this.d = (byte) 1;
                lfaVar2.c(ui2Var, this);
                return xz2Var;
            }
            if ((v instanceof qt5) && (b = ((qt5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                mi6 mi6Var2 = (mi6) f;
                ft7Var = b;
                mi6Var = mi6Var2;
                lfaVar = lfaVar2;
                if (!mi6Var.equals(ft7Var)) {
                }
            }
        } else if (b2 == 1) {
            i6f.b(obj);
        } else {
            if (b2 != 2) {
                fpb.c("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mi6Var = this.c;
            ft7Var = this.b;
            lfaVar = (lfa) this.e;
            i6f.b(obj);
            mi6Var = mi6Var.g();
            if (!mi6Var.equals(ft7Var)) {
                if (mi6Var instanceof si2) {
                    si2 si2Var = (si2) mi6Var;
                    ui2 ui2Var2 = si2Var.e;
                    this.e = lfaVar;
                    this.b = ft7Var;
                    this.c = si2Var;
                    this.d = (byte) 2;
                    lfaVar.c(ui2Var2, this);
                    return xz2Var;
                }
                mi6Var = mi6Var.g();
                if (!mi6Var.equals(ft7Var)) {
                }
            }
        }
        return chc.a;
    }
}
