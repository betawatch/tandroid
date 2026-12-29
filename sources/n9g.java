// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class n9g extends q75 {
    public final eie F;

    public n9g(Context context, Looper looper, bi4 bi4Var, eie eieVar, x75 x75Var, y75 y75Var) {
        super(ex7.s4, bi4Var, x75Var, y75Var, context, looper);
        this.F = eieVar;
    }

    @Override // hi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof e9g ? (e9g) queryLocalInterface : new e9g(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override // hi0
    public final tc4[] f() {
        return dkg.c;
    }

    @Override // hi0
    public final Bundle h() {
        eie eieVar = this.F;
        eieVar.getClass();
        Bundle bundle = new Bundle();
        String str = eieVar.a;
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
