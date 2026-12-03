// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class nad extends acd {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ gea n;

    public nad(gea geaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = geaVar;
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
