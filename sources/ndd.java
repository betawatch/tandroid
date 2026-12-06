// default package

import android.os.IBinder;
import android.os.IInterface;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ndd extends c45 {
    @Override // kh0
    public final IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = wdd.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.pnv.internal.IFpnvService");
        return queryLocalInterface instanceof ydd ? (ydd) queryLocalInterface : new udd(iBinder);
    }

    @Override // kh0
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (fileDescriptor == null || strArr == null) {
            return;
        }
        super.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // kh0
    public final eb4[] f() {
        return ard.b;
    }

    @Override // kh0
    public final int i() {
        return 17895000;
    }

    @Override // kh0
    public final void j(fn5 fn5Var, Set set) {
        if (set != null) {
            super.j(fn5Var, set);
        }
    }

    @Override // kh0
    public final String l() {
        return "com.google.firebase.pnv.internal.IFpnvService";
    }

    @Override // kh0
    public final String n() {
        return "com.google.android.gms.firebase.fpnv.service.START";
    }

    @Override // kh0
    public final boolean p() {
        return true;
    }

    @Override // kh0
    public final boolean x() {
        return true;
    }
}
