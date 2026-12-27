// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class s76 extends uyb implements j15 {
    public /* synthetic */ Object a;
    public final /* synthetic */ xz8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s76(xz8 xz8Var, Long l, o13 o13Var) {
        super(2, o13Var);
        this.b = xz8Var;
        this.c = l;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        s76 s76Var = new s76(this.b, this.c, o13Var);
        s76Var.a = obj;
        return s76Var;
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        s76 s76Var = (s76) create((yw7) obj, (o13) obj2);
        fce fceVar = fce.a;
        s76Var.invokeSuspend(fceVar);
        return fceVar;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        c4h.b(obj);
        yw7 yw7Var = (yw7) this.a;
        yw7Var.getClass();
        yw7Var.d(this.b, this.c);
        return fce.a;
    }
}
