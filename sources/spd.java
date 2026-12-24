// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class spd extends k65 {
    public final Context F;

    public spd(eh4 eh4Var, q65 q65Var, r65 r65Var, Context context, Looper looper) {
        super(45, eh4Var, q65Var, r65Var, context, looper);
        this.F = context;
    }

    @Override // rh0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof jve ? (jve) queryLocalInterface : new jve(iBinder);
    }

    @Override // rh0
    public final int i() {
        return 12200000;
    }

    @Override // rh0
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // rh0
    public final boolean x() {
        return true;
    }
}
