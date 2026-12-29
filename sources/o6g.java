// default package

import android.os.IBinder;
import android.os.IInterface;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class o6g extends q75 {
    @Override // hi0
    public final IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = x6g.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.pnv.internal.IFpnvService");
        return queryLocalInterface instanceof z6g ? (z6g) queryLocalInterface : new v6g(iBinder);
    }

    @Override // hi0
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (fileDescriptor == null || strArr == null) {
            return;
        }
        super.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // hi0
    public final tc4[] f() {
        return akg.b;
    }

    @Override // hi0
    public final int i() {
        return 17895000;
    }

    @Override // hi0
    public final void j(lp5 lp5Var, Set set) {
        if (set != null) {
            super.j(lp5Var, set);
        }
    }

    @Override // hi0
    public final String l() {
        return "com.google.firebase.pnv.internal.IFpnvService";
    }

    @Override // hi0
    public final String n() {
        return "com.google.android.gms.firebase.fpnv.service.START";
    }

    @Override // hi0
    public final boolean p() {
        return true;
    }

    @Override // hi0
    public final boolean x() {
        return true;
    }
}
