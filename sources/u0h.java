// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class u0h extends tcg {
    public ai0 b;
    public final int c;

    public u0h(ai0 ai0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = ai0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // tcg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) utg.a(parcel, Bundle.CREATOR);
            utg.c(parcel);
            c7i.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            utg.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            zzh zzhVar = (zzh) utg.a(parcel, zzh.CREATOR);
            utg.c(parcel);
            ai0 ai0Var = this.b;
            c7i.i(ai0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            c7i.h(zzhVar);
            ai0Var.B = zzhVar;
            if (ai0Var.x()) {
                ms2 ms2Var = zzhVar.d;
                mm9 E1 = mm9.E1();
                nm9 nm9Var = ms2Var == null ? null : ms2Var.a;
                synchronized (E1) {
                    if (nm9Var == null) {
                        nm9Var = mm9.d;
                    } else {
                        nm9 nm9Var2 = (nm9) E1.b;
                        if (nm9Var2 != null) {
                        }
                    }
                    E1.b = nm9Var;
                }
            }
            Bundle bundle2 = zzhVar.a;
            c7i.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
