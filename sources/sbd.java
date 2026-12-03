// default package

import android.os.IBinder;
import android.os.IInterface;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sbd extends m35 {
    @Override // fh0
    public final IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = bcd.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.pnv.internal.IFpnvService");
        return queryLocalInterface instanceof dcd ? (dcd) queryLocalInterface : new zbd(iBinder);
    }

    @Override // fh0
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (fileDescriptor == null || strArr == null) {
            return;
        }
        super.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // fh0
    public final ab4[] f() {
        return gpd.b;
    }

    @Override // fh0
    public final int i() {
        return 17895000;
    }

    @Override // fh0
    public final void j(qm5 qm5Var, Set set) {
        if (set != null) {
            super.j(qm5Var, set);
        }
    }

    @Override // fh0
    public final String l() {
        return "com.google.firebase.pnv.internal.IFpnvService";
    }

    @Override // fh0
    public final String n() {
        return "com.google.android.gms.firebase.fpnv.service.START";
    }

    @Override // fh0
    public final boolean p() {
        return true;
    }

    @Override // fh0
    public final boolean x() {
        return true;
    }
}
