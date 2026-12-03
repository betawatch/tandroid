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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class khe implements cf9, w8c, lj0, r22, zl0, snc, we4, b43, g40, fl2 {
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

    @Override // zl0
    public final float B0() {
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

    @Override // cf9
    public final void accept(Object obj, Object obj2) {
        azd azdVar = (azd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        m36 m36Var = new m36(Long.MAX_VALUE, 0, false, null, null);
        eye eyeVar = azdVar.B;
        bb4 bb4Var = null;
        bb4[] bb4VarArr = eyeVar == null ? null : eyeVar.b;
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
                hef hefVar = (hef) azdVar.k();
                qvd qvdVar = new qvd(taskCompletionSource, (byte) 0);
                Parcel R = hefVar.R();
                int i2 = asd.a;
                R.writeInt(1);
                m36Var.writeToParcel(R, 0);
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

    @Override // w8c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // we4
    public final String b() {
        return null;
    }

    @Override // snc
    public final pnc c(Class cls, c43 c43Var) {
        c43Var.getClass();
        return new gt4(true);
    }

    @Override // fl2
    public final long e() {
        return System.currentTimeMillis();
    }

    @Override // snc
    public final /* synthetic */ pnc f(ak2 ak2Var, c43 c43Var) {
        return zzb.a(this, ak2Var, c43Var);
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
    public final Object i(FileOutputStream fileOutputStream, xy2 xy2Var) {
        xm7 xm7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        xm7 xm7Var2;
        if (xy2Var instanceof xm7) {
            xm7Var = (xm7) xy2Var;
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
                    j4f.b(obj);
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
                        Object a2 = yoe.a(j, xm7Var2);
                        tz2 tz2Var = tz2.a;
                        if (a2 == tz2Var) {
                            return tz2Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                j4f.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                xm7Var2 = xm7Var;
                if (j <= 60000) {
                }
            }
        }
        xm7Var = new xm7(this, xy2Var);
        Object obj2 = xm7Var.c;
        i = xm7Var.e;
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
    public final float m1() {
        return 0.0f;
    }

    @Override // r22
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override // zl0
    public final int p1() {
        return 0;
    }

    @Override // g40
    public final int s1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override // zl0
    public final int v0() {
        return 0;
    }

    @Override // r22
    public final boolean x() {
        return false;
    }

    @Override // zl0
    public final float x0() {
        return -1.0f;
    }

    @Override // zl0
    public final int x1() {
        return 0;
    }

    @Override // r22
    public final boolean z0() {
        return false;
    }

    @Override // r22
    public final void R() {
    }

    @Override // we4
    public final void a() {
    }

    @Override // r22
    public final void b0() {
    }

    @Override // lj0
    public final long d(long j) {
        return j;
    }

    @Override // r22
    public final void e0(Object obj) {
    }

    @Override // r22
    public final void p0(TLRPC.User user) {
    }

    @Override // r22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // r22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
