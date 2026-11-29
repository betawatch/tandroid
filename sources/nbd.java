// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class nbd extends w15 {
    @Override // ih0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return queryLocalInterface instanceof qad ? (qad) queryLocalInterface : new qad(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService", (byte) 1);
    }

    @Override // ih0
    public final da4[] f() {
        return amd.b;
    }

    @Override // ih0
    public final int i() {
        return 17895000;
    }

    @Override // ih0
    public final String l() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // ih0
    public final String n() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // ih0
    public final boolean p() {
        return true;
    }

    @Override // ih0
    public final boolean x() {
        return true;
    }
}
