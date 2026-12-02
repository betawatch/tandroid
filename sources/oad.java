// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class oad extends bcd {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ gea n;

    public oad(gea geaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = geaVar;
    }

    @Override // bcd
    public final void b() {
        qad qadVar = (qad) this.n.b;
        qadVar.n = (IInterface) qadVar.i.a(this.h);
        zbd zbdVar = qadVar.b;
        int i = 0;
        zbdVar.b("linkToDeath", new Object[0]);
        try {
            qadVar.n.asBinder().linkToDeath(qadVar.k, 0);
        } catch (RemoteException e) {
            zbdVar.a(e, "linkToDeath failed", new Object[0]);
        }
        qadVar.g = false;
        ArrayList arrayList = qadVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        qadVar.d.clear();
    }
}
