// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ggd extends w35 {
    public final urb F;

    public ggd(Context context, Looper looper, jg4 jg4Var, urb urbVar, d45 d45Var, e45 e45Var) {
        super(rt7.s4, jg4Var, d45Var, e45Var, context, looper);
        this.F = urbVar;
    }

    @Override // gh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof xfd ? (xfd) queryLocalInterface : new xfd(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // gh0
    public final ab4[] f() {
        return ard.c;
    }

    @Override // gh0
    public final Bundle h() {
        urb urbVar = this.F;
        urbVar.getClass();
        Bundle bundle = new Bundle();
        String str = urbVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // gh0
    public final int i() {
        return 203400000;
    }

    @Override // gh0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // gh0
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // gh0
    public final boolean p() {
        return true;
    }
}
