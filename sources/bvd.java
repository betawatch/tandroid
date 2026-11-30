// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bvd extends r6d {
    public hg0 b;
    public final int c;

    public bvd(hg0 hg0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = hg0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // r6d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) aod.a(parcel, Bundle.CREATOR);
            aod.c(parcel);
            vye.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            aod.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            lue lueVar = (lue) aod.a(parcel, lue.CREATOR);
            aod.c(parcel);
            hg0 hg0Var = this.b;
            vye.i(hg0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            vye.h(lueVar);
            hg0Var.B = lueVar;
            if (hg0Var.x()) {
                ht2 ht2Var = lueVar.d;
                kp9 I0 = kp9.I0();
                lp9 lp9Var = ht2Var == null ? null : ht2Var.a;
                synchronized (I0) {
                    if (lp9Var == null) {
                        lp9Var = kp9.d;
                    } else {
                        lp9 lp9Var2 = (lp9) I0.b;
                        if (lp9Var2 != null) {
                        }
                    }
                    I0.b = lp9Var;
                }
            }
            Bundle bundle2 = lueVar.a;
            vye.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
