// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ifd extends n35 {
    public final hfd F;

    public ifd(Context context, Looper looper, zf4 zf4Var, hfd hfdVar, u35 u35Var, v35 v35Var) {
        super(68, zf4Var, u35Var, v35Var, context, looper);
        hfdVar = hfdVar == null ? hfd.c : hfdVar;
        qib qibVar = new qib((byte) 12, false);
        qibVar.b = Boolean.FALSE;
        hfd hfdVar2 = hfd.c;
        hfdVar.getClass();
        qibVar.b = Boolean.valueOf(hfdVar.a);
        qibVar.c = hfdVar.b;
        qibVar.c = cfd.a();
        this.F = new hfd(qibVar);
    }

    @Override // fh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof kfd ? (kfd) queryLocalInterface : new kfd(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override // fh0
    public final Bundle h() {
        hfd hfdVar = this.F;
        hfdVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", hfdVar.a);
        bundle.putString("log_session_id", hfdVar.b);
        return bundle;
    }

    @Override // fh0
    public final int i() {
        return 12800000;
    }

    @Override // fh0
    public final String l() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // fh0
    public final String n() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
