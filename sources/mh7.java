// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mh7 implements tl7 {
    public final /* synthetic */ mj7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ mh7(mj7 mj7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = mj7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // tl7
    public final void a(int i) {
        mj7 mj7Var = this.a;
        long e = mj7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            mj7Var.F1().b();
        }
        mj7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        mj7Var.H(1);
    }
}
