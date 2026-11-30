// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hd7 implements oh7 {
    public final /* synthetic */ ef7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ hd7(ef7 ef7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = ef7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // oh7
    public final void a(int i) {
        ef7 ef7Var = this.a;
        long e = ef7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            ef7Var.F1().b();
        }
        ef7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        ef7Var.H(1);
    }
}
