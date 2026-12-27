// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nef extends rb5 {
    public final mef F;

    public nef(Context context, Looper looper, sl4 sl4Var, mef mefVar, xb5 xb5Var, yb5 yb5Var) {
        super(68, sl4Var, xb5Var, yb5Var, context, looper);
        mefVar = mefVar == null ? mef.c : mefVar;
        m7b m7bVar = new m7b((byte) 14, false);
        m7bVar.b = Boolean.FALSE;
        mef mefVar2 = mef.c;
        mefVar.getClass();
        m7bVar.b = Boolean.valueOf(mefVar.a);
        m7bVar.c = mefVar.b;
        m7bVar.c = hef.a();
        this.F = new mef(m7bVar);
    }

    @Override // aj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof pef ? (pef) queryLocalInterface : new pef(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override // aj0
    public final Bundle h() {
        mef mefVar = this.F;
        mefVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", mefVar.a);
        bundle.putString("log_session_id", mefVar.b);
        return bundle;
    }

    @Override // aj0
    public final int i() {
        return 12800000;
    }

    @Override // aj0
    public final String l() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
