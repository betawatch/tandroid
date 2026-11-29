// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gq2 implements ih7, fh7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ kp7 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gq2(ie ieVar, e eVar, int i, long j, boolean z) {
        this.d = ieVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // fh7
    public final void A(boolean z) {
        bl3 bl3Var = (bl3) this.d;
        TLRPC.Chat chat = (TLRPC.Chat) this.e;
        bl3Var.Z3(this.a, this.b, chat, this.c, z);
    }

    @Override // ih7
    public final void run(long j) {
        ie ieVar = (ie) this.d;
        e eVar = (e) this.e;
        ieVar.dismiss();
        if (j == 0) {
            return;
        }
        ye7.t1(this.a).a3(-j, this.b, false, this.c, new jz((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ gq2(bl3 bl3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = bl3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
