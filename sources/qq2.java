// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qq2 implements jj7, gj7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ as7 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qq2(pd pdVar, e eVar, int i, long j, boolean z) {
        this.d = pdVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // gj7
    public final void i(boolean z) {
        rl3 rl3Var = (rl3) this.d;
        TLRPC.Chat chat = (TLRPC.Chat) this.e;
        rl3Var.Z3(this.a, this.b, chat, this.c, z);
    }

    @Override // jj7
    public final void run(long j) {
        pd pdVar = (pd) this.d;
        e eVar = (e) this.e;
        pdVar.dismiss();
        if (j == 0) {
            return;
        }
        zg7.s1(this.a).Y2(-j, this.b, false, this.c, new iz((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ qq2(rl3 rl3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = rl3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
