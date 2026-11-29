// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class bd7 implements hh7 {
    public final /* synthetic */ ye7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ bd7(ye7 ye7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = ye7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // hh7
    public final void a(int i) {
        ye7 ye7Var = this.a;
        long e = ye7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            ye7Var.G1().b();
        }
        ye7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        ye7Var.H(1);
    }
}
