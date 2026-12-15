// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class sjd extends z55 {
    public final rjd F;

    public sjd(Context context, Looper looper, hh4 hh4Var, rjd rjdVar, g65 g65Var, h65 h65Var) {
        super(68, hh4Var, g65Var, h65Var, context, looper);
        rjdVar = rjdVar == null ? rjd.c : rjdVar;
        sgc sgcVar = new sgc((byte) 10, false);
        sgcVar.b = Boolean.FALSE;
        rjd rjdVar2 = rjd.c;
        rjdVar.getClass();
        sgcVar.b = Boolean.valueOf(rjdVar.a);
        sgcVar.c = rjdVar.b;
        sgcVar.c = mjd.a();
        this.F = new rjd(sgcVar);
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof ujd ? (ujd) queryLocalInterface : new ujd(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override // rh0
    public final Bundle h() {
        rjd rjdVar = this.F;
        rjdVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", rjdVar.a);
        bundle.putString("log_session_id", rjdVar.b);
        return bundle;
    }

    @Override // rh0
    public final int i() {
        return 12800000;
    }

    @Override // rh0
    public final String l() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
