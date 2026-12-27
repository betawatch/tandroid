// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt2 implements gs7, ds7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ m28 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kt2(df dfVar, e eVar, int i, long j, boolean z) {
        this.d = dfVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // ds7
    public final void p(boolean z) {
        yp3 yp3Var = (yp3) this.d;
        TLRPC.Chat chat = (TLRPC.Chat) this.e;
        yp3Var.h4(this.a, this.b, chat, this.c, z);
    }

    @Override // gs7
    public final void run(long j) {
        df dfVar = (df) this.d;
        e eVar = (e) this.e;
        dfVar.dismiss();
        if (j == 0) {
            return;
        }
        wp7.w1(this.a).d3(-j, this.b, false, this.c, new y00((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ kt2(yp3 yp3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = yp3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
