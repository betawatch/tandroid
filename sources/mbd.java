// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class mbd extends a15 {
    public final lbd F;

    public mbd(Context context, Looper looper, f0c f0cVar, lbd lbdVar, h15 h15Var, i15 i15Var) {
        super(68, h15Var, i15Var, f0cVar, context, looper);
        lbdVar = lbdVar == null ? lbd.c : lbdVar;
        qkc qkcVar = new qkc((byte) 7, false);
        qkcVar.b = Boolean.FALSE;
        lbd lbdVar2 = lbd.c;
        lbdVar.getClass();
        qkcVar.b = Boolean.valueOf(lbdVar.a);
        qkcVar.c = lbdVar.b;
        qkcVar.c = gbd.a();
        this.F = new lbd(qkcVar);
    }

    @Override // hg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof obd ? (obd) queryLocalInterface : new obd(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override // hg0
    public final Bundle h() {
        lbd lbdVar = this.F;
        lbdVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", lbdVar.a);
        bundle.putString("log_session_id", lbdVar.b);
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
