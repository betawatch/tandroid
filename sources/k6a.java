// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k6a implements nd, xc9 {
    public final /* synthetic */ g8a a;

    public /* synthetic */ k6a(g8a g8aVar) {
        this.a = g8aVar;
    }

    @Override // xc9
    public final void e() {
        this.a.l();
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        g8a g8aVar = this.a;
        int i2 = g8aVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        sw6 d0 = sw6.d0(i2);
        ArrayList[] arrayListArr = d0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.E0[0] = 0;
        d0.getMessagesStorage().a.b(new rt6(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        g8aVar.B(false, true, true);
    }
}
