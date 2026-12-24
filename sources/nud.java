// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nud implements jg0 {
    public final /* synthetic */ hc5 a;

    public nud(hc5 hc5Var) {
        this.a = hc5Var;
    }

    @Override // jg0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        rq9 rq9Var = this.a.y;
        rq9Var.sendMessage(rq9Var.obtainMessage(1, valueOf));
    }
}
