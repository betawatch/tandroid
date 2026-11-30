// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class fc7 implements lg7 {
    public final /* synthetic */ ce7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ fc7(ce7 ce7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = ce7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // lg7
    public final void a(int i) {
        ce7 ce7Var = this.a;
        long e = ce7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            ce7Var.F1().b();
        }
        ce7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        ce7Var.H(1);
    }
}
