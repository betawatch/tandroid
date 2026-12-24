// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class qo7 implements xs7 {
    public final /* synthetic */ pq7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ qo7(pq7 pq7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = pq7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // xs7
    public final void a(int i) {
        pq7 pq7Var = this.a;
        long e = pq7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            pq7Var.I1().b();
        }
        pq7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        pq7Var.H(1);
    }
}
