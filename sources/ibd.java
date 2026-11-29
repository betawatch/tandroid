// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ibd extends w15 {
    public final knb F;

    public ibd(Context context, Looper looper, q0c q0cVar, knb knbVar, c25 c25Var, d25 d25Var) {
        super(op7.s4, c25Var, d25Var, q0cVar, context, looper);
        this.F = knbVar;
    }

    @Override // ih0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof abd ? (abd) queryLocalInterface : new abd(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // ih0
    public final da4[] f() {
        return wld.c;
    }

    @Override // ih0
    public final Bundle h() {
        knb knbVar = this.F;
        knbVar.getClass();
        Bundle bundle = new Bundle();
        String str = knbVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // ih0
    public final int i() {
        return 203400000;
    }

    @Override // ih0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // ih0
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // ih0
    public final boolean p() {
        return true;
    }
}
