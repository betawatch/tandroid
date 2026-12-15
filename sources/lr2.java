// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lr2 implements wl7, tl7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ qv7 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lr2(de deVar, e eVar, int i, long j, boolean z) {
        this.d = deVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // tl7
    public final void n(boolean z) {
        om3 om3Var = (om3) this.d;
        TLRPC.Chat chat = (TLRPC.Chat) this.e;
        om3Var.a4(this.a, this.b, chat, this.c, z);
    }

    @Override // wl7
    public final void run(long j) {
        de deVar = (de) this.d;
        e eVar = (e) this.e;
        deVar.dismiss();
        if (j == 0) {
            return;
        }
        oj7.s1(this.a).Z2(-j, this.b, false, this.c, new tz((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ lr2(om3 om3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = om3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
