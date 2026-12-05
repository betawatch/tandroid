// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class n0e extends acd {
    public gh0 b;
    public final int c;

    public n0e(gh0 gh0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = gh0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // acd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) ltd.a(parcel, Bundle.CREATOR);
            ltd.c(parcel);
            n4f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            ltd.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            vze vzeVar = (vze) ltd.a(parcel, vze.CREATOR);
            ltd.c(parcel);
            gh0 gh0Var = this.b;
            n4f.i(gh0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            n4f.h(vzeVar);
            gh0Var.B = vzeVar;
            if (gh0Var.x()) {
                uu2 uu2Var = vzeVar.d;
                qt9 z = qt9.z();
                rt9 rt9Var = uu2Var == null ? null : uu2Var.a;
                synchronized (z) {
                    if (rt9Var == null) {
                        rt9Var = qt9.d;
                    } else {
                        rt9 rt9Var2 = (rt9) z.b;
                        if (rt9Var2 != null) {
                        }
                    }
                    z.b = rt9Var;
                }
            }
            Bundle bundle2 = vzeVar.a;
            n4f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
