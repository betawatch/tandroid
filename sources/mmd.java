// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class mmd extends k65 {
    public final xwb F;

    public mmd(Context context, Looper looper, eh4 eh4Var, xwb xwbVar, q65 q65Var, r65 r65Var) {
        super(xw7.s4, eh4Var, q65Var, r65Var, context, looper);
        this.F = xwbVar;
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof emd ? (emd) queryLocalInterface : new emd(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // rh0
    public final vb4[] f() {
        return bxd.c;
    }

    @Override // rh0
    public final Bundle h() {
        xwb xwbVar = this.F;
        xwbVar.getClass();
        Bundle bundle = new Bundle();
        String str = xwbVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // rh0
    public final int i() {
        return 203400000;
    }

    @Override // rh0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // rh0
    public final boolean p() {
        return true;
    }
}
