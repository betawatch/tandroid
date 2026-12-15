// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class oh7 implements vl7 {
    public final /* synthetic */ oj7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ oh7(oj7 oj7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = oj7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // vl7
    public final void a(int i) {
        oj7 oj7Var = this.a;
        long e = oj7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            oj7Var.F1().b();
        }
        oj7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        oj7Var.H(1);
    }
}
