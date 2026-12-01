// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq2 implements pi7, mi7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ kr7 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dq2(hd hdVar, e eVar, int i, long j, boolean z) {
        this.d = hdVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // mi7
    public final void i(boolean z) {
        yk3 yk3Var = (yk3) this.d;
        TLRPC.Chat chat = (TLRPC.Chat) this.e;
        yk3Var.Z3(this.a, this.b, chat, this.c, z);
    }

    @Override // pi7
    public final void run(long j) {
        hd hdVar = (hd) this.d;
        e eVar = (e) this.e;
        hdVar.dismiss();
        if (j == 0) {
            return;
        }
        fg7.s1(this.a).Z2(-j, this.b, false, this.c, new vy((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ dq2(yk3 yk3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = yk3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
