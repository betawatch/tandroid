// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ewd extends yb5 {
    public final r4c F;

    public ewd(Context context, Looper looper, am4 am4Var, r4c r4cVar, ec5 ec5Var, fc5 fc5Var) {
        super(j38.s4, am4Var, ec5Var, fc5Var, context, looper);
        this.F = r4cVar;
    }

    @Override // dj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof uvd ? (uvd) queryLocalInterface : new uvd(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // dj0
    public final pg4[] f() {
        return s6e.c;
    }

    @Override // dj0
    public final Bundle h() {
        r4c r4cVar = this.F;
        r4cVar.getClass();
        Bundle bundle = new Bundle();
        String str = r4cVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // dj0
    public final int i() {
        return 203400000;
    }

    @Override // dj0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // dj0
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // dj0
    public final boolean p() {
        return true;
    }
}
