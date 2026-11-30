// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class oca {
    public static final mf6 c = new mf6("SessionManager", null);
    public final did a;
    public final Context b;

    public oca(did didVar, Context context) {
        this.a = didVar;
        this.b = context;
    }

    public final void a(pca pcaVar) {
        vye.e("Must be called from the main thread.");
        try {
            did didVar = this.a;
            xkd xkdVar = new xkd(pcaVar);
            Parcel R = didVar.R();
            xnd.d(R, xkdVar);
            didVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", did.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        mf6 mf6Var = c;
        vye.e("Must be called from the main thread.");
        try {
            Log.i(mf6Var.a, mf6Var.d("End session for %s", this.b.getPackageName()));
            did didVar = this.a;
            Parcel R = didVar.R();
            int i = xnd.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            didVar.V(R, 6);
        } catch (RemoteException e) {
            mf6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", did.class.getSimpleName());
        }
    }

    public final od1 c() {
        vye.e("Must be called from the main thread.");
        iba d = d();
        if (d == null || !(d instanceof od1)) {
            return null;
        }
        return (od1) d;
    }

    public final iba d() {
        vye.e("Must be called from the main thread.");
        try {
            did didVar = this.a;
            Parcel T = didVar.T(didVar.R(), 1);
            zl5 T2 = ws7.T(T.readStrongBinder());
            T.recycle();
            return (iba) ws7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", did.class.getSimpleName());
            return null;
        }
    }
}
