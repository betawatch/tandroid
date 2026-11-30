// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp2 implements mg7, jg7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ap7 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jp2(hd hdVar, e eVar, int i, long j, boolean z) {
        this.d = hdVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // jg7
    public final void A(boolean z) {
        dk3 dk3Var = (dk3) this.d;
        TLRPC.Chat chat = (TLRPC.Chat) this.e;
        dk3Var.Y3(this.a, this.b, chat, this.c, z);
    }

    @Override // mg7
    public final void run(long j) {
        hd hdVar = (hd) this.d;
        e eVar = (e) this.e;
        hdVar.dismiss();
        if (j == 0) {
            return;
        }
        ce7.s1(this.a).Z2(-j, this.b, false, this.c, new jy((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ jp2(dk3 dk3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = dk3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
