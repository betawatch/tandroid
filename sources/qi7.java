// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class qi7 implements xm7 {
    public final /* synthetic */ pk7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ qi7(pk7 pk7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = pk7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // xm7
    public final void a(int i) {
        pk7 pk7Var = this.a;
        long e = pk7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            pk7Var.H1().b();
        }
        pk7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        pk7Var.H(1);
    }
}
