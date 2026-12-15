// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class qid extends w55 {
    public final gub F;

    public qid(Context context, Looper looper, eh4 eh4Var, gub gubVar, d65 d65Var, e65 e65Var) {
        super(ov7.s4, eh4Var, d65Var, e65Var, context, looper);
        this.F = gubVar;
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof hid ? (hid) queryLocalInterface : new hid(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // rh0
    public final vb4[] f() {
        return itd.c;
    }

    @Override // rh0
    public final Bundle h() {
        gub gubVar = this.F;
        gubVar.getClass();
        Bundle bundle = new Bundle();
        String str = gubVar.a;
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
