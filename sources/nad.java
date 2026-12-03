// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nad extends acd {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ fea n;

    public nad(fea feaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = feaVar;
    }

    @Override // acd
    public final void b() {
        pad padVar = (pad) this.n.b;
        padVar.n = (IInterface) padVar.i.a(this.h);
        ybd ybdVar = padVar.b;
        int i = 0;
        ybdVar.b("linkToDeath", new Object[0]);
        try {
            padVar.n.asBinder().linkToDeath(padVar.k, 0);
        } catch (RemoteException e) {
            ybdVar.a(e, "linkToDeath failed", new Object[0]);
        }
        padVar.g = false;
        ArrayList arrayList = padVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        padVar.d.clear();
    }
}
