// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class sdd extends s25 {
    public final opb F;

    public sdd(Context context, Looper looper, df4 df4Var, opb opbVar, z25 z25Var, a35 a35Var) {
        super(or7.s4, df4Var, z25Var, a35Var, context, looper);
        this.F = opbVar;
    }

    @Override // sg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof kdd ? (kdd) queryLocalInterface : new kdd(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // sg0
    public final ga4[] f() {
        return lod.c;
    }

    @Override // sg0
    public final Bundle h() {
        opb opbVar = this.F;
        opbVar.getClass();
        Bundle bundle = new Bundle();
        String str = opbVar.a;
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
