// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class bf7 implements ij7 {
    public final /* synthetic */ zg7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ bf7(zg7 zg7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = zg7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // ij7
    public final void a(int i) {
        zg7 zg7Var = this.a;
        long e = zg7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            zg7Var.F1().b();
        }
        zg7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        zg7Var.H(1);
    }
}
