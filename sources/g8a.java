// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class g8a {
    public static final dg6 b = new dg6("Session", null);
    public final tng a;

    public g8a(Context context, String str, String str2) {
        tng tngVar;
        try {
            tngVar = fkg.b(context).b0(str, str2, new gjg(this));
        } catch (RemoteException | xh7 e) {
            fkg.a.a(e, "Unable to call %s on %s.", "newSessionImpl", alg.class.getSimpleName());
            tngVar = null;
        }
        this.a = tngVar;
    }

    public final String a() {
        c7i.e("Must be called from the main thread.");
        tng tngVar = this.a;
        if (tngVar != null) {
            try {
                gng gngVar = (gng) tngVar;
                Parcel T = gngVar.T(gngVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", tng.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        c7i.e("Must be called from the main thread.");
        tng tngVar = this.a;
        if (tngVar != null) {
            try {
                gng gngVar = (gng) tngVar;
                Parcel T = gngVar.T(gngVar.R(), 5);
                int i = rtg.a;
                boolean z = T.readInt() != 0;
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", tng.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        c7i.e("Must be called from the main thread.");
        tng tngVar = this.a;
        if (tngVar != null) {
            try {
                gng gngVar = (gng) tngVar;
                Parcel T = gngVar.T(gngVar.R(), 6);
                int i = rtg.a;
                boolean z = T.readInt() != 0;
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", tng.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        tng tngVar = this.a;
        if (tngVar == null) {
            return;
        }
        try {
            gng gngVar = (gng) tngVar;
            Parcel R = gngVar.R();
            R.writeInt(i);
            gngVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", tng.class.getSimpleName());
        }
    }

    public final int e() {
        c7i.e("Must be called from the main thread.");
        tng tngVar = this.a;
        if (tngVar != null) {
            try {
                gng gngVar = (gng) tngVar;
                Parcel T = gngVar.T(gngVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    gng gngVar2 = (gng) tngVar;
                    Parcel T2 = gngVar2.T(gngVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", tng.class.getSimpleName());
            }
        }
        return 0;
    }

    public final lm5 f() {
        tng tngVar = this.a;
        if (tngVar != null) {
            try {
                gng gngVar = (gng) tngVar;
                Parcel T = gngVar.T(gngVar.R(), 1);
                lm5 T2 = xt7.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", tng.class.getSimpleName());
            }
        }
        return null;
    }
}
