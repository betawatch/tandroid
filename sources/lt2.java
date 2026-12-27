// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt2 implements us7, rs7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ a38 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lt2(df dfVar, e eVar, int i, long j, boolean z) {
        this.d = dfVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // rs7
    public final void p(boolean z) {
        zp3 zp3Var = (zp3) this.d;
        TLRPC.Chat chat = (TLRPC.Chat) this.e;
        zp3Var.h4(this.a, this.b, chat, this.c, z);
    }

    @Override // us7
    public final void run(long j) {
        df dfVar = (df) this.d;
        e eVar = (e) this.e;
        dfVar.dismiss();
        if (j == 0) {
            return;
        }
        kq7.w1(this.a).d3(-j, this.b, false, this.c, new y00((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ lt2(zp3 zp3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = zp3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
