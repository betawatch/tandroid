// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class lgd extends w35 {
    @Override // gh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return queryLocalInterface instanceof nfd ? (nfd) queryLocalInterface : new nfd(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService", (byte) 1);
    }

    @Override // gh0
    public final ab4[] f() {
        return brd.b;
    }

    @Override // gh0
    public final int i() {
        return 17895000;
    }

    @Override // gh0
    public final String l() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // gh0
    public final String n() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // gh0
    public final boolean p() {
        return true;
    }

    @Override // gh0
    public final boolean x() {
        return true;
    }
}
