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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class khe implements bf9, v8c, kj0, q22, yl0, rnc, ve4, a43, f40, el2 {
    public static khe E;
    public static final khe a = new khe();
    public static final khe b = new khe();
    public static final khe c = new khe();
    public static final /* synthetic */ khe d = new khe();
    public static final khe e = new khe();
    public static final khe f = new khe();
    public static final khe h = new khe();
    public static final khe n = new khe();
    public static final khe r = new khe();
    public static final khe s = new khe();
    public static final khe w = new khe();
    public static final khe x = new khe();
    public static final /* synthetic */ khe y = new khe();

    @Override // yl0
    public final float B0() {
        return -1.0f;
    }

    @Override // yl0
    public final int Q1() {
        return 0;
    }

    @Override // yl0
    public final int V() {
        return 0;
    }

    @Override // bf9
    public final void accept(Object obj, Object obj2) {
        azd azdVar = (azd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        k36 k36Var = new k36(Long.MAX_VALUE, 0, false, null, null);
        eye eyeVar = azdVar.B;
        ab4 ab4Var = null;
        ab4[] ab4VarArr = eyeVar == null ? null : eyeVar.b;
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
                hef hefVar = (hef) azdVar.k();
                qvd qvdVar = new qvd(taskCompletionSource, (byte) 0);
                Parcel R = hefVar.R();
                int i2 = asd.a;
                R.writeInt(1);
                k36Var.writeToParcel(R, 0);
                asd.c(R, qvdVar);
                hefVar.V(R, 82);
                return;
            }
        }
        hef hefVar2 = (hef) azdVar.k();
        Parcel R2 = hefVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                hefVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) asd.a(obtain, Location.CREATOR);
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

    @Override // v8c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // ve4
    public final String b() {
        return null;
    }

    @Override // rnc
    public final onc c(Class cls, b43 b43Var) {
        b43Var.getClass();
        return new et4(true);
    }

    @Override // el2
    public final long e() {
        return System.currentTimeMillis();
    }

    @Override // rnc
    public final /* synthetic */ onc f(zj2 zj2Var, b43 b43Var) {
        return ttb.a(this, zj2Var, b43Var);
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
        wm7 wm7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        wm7 wm7Var2;
        if (wy2Var instanceof wm7) {
            wm7Var = (wm7) wy2Var;
            int i2 = wm7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                wm7Var.e = i2 - TLObject.FLAG_31;
                Object obj = wm7Var.c;
                i = wm7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = wm7Var.b;
                    FileOutputStream fileOutputStream3 = wm7Var.a;
                    j4f.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    wm7Var2 = wm7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || zib.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        wm7Var2.a = fileOutputStream2;
                        wm7Var2.b = j;
                        wm7Var2.e = 1;
                        Object a2 = yoe.a(j, wm7Var2);
                        sz2 sz2Var = sz2.a;
                        if (a2 == sz2Var) {
                            return sz2Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                j4f.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                wm7Var2 = wm7Var;
                if (j <= 60000) {
                }
            }
        }
        wm7Var = new wm7(this, wy2Var);
        Object obj2 = wm7Var.c;
        i = wm7Var.e;
        if (i == 0) {
        }
    }

    @Override // f40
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

    @Override // yl0
    public final int m0() {
        return 0;
    }

    @Override // yl0
    public final float m1() {
        return 0.0f;
    }

    @Override // q22
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override // yl0
    public final int p1() {
        return 0;
    }

    @Override // f40
    public final int s1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override // yl0
    public final int v0() {
        return 0;
    }

    @Override // q22
    public final boolean x() {
        return false;
    }

    @Override // yl0
    public final float x0() {
        return -1.0f;
    }

    @Override // yl0
    public final int x1() {
        return 0;
    }

    @Override // q22
    public final boolean z0() {
        return false;
    }

    @Override // q22
    public final void R() {
    }

    @Override // ve4
    public final void a() {
    }

    @Override // q22
    public final void b0() {
    }

    @Override // kj0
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
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
