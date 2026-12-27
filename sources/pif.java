// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pif extends sb5 {
    public final Context F;

    public pif(tl4 tl4Var, yb5 yb5Var, zb5 zb5Var, Context context, Looper looper) {
        super(45, tl4Var, yb5Var, zb5Var, context, looper);
        this.F = context;
    }

    @Override // aj0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof bog ? (bog) queryLocalInterface : new bog(iBinder);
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
