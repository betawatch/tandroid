// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class en7 implements lr7 {
    public final /* synthetic */ ep7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ en7(ep7 ep7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = ep7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // lr7
    public final void a(int i) {
        ep7 ep7Var = this.a;
        long e = ep7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            ep7Var.F1().b();
        }
        ep7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        ep7Var.H(1);
    }
}
