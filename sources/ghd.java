// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ghd extends h55 {
    public final Bundle F;

    public ghd(qg4 qg4Var, n55 n55Var, o55 o55Var, Context context, Looper looper) {
        super(212, qg4Var, n55Var, o55Var, context, looper);
        this.F = new Bundle();
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return queryLocalInterface instanceof aid ? (aid) queryLocalInterface : new aid(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService", (byte) 2);
    }

    @Override // rh0
    public final hb4[] f() {
        return vrd.b;
    }

    @Override // rh0
    public final Bundle h() {
        return this.F;
    }

    @Override // rh0
    public final int i() {
        return 17895000;
    }

    @Override // rh0
    public final String l() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override // rh0
    public final boolean p() {
        return true;
    }

    @Override // rh0
    public final boolean x() {
        return true;
    }
}
