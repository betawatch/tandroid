// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class aef extends rb5 {
    @Override // aj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return queryLocalInterface instanceof bdf ? (bdf) queryLocalInterface : new bdf(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService", (byte) 1);
    }

    @Override // aj0
    public final hg4[] f() {
        return qof.b;
    }

    @Override // aj0
    public final int i() {
        return 17895000;
    }

    @Override // aj0
    public final String l() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // aj0
    public final boolean p() {
        return true;
    }

    @Override // aj0
    public final boolean x() {
        return true;
    }
}
