// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jr2 implements ym7, vm7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ tw7 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jr2(de deVar, e eVar, int i, long j, boolean z) {
        this.d = deVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // vm7
    public final void p(boolean z) {
        om3 om3Var = (om3) this.d;
        TLRPC.Chat chat = (TLRPC.Chat) this.e;
        om3Var.a4(this.a, this.b, chat, this.c, z);
    }

    @Override // ym7
    public final void run(long j) {
        de deVar = (de) this.d;
        e eVar = (e) this.e;
        deVar.dismiss();
        if (j == 0) {
            return;
        }
        pk7.u1(this.a).a3(-j, this.b, false, this.c, new uz((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ jr2(om3 om3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = om3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
