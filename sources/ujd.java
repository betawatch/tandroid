// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ujd extends b65 {
    public final tjd F;

    public ujd(Context context, Looper looper, hh4 hh4Var, tjd tjdVar, i65 i65Var, j65 j65Var) {
        super(68, hh4Var, i65Var, j65Var, context, looper);
        tjdVar = tjdVar == null ? tjd.c : tjdVar;
        ugc ugcVar = new ugc((byte) 10, false);
        ugcVar.b = Boolean.FALSE;
        tjd tjdVar2 = tjd.c;
        tjdVar.getClass();
        ugcVar.b = Boolean.valueOf(tjdVar.a);
        ugcVar.c = tjdVar.b;
        ugcVar.c = ojd.a();
        this.F = new tjd(ugcVar);
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof wjd ? (wjd) queryLocalInterface : new wjd(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override // rh0
    public final Bundle h() {
        tjd tjdVar = this.F;
        tjdVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", tjdVar.a);
        bundle.putString("log_session_id", tjdVar.b);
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
