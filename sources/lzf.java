// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lzf extends dbf {
    public aj0 b;
    public final int c;

    public lzf(aj0 aj0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = aj0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // dbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) ksf.a(parcel, Bundle.CREATOR);
            ksf.c(parcel);
            g4h.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            ksf.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            ryg rygVar = (ryg) ksf.a(parcel, ryg.CREATOR);
            ksf.c(parcel);
            aj0 aj0Var = this.b;
            g4h.i(aj0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            g4h.h(rygVar);
            aj0Var.B = rygVar;
            if (aj0Var.x()) {
                px2 px2Var = rygVar.d;
                g4a C = g4a.C();
                h4a h4aVar = px2Var == null ? null : px2Var.a;
                synchronized (C) {
                    if (h4aVar == null) {
                        h4aVar = g4a.d;
                    } else {
                        h4a h4aVar2 = (h4a) C.b;
                        if (h4aVar2 != null) {
                        }
                    }
                    C.b = h4aVar;
                }
            }
            Bundle bundle2 = rygVar.a;
            g4h.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
