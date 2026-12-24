// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class rpc implements hc6, gc6 {
    public final /* synthetic */ hqc a;
    public final /* synthetic */ fi7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ rpc(hqc hqcVar, fi7 fi7Var, long j, int i) {
        this.a = hqcVar;
        this.b = fi7Var;
        this.c = j;
        this.d = i;
    }

    @Override // hc6
    public final void a(String str) {
        cn.g3(new npc(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // gc6
    public final void j(Exception exc) {
        cn.g3(new ll7((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
