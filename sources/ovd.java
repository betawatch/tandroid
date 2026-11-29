// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ovd extends d7d {
    public ih0 b;
    public final int c;

    public ovd(ih0 ih0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = ih0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // d7d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) mod.a(parcel, Bundle.CREATOR);
            mod.c(parcel);
            hze.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            mod.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            xue xueVar = (xue) mod.a(parcel, xue.CREATOR);
            mod.c(parcel);
            ih0 ih0Var = this.b;
            hze.i(ih0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            hze.h(xueVar);
            ih0Var.B = xueVar;
            if (ih0Var.x()) {
                eu2 eu2Var = xueVar.d;
                tp9 E0 = tp9.E0();
                up9 up9Var = eu2Var == null ? null : eu2Var.a;
                synchronized (E0) {
                    if (up9Var == null) {
                        up9Var = tp9.d;
                    } else {
                        up9 up9Var2 = (up9) E0.b;
                        if (up9Var2 != null) {
                        }
                    }
                    E0.b = up9Var;
                }
            }
            Bundle bundle2 = xueVar.a;
            hze.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
