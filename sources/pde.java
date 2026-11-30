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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class pde implements ac9, p5c, mi0, q12, bl0, hkc, zc4, m23, i30, xj2 {
    public static pde E;
    public static final pde a = new pde();
    public static final pde b = new pde();
    public static final pde c = new pde();
    public static final /* synthetic */ pde d = new pde();
    public static final pde e = new pde();
    public static final pde f = new pde();
    public static final pde h = new pde();
    public static final pde n = new pde();
    public static final pde r = new pde();
    public static final pde s = new pde();
    public static final pde w = new pde();
    public static final pde x = new pde();
    public static final /* synthetic */ pde y = new pde();

    @Override // bl0
    public final float B0() {
        return -1.0f;
    }

    @Override // bl0
    public final float D0() {
        return -1.0f;
    }

    @Override // q12
    public final boolean E0() {
        return false;
    }

    @Override // q12
    public final void O0(vq0 vq0Var) {
        vq0Var.run();
    }

    @Override // bl0
    public final int Q1() {
        return 0;
    }

    @Override // bl0
    public final int X() {
        return 0;
    }

    @Override // ac9
    public final void accept(Object obj, Object obj2) {
        evd evdVar = (evd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        q06 q06Var = new q06(Long.MAX_VALUE, 0, false, null, null);
        lue lueVar = evdVar.B;
        j94 j94Var = null;
        j94[] j94VarArr = lueVar == null ? null : lueVar.b;
        if (j94VarArr != null) {
            int length = j94VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                j94 j94Var2 = j94VarArr[i];
                if ("get_last_location_with_request".equals(j94Var2.a)) {
                    j94Var = j94Var2;
                    break;
                }
                i++;
            }
            if (j94Var != null && j94Var.b() >= 1) {
                naf nafVar = (naf) evdVar.k();
                vrd vrdVar = new vrd(taskCompletionSource, (byte) 0);
                Parcel R = nafVar.R();
                int i2 = fod.a;
                R.writeInt(1);
                q06Var.writeToParcel(R, 0);
                fod.c(R, vrdVar);
                nafVar.V(R, 82);
                return;
            }
        }
        naf nafVar2 = (naf) evdVar.k();
        Parcel R2 = nafVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                nafVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) fod.a(obtain, Location.CREATOR);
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

    @Override // p5c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // zc4
    public final String b() {
        return null;
    }

    public final boolean d(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    @Override // xj2
    public final long e() {
        return System.currentTimeMillis();
    }

    public final void f(String str) {
        if (d(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override // hkc
    public final ekc g(Class cls, n23 n23Var) {
        n23Var.getClass();
        return new kr4(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:10:0x0075). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(FileOutputStream fileOutputStream, ix2 ix2Var) {
        fk7 fk7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        fk7 fk7Var2;
        if (ix2Var instanceof fk7) {
            fk7Var = (fk7) ix2Var;
            int i2 = fk7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                fk7Var.e = i2 - TLObject.FLAG_31;
                Object obj = fk7Var.c;
                i = fk7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = fk7Var.b;
                    FileOutputStream fileOutputStream3 = fk7Var.a;
                    k0f.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    fk7Var2 = fk7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || ufb.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        fk7Var2.a = fileOutputStream2;
                        fk7Var2.b = j;
                        fk7Var2.e = 1;
                        Object a2 = xke.a(j, fk7Var2);
                        ey2 ey2Var = ey2.a;
                        if (a2 == ey2Var) {
                            return ey2Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                k0f.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                fk7Var2 = fk7Var;
                if (j <= 60000) {
                }
            }
        }
        fk7Var = new fk7(this, ix2Var);
        Object obj2 = fk7Var.c;
        i = fk7Var.e;
        if (i == 0) {
        }
    }

    public Signature[] i(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // hkc
    public final /* synthetic */ ekc j(si2 si2Var, n23 n23Var) {
        return mqb.a(this, si2Var, n23Var);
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

    @Override // bl0
    public final int m0() {
        return 0;
    }

    @Override // bl0
    public final float m1() {
        return 0.0f;
    }

    @Override // q12
    public final boolean o() {
        return false;
    }

    @Override // bl0
    public final int o1() {
        return 0;
    }

    @Override // i30
    public final void p0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override // i30
    public final int s1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override // bl0
    public final int x0() {
        return 0;
    }

    @Override // bl0
    public final int x1() {
        return 0;
    }

    @Override // q12
    public final void R() {
    }

    @Override // q12
    public final void V() {
    }

    @Override // zc4
    public final void a() {
    }

    @Override // mi0
    public final long c(long j) {
        return j;
    }

    @Override // q12
    public final void e0(Object obj) {
    }

    @Override // q12
    public final void i0(TLRPC.User user) {
    }

    @Override // q12
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // q12
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
