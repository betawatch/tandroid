// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uga implements ve, tm9 {
    public final /* synthetic */ pia a;

    public /* synthetic */ uga(pia piaVar) {
        this.a = piaVar;
    }

    @Override // tm9
    public final void f() {
        this.a.k();
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        pia piaVar = this.a;
        int i2 = piaVar.c0;
        ConnectionsManager.getInstance(i2).sendRequest(new cqc(), null);
        c57 e0 = c57.e0(i2);
        ArrayList[] arrayListArr = e0.I0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        e0.H0[0] = 0;
        e0.getMessagesStorage().a.b(new b27(e0, (byte) 8));
        ArrayList arrayList2 = arrayListArr[0];
        piaVar.A(false, true, true);
    }
}
