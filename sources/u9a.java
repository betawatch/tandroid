// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class u9a implements re, gg9 {
    public final /* synthetic */ qba a;

    public /* synthetic */ u9a(qba qbaVar) {
        this.a = qbaVar;
    }

    @Override // gg9
    public final void c() {
        this.a.k();
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        qba qbaVar = this.a;
        int i2 = qbaVar.c0;
        ConnectionsManager.getInstance(i2).sendRequest(new pmd(), null);
        zz6 e0 = zz6.e0(i2);
        ArrayList[] arrayListArr = e0.I0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        e0.H0[0] = 0;
        e0.getMessagesStorage().a.b(new mz6(e0, (byte) 8));
        ArrayList arrayList2 = arrayListArr[0];
        qbaVar.A(false, true, true);
    }
}
