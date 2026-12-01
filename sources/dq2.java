// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq2 implements qi7, ni7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ jr7 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dq2(hd hdVar, e eVar, int i, long j, boolean z) {
        this.d = hdVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // ni7
    public final void i(boolean z) {
        yk3 yk3Var = (yk3) this.d;
        TLRPC.Chat chat = (TLRPC.Chat) this.e;
        yk3Var.Y3(this.a, this.b, chat, this.c, z);
    }

    @Override // qi7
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
