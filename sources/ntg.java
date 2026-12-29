// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ntg extends h5g {
    public hi0 b;
    public final int c;

    public ntg(hi0 hi0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = hi0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // h5g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) mmg.a(parcel, Bundle.CREATOR);
            mmg.c(parcel);
            ryh.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            mmg.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            ssh sshVar = (ssh) mmg.a(parcel, ssh.CREATOR);
            mmg.c(parcel);
            hi0 hi0Var = this.b;
            ryh.i(hi0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            ryh.h(sshVar);
            hi0Var.B = sshVar;
            if (hi0Var.x()) {
                yu2 yu2Var = sshVar.d;
                sw9 I0 = sw9.I0();
                tw9 tw9Var = yu2Var == null ? null : yu2Var.a;
                synchronized (I0) {
                    if (tw9Var == null) {
                        tw9Var = sw9.d;
                    } else {
                        tw9 tw9Var2 = (tw9) I0.b;
                        if (tw9Var2 != null) {
                        }
                    }
                    I0.b = tw9Var;
                }
            }
            Bundle bundle2 = sshVar.a;
            ryh.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
