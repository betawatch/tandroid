// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ahf extends rb5 {
    public final Context F;

    public ahf(sl4 sl4Var, xb5 xb5Var, yb5 yb5Var, Context context, Looper looper) {
        super(45, sl4Var, xb5Var, yb5Var, context, looper);
        this.F = context;
    }

    @Override // aj0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof mmg ? (mmg) queryLocalInterface : new mmg(iBinder);
    }

    @Override // aj0
    public final int i() {
        return 12200000;
    }

    @Override // aj0
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // aj0
    public final boolean x() {
        return true;
    }
}
