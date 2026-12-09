// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ohd extends h55 {
    public final Bundle F;

    public ohd(rg4 rg4Var, n55 n55Var, o55 o55Var, Context context, Looper looper) {
        super(212, rg4Var, n55Var, o55Var, context, looper);
        this.F = new Bundle();
    }

    @Override // qh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return queryLocalInterface instanceof iid ? (iid) queryLocalInterface : new iid(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService", (byte) 2);
    }

    @Override // qh0
    public final ib4[] f() {
        return bsd.b;
    }

    @Override // qh0
    public final Bundle h() {
        return this.F;
    }

    @Override // qh0
    public final int i() {
        return 17895000;
    }

    @Override // qh0
    public final String l() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // qh0
    public final String n() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override // qh0
    public final boolean p() {
        return true;
    }

    @Override // qh0
    public final boolean x() {
        return true;
    }
}
