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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class fje implements rg9, qac, qj0, v22, dm0, opc, jf4, f43, l40, jl2 {
    public static fje E;
    public static final fje a = new fje();
    public static final fje b = new fje();
    public static final fje c = new fje();
    public static final /* synthetic */ fje d = new fje();
    public static final fje e = new fje();
    public static final fje f = new fje();
    public static final fje h = new fje();
    public static final fje n = new fje();
    public static final fje r = new fje();
    public static final fje s = new fje();
    public static final fje w = new fje();
    public static final fje x = new fje();
    public static final /* synthetic */ fje y = new fje();

    @Override // dm0
    public final int D0() {
        return 0;
    }

    @Override // dm0
    public final int D1() {
        return 0;
    }

    @Override // dm0
    public final float E0() {
        return -1.0f;
    }

    @Override // dm0
    public final float G0() {
        return -1.0f;
    }

    @Override // v22
    public final boolean I0() {
        return false;
    }

    @Override // dm0
    public final int U() {
        return 0;
    }

    @Override // dm0
    public final int a2() {
        return 0;
    }

    @Override // rg9
    public final void accept(Object obj, Object obj2) {
        u0e u0eVar = (u0e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        a46 a46Var = new a46(Long.MAX_VALUE, 0, false, null, null);
        zze zzeVar = u0eVar.B;
        eb4 eb4Var = null;
        eb4[] eb4VarArr = zzeVar == null ? null : zzeVar.b;
        if (eb4VarArr != null) {
            int length = eb4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                eb4 eb4Var2 = eb4VarArr[i];
                if ("get_last_location_with_request".equals(eb4Var2.a)) {
                    eb4Var = eb4Var2;
                    break;
                }
                i++;
            }
            if (eb4Var != null && eb4Var.b() >= 1) {
                cgf cgfVar = (cgf) u0eVar.k();
                lxd lxdVar = new lxd(taskCompletionSource, (byte) 0);
                Parcel R = cgfVar.R();
                int i2 = vtd.a;
                R.writeInt(1);
                a46Var.writeToParcel(R, 0);
                vtd.c(R, lxdVar);
                cgfVar.V(R, 82);
                return;
            }
        }
        cgf cgfVar2 = (cgf) u0eVar.k();
        Parcel R2 = cgfVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                cgfVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) vtd.a(obtain, Location.CREATOR);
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

    @Override // qac
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // jf4
    public final String b() {
        return null;
    }

    @Override // jl2
    public final long d() {
        return System.currentTimeMillis();
    }

    @Override // opc
    public final lpc e(Class cls, g43 g43Var) {
        g43Var.getClass();
        return new st4(true);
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
    public final Object h(FileOutputStream fileOutputStream, bz2 bz2Var) {
        on7 on7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        on7 on7Var2;
        if (bz2Var instanceof on7) {
            on7Var = (on7) bz2Var;
            int i2 = on7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                on7Var.e = i2 - TLObject.FLAG_31;
                Object obj = on7Var.c;
                i = on7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = on7Var.b;
                    FileOutputStream fileOutputStream3 = on7Var.a;
                    i6f.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    on7Var2 = on7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || vkb.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        on7Var2.a = fileOutputStream2;
                        on7Var2.b = j;
                        on7Var2.e = 1;
                        Object a2 = tqe.a(j, on7Var2);
                        xz2 xz2Var = xz2.a;
                        if (a2 == xz2Var) {
                            return xz2Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                i6f.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                on7Var2 = on7Var;
                if (j <= 60000) {
                }
            }
        }
        on7Var = new on7(this, bz2Var);
        Object obj2 = on7Var.c;
        i = on7Var.e;
        if (i == 0) {
        }
    }

    @Override // opc
    public final /* synthetic */ lpc i(ek2 ek2Var, g43 g43Var) {
        return pvb.a(this, ek2Var, g43Var);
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
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override // dm0
    public final float q1() {
        return 0.0f;
    }

    @Override // dm0
    public final int r1() {
        return 0;
    }

    @Override // dm0
    public final int s0() {
        return 0;
    }

    @Override // l40
    public final void w0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override // v22
    public final boolean x() {
        return false;
    }

    @Override // l40
    public final int z1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override // v22
    public final void Q() {
    }

    @Override // jf4
    public final void a() {
    }

    @Override // v22
    public final void e0() {
    }

    @Override // qj0
    public final long c(long j) {
        return j;
    }

    @Override // v22
    public final void h0(Object obj) {
    }

    @Override // v22
    public final void y0(TLRPC.User user) {
    }

    @Override // v22
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // v22
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
