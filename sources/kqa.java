// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class kqa {
    public static final jr6 b = new jr6("Session", null);
    public final skf a;

    public kqa(Context context, String str, String str2) {
        skf skfVar;
        try {
            skfVar = ghf.b(context).b0(str, str2, new hgf(this));
        } catch (RemoteException | cu7 e) {
            ghf.a.a(e, "Unable to call %s on %s.", "newSessionImpl", bif.class.getSimpleName());
            skfVar = null;
        }
        this.a = skfVar;
    }

    public final String a() {
        t2h.e("Must be called from the main thread.");
        skf skfVar = this.a;
        if (skfVar != null) {
            try {
                fkf fkfVar = (fkf) skfVar;
                Parcel T = fkfVar.T(fkfVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", skf.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        t2h.e("Must be called from the main thread.");
        skf skfVar = this.a;
        if (skfVar != null) {
            try {
                fkf fkfVar = (fkf) skfVar;
                Parcel T = fkfVar.T(fkfVar.R(), 5);
                int i = sqf.a;
                boolean z = T.readInt() != 0;
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", skf.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        t2h.e("Must be called from the main thread.");
        skf skfVar = this.a;
        if (skfVar != null) {
            try {
                fkf fkfVar = (fkf) skfVar;
                Parcel T = fkfVar.T(fkfVar.R(), 6);
                int i = sqf.a;
                boolean z = T.readInt() != 0;
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", skf.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        skf skfVar = this.a;
        if (skfVar == null) {
            return;
        }
        try {
            fkf fkfVar = (fkf) skfVar;
            Parcel R = fkfVar.R();
            R.writeInt(i);
            fkfVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", skf.class.getSimpleName());
        }
    }

    public final int e() {
        t2h.e("Must be called from the main thread.");
        skf skfVar = this.a;
        if (skfVar != null) {
            try {
                fkf fkfVar = (fkf) skfVar;
                Parcel T = fkfVar.T(fkfVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    fkf fkfVar2 = (fkf) skfVar;
                    Parcel T2 = fkfVar2.T(fkfVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", skf.class.getSimpleName());
            }
        }
        return 0;
    }

    public final ax5 f() {
        skf skfVar = this.a;
        if (skfVar != null) {
            try {
                fkf fkfVar = (fkf) skfVar;
                Parcel T = fkfVar.T(fkfVar.R(), 1);
                ax5 T2 = h68.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", skf.class.getSimpleName());
            }
        }
        return null;
    }
}
