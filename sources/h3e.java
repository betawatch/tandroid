// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class h3e extends ved {
    public rh0 b;
    public final int c;

    public h3e(rh0 rh0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = rh0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // ved
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) fwd.a(parcel, Bundle.CREATOR);
            fwd.c(parcel);
            l7f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            fwd.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            p2f p2fVar = (p2f) fwd.a(parcel, p2f.CREATOR);
            fwd.c(parcel);
            rh0 rh0Var = this.b;
            l7f.i(rh0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            l7f.h(p2fVar);
            rh0Var.B = p2fVar;
            if (rh0Var.x()) {
                ov2 ov2Var = p2fVar.d;
                zv9 z = zv9.z();
                aw9 aw9Var = ov2Var == null ? null : ov2Var.a;
                synchronized (z) {
                    if (aw9Var == null) {
                        aw9Var = zv9.d;
                    } else {
                        aw9 aw9Var2 = (aw9) z.b;
                        if (aw9Var2 != null) {
                        }
                    }
                    z.b = aw9Var;
                }
            }
            Bundle bundle2 = p2fVar.a;
            l7f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
