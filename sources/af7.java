// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class af7 implements hj7 {
    public final /* synthetic */ yg7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ af7(yg7 yg7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = yg7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // hj7
    public final void a(int i) {
        yg7 yg7Var = this.a;
        long e = yg7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            yg7Var.F1().b();
        }
        yg7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        yg7Var.H(1);
    }
}
