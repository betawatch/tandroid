// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fhd extends h55 {
    public final xsb F;

    public fhd(Context context, Looper looper, rg4 rg4Var, xsb xsbVar, n55 n55Var, o55 o55Var) {
        super(dv7.s4, rg4Var, n55Var, o55Var, context, looper);
        this.F = xsbVar;
    }

    @Override // qh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof wgd ? (wgd) queryLocalInterface : new wgd(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // qh0
    public final ib4[] f() {
        return xrd.c;
    }

    @Override // qh0
    public final Bundle h() {
        xsb xsbVar = this.F;
        xsbVar.getClass();
        Bundle bundle = new Bundle();
        String str = xsbVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // qh0
    public final int i() {
        return 203400000;
    }

    @Override // qh0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // qh0
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // qh0
    public final boolean p() {
        return true;
    }
}
