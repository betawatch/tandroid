// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class m7c implements b16, a16 {
    public final /* synthetic */ b8c a;
    public final /* synthetic */ s67 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ m7c(b8c b8cVar, s67 s67Var, long j, int i) {
        this.a = b8cVar;
        this.b = s67Var;
        this.c = j;
        this.d = i;
    }

    @Override // b16
    public final void a(String str) {
        hm.c3(new i7c(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // a16
    public final void n(Exception exc) {
        hm.c3(new u97((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
