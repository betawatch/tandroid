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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class jfe implements hd9, w6c, mi0, q12, bl0, plc, fd4, n23, i30, yj2 {
    public static jfe E;
    public static final jfe a = new jfe();
    public static final jfe b = new jfe();
    public static final jfe c = new jfe();
    public static final /* synthetic */ jfe d = new jfe();
    public static final jfe e = new jfe();
    public static final jfe f = new jfe();
    public static final jfe h = new jfe();
    public static final jfe n = new jfe();
    public static final jfe r = new jfe();
    public static final jfe s = new jfe();
    public static final jfe w = new jfe();
    public static final jfe x = new jfe();
    public static final /* synthetic */ jfe y = new jfe();

    @Override // bl0
    public final float B0() {
        return -1.0f;
    }

    @Override // bl0
    public final float D0() {
        return -1.0f;
    }

    @Override // q12
    public final boolean J() {
        return false;
    }

    @Override // q12
    public final boolean O0() {
        return false;
    }

    @Override // bl0
    public final int Q1() {
        return 0;
    }

    @Override // bl0
    public final int X() {
        return 0;
    }

    @Override // hd9
    public final void accept(Object obj, Object obj2) {
        xwd xwdVar = (xwd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        t16 t16Var = new t16(Long.MAX_VALUE, 0, false, null, null);
        ewe eweVar = xwdVar.B;
        l94 l94Var = null;
        l94[] l94VarArr = eweVar == null ? null : eweVar.b;
        if (l94VarArr != null) {
            int length = l94VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                l94 l94Var2 = l94VarArr[i];
                if ("get_last_location_with_request".equals(l94Var2.a)) {
                    l94Var = l94Var2;
                    break;
                }
                i++;
            }
            if (l94Var != null && l94Var.b() >= 1) {
                fcf fcfVar = (fcf) xwdVar.k();
                ntd ntdVar = new ntd(taskCompletionSource, (byte) 0);
                Parcel R = fcfVar.R();
                int i2 = xpd.a;
                R.writeInt(1);
                t16Var.writeToParcel(R, 0);
                xpd.c(R, ntdVar);
                fcfVar.V(R, 82);
                return;
            }
        }
        fcf fcfVar2 = (fcf) xwdVar.k();
        Parcel R2 = fcfVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                fcfVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) xpd.a(obtain, Location.CREATOR);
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

    @Override // w6c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // fd4
    public final String b() {
        return null;
    }

    @Override // q12
    public final void b1(vq0 vq0Var) {
        vq0Var.run();
    }

    public final boolean d(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    @Override // yj2
    public final long e() {
        return System.currentTimeMillis();
    }

    @Override // plc
    public final mlc f(Class cls, o23 o23Var) {
        o23Var.getClass();
        return new pr4(true);
    }

    public final void g(String str) {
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
    public final Object h(FileOutputStream fileOutputStream, kx2 kx2Var) {
        hl7 hl7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        hl7 hl7Var2;
        if (kx2Var instanceof hl7) {
            hl7Var = (hl7) kx2Var;
            int i2 = hl7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                hl7Var.e = i2 - TLObject.FLAG_31;
                Object obj = hl7Var.c;
                i = hl7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = hl7Var.b;
                    FileOutputStream fileOutputStream3 = hl7Var.a;
                    e2f.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    hl7Var2 = hl7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || bhb.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        hl7Var2.a = fileOutputStream2;
                        hl7Var2.b = j;
                        hl7Var2.e = 1;
                        Object a2 = tme.a(j, hl7Var2);
                        gy2 gy2Var = gy2.a;
                        if (a2 == gy2Var) {
                            return gy2Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                e2f.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                hl7Var2 = hl7Var;
                if (j <= 60000) {
                }
            }
        }
        hl7Var = new hl7(this, kx2Var);
        Object obj2 = hl7Var.c;
        i = hl7Var.e;
        if (i == 0) {
        }
    }

    public Signature[] i(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // plc
    public final /* synthetic */ mlc j(ti2 ti2Var, o23 o23Var) {
        return irb.a(this, ti2Var, o23Var);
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
    public final float m1() {
        return 0.0f;
    }

    @Override // bl0
    public final int p0() {
        return 0;
    }

    @Override // bl0
    public final int p1() {
        return 0;
    }

    @Override // i30
    public final int s1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override // i30
    public final void t0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override // bl0
    public final int x0() {
        return 0;
    }

    @Override // bl0
    public final int x1() {
        return 0;
    }

    @Override // fd4
    public final void a() {
    }

    @Override // q12
    public final void f0() {
    }

    @Override // q12
    public final void m0() {
    }

    @Override // q12
    public final void E0(TLRPC.User user) {
    }

    @Override // mi0
    public final long c(long j) {
        return j;
    }

    @Override // q12
    public final void v0(Object obj) {
    }

    @Override // q12
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // q12
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
