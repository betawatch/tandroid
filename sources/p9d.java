// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class p9d extends cbd {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ rda n;

    public p9d(rda rdaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = rdaVar;
    }

    @Override // cbd
    public final void b() {
        r9d r9dVar = (r9d) this.n.b;
        r9dVar.n = (IInterface) r9dVar.i.a(this.h);
        abd abdVar = r9dVar.b;
        int i = 0;
        abdVar.b("linkToDeath", new Object[0]);
        try {
            r9dVar.n.asBinder().linkToDeath(r9dVar.k, 0);
        } catch (RemoteException e) {
            abdVar.a(e, "linkToDeath failed", new Object[0]);
        }
        r9dVar.g = false;
        ArrayList arrayList = r9dVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        r9dVar.d.clear();
    }
}
