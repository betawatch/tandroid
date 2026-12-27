// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ko7 implements ts7 {
    public final /* synthetic */ kq7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ ko7(kq7 kq7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = kq7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // ts7
    public final void a(int i) {
        kq7 kq7Var = this.a;
        long e = kq7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            kq7Var.J1().b();
        }
        kq7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        kq7Var.H(1);
    }
}
