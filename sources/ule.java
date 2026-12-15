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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class ule implements ri9, edc, wj0, v22, jm0, zrc, cg4, w43, r40, zl2 {
    public static ule E;
    public static final ule a = new ule();
    public static final ule b = new ule();
    public static final ule c = new ule();
    public static final /* synthetic */ ule d = new ule();
    public static final ule e = new ule();
    public static final ule f = new ule();
    public static final ule h = new ule();
    public static final ule n = new ule();
    public static final ule r = new ule();
    public static final ule s = new ule();
    public static final ule w = new ule();
    public static final ule x = new ule();
    public static final /* synthetic */ ule y = new ule();

    @Override // v22
    public final void A(p1 p1Var) {
        p1Var.run();
    }

    @Override // jm0
    public final int A0() {
        return 0;
    }

    @Override // jm0
    public final float J0() {
        return -1.0f;
    }

    @Override // jm0
    public final float K0() {
        return -1.0f;
    }

    @Override // jm0
    public final int K1() {
        return 0;
    }

    @Override // jm0
    public final int M() {
        return 0;
    }

    @Override // r40
    public final void U(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override // v22
    public final boolean U1() {
        return false;
    }

    @Override // v22
    public final boolean V() {
        return false;
    }

    @Override // ri9
    public final void accept(Object obj, Object obj2) {
        i3e i3eVar = (i3e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        b66 b66Var = new b66(Long.MAX_VALUE, 0, false, null, null);
        n2f n2fVar = i3eVar.B;
        xb4 xb4Var = null;
        xb4[] xb4VarArr = n2fVar == null ? null : n2fVar.b;
        if (xb4VarArr != null) {
            int length = xb4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                xb4 xb4Var2 = xb4VarArr[i];
                if ("get_last_location_with_request".equals(xb4Var2.a)) {
                    xb4Var = xb4Var2;
                    break;
                }
                i++;
            }
            if (xb4Var != null && xb4Var.b() >= 1) {
                pif pifVar = (pif) i3eVar.k();
                zzd zzdVar = new zzd(taskCompletionSource, (byte) 0);
                Parcel R = pifVar.R();
                int i2 = iwd.a;
                R.writeInt(1);
                b66Var.writeToParcel(R, 0);
                iwd.c(R, zzdVar);
                pifVar.V(R, 82);
                return;
            }
        }
        pif pifVar2 = (pif) i3eVar.k();
        Parcel R2 = pifVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                pifVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) iwd.a(obtain, Location.CREATOR);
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

    @Override // edc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // cg4
    public final String b() {
        return null;
    }

    @Override // zl2
    public final long c() {
        return System.currentTimeMillis();
    }

    @Override // jm0
    public final float c1() {
        return 0.0f;
    }

    @Override // r40
    public final int d1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override // zrc
    public final wrc e(Class cls, x43 x43Var) {
        x43Var.getClass();
        return new ku4(true);
    }

    @Override // zrc
    public final /* synthetic */ wrc f(uk2 uk2Var, x43 x43Var) {
        return j4c.a(this, uk2Var, x43Var);
    }

    public final boolean g(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    @Override // jm0
    public final int g1() {
        return 0;
    }

    public final void h(String str) {
        if (g(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override // jm0
    public final int h1() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:10:0x0075). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(FileOutputStream fileOutputStream, qz2 qz2Var) {
        hp7 hp7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        hp7 hp7Var2;
        if (qz2Var instanceof hp7) {
            hp7Var = (hp7) qz2Var;
            int i2 = hp7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                hp7Var.e = i2 - TLObject.FLAG_31;
                Object obj = hp7Var.c;
                i = hp7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = hp7Var.b;
                    FileOutputStream fileOutputStream3 = hp7Var.a;
                    a9f.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    hp7Var2 = hp7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || fnb.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        hp7Var2.a = fileOutputStream2;
                        hp7Var2.b = j;
                        hp7Var2.e = 1;
                        Object a2 = ite.a(j, hp7Var2);
                        m03 m03Var = m03.a;
                        if (a2 == m03Var) {
                            return m03Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                a9f.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                hp7Var2 = hp7Var;
                if (j <= 60000) {
                }
            }
        }
        hp7Var = new hp7(this, qz2Var);
        Object obj2 = hp7Var.c;
        i = hp7Var.e;
        if (i == 0) {
        }
    }

    public Signature[] j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // jm0
    public final int j0() {
        return 0;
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

    @Override // v22
    public final void B0() {
    }

    @Override // v22
    public final void M0() {
    }

    @Override // cg4
    public final void a() {
    }

    @Override // v22
    public final void T0(Object obj) {
    }

    @Override // wj0
    public final long d(long j) {
        return j;
    }

    @Override // v22
    public final void i1(TLRPC.User user) {
    }

    @Override // v22
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
