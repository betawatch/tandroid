// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qed extends m35 {
    public final gqb F;

    public qed(Context context, Looper looper, yf4 yf4Var, gqb gqbVar, t35 t35Var, u35 u35Var) {
        super(ds7.s4, yf4Var, t35Var, u35Var, context, looper);
        this.F = gqbVar;
    }

    @Override // fh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof ied ? (ied) queryLocalInterface : new ied(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // fh0
    public final ab4[] f() {
        return kpd.c;
    }

    @Override // fh0
    public final Bundle h() {
        gqb gqbVar = this.F;
        gqbVar.getClass();
        Bundle bundle = new Bundle();
        String str = gqbVar.a;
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
