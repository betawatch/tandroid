// default package

import android.os.IBinder;
import android.os.IInterface;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class k8d extends w15 {
    @Override // ih0
    public final IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = t8d.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.pnv.internal.IFpnvService");
        return queryLocalInterface instanceof v8d ? (v8d) queryLocalInterface : new r8d(iBinder);
    }

    @Override // ih0
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (fileDescriptor == null || strArr == null) {
            return;
        }
        super.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // ih0
    public final da4[] f() {
        return vld.b;
    }

    @Override // ih0
    public final int i() {
        return 17895000;
    }

    @Override // ih0
    public final void j(qk5 qk5Var, Set set) {
        if (set != null) {
            super.j(qk5Var, set);
        }
    }

    @Override // ih0
    public final String l() {
        return "com.google.firebase.pnv.internal.IFpnvService";
    }

    @Override // ih0
    public final String n() {
        return "com.google.android.gms.firebase.fpnv.service.START";
    }

    @Override // ih0
    public final boolean p() {
        return true;
    }

    @Override // ih0
    public final boolean x() {
        return true;
    }
}
