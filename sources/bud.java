// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bud extends oa5 {
    public final Bundle F;

    public bud(wk4 wk4Var, wa5 wa5Var, xa5 xa5Var, Context context, Looper looper) {
        super(212, wk4Var, wa5Var, xa5Var, context, looper);
        this.F = new Bundle();
    }

    @Override // di0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return queryLocalInterface instanceof vud ? (vud) queryLocalInterface : new vud(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService", (byte) 2);
    }

    @Override // di0
    public final lf4[] f() {
        return h4e.b;
    }

    @Override // di0
    public final Bundle h() {
        return this.F;
    }

    @Override // di0
    public final int i() {
        return 17895000;
    }

    @Override // di0
    public final String l() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // di0
    public final String n() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override // di0
    public final boolean p() {
        return true;
    }

    @Override // di0
    public final boolean x() {
        return true;
    }
}
