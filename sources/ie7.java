// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class ie7 implements oi7 {
    public final /* synthetic */ fg7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ ie7(fg7 fg7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = fg7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // oi7
    public final void a(int i) {
        fg7 fg7Var = this.a;
        long e = fg7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            fg7Var.F1().b();
        }
        fg7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        fg7Var.H(1);
    }
}
