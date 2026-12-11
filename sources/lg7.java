// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class lg7 implements sk7 {
    public final /* synthetic */ li7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ lg7(li7 li7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = li7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // sk7
    public final void a(int i) {
        li7 li7Var = this.a;
        long e = li7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            li7Var.F1().b();
        }
        li7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        li7Var.H(1);
    }
}
