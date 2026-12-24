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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class gpe implements pk9, xfc, vj0, o22, im0, kvc, ag4, s43, r40, zl2 {
    public static gpe E;
    public static final gpe a = new gpe();
    public static final gpe b = new gpe();
    public static final gpe c = new gpe();
    public static final /* synthetic */ gpe d = new gpe();
    public static final gpe e = new gpe();
    public static final gpe f = new gpe();
    public static final gpe h = new gpe();
    public static final gpe n = new gpe();
    public static final gpe r = new gpe();
    public static final gpe s = new gpe();
    public static final gpe w = new gpe();
    public static final gpe x = new gpe();
    public static final /* synthetic */ gpe y = new gpe();

    @Override // im0
    public final int H0() {
        return 0;
    }

    @Override // o22
    public final boolean I() {
        return false;
    }

    @Override // o22
    public final boolean I0() {
        return false;
    }

    @Override // im0
    public final int P0() {
        return 0;
    }

    @Override // im0
    public final int P1() {
        return 0;
    }

    @Override // r40
    public final void S(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override // im0
    public final float S0() {
        return -1.0f;
    }

    @Override // im0
    public final float T0() {
        return -1.0f;
    }

    @Override // pk9
    public final void accept(Object obj, Object obj2) {
        v6e v6eVar = (v6e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        q66 q66Var = new q66(Long.MAX_VALUE, 0, false, null, null);
        z5f z5fVar = v6eVar.B;
        vb4 vb4Var = null;
        vb4[] vb4VarArr = z5fVar == null ? null : z5fVar.b;
        if (vb4VarArr != null) {
            int length = vb4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                vb4 vb4Var2 = vb4VarArr[i];
                if ("get_last_location_with_request".equals(vb4Var2.a)) {
                    vb4Var = vb4Var2;
                    break;
                }
                i++;
            }
            if (vb4Var != null && vb4Var.b() >= 1) {
                bmf bmfVar = (bmf) v6eVar.k();
                n3e n3eVar = new n3e(taskCompletionSource, (byte) 0);
                Parcel R = bmfVar.R();
                int i2 = wzd.a;
                R.writeInt(1);
                q66Var.writeToParcel(R, 0);
                wzd.c(R, n3eVar);
                bmfVar.V(R, 82);
                return;
            }
        }
        bmf bmfVar2 = (bmf) v6eVar.k();
        Parcel R2 = bmfVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                bmfVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) wzd.a(obtain, Location.CREATOR);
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

    @Override // xfc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // ag4
    public final String b() {
        return null;
    }

    @Override // zl2
    public final long d() {
        return System.currentTimeMillis();
    }

    public final boolean e(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    @Override // kvc
    public final hvc f(Class cls, t43 t43Var) {
        t43Var.getClass();
        return new ku4(true);
    }

    @Override // kvc
    public final /* synthetic */ hvc g(uk2 uk2Var, t43 t43Var) {
        return m0c.a(this, uk2Var, t43Var);
    }

    public final void h(String str) {
        if (e(3)) {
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
    public final Object i(FileOutputStream fileOutputStream, nz2 nz2Var) {
        mq7 mq7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        mq7 mq7Var2;
        if (nz2Var instanceof mq7) {
            mq7Var = (mq7) nz2Var;
            int i2 = mq7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                mq7Var.e = i2 - TLObject.FLAG_31;
                Object obj = mq7Var.c;
                i = mq7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = mq7Var.b;
                    FileOutputStream fileOutputStream3 = mq7Var.a;
                    icf.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    mq7Var2 = mq7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || jpb.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        mq7Var2.a = fileOutputStream2;
                        mq7Var2.b = j;
                        mq7Var2.e = 1;
                        Object a2 = pwe.a(j, mq7Var2);
                        j03 j03Var = j03.a;
                        if (a2 == j03Var) {
                            return j03Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                icf.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                mq7Var2 = mq7Var;
                if (j <= 60000) {
                }
            }
        }
        mq7Var = new mq7(this, nz2Var);
        Object obj2 = mq7Var.c;
        i = mq7Var.e;
        if (i == 0) {
        }
    }

    @Override // r40
    public final int i1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override // im0
    public final int j() {
        return 0;
    }

    public Signature[] k(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public final void l(String str) {
        if (e(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public final void m(String str, Exception exc) {
        if (e(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override // im0
    public final int r0() {
        return 0;
    }

    @Override // o22
    public final void s(p1 p1Var) {
        p1Var.run();
    }

    @Override // im0
    public final float x1() {
        return 0.0f;
    }

    @Override // im0
    public final int y1() {
        return 0;
    }

    @Override // o22
    public final void Q() {
    }

    @Override // o22
    public final void T() {
    }

    @Override // ag4
    public final void a() {
    }

    @Override // vj0
    public final long c(long j) {
        return j;
    }

    @Override // o22
    public final void j0(Object obj) {
    }

    @Override // o22
    public final void u0(TLRPC.User user) {
    }

    @Override // o22
    public final void m0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // o22
    public final void E0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
