// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt2 implements ks7, hs7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ r28 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rt2(ef efVar, e eVar, int i, long j, boolean z) {
        this.d = efVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // hs7
    public final void p(boolean z) {
        eq3 eq3Var = (eq3) this.d;
        TLRPC.Chat chat = (TLRPC.Chat) this.e;
        eq3Var.h4(this.a, this.b, chat, this.c, z);
    }

    @Override // ks7
    public final void run(long j) {
        ef efVar = (ef) this.d;
        e eVar = (e) this.e;
        efVar.dismiss();
        if (j == 0) {
            return;
        }
        cq7.w1(this.a).d3(-j, this.b, false, this.c, new a10((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ rt2(eq3 eq3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = eq3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
