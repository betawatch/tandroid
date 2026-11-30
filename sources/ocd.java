// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ocd extends v15 {
    public final gob F;

    public ocd(Context context, Looper looper, ie4 ie4Var, gob gobVar, b25 b25Var, c25 c25Var) {
        super(lq7.s4, ie4Var, b25Var, c25Var, context, looper);
        this.F = gobVar;
    }

    @Override // hg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof gcd ? (gcd) queryLocalInterface : new gcd(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // hg0
    public final l94[] f() {
        return gnd.c;
    }

    @Override // hg0
    public final Bundle h() {
        gob gobVar = this.F;
        gobVar.getClass();
        Bundle bundle = new Bundle();
        String str = gobVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // hg0
    public final int i() {
        return 203400000;
    }

    @Override // hg0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // hg0
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // hg0
    public final boolean p() {
        return true;
    }
}
