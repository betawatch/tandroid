// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class j3e extends xed {
    public rh0 b;
    public final int c;

    public j3e(rh0 rh0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = rh0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // xed
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) hwd.a(parcel, Bundle.CREATOR);
            hwd.c(parcel);
            n7f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            hwd.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            r2f r2fVar = (r2f) hwd.a(parcel, r2f.CREATOR);
            hwd.c(parcel);
            rh0 rh0Var = this.b;
            n7f.i(rh0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            n7f.h(r2fVar);
            rh0Var.B = r2fVar;
            if (rh0Var.x()) {
                ov2 ov2Var = r2fVar.d;
                bw9 z = bw9.z();
                cw9 cw9Var = ov2Var == null ? null : ov2Var.a;
                synchronized (z) {
                    if (cw9Var == null) {
                        cw9Var = bw9.d;
                    } else {
                        cw9 cw9Var2 = (cw9) z.b;
                        if (cw9Var2 != null) {
                        }
                    }
                    z.b = cw9Var;
                }
            }
            Bundle bundle2 = r2fVar.a;
            n7f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
