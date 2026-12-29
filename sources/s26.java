// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class s26 extends ao9 implements lx4 {
    public kw7 b;
    public ti2 c;
    public byte d;
    public /* synthetic */ Object e;
    public final /* synthetic */ w26 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s26(wy2 wy2Var, w26 w26Var) {
        super(2, wy2Var);
        this.f = w26Var;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        s26 s26Var = new s26(wy2Var, this.f);
        s26Var.e = obj;
        return s26Var;
    }

    @Override // lx4
    public final Object invoke(Object obj, Object obj2) {
        return ((s26) create((gia) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005f -> B:6:0x0071). Please report as a decompilation issue!!! */
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        kw7 b;
        kw7 kw7Var;
        ml6 ml6Var;
        gia giaVar;
        byte b2 = this.d;
        sz2 sz2Var = sz2.a;
        if (b2 == 0) {
            wzh.b(obj);
            gia giaVar2 = (gia) this.e;
            Object v = this.f.v();
            if (v instanceof ti2) {
                vi2 vi2Var = ((ti2) v).e;
                this.d = (byte) 1;
                giaVar2.c(vi2Var, this);
                return sz2Var;
            }
            if ((v instanceof zv5) && (b = ((zv5) v).b()) != null) {
                Object f = b.f();
                f.getClass();
                ml6 ml6Var2 = (ml6) f;
                kw7Var = b;
                ml6Var = ml6Var2;
                giaVar = giaVar2;
                if (!ml6Var.equals(kw7Var)) {
                }
            }
        } else if (b2 == 1) {
            wzh.b(obj);
        } else {
            if (b2 != 2) {
                rfe.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ml6Var = this.c;
            kw7Var = this.b;
            giaVar = (gia) this.e;
            wzh.b(obj);
            ml6Var = ml6Var.g();
            if (!ml6Var.equals(kw7Var)) {
                if (ml6Var instanceof ti2) {
                    ti2 ti2Var = (ti2) ml6Var;
                    vi2 vi2Var2 = ti2Var.e;
                    this.e = giaVar;
                    this.b = kw7Var;
                    this.c = ti2Var;
                    this.d = (byte) 2;
                    giaVar.c(vi2Var2, this);
                    return sz2Var;
                }
                ml6Var = ml6Var.g();
                if (!ml6Var.equals(kw7Var)) {
                }
            }
        }
        return a8f.a;
    }
}
