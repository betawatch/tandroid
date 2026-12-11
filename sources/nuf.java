// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class nuf extends h55 {
    @Override // rh0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        return queryLocalInterface instanceof zpe ? (zpe) queryLocalInterface : new zpe(iBinder);
    }

    @Override // rh0
    public final hb4[] f() {
        return yrd.b;
    }

    @Override // rh0
    public final int i() {
        return 12451000;
    }

    @Override // rh0
    public final String l() {
        return "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START";
    }

    @Override // rh0
    public final boolean x() {
        return true;
    }
}
