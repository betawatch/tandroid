// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b5a implements md, ob9 {
    public final /* synthetic */ x6a a;

    public /* synthetic */ b5a(x6a x6aVar) {
        this.a = x6aVar;
    }

    @Override // ob9
    public final void e() {
        this.a.l();
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        x6a x6aVar = this.a;
        int i2 = x6aVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        gw6 d0 = gw6.d0(i2);
        ArrayList[] arrayListArr = d0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.E0[0] = 0;
        d0.getMessagesStorage().a.c(new ft6(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        x6aVar.B(false, true, true);
    }
}
