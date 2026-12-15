// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qjd extends y55 {
    public final pjd F;

    public qjd(Context context, Looper looper, gh4 gh4Var, pjd pjdVar, f65 f65Var, g65 g65Var) {
        super(68, gh4Var, f65Var, g65Var, context, looper);
        pjdVar = pjdVar == null ? pjd.c : pjdVar;
        qgc qgcVar = new qgc((byte) 10, false);
        qgcVar.b = Boolean.FALSE;
        pjd pjdVar2 = pjd.c;
        pjdVar.getClass();
        qgcVar.b = Boolean.valueOf(pjdVar.a);
        qgcVar.c = pjdVar.b;
        qgcVar.c = kjd.a();
        this.F = new pjd(qgcVar);
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof sjd ? (sjd) queryLocalInterface : new sjd(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override // rh0
    public final Bundle h() {
        pjd pjdVar = this.F;
        pjdVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", pjdVar.a);
        bundle.putString("log_session_id", pjdVar.b);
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
