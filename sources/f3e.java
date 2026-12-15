// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class f3e extends ted {
    public rh0 b;
    public final int c;

    public f3e(rh0 rh0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = rh0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // ted
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) dwd.a(parcel, Bundle.CREATOR);
            dwd.c(parcel);
            j7f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            dwd.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            n2f n2fVar = (n2f) dwd.a(parcel, n2f.CREATOR);
            dwd.c(parcel);
            rh0 rh0Var = this.b;
            j7f.i(rh0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            j7f.h(n2fVar);
            rh0Var.B = n2fVar;
            if (rh0Var.x()) {
                ov2 ov2Var = n2fVar.d;
                yv9 z = yv9.z();
                zv9 zv9Var = ov2Var == null ? null : ov2Var.a;
                synchronized (z) {
                    if (zv9Var == null) {
                        zv9Var = yv9.d;
                    } else {
                        zv9 zv9Var2 = (zv9) z.b;
                        if (zv9Var2 != null) {
                        }
                    }
                    z.b = zv9Var;
                }
            }
            Bundle bundle2 = n2fVar.a;
            j7f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
