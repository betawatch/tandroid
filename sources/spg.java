// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class spg extends n1g {
    public hi0 b;
    public final int c;

    public spg(hi0 hi0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = hi0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // n1g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) sig.a(parcel, Bundle.CREATOR);
            sig.c(parcel);
            dvh.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            sig.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            yoh yohVar = (yoh) sig.a(parcel, yoh.CREATOR);
            sig.c(parcel);
            hi0 hi0Var = this.b;
            dvh.i(hi0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            dvh.h(yohVar);
            hi0Var.B = yohVar;
            if (hi0Var.x()) {
                xu2 xu2Var = yohVar.d;
                yu9 I0 = yu9.I0();
                zu9 zu9Var = xu2Var == null ? null : xu2Var.a;
                synchronized (I0) {
                    if (zu9Var == null) {
                        zu9Var = yu9.d;
                    } else {
                        zu9 zu9Var2 = (zu9) I0.b;
                        if (zu9Var2 != null) {
                        }
                    }
                    I0.b = zu9Var;
                }
            }
            Bundle bundle2 = yohVar.a;
            dvh.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
