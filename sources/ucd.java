// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ucd extends hed {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ lga n;

    public ucd(lga lgaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = lgaVar;
    }

    @Override // hed
    public final void b() {
        wcd wcdVar = (wcd) this.n.b;
        wcdVar.n = (IInterface) wcdVar.i.a(this.h);
        fed fedVar = wcdVar.b;
        int i = 0;
        fedVar.b("linkToDeath", new Object[0]);
        try {
            wcdVar.n.asBinder().linkToDeath(wcdVar.k, 0);
        } catch (RemoteException e) {
            fedVar.a(e, "linkToDeath failed", new Object[0]);
        }
        wcdVar.g = false;
        ArrayList arrayList = wcdVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        wcdVar.d.clear();
    }
}
