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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class nge implements me9, d8c, xi0, d22, ml0, xmc, ae4, h33, s30, rk2 {
    public static nge E;
    public static final nge a = new nge();
    public static final nge b = new nge();
    public static final nge c = new nge();
    public static final /* synthetic */ nge d = new nge();
    public static final nge e = new nge();
    public static final nge f = new nge();
    public static final nge h = new nge();
    public static final nge n = new nge();
    public static final nge r = new nge();
    public static final nge s = new nge();
    public static final nge w = new nge();
    public static final nge x = new nge();
    public static final /* synthetic */ nge y = new nge();

    @Override // d22
    public final boolean B0() {
        return false;
    }

    @Override // ml0
    public final int K1() {
        return 0;
    }

    @Override // ml0
    public final int V() {
        return 0;
    }

    @Override // me9
    public final void accept(Object obj, Object obj2) {
        byd bydVar = (byd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        q26 q26Var = new q26(Long.MAX_VALUE, 0, false, null, null);
        hxe hxeVar = bydVar.B;
        ga4 ga4Var = null;
        ga4[] ga4VarArr = hxeVar == null ? null : hxeVar.b;
        if (ga4VarArr != null) {
            int length = ga4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                ga4 ga4Var2 = ga4VarArr[i];
                if ("get_last_location_with_request".equals(ga4Var2.a)) {
                    ga4Var = ga4Var2;
                    break;
                }
                i++;
            }
            if (ga4Var != null && ga4Var.b() >= 1) {
                idf idfVar = (idf) bydVar.k();
                sud sudVar = new sud(taskCompletionSource, (byte) 0);
                Parcel R = idfVar.R();
                int i2 = brd.a;
                R.writeInt(1);
                q26Var.writeToParcel(R, 0);
                brd.c(R, sudVar);
                idfVar.V(R, 82);
                return;
            }
        }
        idf idfVar2 = (idf) bydVar.k();
        Parcel R2 = idfVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                idfVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) brd.a(obtain, Location.CREATOR);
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

    @Override // d8c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // ae4
    public final String b() {
        return null;
    }

    @Override // xmc
    public final umc c(Class cls, i33 i33Var) {
        i33Var.getClass();
        return new ls4(true);
    }

    @Override // rk2
    public final long e() {
        return System.currentTimeMillis();
    }

    public final boolean f(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    public final void g(String str) {
        if (f(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override // ml0
    public final int g0() {
        return 0;
    }

    @Override // ml0
    public final float g1() {
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:10:0x0075). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(FileOutputStream fileOutputStream, dy2 dy2Var) {
        hm7 hm7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        hm7 hm7Var2;
        if (dy2Var instanceof hm7) {
            hm7Var = (hm7) dy2Var;
            int i2 = hm7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                hm7Var.e = i2 - TLObject.FLAG_31;
                Object obj = hm7Var.c;
                i = hm7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = hm7Var.b;
                    FileOutputStream fileOutputStream3 = hm7Var.a;
                    m3f.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    hm7Var2 = hm7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || hib.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        hm7Var2.a = fileOutputStream2;
                        hm7Var2.b = j;
                        hm7Var2.e = 1;
                        Object a2 = aoe.a(j, hm7Var2);
                        zy2 zy2Var = zy2.a;
                        if (a2 == zy2Var) {
                            return zy2Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                m3f.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                hm7Var2 = hm7Var;
                if (j <= 60000) {
                }
            }
        }
        hm7Var = new hm7(this, dy2Var);
        Object obj2 = hm7Var.c;
        i = hm7Var.e;
        if (i == 0) {
        }
    }

    @Override // ml0
    public final int h1() {
        return 0;
    }

    public Signature[] i(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // xmc
    public final /* synthetic */ umc j(mj2 mj2Var, i33 i33Var) {
        return psb.a(this, mj2Var, i33Var);
    }

    @Override // s30
    public final void j0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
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

    @Override // d22
    public final void p(p1 p1Var) {
        p1Var.run();
    }

    @Override // s30
    public final int p1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override // ml0
    public final int r1() {
        return 0;
    }

    @Override // ml0
    public final int u0() {
        return 0;
    }

    @Override // ml0
    public final float w0() {
        return -1.0f;
    }

    @Override // d22
    public final boolean x() {
        return false;
    }

    @Override // ml0
    public final float y0() {
        return -1.0f;
    }

    @Override // d22
    public final void L() {
    }

    @Override // ae4
    public final void a() {
    }

    @Override // d22
    public final void b0() {
    }

    @Override // xi0
    public final long d(long j) {
        return j;
    }

    @Override // d22
    public final void f0(Object obj) {
    }

    @Override // d22
    public final void q0(TLRPC.User user) {
    }

    @Override // d22
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // d22
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
