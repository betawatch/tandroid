// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jz9 implements te, e79 {
    public final /* synthetic */ d1a a;

    public /* synthetic */ jz9(d1a d1aVar) {
        this.a = d1aVar;
    }

    @Override // e79
    public final void b() {
        this.a.k();
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        d1a d1aVar = this.a;
        int i2 = d1aVar.c0;
        ConnectionsManager.getInstance(i2).sendRequest(new wvd(), null);
        ut6 e0 = ut6.e0(i2);
        ArrayList[] arrayListArr = e0.I0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        e0.H0[0] = 0;
        e0.getMessagesStorage().a.b(new kt6(e0, (byte) 7));
        ArrayList arrayList2 = arrayListArr[0];
        d1aVar.A(false, true, true);
    }
}
