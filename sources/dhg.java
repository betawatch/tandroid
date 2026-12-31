// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dhg extends w45 {
    public final gre F;

    public dhg(Context context, Looper looper, xf4 xf4Var, gre greVar, c55 c55Var, d55 d55Var) {
        super(ws7.s4, xf4Var, c55Var, d55Var, context, looper);
        this.F = greVar;
    }

    @Override // bi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof vgg ? (vgg) queryLocalInterface : new vgg(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // bi0
    public final sa4[] f() {
        return urg.c;
    }

    @Override // bi0
    public final Bundle h() {
        gre greVar = this.F;
        greVar.getClass();
        Bundle bundle = new Bundle();
        String str = greVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // bi0
    public final int i() {
        return 203400000;
    }

    @Override // bi0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // bi0
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // bi0
    public final boolean p() {
        return true;
    }
}
