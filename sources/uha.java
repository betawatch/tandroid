// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uha implements ve, sn9 {
    public final /* synthetic */ pja a;

    public /* synthetic */ uha(pja pjaVar) {
        this.a = pjaVar;
    }

    @Override // sn9
    public final void f() {
        this.a.k();
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        pja pjaVar = this.a;
        int i2 = pjaVar.c0;
        ConnectionsManager.getInstance(i2).sendRequest(new krc(), null);
        q57 e0 = q57.e0(i2);
        ArrayList[] arrayListArr = e0.I0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        e0.H0[0] = 0;
        e0.getMessagesStorage().a.b(new p27(e0, (byte) 8));
        ArrayList arrayList2 = arrayListArr[0];
        pjaVar.A(false, true, true);
    }
}
