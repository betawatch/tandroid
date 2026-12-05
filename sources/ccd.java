// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ccd extends pdd {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ nfa n;

    public ccd(nfa nfaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = nfaVar;
    }

    @Override // pdd
    public final void b() {
        ecd ecdVar = (ecd) this.n.b;
        ecdVar.n = (IInterface) ecdVar.i.a(this.h);
        ndd nddVar = ecdVar.b;
        int i = 0;
        nddVar.b("linkToDeath", new Object[0]);
        try {
            ecdVar.n.asBinder().linkToDeath(ecdVar.k, 0);
        } catch (RemoteException e) {
            nddVar.a(e, "linkToDeath failed", new Object[0]);
        }
        ecdVar.g = false;
        ArrayList arrayList = ecdVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        ecdVar.d.clear();
    }
}
