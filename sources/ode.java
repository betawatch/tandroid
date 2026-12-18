// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ode extends jpd {
    public di0 b;
    public final int c;

    public ode(di0 di0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = di0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // jpd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) o6e.a(parcel, Bundle.CREATOR);
            o6e.c(parcel);
            mif.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            o6e.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            ycf ycfVar = (ycf) o6e.a(parcel, ycf.CREATOR);
            o6e.c(parcel);
            di0 di0Var = this.b;
            mif.i(di0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            mif.h(ycfVar);
            di0Var.B = ycfVar;
            if (di0Var.x()) {
                uw2 uw2Var = ycfVar.d;
                y2a V = y2a.V();
                z2a z2aVar = uw2Var == null ? null : uw2Var.a;
                synchronized (V) {
                    if (z2aVar == null) {
                        z2aVar = y2a.d;
                    } else {
                        z2a z2aVar2 = (z2a) V.b;
                        if (z2aVar2 != null) {
                        }
                    }
                    V.b = z2aVar;
                }
            }
            Bundle bundle2 = ycfVar.a;
            mif.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
