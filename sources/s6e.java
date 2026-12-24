// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class s6e extends hid {
    public rh0 b;
    public final int c;

    public s6e(rh0 rh0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = rh0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // hid
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) rzd.a(parcel, Bundle.CREATOR);
            rzd.c(parcel);
            raf.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            rzd.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            z5f z5fVar = (z5f) rzd.a(parcel, z5f.CREATOR);
            rzd.c(parcel);
            rh0 rh0Var = this.b;
            raf.i(rh0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            raf.h(z5fVar);
            rh0Var.B = z5fVar;
            if (rh0Var.x()) {
                mv2 mv2Var = z5fVar.d;
                vx9 a0 = vx9.a0();
                wx9 wx9Var = mv2Var == null ? null : mv2Var.a;
                synchronized (a0) {
                    if (wx9Var == null) {
                        wx9Var = vx9.d;
                    } else {
                        wx9 wx9Var2 = (wx9) a0.b;
                        if (wx9Var2 != null) {
                        }
                    }
                    a0.b = wx9Var;
                }
            }
            Bundle bundle2 = z5fVar.a;
            raf.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
