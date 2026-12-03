// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class hfd extends o35 {
    public final gfd F;

    public hfd(Context context, Looper looper, ag4 ag4Var, gfd gfdVar, v35 v35Var, w35 w35Var) {
        super(68, ag4Var, v35Var, w35Var, context, looper);
        gfdVar = gfdVar == null ? gfd.c : gfdVar;
        qib qibVar = new qib((byte) 12, false);
        qibVar.b = Boolean.FALSE;
        gfd gfdVar2 = gfd.c;
        gfdVar.getClass();
        qibVar.b = Boolean.valueOf(gfdVar.a);
        qibVar.c = gfdVar.b;
        qibVar.c = bfd.a();
        this.F = new gfd(qibVar);
    }

    @Override // gh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof jfd ? (jfd) queryLocalInterface : new jfd(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override // gh0
    public final Bundle h() {
        gfd gfdVar = this.F;
        gfdVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", gfdVar.a);
        bundle.putString("log_session_id", gfdVar.b);
        return bundle;
    }

    @Override // gh0
    public final int i() {
        return 12800000;
    }

    @Override // gh0
    public final String l() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // gh0
    public final String n() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
