// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pw5 extends sdb implements bt4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ hm8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw5(hm8 hm8Var, Long l, iw2 iw2Var) {
        super(2, iw2Var);
        this.b = hm8Var;
        this.c = l;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        pw5 pw5Var = new pw5(this.b, this.c, iw2Var);
        pw5Var.a = obj;
        return pw5Var;
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        pw5 pw5Var = (pw5) create((tk7) obj, (iw2) obj2);
        egf egfVar = egf.a;
        pw5Var.invokeSuspend(egfVar);
        return egfVar;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        d8i.b(obj);
        tk7 tk7Var = (tk7) this.a;
        tk7Var.getClass();
        tk7Var.d(this.b, this.c);
        return egf.a;
    }
}
