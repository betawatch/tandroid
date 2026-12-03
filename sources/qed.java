// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class qed extends o35 {
    public final hqb F;

    public qed(Context context, Looper looper, ag4 ag4Var, hqb hqbVar, v35 v35Var, w35 w35Var) {
        super(es7.s4, ag4Var, v35Var, w35Var, context, looper);
        this.F = hqbVar;
    }

    @Override // gh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof ied ? (ied) queryLocalInterface : new ied(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // gh0
    public final bb4[] f() {
        return kpd.c;
    }

    @Override // gh0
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
