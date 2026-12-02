// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ied extends s25 {
    public final hed F;

    public ied(Context context, Looper looper, df4 df4Var, hed hedVar, z25 z25Var, a35 a35Var) {
        super(68, df4Var, z25Var, a35Var, context, looper);
        hedVar = hedVar == null ? hed.c : hedVar;
        qob qobVar = new qob((byte) 9, false);
        qobVar.b = Boolean.FALSE;
        hed hedVar2 = hed.c;
        hedVar.getClass();
        qobVar.b = Boolean.valueOf(hedVar.a);
        qobVar.c = hedVar.b;
        qobVar.c = ced.a();
        this.F = new hed(qobVar);
    }

    @Override // sg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof ked ? (ked) queryLocalInterface : new ked(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override // sg0
    public final Bundle h() {
        hed hedVar = this.F;
        hedVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", hedVar.a);
        bundle.putString("log_session_id", hedVar.b);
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
