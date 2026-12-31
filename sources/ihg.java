// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ihg extends w45 {
    @Override // bi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return queryLocalInterface instanceof lgg ? (lgg) queryLocalInterface : new lgg(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService", (byte) 1);
    }

    @Override // bi0
    public final sa4[] f() {
        return wrg.b;
    }

    @Override // bi0
    public final int i() {
        return 17895000;
    }

    @Override // bi0
    public final String l() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // bi0
    public final String n() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // bi0
    public final boolean p() {
        return true;
    }

    @Override // bi0
    public final boolean x() {
        return true;
    }
}
