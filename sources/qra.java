// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qra {
    public static final jr6 c = new jr6("SessionManager", null);
    public final zkf a;
    public final Context b;

    public qra(zkf zkfVar, Context context) {
        this.a = zkfVar;
        this.b = context;
    }

    public final void a(rra rraVar) {
        t2h.e("Must be called from the main thread.");
        try {
            zkf zkfVar = this.a;
            snf snfVar = new snf(rraVar);
            Parcel R = zkfVar.R();
            sqf.d(R, snfVar);
            zkfVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", zkf.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        jr6 jr6Var = c;
        t2h.e("Must be called from the main thread.");
        try {
            Log.i(jr6Var.a, jr6Var.d("End session for %s", this.b.getPackageName()));
            zkf zkfVar = this.a;
            Parcel R = zkfVar.R();
            int i = sqf.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            zkfVar.V(R, 6);
        } catch (RemoteException e) {
            jr6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", zkf.class.getSimpleName());
        }
    }

    public final kg1 c() {
        t2h.e("Must be called from the main thread.");
        kqa d = d();
        if (d == null || !(d instanceof kg1)) {
            return null;
        }
        return (kg1) d;
    }

    public final kqa d() {
        t2h.e("Must be called from the main thread.");
        try {
            zkf zkfVar = this.a;
            Parcel T = zkfVar.T(zkfVar.R(), 1);
            ax5 T2 = h68.T(T.readStrongBinder());
            T.recycle();
            return (kqa) h68.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", zkf.class.getSimpleName());
            return null;
        }
    }
}
