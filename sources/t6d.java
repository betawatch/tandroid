// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class t6d extends g8d {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ gba n;

    public t6d(gba gbaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = gbaVar;
    }

    @Override // g8d
    public final void b() {
        v6d v6dVar = (v6d) this.n.b;
        v6dVar.n = (IInterface) v6dVar.i.a(this.h);
        e8d e8dVar = v6dVar.b;
        int i = 0;
        e8dVar.b("linkToDeath", new Object[0]);
        try {
            v6dVar.n.asBinder().linkToDeath(v6dVar.k, 0);
        } catch (RemoteException e) {
            e8dVar.a(e, "linkToDeath failed", new Object[0]);
        }
        v6dVar.g = false;
        ArrayList arrayList = v6dVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        v6dVar.d.clear();
    }
}
