// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class o6d implements sjb, kc9 {
    public final /* synthetic */ Object a;

    public /* synthetic */ o6d(Object obj) {
        this.a = obj;
    }

    @Override // kc9
    public final void accept(Object obj, Object obj2) {
        o8d o8dVar = (o8d) this.a;
        k8d k8dVar = (k8d) obj;
        k8dVar.getClass();
        x8d x8dVar = new x8d((TaskCompletionSource) obj2);
        v8d v8dVar = (v8d) k8dVar.k();
        ip ipVar = new ip(new ir2(-1, -1, 0, true), false);
        ipVar.c = false;
        r8d r8dVar = (r8d) v8dVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = s7d.a;
        obtain.writeStrongBinder(x8dVar);
        obtain.writeInt(1);
        o8dVar.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        ipVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            r8dVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // sjb
    public final Object k() {
        nba nbaVar = (nba) this.a;
        Iterator it = ((Iterable) ((wu9) nbaVar.b).c(new ou9((byte) 9))).iterator();
        while (it.hasNext()) {
            ((wn3) nbaVar.c).E((tb0) it.next(), 1, false);
        }
        return null;
    }
}
