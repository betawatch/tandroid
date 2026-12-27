// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q9f extends dbf {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ gqa n;

    public q9f(gqa gqaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = gqaVar;
    }

    @Override // dbf
    public final void b() {
        s9f s9fVar = (s9f) this.n.b;
        s9fVar.n = (IInterface) s9fVar.i.a(this.h);
        bbf bbfVar = s9fVar.b;
        int i = 0;
        bbfVar.b("linkToDeath", new Object[0]);
        try {
            s9fVar.n.asBinder().linkToDeath(s9fVar.k, 0);
        } catch (RemoteException e) {
            bbfVar.a(e, "linkToDeath failed", new Object[0]);
        }
        s9fVar.g = false;
        ArrayList arrayList = s9fVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        s9fVar.d.clear();
    }
}
