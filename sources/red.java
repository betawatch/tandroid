// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class red extends c45 {
    @Override // kh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientNotificationTelemetryService");
        return queryLocalInterface instanceof bgd ? (bgd) queryLocalInterface : new bgd(iBinder, "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService", (byte) 1);
    }

    @Override // kh0
    public final eb4[] f() {
        return frd.c;
    }

    @Override // kh0
    public final int i() {
        return 253600000;
    }

    @Override // kh0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService";
    }

    @Override // kh0
    public final String n() {
        return "com.google.android.gms.common.telemetry.notification.service.START";
    }

    @Override // kh0
    public final boolean p() {
        return true;
    }
}
