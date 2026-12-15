// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class v2e extends ked {
    public rh0 b;
    public final int c;

    public v2e(rh0 rh0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = rh0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // ked
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) tvd.a(parcel, Bundle.CREATOR);
            tvd.c(parcel);
            z6f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            tvd.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            d2f d2fVar = (d2f) tvd.a(parcel, d2f.CREATOR);
            tvd.c(parcel);
            rh0 rh0Var = this.b;
            z6f.i(rh0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            z6f.h(d2fVar);
            rh0Var.B = d2fVar;
            if (rh0Var.x()) {
                ov2 ov2Var = d2fVar.d;
                vv9 z = vv9.z();
                wv9 wv9Var = ov2Var == null ? null : ov2Var.a;
                synchronized (z) {
                    if (wv9Var == null) {
                        wv9Var = vv9.d;
                    } else {
                        wv9 wv9Var2 = (wv9) z.b;
                        if (wv9Var2 != null) {
                        }
                    }
                    z.b = wv9Var;
                }
            }
            Bundle bundle2 = d2fVar.a;
            z6f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
