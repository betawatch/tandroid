// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kmd extends b65 {
    public final Context F;

    public kmd(hh4 hh4Var, i65 i65Var, j65 j65Var, Context context, Looper looper) {
        super(45, hh4Var, i65Var, j65Var, context, looper);
        this.F = context;
    }

    @Override // rh0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof bse ? (bse) queryLocalInterface : new bse(iBinder);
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
