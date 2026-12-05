// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class lf7 implements tj7 {
    public final /* synthetic */ kh7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ lf7(kh7 kh7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = kh7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // tj7
    public final void a(int i) {
        kh7 kh7Var = this.a;
        long e = kh7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            kh7Var.F1().b();
        }
        kh7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        kh7Var.H(1);
    }
}
