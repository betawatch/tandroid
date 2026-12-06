// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class r0e extends gcd {
    public kh0 b;
    public final int c;

    public r0e(kh0 kh0Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 6);
        this.b = kh0Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r5.a >= r9.a) goto L24;
     */
    @Override // gcd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) qtd.a(parcel, Bundle.CREATOR);
            qtd.c(parcel);
            r4f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt, readStrongBinder, bundle, this.c);
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            qtd.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            zze zzeVar = (zze) qtd.a(parcel, zze.CREATOR);
            qtd.c(parcel);
            kh0 kh0Var = this.b;
            r4f.i(kh0Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            r4f.h(zzeVar);
            kh0Var.B = zzeVar;
            if (kh0Var.x()) {
                yu2 yu2Var = zzeVar.d;
                bu9 m = bu9.m();
                cu9 cu9Var = yu2Var == null ? null : yu2Var.a;
                synchronized (m) {
                    if (cu9Var == null) {
                        cu9Var = bu9.d;
                    } else {
                        cu9 cu9Var2 = (cu9) m.b;
                        if (cu9Var2 != null) {
                        }
                    }
                    m.b = cu9Var;
                }
            }
            Bundle bundle2 = zzeVar.a;
            r4f.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.b.u(readInt2, readStrongBinder2, bundle2, this.c);
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
