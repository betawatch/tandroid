// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class bfd extends n35 {
    public final Bundle F;

    public bfd(zf4 zf4Var, u35 u35Var, v35 v35Var, Context context, Looper looper) {
        super(es7.o3, zf4Var, u35Var, v35Var, context, looper);
        this.F = new Bundle();
    }

    @Override // fh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return queryLocalInterface instanceof vfd ? (vfd) queryLocalInterface : new vfd(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService", (byte) 2);
    }

    @Override // fh0
    public final bb4[] f() {
        return ppd.b;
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
