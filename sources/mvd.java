// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mvd extends vb5 {
    public final lvd F;

    public mvd(Context context, Looper looper, yl4 yl4Var, lvd lvdVar, bc5 bc5Var, cc5 cc5Var) {
        super(68, yl4Var, bc5Var, cc5Var, context, looper);
        lvdVar = lvdVar == null ? lvd.c : lvdVar;
        t7b t7bVar = new t7b((byte) 14, false);
        t7bVar.b = Boolean.FALSE;
        lvd lvdVar2 = lvd.c;
        lvdVar.getClass();
        t7bVar.b = Boolean.valueOf(lvdVar.a);
        t7bVar.c = lvdVar.b;
        t7bVar.c = gvd.a();
        this.F = new lvd(t7bVar);
    }

    @Override // dj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof ovd ? (ovd) queryLocalInterface : new ovd(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override // dj0
    public final Bundle h() {
        lvd lvdVar = this.F;
        lvdVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", lvdVar.a);
        bundle.putString("log_session_id", lvdVar.b);
        return bundle;
    }

    @Override // dj0
    public final int i() {
        return 12800000;
    }

    @Override // dj0
    public final String l() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // dj0
    public final String n() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
