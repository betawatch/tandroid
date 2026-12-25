// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class p86 extends a25 implements q15 {
    public static final p86 a = new p86(3, s86.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // q15
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        s86 s86Var = (s86) obj;
        if (obj2 != null) {
            throw new ClassCastException();
        }
        int i = s86.c;
        do {
            v = s86Var.v();
            if (!(v instanceof r16)) {
                throw null;
            }
        } while (s86Var.K(v) < 0);
        ief.c(s86Var, true, new m86(s86Var));
        throw null;
    }
}
