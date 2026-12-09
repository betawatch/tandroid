// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class lkd extends h55 {
    public final Context F;

    public lkd(rg4 rg4Var, n55 n55Var, o55 o55Var, Context context, Looper looper) {
        super(45, rg4Var, n55Var, o55Var, context, looper);
        this.F = context;
    }

    @Override // qh0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof cqe ? (cqe) queryLocalInterface : new cqe(iBinder);
    }

    @Override // qh0
    public final int i() {
        return 12200000;
    }

    @Override // qh0
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // qh0
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // qh0
    public final boolean x() {
        return true;
    }
}
