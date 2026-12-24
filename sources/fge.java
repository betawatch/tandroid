// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fge extends xrd {
    public dj0 b;
    public final int c;

    public fge(dj0 dj0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = dj0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // xrd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) d9e.a(parcel, Bundle.CREATOR);
            d9e.c(parcel);
            zkf.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            d9e.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            lff lffVar = (lff) d9e.a(parcel, lff.CREATOR);
            d9e.c(parcel);
            dj0 dj0Var = this.b;
            zkf.i(dj0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            zkf.h(lffVar);
            dj0Var.B = lffVar;
            if (dj0Var.x()) {
                xx2 xx2Var = lffVar.d;
                n4a V = n4a.V();
                o4a o4aVar = xx2Var == null ? null : xx2Var.a;
                synchronized (V) {
                    if (o4aVar == null) {
                        o4aVar = n4a.d;
                    } else {
                        o4a o4aVar2 = (o4a) V.b;
                        if (o4aVar2 != null) {
                        }
                    }
                    V.b = o4aVar;
                }
            }
            Bundle bundle2 = lffVar.a;
            zkf.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
