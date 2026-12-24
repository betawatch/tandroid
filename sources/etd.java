// default package

import android.os.IBinder;
import android.os.IInterface;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class etd extends yb5 {
    @Override // dj0
    public final IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = ntd.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.pnv.internal.IFpnvService");
        return queryLocalInterface instanceof ptd ? (ptd) queryLocalInterface : new ltd(iBinder);
    }

    @Override // dj0
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (fileDescriptor == null || strArr == null) {
            return;
        }
        super.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // dj0
    public final pg4[] f() {
        return r6e.b;
    }

    @Override // dj0
    public final int i() {
        return 17895000;
    }

    @Override // dj0
    public final void j(hv5 hv5Var, Set set) {
        if (set != null) {
            super.j(hv5Var, set);
        }
    }

    @Override // dj0
    public final String l() {
        return "com.google.firebase.pnv.internal.IFpnvService";
    }

    @Override // dj0
    public final String n() {
        return "com.google.android.gms.firebase.fpnv.service.START";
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
