// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hjd extends z55 {
    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return queryLocalInterface instanceof iid ? (iid) queryLocalInterface : new iid(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService", (byte) 1);
    }

    @Override // rh0
    public final yb4[] f() {
        return vtd.b;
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
