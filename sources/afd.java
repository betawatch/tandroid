// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class afd extends o35 {
    public final Bundle F;

    public afd(ag4 ag4Var, v35 v35Var, w35 w35Var, Context context, Looper looper) {
        super(es7.o3, ag4Var, v35Var, w35Var, context, looper);
        this.F = new Bundle();
    }

    @Override // gh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return queryLocalInterface instanceof ufd ? (ufd) queryLocalInterface : new ufd(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService", (byte) 2);
    }

    @Override // gh0
    public final bb4[] f() {
        return opd.b;
    }

    @Override // gh0
    public final Bundle h() {
        return this.F;
    }

    @Override // gh0
    public final int i() {
        return 17895000;
    }

    @Override // gh0
    public final String l() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // gh0
    public final String n() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override // gh0
    public final boolean p() {
        return true;
    }

    @Override // gh0
    public final boolean x() {
        return true;
    }
}
