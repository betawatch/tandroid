// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rdd extends t25 {
    public final mpb F;

    public rdd(Context context, Looper looper, ef4 ef4Var, mpb mpbVar, a35 a35Var, b35 b35Var) {
        super(nr7.s4, ef4Var, a35Var, b35Var, context, looper);
        this.F = mpbVar;
    }

    @Override // sg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof jdd ? (jdd) queryLocalInterface : new jdd(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // sg0
    public final ha4[] f() {
        return kod.c;
    }

    @Override // sg0
    public final Bundle h() {
        mpb mpbVar = this.F;
        mpbVar.getClass();
        Bundle bundle = new Bundle();
        String str = mpbVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // sg0
    public final int i() {
        return 203400000;
    }

    @Override // sg0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // sg0
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // sg0
    public final boolean p() {
        return true;
    }
}
