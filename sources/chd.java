// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class chd extends c45 {
    public final bhd F;

    public chd(Context context, Looper looper, ng4 ng4Var, bhd bhdVar, j45 j45Var, k45 k45Var) {
        super(68, ng4Var, j45Var, k45Var, context, looper);
        bhdVar = bhdVar == null ? bhd.c : bhdVar;
        bec becVar = new bec((byte) 10, false);
        becVar.b = Boolean.FALSE;
        bhd bhdVar2 = bhd.c;
        bhdVar.getClass();
        becVar.b = Boolean.valueOf(bhdVar.a);
        becVar.c = bhdVar.b;
        becVar.c = wgd.a();
        this.F = new bhd(becVar);
    }

    @Override // kh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof ehd ? (ehd) queryLocalInterface : new ehd(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override // kh0
    public final Bundle h() {
        bhd bhdVar = this.F;
        bhdVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", bhdVar.a);
        bundle.putString("log_session_id", bhdVar.b);
        return bundle;
    }

    @Override // kh0
    public final int i() {
        return 12800000;
    }

    @Override // kh0
    public final String l() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // kh0
    public final String n() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
