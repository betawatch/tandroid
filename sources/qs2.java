// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qs2 implements mr7, jr7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ r18 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qs2(ee eeVar, e eVar, int i, long j, boolean z) {
        this.d = eeVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // jr7
    public final void m(boolean z) {
        bp3 bp3Var = (bp3) this.d;
        TLRPC.Chat chat = (TLRPC.Chat) this.e;
        bp3Var.h4(this.a, this.b, chat, this.c, z);
    }

    @Override // mr7
    public final void run(long j) {
        ee eeVar = (ee) this.d;
        e eVar = (e) this.e;
        eeVar.dismiss();
        if (j == 0) {
            return;
        }
        ep7.s1(this.a).Z2(-j, this.b, false, this.c, new zz((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ qs2(bp3 bp3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = bp3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
