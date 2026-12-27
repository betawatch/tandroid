// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kff extends sb5 {
    public final wnd F;

    public kff(Context context, Looper looper, tl4 tl4Var, wnd wndVar, yb5 yb5Var, zb5 zb5Var) {
        super(e38.s4, tl4Var, yb5Var, zb5Var, context, looper);
        this.F = wndVar;
    }

    @Override // aj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof aff ? (aff) queryLocalInterface : new aff(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // aj0
    public final ig4[] f() {
        return cqf.c;
    }

    @Override // aj0
    public final Bundle h() {
        wnd wndVar = this.F;
        wndVar.getClass();
        Bundle bundle = new Bundle();
        String str = wndVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // aj0
    public final int i() {
        return 203400000;
    }

    @Override // aj0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // aj0
    public final boolean p() {
        return true;
    }
}
