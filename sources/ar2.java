// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ar2 implements gl7, dl7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ zu7 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ar2(de deVar, e eVar, int i, long j, boolean z) {
        this.d = deVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // dl7
    public final void g(boolean z) {
        bm3 bm3Var = (bm3) this.d;
        TLRPC.Chat chat = (TLRPC.Chat) this.e;
        bm3Var.Z3(this.a, this.b, chat, this.c, z);
    }

    @Override // gl7
    public final void run(long j) {
        de deVar = (de) this.d;
        e eVar = (e) this.e;
        deVar.dismiss();
        if (j == 0) {
            return;
        }
        xi7.s1(this.a).Z2(-j, this.b, false, this.c, new uz((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ ar2(bm3 bm3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = bm3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
