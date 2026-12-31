// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class b1h extends xcg {
    public bi0 b;
    public final int c;

    public b1h(bi0 bi0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = bi0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // xcg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) bug.a(parcel, Bundle.CREATOR);
            bug.c(parcel);
            z6i.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            bug.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            g0i g0iVar = (g0i) bug.a(parcel, g0i.CREATOR);
            bug.c(parcel);
            bi0 bi0Var = this.b;
            z6i.i(bi0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            z6i.h(g0iVar);
            bi0Var.B = g0iVar;
            if (bi0Var.x()) {
                it2 it2Var = g0iVar.d;
                tq9 g0 = tq9.g0();
                uq9 uq9Var = it2Var == null ? null : it2Var.a;
                synchronized (g0) {
                    if (uq9Var == null) {
                        uq9Var = tq9.d;
                    } else {
                        uq9 uq9Var2 = (uq9) g0.b;
                        if (uq9Var2 != null) {
                        }
                    }
                    g0.b = uq9Var;
                }
            }
            Bundle bundle2 = g0iVar.a;
            z6i.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
