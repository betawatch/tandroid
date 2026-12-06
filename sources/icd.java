// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class icd extends vdd {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ yfa n;

    public icd(yfa yfaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = yfaVar;
    }

    @Override // vdd
    public final void b() {
        kcd kcdVar = (kcd) this.n.b;
        kcdVar.n = (IInterface) kcdVar.i.a(this.h);
        tdd tddVar = kcdVar.b;
        int i = 0;
        tddVar.b("linkToDeath", new Object[0]);
        try {
            kcdVar.n.asBinder().linkToDeath(kcdVar.k, 0);
        } catch (RemoteException e) {
            tddVar.a(e, "linkToDeath failed", new Object[0]);
        }
        kcdVar.g = false;
        ArrayList arrayList = kcdVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        kcdVar.d.clear();
    }
}
