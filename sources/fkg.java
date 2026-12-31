// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fkg extends w45 {
    public final Context F;

    public fkg(xf4 xf4Var, c55 c55Var, d55 d55Var, Context context, Looper looper) {
        super(45, xf4Var, c55Var, d55Var, context, looper);
        this.F = context;
    }

    @Override // bi0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof qph ? (qph) queryLocalInterface : new qph(iBinder);
    }

    @Override // bi0
    public final int i() {
        return 12200000;
    }

    @Override // bi0
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // bi0
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // bi0
    public final boolean x() {
        return true;
    }
}
