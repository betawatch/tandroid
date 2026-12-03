// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
