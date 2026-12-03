// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rq2 implements jj7, gj7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ as7 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rq2(qd qdVar, e eVar, int i, long j, boolean z) {
        this.d = qdVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // gj7
    public final void i(boolean z) {
        sl3 sl3Var = (sl3) this.d;
        TLRPC.Chat chat = (TLRPC.Chat) this.e;
        sl3Var.Z3(this.a, this.b, chat, this.c, z);
    }

    @Override // jj7
    public final void run(long j) {
        qd qdVar = (qd) this.d;
        e eVar = (e) this.e;
        qdVar.dismiss();
        if (j == 0) {
            return;
        }
        ah7.s1(this.a).Z2(-j, this.b, false, this.c, new jz((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ rq2(sl3 sl3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = sl3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
