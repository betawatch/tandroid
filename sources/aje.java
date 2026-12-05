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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class aje implements hg9, kac, lj0, q22, zl0, hpc, ff4, a43, g40, el2 {
    public static aje E;
    public static final aje a = new aje();
    public static final aje b = new aje();
    public static final aje c = new aje();
    public static final /* synthetic */ aje d = new aje();
    public static final aje e = new aje();
    public static final aje f = new aje();
    public static final aje h = new aje();
    public static final aje n = new aje();
    public static final aje r = new aje();
    public static final aje s = new aje();
    public static final aje w = new aje();
    public static final aje x = new aje();
    public static final /* synthetic */ aje y = new aje();

    @Override // zl0
    public final float C0() {
        return -1.0f;
    }

    @Override // zl0
    public final int Q1() {
        return 0;
    }

    @Override // zl0
    public final int V() {
        return 0;
    }

    @Override // hg9
    public final void accept(Object obj, Object obj2) {
        q0e q0eVar = (q0e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        v36 v36Var = new v36(Long.MAX_VALUE, 0, false, null, null);
        vze vzeVar = q0eVar.B;
        ab4 ab4Var = null;
        ab4[] ab4VarArr = vzeVar == null ? null : vzeVar.b;
        if (ab4VarArr != null) {
            int length = ab4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                ab4 ab4Var2 = ab4VarArr[i];
                if ("get_last_location_with_request".equals(ab4Var2.a)) {
                    ab4Var = ab4Var2;
                    break;
                }
                i++;
            }
            if (ab4Var != null && ab4Var.b() >= 1) {
                wff wffVar = (wff) q0eVar.k();
                gxd gxdVar = new gxd(taskCompletionSource, (byte) 0);
                Parcel R = wffVar.R();
                int i2 = qtd.a;
                R.writeInt(1);
                v36Var.writeToParcel(R, 0);
                qtd.c(R, gxdVar);
                wffVar.V(R, 82);
                return;
            }
        }
        wff wffVar2 = (wff) q0eVar.k();
        Parcel R2 = wffVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                wffVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) qtd.a(obtain, Location.CREATOR);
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

    @Override // kac
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // ff4
    public final String b() {
        return null;
    }

    @Override // hpc
    public final epc c(Class cls, b43 b43Var) {
        b43Var.getClass();
        return new ot4(true);
    }

    @Override // el2
    public final long e() {
        return System.currentTimeMillis();
    }

    @Override // hpc
    public final /* synthetic */ epc f(zj2 zj2Var, b43 b43Var) {
        return wub.a(this, zj2Var, b43Var);
    }

    public final boolean g(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    public final void h(String str) {
        if (g(3)) {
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
    public final Object i(FileOutputStream fileOutputStream, wy2 wy2Var) {
        in7 in7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        in7 in7Var2;
        if (wy2Var instanceof in7) {
            in7Var = (in7) wy2Var;
            int i2 = in7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                in7Var.e = i2 - TLObject.FLAG_31;
                Object obj = in7Var.c;
                i = in7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = in7Var.b;
                    FileOutputStream fileOutputStream3 = in7Var.a;
                    e6f.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    in7Var2 = in7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || nkb.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        in7Var2.a = fileOutputStream2;
                        in7Var2.b = j;
                        in7Var2.e = 1;
                        Object a2 = oqe.a(j, in7Var2);
                        sz2 sz2Var = sz2.a;
                        if (a2 == sz2Var) {
                            return sz2Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                e6f.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                in7Var2 = in7Var;
                if (j <= 60000) {
                }
            }
        }
        in7Var = new in7(this, wy2Var);
        Object obj2 = in7Var.c;
        i = in7Var.e;
        if (i == 0) {
        }
    }

    @Override // g40
    public final void i0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    public Signature[] j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public final void k(String str) {
        if (g(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public final void l(String str, Exception exc) {
        if (g(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override // zl0
    public final int m0() {
        return 0;
    }

    @Override // zl0
    public final float n1() {
        return 0.0f;
    }

    @Override // q22
    public final void o(p1 p1Var) {
        p1Var.run();
    }

    @Override // g40
    public final int p1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override // zl0
    public final int q1() {
        return 0;
    }

    @Override // zl0
    public final int t1() {
        return 0;
    }

    @Override // zl0
    public final int w0() {
        return 0;
    }

    @Override // q22
    public final boolean x() {
        return false;
    }

    @Override // zl0
    public final float x0() {
        return -1.0f;
    }

    @Override // q22
    public final boolean z0() {
        return false;
    }

    @Override // q22
    public final void L() {
    }

    @Override // ff4
    public final void a() {
    }

    @Override // q22
    public final void b0() {
    }

    @Override // lj0
    public final long d(long j) {
        return j;
    }

    @Override // q22
    public final void e0(Object obj) {
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // q22
    public final void u0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
