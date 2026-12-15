// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class djd extends b65 {
    public final rub F;

    public djd(Context context, Looper looper, hh4 hh4Var, rub rubVar, i65 i65Var, j65 j65Var) {
        super(uv7.s4, hh4Var, i65Var, j65Var, context, looper);
        this.F = rubVar;
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof uid ? (uid) queryLocalInterface : new uid(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // rh0
    public final yb4[] f() {
        return wtd.c;
    }

    @Override // rh0
    public final Bundle h() {
        rub rubVar = this.F;
        rubVar.getClass();
        Bundle bundle = new Bundle();
        String str = rubVar.a;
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
