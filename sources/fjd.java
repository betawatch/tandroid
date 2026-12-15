// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fjd extends y55 {
    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return queryLocalInterface instanceof gid ? (gid) queryLocalInterface : new gid(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService", (byte) 1);
    }

    @Override // rh0
    public final xb4[] f() {
        return ttd.b;
    }

    @Override // rh0
    public final int i() {
        return 17895000;
    }

    @Override // rh0
    public final String l() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // rh0
    public final boolean p() {
        return true;
    }

    @Override // rh0
    public final boolean x() {
        return true;
    }
}
