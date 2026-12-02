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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class lhe implements cf9, w8c, kj0, q22, yl0, snc, we4, a43, f40, el2 {
    public static lhe E;
    public static final lhe a = new lhe();
    public static final lhe b = new lhe();
    public static final lhe c = new lhe();
    public static final /* synthetic */ lhe d = new lhe();
    public static final lhe e = new lhe();
    public static final lhe f = new lhe();
    public static final lhe h = new lhe();
    public static final lhe n = new lhe();
    public static final lhe r = new lhe();
    public static final lhe s = new lhe();
    public static final lhe w = new lhe();
    public static final lhe x = new lhe();
    public static final /* synthetic */ lhe y = new lhe();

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

    @Override // cf9
    public final void accept(Object obj, Object obj2) {
        bzd bzdVar = (bzd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        l36 l36Var = new l36(Long.MAX_VALUE, 0, false, null, null);
        fye fyeVar = bzdVar.B;
        bb4 bb4Var = null;
        bb4[] bb4VarArr = fyeVar == null ? null : fyeVar.b;
        if (bb4VarArr != null) {
            int length = bb4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                bb4 bb4Var2 = bb4VarArr[i];
                if ("get_last_location_with_request".equals(bb4Var2.a)) {
                    bb4Var = bb4Var2;
                    break;
                }
                i++;
            }
            if (bb4Var != null && bb4Var.b() >= 1) {
                ief iefVar = (ief) bzdVar.k();
                rvd rvdVar = new rvd(taskCompletionSource, (byte) 0);
                Parcel R = iefVar.R();
                int i2 = bsd.a;
                R.writeInt(1);
                l36Var.writeToParcel(R, 0);
                bsd.c(R, rvdVar);
                iefVar.V(R, 82);
                return;
            }
        }
        ief iefVar2 = (ief) bzdVar.k();
        Parcel R2 = iefVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                iefVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) bsd.a(obtain, Location.CREATOR);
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

    @Override // w8c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // we4
    public final String b() {
        return null;
    }

    @Override // snc
    public final pnc c(Class cls, b43 b43Var) {
        b43Var.getClass();
        return new ft4(true);
    }

    @Override // el2
    public final long e() {
        return System.currentTimeMillis();
    }

    @Override // snc
    public final /* synthetic */ pnc f(zj2 zj2Var, b43 b43Var) {
        return utb.a(this, zj2Var, b43Var);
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
        xm7 xm7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        xm7 xm7Var2;
        if (wy2Var instanceof xm7) {
            xm7Var = (xm7) wy2Var;
            int i2 = xm7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xm7Var.e = i2 - TLObject.FLAG_31;
                Object obj = xm7Var.c;
                i = xm7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = xm7Var.b;
                    FileOutputStream fileOutputStream3 = xm7Var.a;
                    k4f.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    xm7Var2 = xm7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || ajb.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        xm7Var2.a = fileOutputStream2;
                        xm7Var2.b = j;
                        xm7Var2.e = 1;
                        Object a2 = zoe.a(j, xm7Var2);
                        sz2 sz2Var = sz2.a;
                        if (a2 == sz2Var) {
                            return sz2Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                k4f.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                xm7Var2 = xm7Var;
                if (j <= 60000) {
                }
            }
        }
        xm7Var = new xm7(this, wy2Var);
        Object obj2 = xm7Var.c;
        i = xm7Var.e;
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

    @Override // we4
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
