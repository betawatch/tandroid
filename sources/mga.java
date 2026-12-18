// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mga implements wd, em9 {
    public final /* synthetic */ iia a;

    public /* synthetic */ mga(iia iiaVar) {
        this.a = iiaVar;
    }

    @Override // em9
    public final void e() {
        this.a.k();
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        iia iiaVar = this.a;
        int i2 = iiaVar.c0;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        l47 d0 = l47.d0(i2);
        ArrayList[] arrayListArr = d0.I0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.H0[0] = 0;
        d0.getMessagesStorage().a.b(new k17(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        iiaVar.A(false, true, true);
    }
}
