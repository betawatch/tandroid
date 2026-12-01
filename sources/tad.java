// default package

import android.os.IBinder;
import android.os.IInterface;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class tad extends t25 {
    @Override // sg0
    public final IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = cbd.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.pnv.internal.IFpnvService");
        return queryLocalInterface instanceof ebd ? (ebd) queryLocalInterface : new abd(iBinder);
    }

    @Override // sg0
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (fileDescriptor == null || strArr == null) {
            return;
        }
        super.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // sg0
    public final ha4[] f() {
        return god.b;
    }

    @Override // sg0
    public final int i() {
        return 17895000;
    }

    @Override // sg0
    public final void j(xl5 xl5Var, Set set) {
        if (set != null) {
            super.j(xl5Var, set);
        }
    }

    @Override // sg0
    public final String l() {
        return "com.google.firebase.pnv.internal.IFpnvService";
    }

    @Override // sg0
    public final String n() {
        return "com.google.android.gms.firebase.fpnv.service.START";
    }

    @Override // sg0
    public final boolean p() {
        return true;
    }

    @Override // sg0
    public final boolean x() {
        return true;
    }
}
