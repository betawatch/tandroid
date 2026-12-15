// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class med extends zfd {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ tha n;

    public med(tha thaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = thaVar;
    }

    @Override // zfd
    public final void b() {
        oed oedVar = (oed) this.n.b;
        oedVar.n = (IInterface) oedVar.i.a(this.h);
        xfd xfdVar = oedVar.b;
        int i = 0;
        xfdVar.b("linkToDeath", new Object[0]);
        try {
            oedVar.n.asBinder().linkToDeath(oedVar.k, 0);
        } catch (RemoteException e) {
            xfdVar.a(e, "linkToDeath failed", new Object[0]);
        }
        oedVar.g = false;
        ArrayList arrayList = oedVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        oedVar.d.clear();
    }
}
