// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ih7 implements pl7 {
    public final /* synthetic */ ij7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ ih7(ij7 ij7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = ij7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // pl7
    public final void a(int i) {
        ij7 ij7Var = this.a;
        long e = ij7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            ij7Var.F1().b();
        }
        ij7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        ij7Var.H(1);
    }
}
