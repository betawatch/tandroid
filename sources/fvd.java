// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class fvd extends vb5 {
    public final Bundle F;

    public fvd(yl4 yl4Var, bc5 bc5Var, cc5 cc5Var, Context context, Looper looper) {
        super(v28.p3, yl4Var, bc5Var, cc5Var, context, looper);
        this.F = new Bundle();
    }

    @Override // dj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return queryLocalInterface instanceof zvd ? (zvd) queryLocalInterface : new zvd(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService", (byte) 2);
    }

    @Override // dj0
    public final ng4[] f() {
        return p5e.b;
    }

    @Override // dj0
    public final Bundle h() {
        return this.F;
    }

    @Override // dj0
    public final int i() {
        return 17895000;
    }

    @Override // dj0
    public final String l() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // dj0
    public final String n() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override // dj0
    public final boolean p() {
        return true;
    }

    @Override // dj0
    public final boolean x() {
        return true;
    }
}
