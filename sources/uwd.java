// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class uwd extends oa5 {
    public final Context F;

    public uwd(wk4 wk4Var, wa5 wa5Var, xa5 xa5Var, Context context, Looper looper) {
        super(45, wk4Var, wa5Var, xa5Var, context, looper);
        this.F = context;
    }

    @Override // di0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof h2f ? (h2f) queryLocalInterface : new h2f(iBinder);
    }

    @Override // di0
    public final int i() {
        return 12200000;
    }

    @Override // di0
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // di0
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // di0
    public final boolean x() {
        return true;
    }
}
