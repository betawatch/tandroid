// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jwd extends yb5 {
    @Override // dj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return queryLocalInterface instanceof kvd ? (kvd) queryLocalInterface : new kvd(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService", (byte) 1);
    }

    @Override // dj0
    public final pg4[] f() {
        return v6e.b;
    }

    @Override // dj0
    public final int i() {
        return 17895000;
    }

    @Override // dj0
    public final String l() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // dj0
    public final String n() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // dj0
    public final boolean p() {
        return true;
    }

    @Override // dj0
    public final boolean x() {
        return true;
    }
}
