// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class afd extends m35 {
    public final Bundle F;

    public afd(yf4 yf4Var, t35 t35Var, u35 u35Var, Context context, Looper looper) {
        super(ds7.o3, yf4Var, t35Var, u35Var, context, looper);
        this.F = new Bundle();
    }

    @Override // fh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return queryLocalInterface instanceof ufd ? (ufd) queryLocalInterface : new ufd(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService", (byte) 2);
    }

    @Override // fh0
    public final ab4[] f() {
        return opd.b;
    }

    @Override // fh0
    public final Bundle h() {
        return this.F;
    }

    @Override // fh0
    public final int i() {
        return 17895000;
    }

    @Override // fh0
    public final String l() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // fh0
    public final String n() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override // fh0
    public final boolean p() {
        return true;
    }

    @Override // fh0
    public final boolean x() {
        return true;
    }
}
