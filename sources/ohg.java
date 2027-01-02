// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ohg extends a35 {
    public final nhg F;

    public ohg(Context context, Looper looper, ee4 ee4Var, nhg nhgVar, g35 g35Var, h35 h35Var) {
        super(68, ee4Var, g35Var, h35Var, context, looper);
        nhgVar = nhgVar == null ? nhg.c : nhgVar;
        ubg ubgVar = new ubg((byte) 4, false);
        ubgVar.b = Boolean.FALSE;
        nhg nhgVar2 = nhg.c;
        nhgVar.getClass();
        ubgVar.b = Boolean.valueOf(nhgVar.a);
        ubgVar.c = nhgVar.b;
        ubgVar.c = ihg.a();
        this.F = new nhg(ubgVar);
    }

    @Override // ai0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof qhg ? (qhg) queryLocalInterface : new qhg(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override // ai0
    public final Bundle h() {
        nhg nhgVar = this.F;
        nhgVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", nhgVar.a);
        bundle.putString("log_session_id", nhgVar.b);
        return bundle;
    }

    @Override // ai0
    public final int i() {
        return 12800000;
    }

    @Override // ai0
    public final String l() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // ai0
    public final String n() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
