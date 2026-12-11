// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dkd extends h55 {
    public final Context F;

    public dkd(qg4 qg4Var, n55 n55Var, o55 o55Var, Context context, Looper looper) {
        super(45, qg4Var, n55Var, o55Var, context, looper);
        this.F = context;
    }

    @Override // rh0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof upe ? (upe) queryLocalInterface : new upe(iBinder);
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
