// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q8a implements vd, hf9 {
    public final /* synthetic */ naa a;

    public /* synthetic */ q8a(naa naaVar) {
        this.a = naaVar;
    }

    @Override // hf9
    public final void e() {
        this.a.l();
    }

    @Override // vd
    public final void o(de deVar, int i) {
        naa naaVar = this.a;
        int i2 = naaVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        qy6 d0 = qy6.d0(i2);
        ArrayList[] arrayListArr = d0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.E0[0] = 0;
        d0.getMessagesStorage().a.b(new pv6(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        naaVar.B(false, true, true);
    }
}
