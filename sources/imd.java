// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class imd extends z55 {
    public final Context F;

    public imd(hh4 hh4Var, g65 g65Var, h65 h65Var, Context context, Looper looper) {
        super(45, hh4Var, g65Var, h65Var, context, looper);
        this.F = context;
    }

    @Override // rh0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof zre ? (zre) queryLocalInterface : new zre(iBinder);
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
