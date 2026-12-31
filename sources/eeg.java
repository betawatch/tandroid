// default package

import android.os.IBinder;
import android.os.IInterface;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class eeg extends w45 {
    @Override // bi0
    public final IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = neg.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.pnv.internal.IFpnvService");
        return queryLocalInterface instanceof peg ? (peg) queryLocalInterface : new leg(iBinder);
    }

    @Override // bi0
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (fileDescriptor == null || strArr == null) {
            return;
        }
        super.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // bi0
    public final sa4[] f() {
        return trg.b;
    }

    @Override // bi0
    public final int i() {
        return 17895000;
    }

    @Override // bi0
    public final void j(fm5 fm5Var, Set set) {
        if (set != null) {
            super.j(fm5Var, set);
        }
    }

    @Override // bi0
    public final String l() {
        return "com.google.firebase.pnv.internal.IFpnvService";
    }

    @Override // bi0
    public final String n() {
        return "com.google.android.gms.firebase.fpnv.service.START";
    }

    @Override // bi0
    public final boolean p() {
        return true;
    }

    @Override // bi0
    public final boolean x() {
        return true;
    }
}
