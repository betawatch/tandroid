// default package

import android.location.Location;
import android.os.Parcel;
import android.os.SystemClock;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kfi implements eq2, ma9, r9f, u05, kw2, e50, ny8, nqf, voa, l50, h13, xb6 {
    public static kfi a;
    public static final kfi b = new kfi();
    public static final kfi c = new kfi();
    public static final kfi d = new kfi();
    public static final /* synthetic */ kfi e = new kfi();
    public static final kfi f = new kfi();
    public static final kfi h = new kfi();
    public static final kfi n = new kfi();
    public static final kfi r = new kfi();
    public static final kfi s = new kfi();
    public static final kfi w = new kfi();
    public static final kfi x = new kfi();
    public static final kfi y = new kfi();
    public static final /* synthetic */ kfi H = new kfi();

    public static qb6 d(pb6 pb6Var, pe peVar) {
        IOException iOException = (IOException) peVar.c;
        if (!(iOException instanceof ak5)) {
            return null;
        }
        int i = ((ak5) iOException).c;
        if (i != 403 && i != 404 && i != 410 && i != 416 && i != 500 && i != 503) {
            return null;
        }
        if (pb6Var.e) {
            if (pb6Var.a(2)) {
                return new qb6(2, 60000L);
            }
            if (pb6Var.a(1)) {
                return new qb6(1, 300000L);
            }
            return null;
        }
        if (pb6Var.a(1)) {
            return new qb6(1, 300000L);
        }
        if (pb6Var.a(2)) {
            return new qb6(2, 60000L);
        }
        return null;
    }

    public static long f(pe peVar) {
        for (Throwable th = (IOException) peVar.c; th != null; th = th.getCause()) {
            if ((th instanceof u18) || (th instanceof FileNotFoundException) || (th instanceof xj5) || (th instanceof zb6)) {
                return -9223372036854775807L;
            }
            if ((th instanceof s63) && ((s63) th).a == 2008) {
                return -9223372036854775807L;
            }
        }
        return Math.min((peVar.b - 1) * 1000, 5000);
    }

    public static short h(short s2, short s3) {
        int i = s2 + 32768;
        int i2 = s3 + 32768;
        int i3 = (i < 32768 || i2 < 32768) ? (i * i2) / 32768 : (((i + i2) << 1) - ((i * i2) / 32768)) - 65535;
        return (short) ((i3 != 65536 ? i3 : 65535) - 32768);
    }

    public static synchronized void l() {
        synchronized (kfi.class) {
            if (a == null) {
                a = new kfi();
            }
        }
    }

    @Override // nqf
    public final /* synthetic */ jqf B(xh2 xh2Var, i13 i13Var) {
        return dja.a(this, xh2Var, i13Var);
    }

    @Override // e50
    public final void E(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(h(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override // eq2
    public final Object G(ll2 ll2Var) {
        Object h2 = ll2Var.h(new y19(ff0.class, Executor.class));
        h2.getClass();
        return new d54((Executor) h2);
    }

    @Override // e50
    public final int S(int i, int i2, int i3) {
        return i / 2;
    }

    @Override // xb6
    public final void a() {
        synchronized (uqg.a) {
            Object obj = uqg.b;
            synchronized (obj) {
                try {
                    if (uqg.c) {
                        return;
                    }
                    long b2 = uqg.b();
                    synchronized (obj) {
                        SystemClock.elapsedRealtime();
                        uqg.d = b2;
                        uqg.c = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // ma9
    public final void accept(Object obj, Object obj2) {
        x0h x0hVar = (x0h) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        a16 a16Var = new a16(Long.MAX_VALUE, 0, false, null, null);
        zzh zzhVar = x0hVar.B;
        a94 a94Var = null;
        a94[] a94VarArr = zzhVar == null ? null : zzhVar.b;
        if (a94VarArr != null) {
            int length = a94VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                a94 a94Var2 = a94VarArr[i];
                if ("get_last_location_with_request".equals(a94Var2.a)) {
                    a94Var = a94Var2;
                    break;
                }
                i++;
            }
            if (a94Var != null && a94Var.b() >= 1) {
                agi agiVar = (agi) x0hVar.k();
                oxg oxgVar = new oxg(taskCompletionSource, (byte) 0);
                Parcel R = agiVar.R();
                int i2 = ztg.a;
                R.writeInt(1);
                a16Var.writeToParcel(R, 0);
                ztg.c(R, oxgVar);
                agiVar.V(R, 82);
                return;
            }
        }
        agi agiVar2 = (agi) x0hVar.k();
        Parcel R2 = agiVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                agiVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) ztg.a(obtain, Location.CREATOR);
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

    @Override // r9f
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    public final abi c(wo4 wo4Var) {
        byte b2;
        byte b3;
        String str = wo4Var.t;
        if (str != null) {
            b2 = 1;
            b3 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new et(b3);
                case "application/x-icy":
                    return new bn5();
                case "application/id3":
                    return new gn5(null);
                case "application/x-emsg":
                    return new et(b2);
                case "application/x-scte35":
                    return new lna();
            }
        }
        ld6.l(b50.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    public final int e(int i) {
        return i == 7 ? 6 : 3;
    }

    @Override // l50
    public final void g(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            ld6.l("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override // ny8
    public final Object get() {
        return new fg5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0081 -> B:13:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0084 -> B:13:0x0063). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(List list, z63 z63Var, jw2 jw2Var) {
        e63 e63Var;
        int i;
        List list2;
        Iterator it;
        j99 j99Var;
        Throwable th;
        if (jw2Var instanceof e63) {
            e63Var = (e63) jw2Var;
            int i2 = e63Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                e63Var.e = i2 - TLObject.FLAG_31;
                Object obj = e63Var.c;
                i = e63Var.e;
                Object obj2 = dx2.a;
                if (i != 0) {
                    d8i.b(obj);
                    ArrayList arrayList = new ArrayList();
                    g63 g63Var = new g63(list, arrayList, null);
                    e63Var.a = arrayList;
                    e63Var.e = 1;
                    if (z63Var.a(g63Var, e63Var) != obj2) {
                        list2 = arrayList;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i != 2) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = e63Var.b;
                    j99Var = (j99) e63Var.a;
                    try {
                        d8i.b(obj);
                    } catch (Throwable th2) {
                        Object obj3 = j99Var.a;
                        if (obj3 == null) {
                            j99Var.a = th2;
                        } else {
                            ewh.a((Throwable) obj3, th2);
                        }
                    }
                    while (it.hasNext()) {
                        ns4 ns4Var = (ns4) it.next();
                        e63Var.a = j99Var;
                        e63Var.b = it;
                        e63Var.e = 2;
                        if (ns4Var.invoke(e63Var) == obj2) {
                            return obj2;
                        }
                    }
                    th = (Throwable) j99Var.a;
                    if (th == null) {
                        return egf.a;
                    }
                    throw th;
                }
                list2 = (List) e63Var.a;
                d8i.b(obj);
                j99 j99Var2 = new j99();
                it = list2.iterator();
                j99Var = j99Var2;
                while (it.hasNext()) {
                }
                th = (Throwable) j99Var.a;
                if (th == null) {
                }
            }
        }
        e63Var = new e63(this, jw2Var);
        Object obj4 = e63Var.c;
        i = e63Var.e;
        Object obj22 = dx2.a;
        if (i != 0) {
        }
        j99 j99Var22 = new j99();
        it = list2.iterator();
        j99Var = j99Var22;
        while (it.hasNext()) {
        }
        th = (Throwable) j99Var.a;
        if (th == null) {
        }
    }

    public final boolean k(wo4 wo4Var) {
        String str = wo4Var.t;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    @Override // nqf
    public final jqf t(Class cls, i13 i13Var) {
        i13Var.getClass();
        return new xq4(true);
    }

    @Override // voa
    public final StackTraceElement[] x(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    @Override // u05
    public final void N() {
    }

    @Override // xb6
    public final void b() {
    }

    @Override // u05
    public final void j() {
    }

    @Override // u05
    public final void y(x05 x05Var) {
    }
}
