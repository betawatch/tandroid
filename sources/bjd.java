// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class bjd extends z55 {
    public final pub F;

    public bjd(Context context, Looper looper, hh4 hh4Var, pub pubVar, g65 g65Var, h65 h65Var) {
        super(sv7.s4, hh4Var, g65Var, h65Var, context, looper);
        this.F = pubVar;
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof sid ? (sid) queryLocalInterface : new sid(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // rh0
    public final yb4[] f() {
        return utd.c;
    }

    @Override // rh0
    public final Bundle h() {
        pub pubVar = this.F;
        pubVar.getClass();
        Bundle bundle = new Bundle();
        String str = pubVar.a;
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
