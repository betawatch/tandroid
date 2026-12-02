// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c5a implements md, pb9 {
    public final /* synthetic */ y6a a;

    public /* synthetic */ c5a(y6a y6aVar) {
        this.a = y6aVar;
    }

    @Override // pb9
    public final void e() {
        this.a.l();
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        y6a y6aVar = this.a;
        int i2 = y6aVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        hw6 d0 = hw6.d0(i2);
        ArrayList[] arrayListArr = d0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.E0[0] = 0;
        d0.getMessagesStorage().a.c(new gt6(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        y6aVar.B(false, true, true);
    }
}
