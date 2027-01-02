// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dhg extends a35 {
    @Override // ai0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return queryLocalInterface instanceof ggg ? (ggg) queryLocalInterface : new ggg(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService", (byte) 1);
    }

    @Override // ai0
    public final a94[] f() {
        return prg.b;
    }

    @Override // ai0
    public final int i() {
        return 17895000;
    }

    @Override // ai0
    public final String l() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // ai0
    public final String n() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // ai0
    public final boolean p() {
        return true;
    }

    @Override // ai0
    public final boolean x() {
        return true;
    }
}
