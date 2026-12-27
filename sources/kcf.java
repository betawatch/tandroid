// default package

import android.os.IBinder;
import android.os.IInterface;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kcf extends sb5 {
    @Override // aj0
    public final IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = tcf.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.pnv.internal.IFpnvService");
        return queryLocalInterface instanceof vcf ? (vcf) queryLocalInterface : new rcf(iBinder);
    }

    @Override // aj0
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (fileDescriptor == null || strArr == null) {
            return;
        }
        super.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // aj0
    public final ig4[] f() {
        return zpf.b;
    }

    @Override // aj0
    public final int i() {
        return 17895000;
    }

    @Override // aj0
    public final void j(yu5 yu5Var, Set set) {
        if (set != null) {
            super.j(yu5Var, set);
        }
    }

    @Override // aj0
    public final String l() {
        return "com.google.firebase.pnv.internal.IFpnvService";
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.gms.firebase.fpnv.service.START";
    }

    @Override // aj0
    public final boolean p() {
        return true;
    }

    @Override // aj0
    public final boolean x() {
        return true;
    }
}
