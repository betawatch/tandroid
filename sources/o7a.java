// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o7a implements vd, ke9 {
    public final /* synthetic */ m9a a;

    public /* synthetic */ o7a(m9a m9aVar) {
        this.a = m9aVar;
    }

    @Override // ke9
    public final void e() {
        this.a.l();
    }

    @Override // vd
    public final void m(de deVar, int i) {
        m9a m9aVar = this.a;
        int i2 = m9aVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        dy6 d0 = dy6.d0(i2);
        ArrayList[] arrayListArr = d0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.E0[0] = 0;
        d0.getMessagesStorage().a.b(new cv6(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        m9aVar.B(false, true, true);
    }
}
