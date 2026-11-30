// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class uwd extends j8d {
    public hg0 b;
    public final int c;

    public uwd(hg0 hg0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = hg0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // j8d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) spd.a(parcel, Bundle.CREATOR);
            spd.c(parcel);
            r0f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            spd.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            ewe eweVar = (ewe) spd.a(parcel, ewe.CREATOR);
            spd.c(parcel);
            hg0 hg0Var = this.b;
            r0f.i(hg0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            r0f.h(eweVar);
            hg0Var.B = eweVar;
            if (hg0Var.x()) {
                it2 it2Var = eweVar.d;
                rq9 E0 = rq9.E0();
                sq9 sq9Var = it2Var == null ? null : it2Var.a;
                synchronized (E0) {
                    if (sq9Var == null) {
                        sq9Var = rq9.d;
                    } else {
                        sq9 sq9Var2 = (sq9) E0.b;
                        if (sq9Var2 != null) {
                        }
                    }
                    E0.b = sq9Var;
                }
            }
            Bundle bundle2 = eweVar.a;
            r0f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
