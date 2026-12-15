// default package

import android.os.IBinder;
import android.os.IInterface;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class rfd extends w55 {
    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = agd.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.pnv.internal.IFpnvService");
        return queryLocalInterface instanceof cgd ? (cgd) queryLocalInterface : new yfd(iBinder);
    }

    @Override // rh0
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (fileDescriptor == null || strArr == null) {
            return;
        }
        super.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // rh0
    public final vb4[] f() {
        return etd.b;
    }

    @Override // rh0
    public final int i() {
        return 17895000;
    }

    @Override // rh0
    public final void j(dp5 dp5Var, Set set) {
        if (set != null) {
            super.j(dp5Var, set);
        }
    }

    @Override // rh0
    public final String l() {
        return "com.google.firebase.pnv.internal.IFpnvService";
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.firebase.fpnv.service.START";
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
