// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class red extends n35 {
    public final hqb F;

    public red(Context context, Looper looper, zf4 zf4Var, hqb hqbVar, u35 u35Var, v35 v35Var) {
        super(es7.s4, zf4Var, u35Var, v35Var, context, looper);
        this.F = hqbVar;
    }

    @Override // fh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof jed ? (jed) queryLocalInterface : new jed(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // fh0
    public final bb4[] f() {
        return lpd.c;
    }

    @Override // fh0
    public final Bundle h() {
        hqb hqbVar = this.F;
        hqbVar.getClass();
        Bundle bundle = new Bundle();
        String str = hqbVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // fh0
    public final int i() {
        return 203400000;
    }

    @Override // fh0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // fh0
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // fh0
    public final boolean p() {
        return true;
    }
}
