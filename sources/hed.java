// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hed extends t25 {
    public final ged F;

    public hed(Context context, Looper looper, ef4 ef4Var, ged gedVar, a35 a35Var, b35 b35Var) {
        super(68, ef4Var, a35Var, b35Var, context, looper);
        gedVar = gedVar == null ? ged.c : gedVar;
        pob pobVar = new pob((byte) 9, false);
        pobVar.b = Boolean.FALSE;
        ged gedVar2 = ged.c;
        gedVar.getClass();
        pobVar.b = Boolean.valueOf(gedVar.a);
        pobVar.c = gedVar.b;
        pobVar.c = bed.a();
        this.F = new ged(pobVar);
    }

    @Override // sg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof jed ? (jed) queryLocalInterface : new jed(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override // sg0
    public final Bundle h() {
        ged gedVar = this.F;
        gedVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", gedVar.a);
        bundle.putString("log_session_id", gedVar.b);
        return bundle;
    }

    @Override // sg0
    public final int i() {
        return 12800000;
    }

    @Override // sg0
    public final String l() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // sg0
    public final String n() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
