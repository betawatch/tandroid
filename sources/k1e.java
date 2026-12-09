// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class k1e extends zcd {
    public qh0 b;
    public final int c;

    public k1e(qh0 qh0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = qh0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // zcd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) iud.a(parcel, Bundle.CREATOR);
            iud.c(parcel);
            o5f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            iud.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            t0f t0fVar = (t0f) iud.a(parcel, t0f.CREATOR);
            iud.c(parcel);
            qh0 qh0Var = this.b;
            o5f.i(qh0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            o5f.h(t0fVar);
            qh0Var.B = t0fVar;
            if (qh0Var.x()) {
                dv2 dv2Var = t0fVar.d;
                xu9 I = xu9.I();
                yu9 yu9Var = dv2Var == null ? null : dv2Var.a;
                synchronized (I) {
                    if (yu9Var == null) {
                        yu9Var = xu9.d;
                    } else {
                        yu9 yu9Var2 = (yu9) I.b;
                        if (yu9Var2 != null) {
                        }
                    }
                    I.b = yu9Var;
                }
            }
            Bundle bundle2 = t0fVar.a;
            o5f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
