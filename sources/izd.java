// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class izd extends yb5 {
    public final Context F;

    public izd(am4 am4Var, ec5 ec5Var, fc5 fc5Var, Context context, Looper looper) {
        super(45, am4Var, ec5Var, fc5Var, context, looper);
        this.F = context;
    }

    @Override // dj0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof v4f ? (v4f) queryLocalInterface : new v4f(iBinder);
    }

    @Override // dj0
    public final int i() {
        return 12200000;
    }

    @Override // dj0
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // dj0
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // dj0
    public final boolean x() {
        return true;
    }
}
