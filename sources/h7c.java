// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class h7c implements b16, a16 {
    public final /* synthetic */ b8c a;
    public final /* synthetic */ s67 b;
    public final /* synthetic */ v21 c;
    public final /* synthetic */ fq2 d;

    public /* synthetic */ h7c(b8c b8cVar, s67 s67Var, v21 v21Var, fq2 fq2Var) {
        this.a = b8cVar;
        this.b = s67Var;
        this.c = v21Var;
        this.d = fq2Var;
    }

    @Override // b16
    public final void a(String str) {
        hm.c3(new pza(this.a, this.b, str, this.c, this.d, (byte) 8));
    }

    @Override // a16
    public final void n(Exception exc) {
        hm.c3(new gwa((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (byte) 16));
    }
}
