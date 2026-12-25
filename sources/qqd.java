// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qqd extends dsd {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ nqa n;

    public qqd(nqa nqaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = nqaVar;
    }

    @Override // dsd
    public final void b() {
        sqd sqdVar = (sqd) this.n.b;
        sqdVar.n = (IInterface) sqdVar.i.a(this.h);
        bsd bsdVar = sqdVar.b;
        int i = 0;
        bsdVar.b("linkToDeath", new Object[0]);
        try {
            sqdVar.n.asBinder().linkToDeath(sqdVar.k, 0);
        } catch (RemoteException e) {
            bsdVar.a(e, "linkToDeath failed", new Object[0]);
        }
        sqdVar.g = false;
        ArrayList arrayList = sqdVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        sqdVar.d.clear();
    }
}
