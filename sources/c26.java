// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class c26 extends dob implements kx4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ ms8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c26(ms8 ms8Var, Long l, uy2 uy2Var) {
        super(2, uy2Var);
        this.b = ms8Var;
        this.c = l;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        c26 c26Var = new c26(this.b, this.c, uy2Var);
        c26Var.a = obj;
        return c26Var;
    }

    @Override // kx4
    public final Object invoke(Object obj, Object obj2) {
        c26 c26Var = (c26) create((iq7) obj, (uy2) obj2);
        j4f j4fVar = j4f.a;
        c26Var.invokeSuspend(j4fVar);
        return j4fVar;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        gwh.b(obj);
        iq7 iq7Var = (iq7) this.a;
        iq7Var.getClass();
        iq7Var.d(this.b, this.c);
        return j4f.a;
    }
}
