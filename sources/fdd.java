// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fdd extends v15 {
    public final edd F;

    public fdd(Context context, Looper looper, ie4 ie4Var, edd eddVar, b25 b25Var, c25 c25Var) {
        super(68, ie4Var, b25Var, c25Var, context, looper);
        eddVar = eddVar == null ? edd.c : eddVar;
        ylc ylcVar = new ylc((byte) 7, false);
        ylcVar.b = Boolean.FALSE;
        edd eddVar2 = edd.c;
        eddVar.getClass();
        ylcVar.b = Boolean.valueOf(eddVar.a);
        ylcVar.c = eddVar.b;
        ylcVar.c = zcd.a();
        this.F = new edd(ylcVar);
    }

    @Override // hg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof hdd ? (hdd) queryLocalInterface : new hdd(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override // hg0
    public final Bundle h() {
        edd eddVar = this.F;
        eddVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", eddVar.a);
        bundle.putString("log_session_id", eddVar.b);
        return bundle;
    }

    @Override // hg0
    public final int i() {
        return 12800000;
    }

    @Override // hg0
    public final String l() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // hg0
    public final String n() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
