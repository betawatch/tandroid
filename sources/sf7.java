// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class sf7 implements zj7 {
    public final /* synthetic */ qh7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ sf7(qh7 qh7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = qh7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // zj7
    public final void a(int i) {
        qh7 qh7Var = this.a;
        long e = qh7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            qh7Var.F1().b();
        }
        qh7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        qh7Var.H(1);
    }
}
