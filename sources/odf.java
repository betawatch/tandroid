// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class odf extends sb5 {
    @Override // aj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientNotificationTelemetryService");
        return queryLocalInterface instanceof yef ? (yef) queryLocalInterface : new yef(iBinder, "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService", (byte) 1);
    }

    @Override // aj0
    public final ig4[] f() {
        return cqf.c;
    }

    @Override // aj0
    public final int i() {
        return 253600000;
    }

    @Override // aj0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService";
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.gms.common.telemetry.notification.service.START";
    }

    @Override // aj0
    public final boolean p() {
        return true;
    }
}
