// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class do7 implements js7 {
    public final /* synthetic */ cq7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ do7(cq7 cq7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = cq7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // js7
    public final void a(int i) {
        cq7 cq7Var = this.a;
        long e = cq7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            cq7Var.J1().b();
        }
        cq7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        cq7Var.H(1);
    }
}
