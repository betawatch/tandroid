// default package

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.location.Location;
import android.os.Parcel;
import android.text.Editable;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ShortBuffer;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class rje implements mh9, ebc, wj0, v22, jm0, ypc, mf4, j43, q40, nl2 {
    public static rje E;
    public static final rje a = new rje();
    public static final rje b = new rje();
    public static final rje c = new rje();
    public static final /* synthetic */ rje d = new rje();
    public static final rje e = new rje();
    public static final rje f = new rje();
    public static final rje h = new rje();
    public static final rje n = new rje();
    public static final rje r = new rje();
    public static final rje s = new rje();
    public static final rje w = new rje();
    public static final rje x = new rje();
    public static final /* synthetic */ rje y = new rje();

    @Override // q40
    public final int A1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override // v22
    public final boolean E0() {
        return false;
    }

    @Override // jm0
    public final int F0() {
        return 0;
    }

    @Override // jm0
    public final int F1() {
        return 0;
    }

    @Override // jm0
    public final float H0() {
        return -1.0f;
    }

    @Override // jm0
    public final float J0() {
        return -1.0f;
    }

    @Override // jm0
    public final int U() {
        return 0;
    }

    @Override // mh9
    public final void accept(Object obj, Object obj2) {
        g1e g1eVar = (g1e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        d56 d56Var = new d56(Long.MAX_VALUE, 0, false, null, null);
        k0f k0fVar = g1eVar.B;
        hb4 hb4Var = null;
        hb4[] hb4VarArr = k0fVar == null ? null : k0fVar.b;
        if (hb4VarArr != null) {
            int length = hb4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                hb4 hb4Var2 = hb4VarArr[i];
                if ("get_last_location_with_request".equals(hb4Var2.a)) {
                    hb4Var = hb4Var2;
                    break;
                }
                i++;
            }
            if (hb4Var != null && hb4Var.b() >= 1) {
                ngf ngfVar = (ngf) g1eVar.k();
                xxd xxdVar = new xxd(taskCompletionSource, (byte) 0);
                Parcel R = ngfVar.R();
                int i2 = hud.a;
                R.writeInt(1);
                d56Var.writeToParcel(R, 0);
                hud.c(R, xxdVar);
                ngfVar.V(R, 82);
                return;
            }
        }
        ngf ngfVar2 = (ngf) g1eVar.k();
        Parcel R2 = ngfVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                ngfVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) hud.a(obtain, Location.CREATOR);
                obtain.recycle();
                taskCompletionSource.setResult(location);
            } catch (RuntimeException e2) {
                obtain.recycle();
                throw e2;
            }
        } catch (Throwable th) {
            R2.recycle();
            throw th;
        }
    }

    @Override // ebc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // mf4
    public final String b() {
        return null;
    }

    @Override // jm0
    public final int b2() {
        return 0;
    }

    @Override // nl2
    public final long d() {
        return System.currentTimeMillis();
    }

    @Override // ypc
    public final vpc e(Class cls, k43 k43Var) {
        k43Var.getClass();
        return new vt4(true);
    }

    public final boolean f(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    public final void g(String str) {
        if (f(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:10:0x0075). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(FileOutputStream fileOutputStream, dz2 dz2Var) {
        io7 io7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        io7 io7Var2;
        if (dz2Var instanceof io7) {
            io7Var = (io7) dz2Var;
            int i2 = io7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                io7Var.e = i2 - TLObject.FLAG_31;
                Object obj = io7Var.c;
                i = io7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = io7Var.b;
                    FileOutputStream fileOutputStream3 = io7Var.a;
                    w6f.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    io7Var2 = io7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || mlb.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        io7Var2.a = fileOutputStream2;
                        io7Var2.b = j;
                        io7Var2.e = 1;
                        Object a2 = ere.a(j, io7Var2);
                        zz2 zz2Var = zz2.a;
                        if (a2 == zz2Var) {
                            return zz2Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                w6f.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                io7Var2 = io7Var;
                if (j <= 60000) {
                }
            }
        }
        io7Var = new io7(this, dz2Var);
        Object obj2 = io7Var.c;
        i = io7Var.e;
        if (i == 0) {
        }
    }

    @Override // ypc
    public final /* synthetic */ vpc i(ik2 ik2Var, k43 k43Var) {
        return gwb.a(this, ik2Var, k43Var);
    }

    public Signature[] j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public final void k(String str) {
        if (f(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public final void l(String str, Exception exc) {
        if (f(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override // v22
    public final void m(p1 p1Var) {
        p1Var.run();
    }

    @Override // jm0
    public final float r1() {
        return 0.0f;
    }

    @Override // jm0
    public final int s1() {
        return 0;
    }

    @Override // jm0
    public final int t0() {
        return 0;
    }

    @Override // v22
    public final boolean w() {
        return false;
    }

    @Override // q40
    public final void w0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override // mf4
    public final void a() {
    }

    @Override // v22
    public final void a0() {
    }

    @Override // v22
    public final void h0() {
    }

    @Override // wj0
    public final long c(long j) {
        return j;
    }

    @Override // v22
    public final void o0(Object obj) {
    }

    @Override // v22
    public final void z0(TLRPC.User user) {
    }

    @Override // v22
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // v22
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
