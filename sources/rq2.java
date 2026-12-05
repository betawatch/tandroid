// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rq2 implements uj7, rj7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ nt7 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rq2(qd qdVar, e eVar, int i, long j, boolean z) {
        this.d = qdVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // rj7
    public final void g(boolean z) {
        rl3 rl3Var = (rl3) this.d;
        TLRPC.Chat chat = (TLRPC.Chat) this.e;
        rl3Var.Z3(this.a, this.b, chat, this.c, z);
    }

    @Override // uj7
    public final void run(long j) {
        qd qdVar = (qd) this.d;
        e eVar = (e) this.e;
        qdVar.dismiss();
        if (j == 0) {
            return;
        }
        kh7.s1(this.a).Z2(-j, this.b, false, this.c, new jz((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ rq2(rl3 rl3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = rl3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
