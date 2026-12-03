// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
