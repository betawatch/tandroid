// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hhg extends a35 {
    public final Bundle F;

    public hhg(ee4 ee4Var, g35 g35Var, h35 h35Var, Context context, Looper looper) {
        super(jq7.p3, ee4Var, g35Var, h35Var, context, looper);
        this.F = new Bundle();
    }

    @Override // ai0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return queryLocalInterface instanceof big ? (big) queryLocalInterface : new big(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService", (byte) 2);
    }

    @Override // ai0
    public final a94[] f() {
        return qrg.b;
    }

    @Override // ai0
    public final Bundle h() {
        return this.F;
    }

    @Override // ai0
    public final int i() {
        return 17895000;
    }

    @Override // ai0
    public final String l() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // ai0
    public final String n() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override // ai0
    public final boolean p() {
        return true;
    }

    @Override // ai0
    public final boolean x() {
        return true;
    }
}
