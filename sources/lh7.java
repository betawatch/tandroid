// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class lh7 implements sl7 {
    public final /* synthetic */ lj7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ lh7(lj7 lj7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = lj7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // sl7
    public final void a(int i) {
        lj7 lj7Var = this.a;
        long e = lj7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            lj7Var.F1().b();
        }
        lj7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        lj7Var.H(1);
    }
}
