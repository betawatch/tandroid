// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp2 implements ph7, mh7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ hq7 d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kp2(id idVar, e eVar, int i, long j, boolean z) {
        this.d = idVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override // mh7
    public final void A(boolean z) {
        gk3 gk3Var = (gk3) this.d;
        TLRPC.Chat chat = (TLRPC.Chat) this.e;
        gk3Var.Y3(this.a, this.b, chat, this.c, z);
    }

    @Override // ph7
    public final void run(long j) {
        id idVar = (id) this.d;
        e eVar = (e) this.e;
        idVar.dismiss();
        if (j == 0) {
            return;
        }
        ef7.s1(this.a).Z2(-j, this.b, false, this.c, new jy((Object) eVar, j, (byte) 1));
    }

    public /* synthetic */ kp2(gk3 gk3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = gk3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
