// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mhg extends w45 {
    public final Bundle F;

    public mhg(xf4 xf4Var, c55 c55Var, d55 d55Var, Context context, Looper looper) {
        super(ws7.p3, xf4Var, c55Var, d55Var, context, looper);
        this.F = new Bundle();
    }

    @Override // bi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return queryLocalInterface instanceof gig ? (gig) queryLocalInterface : new gig(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService", (byte) 2);
    }

    @Override // bi0
    public final sa4[] f() {
        return xrg.b;
    }

    @Override // bi0
    public final Bundle h() {
        return this.F;
    }

    @Override // bi0
    public final int i() {
        return 17895000;
    }

    @Override // bi0
    public final String l() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // bi0
    public final String n() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override // bi0
    public final boolean p() {
        return true;
    }

    @Override // bi0
    public final boolean x() {
        return true;
    }
}
