// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sbd extends w15 {
    public final Bundle F;

    public sbd(c25 c25Var, d25 d25Var, q0c q0cVar, Context context, Looper looper) {
        super(op7.o3, c25Var, d25Var, q0cVar, context, looper);
        this.F = new Bundle();
    }

    @Override // ih0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return queryLocalInterface instanceof mcd ? (mcd) queryLocalInterface : new mcd(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService", (byte) 2);
    }

    @Override // ih0
    public final da4[] f() {
        return bmd.b;
    }

    @Override // ih0
    public final Bundle h() {
        return this.F;
    }

    @Override // ih0
    public final int i() {
        return 17895000;
    }

    @Override // ih0
    public final String l() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // ih0
    public final String n() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override // ih0
    public final boolean p() {
        return true;
    }

    @Override // ih0
    public final boolean x() {
        return true;
    }
}
