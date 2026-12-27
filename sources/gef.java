// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gef extends rb5 {
    public final Bundle F;

    public gef(sl4 sl4Var, xb5 xb5Var, yb5 yb5Var, Context context, Looper looper) {
        super(q28.p3, sl4Var, xb5Var, yb5Var, context, looper);
        this.F = new Bundle();
    }

    @Override // aj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return queryLocalInterface instanceof aff ? (aff) queryLocalInterface : new aff(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService", (byte) 2);
    }

    @Override // aj0
    public final hg4[] f() {
        return rof.b;
    }

    @Override // aj0
    public final Bundle h() {
        return this.F;
    }

    @Override // aj0
    public final int i() {
        return 17895000;
    }

    @Override // aj0
    public final String l() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override // aj0
    public final boolean p() {
        return true;
    }

    @Override // aj0
    public final boolean x() {
        return true;
    }
}
