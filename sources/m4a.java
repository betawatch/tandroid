// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m4a implements ed, xa9 {
    public final /* synthetic */ i6a a;

    public /* synthetic */ m4a(i6a i6aVar) {
        this.a = i6aVar;
    }

    @Override // xa9
    public final void e() {
        this.a.l();
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        i6a i6aVar = this.a;
        int i2 = i6aVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        nv6 d0 = nv6.d0(i2);
        ArrayList[] arrayListArr = d0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.E0[0] = 0;
        d0.getMessagesStorage().a.c(new ms6(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        i6aVar.B(false, true, true);
    }
}
