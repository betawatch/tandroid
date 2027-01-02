// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g9a {
    public static final dg6 c = new dg6("SessionManager", null);
    public final aog a;
    public final Context b;

    public g9a(aog aogVar, Context context) {
        this.a = aogVar;
        this.b = context;
    }

    public final void a(h9a h9aVar) {
        c7i.e("Must be called from the main thread.");
        try {
            aog aogVar = this.a;
            rqg rqgVar = new rqg(h9aVar);
            Parcel R = aogVar.R();
            rtg.d(R, rqgVar);
            aogVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", aog.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        dg6 dg6Var = c;
        c7i.e("Must be called from the main thread.");
        try {
            Log.i(dg6Var.a, dg6Var.d("End session for %s", this.b.getPackageName()));
            aog aogVar = this.a;
            Parcel R = aogVar.R();
            int i = rtg.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            aogVar.V(R, 6);
        } catch (RemoteException e) {
            dg6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", aog.class.getSimpleName());
        }
    }

    public final ie1 c() {
        c7i.e("Must be called from the main thread.");
        g8a d = d();
        if (d == null || !(d instanceof ie1)) {
            return null;
        }
        return (ie1) d;
    }

    public final g8a d() {
        c7i.e("Must be called from the main thread.");
        try {
            aog aogVar = this.a;
            Parcel T = aogVar.T(aogVar.R(), 1);
            lm5 T2 = xt7.T(T.readStrongBinder());
            T.recycle();
            return (g8a) xt7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", aog.class.getSimpleName());
            return null;
        }
    }
}
