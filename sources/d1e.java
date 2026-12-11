// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class d1e extends scd {
    public rh0 b;
    public final int c;

    public d1e(rh0 rh0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = rh0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // scd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) cud.a(parcel, Bundle.CREATOR);
            cud.c(parcel);
            f5f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            cud.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            k0f k0fVar = (k0f) cud.a(parcel, k0f.CREATOR);
            cud.c(parcel);
            rh0 rh0Var = this.b;
            f5f.i(rh0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            f5f.h(k0fVar);
            rh0Var.B = k0fVar;
            if (rh0Var.x()) {
                cv2 cv2Var = k0fVar.d;
                ou9 B = ou9.B();
                pu9 pu9Var = cv2Var == null ? null : cv2Var.a;
                synchronized (B) {
                    if (pu9Var == null) {
                        pu9Var = ou9.d;
                    } else {
                        pu9 pu9Var2 = (pu9) B.b;
                        if (pu9Var2 != null) {
                        }
                    }
                    B.b = pu9Var;
                }
            }
            Bundle bundle2 = k0fVar.a;
            f5f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
