// default package

import android.os.IBinder;
import android.os.IInterface;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ged extends h55 {
    @Override // qh0
    public final IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = ped.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.pnv.internal.IFpnvService");
        return queryLocalInterface instanceof red ? (red) queryLocalInterface : new ned(iBinder);
    }

    @Override // qh0
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (fileDescriptor == null || strArr == null) {
            return;
        }
        super.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // qh0
    public final ib4[] f() {
        return trd.b;
    }

    @Override // qh0
    public final int i() {
        return 17895000;
    }

    @Override // qh0
    public final void j(jo5 jo5Var, Set set) {
        if (set != null) {
            super.j(jo5Var, set);
        }
    }

    @Override // qh0
    public final String l() {
        return "com.google.firebase.pnv.internal.IFpnvService";
    }

    @Override // qh0
    public final String n() {
        return "com.google.android.gms.firebase.fpnv.service.START";
    }

    @Override // qh0
    public final boolean p() {
        return true;
    }

    @Override // qh0
    public final boolean x() {
        return true;
    }
}
