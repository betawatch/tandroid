// default package

import android.os.IBinder;
import android.os.IInterface;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class sbd extends o35 {
    @Override // gh0
    public final IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = bcd.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.pnv.internal.IFpnvService");
        return queryLocalInterface instanceof dcd ? (dcd) queryLocalInterface : new zbd(iBinder);
    }

    @Override // gh0
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (fileDescriptor == null || strArr == null) {
            return;
        }
        super.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // gh0
    public final bb4[] f() {
        return gpd.b;
    }

    @Override // gh0
    public final int i() {
        return 17895000;
    }

    @Override // gh0
    public final void j(sm5 sm5Var, Set set) {
        if (set != null) {
            super.j(sm5Var, set);
        }
    }

    @Override // gh0
    public final String l() {
        return "com.google.firebase.pnv.internal.IFpnvService";
    }

    @Override // gh0
    public final String n() {
        return "com.google.android.gms.firebase.fpnv.service.START";
    }

    @Override // gh0
    public final boolean p() {
        return true;
    }

    @Override // gh0
    public final boolean x() {
        return true;
    }
}
