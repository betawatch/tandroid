// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class bf7 implements ij7 {
    public final /* synthetic */ ah7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ bf7(ah7 ah7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = ah7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // ij7
    public final void a(int i) {
        ah7 ah7Var = this.a;
        long e = ah7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            ah7Var.F1().b();
        }
        ah7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        ah7Var.H(1);
    }
}
