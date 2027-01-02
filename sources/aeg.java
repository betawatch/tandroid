// default package

import android.os.IBinder;
import android.os.IInterface;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class aeg extends a35 {
    @Override // ai0
    public final IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = jeg.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.pnv.internal.IFpnvService");
        return queryLocalInterface instanceof leg ? (leg) queryLocalInterface : new heg(iBinder);
    }

    @Override // ai0
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (fileDescriptor == null || strArr == null) {
            return;
        }
        super.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // ai0
    public final a94[] f() {
        return mrg.b;
    }

    @Override // ai0
    public final int i() {
        return 17895000;
    }

    @Override // ai0
    public final void j(hk5 hk5Var, Set set) {
        if (set != null) {
            super.j(hk5Var, set);
        }
    }

    @Override // ai0
    public final String l() {
        return "com.google.firebase.pnv.internal.IFpnvService";
    }

    @Override // ai0
    public final String n() {
        return "com.google.android.gms.firebase.fpnv.service.START";
    }

    @Override // ai0
    public final boolean p() {
        return true;
    }

    @Override // ai0
    public final boolean x() {
        return true;
    }
}
