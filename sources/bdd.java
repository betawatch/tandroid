// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bdd extends oed {
    public final /* synthetic */ IBinder h;
    public final /* synthetic */ tga n;

    public bdd(tga tgaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = tgaVar;
    }

    @Override // oed
    public final void b() {
        ddd dddVar = (ddd) this.n.b;
        dddVar.n = (IInterface) dddVar.i.a(this.h);
        med medVar = dddVar.b;
        int i = 0;
        medVar.b("linkToDeath", new Object[0]);
        try {
            dddVar.n.asBinder().linkToDeath(dddVar.k, 0);
        } catch (RemoteException e) {
            medVar.a(e, "linkToDeath failed", new Object[0]);
        }
        dddVar.g = false;
        ArrayList arrayList = dddVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        dddVar.d.clear();
    }
}
