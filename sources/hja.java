// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hja {
    public static final cl6 c = new cl6("SessionManager", null);
    public final jqd a;
    public final Context b;

    public hja(jqd jqdVar, Context context) {
        this.a = jqdVar;
        this.b = context;
    }

    public final void a(ija ijaVar) {
        l7f.e("Must be called from the main thread.");
        try {
            jqd jqdVar = this.a;
            dtd dtdVar = new dtd(ijaVar);
            Parcel R = jqdVar.R();
            cwd.d(R, dtdVar);
            jqdVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", jqd.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        cl6 cl6Var = c;
        l7f.e("Must be called from the main thread.");
        try {
            Log.i(cl6Var.a, cl6Var.d("End session for %s", this.b.getPackageName()));
            jqd jqdVar = this.a;
            Parcel R = jqdVar.R();
            int i = cwd.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            jqdVar.V(R, 6);
        } catch (RemoteException e) {
            cl6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", jqd.class.getSimpleName());
        }
    }

    public final af1 c() {
        l7f.e("Must be called from the main thread.");
        bia d = d();
        if (d == null || !(d instanceof af1)) {
            return null;
        }
        return (af1) d;
    }

    public final bia d() {
        l7f.e("Must be called from the main thread.");
        try {
            jqd jqdVar = this.a;
            Parcel T = jqdVar.T(jqdVar.R(), 1);
            kr5 T2 = iz7.T(T.readStrongBinder());
            T.recycle();
            return (bia) iz7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", jqd.class.getSimpleName());
            return null;
        }
    }
}
