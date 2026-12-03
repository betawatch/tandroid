// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class bdd implements ne0 {
    public final /* synthetic */ y35 a;

    public bdd(y35 y35Var) {
        this.a = y35Var;
    }

    @Override // ne0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        le9 le9Var = this.a.y;
        le9Var.sendMessage(le9Var.obtainMessage(1, valueOf));
    }
}
