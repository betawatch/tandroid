// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mjd extends w35 {
    public final Context F;

    public mjd(jg4 jg4Var, d45 d45Var, e45 e45Var, Context context, Looper looper) {
        super(45, jg4Var, d45Var, e45Var, context, looper);
        this.F = context;
    }

    @Override // gh0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof dpe ? (dpe) queryLocalInterface : new dpe(iBinder);
    }

    @Override // gh0
    public final int i() {
        return 12200000;
    }

    @Override // gh0
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // gh0
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // gh0
    public final boolean x() {
        return true;
    }
}
