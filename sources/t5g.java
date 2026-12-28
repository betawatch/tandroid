// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class t5g extends p75 {
    public final ife F;

    public t5g(Context context, Looper looper, ai4 ai4Var, ife ifeVar, w75 w75Var, x75 x75Var) {
        super(yv7.s4, ai4Var, w75Var, x75Var, context, looper);
        this.F = ifeVar;
    }

    @Override // hi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof k5g ? (k5g) queryLocalInterface : new k5g(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // hi0
    public final sc4[] f() {
        return kgg.c;
    }

    @Override // hi0
    public final Bundle h() {
        ife ifeVar = this.F;
        ifeVar.getClass();
        Bundle bundle = new Bundle();
        String str = ifeVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // hi0
    public final int i() {
        return 203400000;
    }

    @Override // hi0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // hi0
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // hi0
    public final boolean p() {
        return true;
    }
}
