// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class eag extends q75 {
    public final dag F;

    public eag(Context context, Looper looper, bi4 bi4Var, dag dagVar, x75 x75Var, y75 y75Var) {
        super(68, bi4Var, x75Var, y75Var, context, looper);
        dagVar = dagVar == null ? dag.c : dagVar;
        uk9 uk9Var = new uk9((byte) 21, false);
        uk9Var.b = Boolean.FALSE;
        dag dagVar2 = dag.c;
        dagVar.getClass();
        uk9Var.b = Boolean.valueOf(dagVar.a);
        uk9Var.c = dagVar.b;
        uk9Var.c = y9g.a();
        this.F = new dag(uk9Var);
    }

    @Override // hi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof gag ? (gag) queryLocalInterface : new gag(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override // hi0
    public final Bundle h() {
        dag dagVar = this.F;
        dagVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", dagVar.a);
        bundle.putString("log_session_id", dagVar.b);
        return bundle;
    }

    @Override // hi0
    public final int i() {
        return 12800000;
    }

    @Override // hi0
    public final String l() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // hi0
    public final String n() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
