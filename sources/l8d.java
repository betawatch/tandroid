// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class l8d extends y9d {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ mca n;

    public l8d(mca mcaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = mcaVar;
    }

    @Override // y9d
    public final void b() {
        n8d n8dVar = (n8d) this.n.b;
        n8dVar.n = (IInterface) n8dVar.i.a(this.h);
        w9d w9dVar = n8dVar.b;
        int i = 0;
        w9dVar.b("linkToDeath", new Object[0]);
        try {
            n8dVar.n.asBinder().linkToDeath(n8dVar.k, 0);
        } catch (RemoteException e) {
            w9dVar.a(e, "linkToDeath failed", new Object[0]);
        }
        n8dVar.g = false;
        ArrayList arrayList = n8dVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        n8dVar.d.clear();
    }
}
