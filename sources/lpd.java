// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lpd extends yqd {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ wpa n;

    public lpd(wpa wpaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = wpaVar;
    }

    @Override // yqd
    public final void b() {
        npd npdVar = (npd) this.n.b;
        npdVar.n = (IInterface) npdVar.i.a(this.h);
        wqd wqdVar = npdVar.b;
        int i = 0;
        wqdVar.b("linkToDeath", new Object[0]);
        try {
            npdVar.n.asBinder().linkToDeath(npdVar.k, 0);
        } catch (RemoteException e) {
            wqdVar.a(e, "linkToDeath failed", new Object[0]);
        }
        npdVar.g = false;
        ArrayList arrayList = npdVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        npdVar.d.clear();
    }
}
