// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rtd extends oa5 {
    public final q2c F;

    public rtd(Context context, Looper looper, wk4 wk4Var, q2c q2cVar, wa5 wa5Var, xa5 xa5Var) {
        super(v18.s4, wk4Var, wa5Var, xa5Var, context, looper);
        this.F = q2cVar;
    }

    @Override // di0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof htd ? (htd) queryLocalInterface : new htd(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // di0
    public final lf4[] f() {
        return d4e.c;
    }

    @Override // di0
    public final Bundle h() {
        q2c q2cVar = this.F;
        q2cVar.getClass();
        Bundle bundle = new Bundle();
        String str = q2cVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // di0
    public final int i() {
        return 203400000;
    }

    @Override // di0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // di0
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // di0
    public final boolean p() {
        return true;
    }
}
