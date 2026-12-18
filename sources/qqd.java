// default package

import android.os.IBinder;
import android.os.IInterface;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qqd extends oa5 {
    @Override // di0
    public final IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = zqd.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.pnv.internal.IFpnvService");
        return queryLocalInterface instanceof brd ? (brd) queryLocalInterface : new xqd(iBinder);
    }

    @Override // di0
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (fileDescriptor == null || strArr == null) {
            return;
        }
        super.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // di0
    public final lf4[] f() {
        return c4e.b;
    }

    @Override // di0
    public final int i() {
        return 17895000;
    }

    @Override // di0
    public final void j(au5 au5Var, Set set) {
        if (set != null) {
            super.j(au5Var, set);
        }
    }

    @Override // di0
    public final String l() {
        return "com.google.firebase.pnv.internal.IFpnvService";
    }

    @Override // di0
    public final String n() {
        return "com.google.android.gms.firebase.fpnv.service.START";
    }

    @Override // di0
    public final boolean p() {
        return true;
    }

    @Override // di0
    public final boolean x() {
        return true;
    }
}
