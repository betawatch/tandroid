// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ped extends w15 {
    public final Context F;

    public ped(c25 c25Var, d25 d25Var, q0c q0cVar, Context context, Looper looper) {
        super(45, c25Var, d25Var, q0cVar, context, looper);
        this.F = context;
    }

    @Override // ih0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof hke ? (hke) queryLocalInterface : new hke(iBinder);
    }

    @Override // ih0
    public final int i() {
        return 12200000;
    }

    @Override // ih0
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // ih0
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // ih0
    public final boolean x() {
        return true;
    }
}
