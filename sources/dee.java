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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class dee implements kc9, z5c, mj0, m22, bm0, tkc, gd4, j33, i40, wk2 {
    public static dee E;
    public static final dee a = new dee();
    public static final dee b = new dee();
    public static final dee c = new dee();
    public static final /* synthetic */ dee d = new dee();
    public static final dee e = new dee();
    public static final dee f = new dee();
    public static final dee h = new dee();
    public static final dee n = new dee();
    public static final dee r = new dee();
    public static final dee s = new dee();
    public static final dee w = new dee();
    public static final dee x = new dee();
    public static final /* synthetic */ dee y = new dee();

    @Override // bm0
    public final float B0() {
        return -1.0f;
    }

    @Override // bm0
    public final float D0() {
        return -1.0f;
    }

    @Override // m22
    public final boolean J() {
        return false;
    }

    @Override // m22
    public final boolean O0() {
        return false;
    }

    @Override // bm0
    public final int Q1() {
        return 0;
    }

    @Override // bm0
    public final int X() {
        return 0;
    }

    @Override // kc9
    public final void accept(Object obj, Object obj2) {
        rvd rvdVar = (rvd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        l16 l16Var = new l16(Long.MAX_VALUE, 0, false, null, null);
        xue xueVar = rvdVar.B;
        da4 da4Var = null;
        da4[] da4VarArr = xueVar == null ? null : xueVar.b;
        if (da4VarArr != null) {
            int length = da4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                da4 da4Var2 = da4VarArr[i];
                if ("get_last_location_with_request".equals(da4Var2.a)) {
                    da4Var = da4Var2;
                    break;
                }
                i++;
            }
            if (da4Var != null && da4Var.b() >= 1) {
                zaf zafVar = (zaf) rvdVar.k();
                hsd hsdVar = new hsd(taskCompletionSource, (byte) 0);
                Parcel R = zafVar.R();
                int i2 = rod.a;
                R.writeInt(1);
                l16Var.writeToParcel(R, 0);
                rod.c(R, hsdVar);
                zafVar.V(R, 82);
                return;
            }
        }
        zaf zafVar2 = (zaf) rvdVar.k();
        Parcel R2 = zafVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                zafVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) rod.a(obtain, Location.CREATOR);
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

    @Override // z5c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // gd4
    public final String b() {
        return null;
    }

    @Override // m22
    public final void c1(vr0 vr0Var) {
        vr0Var.run();
    }

    public final boolean d(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    @Override // wk2
    public final long e() {
        return System.currentTimeMillis();
    }

    @Override // tkc
    public final qkc f(Class cls, k33 k33Var) {
        k33Var.getClass();
        return new pr4(true);
    }

    @Override // tkc
    public final /* synthetic */ qkc g(rj2 rj2Var, k33 k33Var) {
        return yqb.a(this, rj2Var, k33Var);
    }

    public final void h(String str) {
        if (d(3)) {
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
    public final Object i(FileOutputStream fileOutputStream, fy2 fy2Var) {
        al7 al7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        al7 al7Var2;
        if (fy2Var instanceof al7) {
            al7Var = (al7) fy2Var;
            int i2 = al7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                al7Var.e = i2 - TLObject.FLAG_31;
                Object obj = al7Var.c;
                i = al7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = al7Var.b;
                    FileOutputStream fileOutputStream3 = al7Var.a;
                    w0f.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    al7Var2 = al7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || egb.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        al7Var2.a = fileOutputStream2;
                        al7Var2.b = j;
                        al7Var2.e = 1;
                        Object a2 = mle.a(j, al7Var2);
                        bz2 bz2Var = bz2.a;
                        if (a2 == bz2Var) {
                            return bz2Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                w0f.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                al7Var2 = al7Var;
                if (j <= 60000) {
                }
            }
        }
        al7Var = new al7(this, fy2Var);
        Object obj2 = al7Var.c;
        i = al7Var.e;
        if (i == 0) {
        }
    }

    @Override // i40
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
        if (d(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public final void l(String str, Exception exc) {
        if (d(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override // bm0
    public final float m1() {
        return 0.0f;
    }

    @Override // bm0
    public final int p0() {
        return 0;
    }

    @Override // bm0
    public final int p1() {
        return 0;
    }

    @Override // i40
    public final int s1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override // bm0
    public final int x0() {
        return 0;
    }

    @Override // bm0
    public final int x1() {
        return 0;
    }

    @Override // gd4
    public final void a() {
    }

    @Override // m22
    public final void f0() {
    }

    @Override // m22
    public final void m0() {
    }

    @Override // m22
    public final void E0(TLRPC.User user) {
    }

    @Override // mj0
    public final long c(long j) {
        return j;
    }

    @Override // m22
    public final void v0(Object obj) {
    }

    @Override // m22
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // m22
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
