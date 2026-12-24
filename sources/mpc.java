// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class mpc implements hc6, gc6 {
    public final /* synthetic */ hqc a;
    public final /* synthetic */ fi7 b;
    public final /* synthetic */ w41 c;
    public final /* synthetic */ st2 d;

    public /* synthetic */ mpc(hqc hqcVar, fi7 fi7Var, w41 w41Var, st2 st2Var) {
        this.a = hqcVar;
        this.b = fi7Var;
        this.c = w41Var;
        this.d = st2Var;
    }

    @Override // hc6
    public final void a(String str) {
        cn.g3(new vfb(this.a, this.b, str, this.c, this.d, (byte) 11));
    }

    @Override // gc6
    public final void j(Exception exc) {
        cn.g3(new bbb(this.a, this.b, this.c, this.d, (byte) 19));
    }
}
