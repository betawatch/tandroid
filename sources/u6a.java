// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class u6a implements td, fd9 {
    public final /* synthetic */ r8a a;

    public /* synthetic */ u6a(r8a r8aVar) {
        this.a = r8aVar;
    }

    @Override // fd9
    public final void e() {
        this.a.l();
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        r8a r8aVar = this.a;
        int i2 = r8aVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        yw6 d0 = yw6.d0(i2);
        ArrayList[] arrayListArr = d0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.E0[0] = 0;
        d0.getMessagesStorage().a.b(new xt6(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        r8aVar.B(false, true, true);
    }
}
