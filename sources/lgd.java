// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lgd extends c45 {
    public final bsb F;

    public lgd(Context context, Looper looper, ng4 ng4Var, bsb bsbVar, j45 j45Var, k45 k45Var) {
        super(yt7.s4, ng4Var, j45Var, k45Var, context, looper);
        this.F = bsbVar;
    }

    @Override // kh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof dgd ? (dgd) queryLocalInterface : new dgd(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // kh0
    public final eb4[] f() {
        return frd.c;
    }

    @Override // kh0
    public final Bundle h() {
        bsb bsbVar = this.F;
        bsbVar.getClass();
        Bundle bundle = new Bundle();
        String str = bsbVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // kh0
    public final int i() {
        return 203400000;
    }

    @Override // kh0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // kh0
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // kh0
    public final boolean p() {
        return true;
    }
}
