// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l4a implements ed, wa9 {
    public final /* synthetic */ h6a a;

    public /* synthetic */ l4a(h6a h6aVar) {
        this.a = h6aVar;
    }

    @Override // wa9
    public final void e() {
        this.a.l();
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        h6a h6aVar = this.a;
        int i2 = h6aVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        ov6 d0 = ov6.d0(i2);
        ArrayList[] arrayListArr = d0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.E0[0] = 0;
        d0.getMessagesStorage().a.c(new ns6(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        h6aVar.B(false, true, true);
    }
}
