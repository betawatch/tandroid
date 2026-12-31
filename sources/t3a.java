// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class t3a implements te, va9 {
    public final /* synthetic */ q5a a;

    public /* synthetic */ t3a(q5a q5aVar) {
        this.a = q5aVar;
    }

    @Override // va9
    public final void b() {
        this.a.k();
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        q5a q5aVar = this.a;
        int i2 = q5aVar.c0;
        ConnectionsManager.getInstance(i2).sendRequest(new rvd(), null);
        cw6 e0 = cw6.e0(i2);
        ArrayList[] arrayListArr = e0.I0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        e0.H0[0] = 0;
        e0.getMessagesStorage().a.b(new rv6(e0, (byte) 7));
        ArrayList arrayList2 = arrayListArr[0];
        q5aVar.A(false, true, true);
    }
}
