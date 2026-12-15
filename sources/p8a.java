// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p8a implements vd, gf9 {
    public final /* synthetic */ maa a;

    public /* synthetic */ p8a(maa maaVar) {
        this.a = maaVar;
    }

    @Override // gf9
    public final void e() {
        this.a.l();
    }

    @Override // vd
    public final void o(de deVar, int i) {
        maa maaVar = this.a;
        int i2 = maaVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        py6 d0 = py6.d0(i2);
        ArrayList[] arrayListArr = d0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.E0[0] = 0;
        d0.getMessagesStorage().a.b(new ov6(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        maaVar.B(false, true, true);
    }
}
