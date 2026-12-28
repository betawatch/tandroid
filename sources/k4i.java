// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ShortBuffer;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class k4i implements ps2, xh9, dye, j55, wy2, k50, m59, oef, ug4, y33 {
    public static k4i J;
    public static k4i b;
    public final /* synthetic */ byte a;
    public static final k4i c = new k4i(1);
    public static final k4i d = new k4i(2);
    public static final k4i e = new k4i(3);
    public static final /* synthetic */ k4i f = new k4i(4);
    public static final k4i h = new k4i(5);
    public static final k4i n = new k4i(6);
    public static final k4i r = new k4i(7);
    public static final k4i s = new k4i(8);
    public static final k4i w = new k4i(9);
    public static final k4i x = new k4i(10);
    public static final k4i y = new k4i(11);
    public static final k4i H = new k4i(12);
    public static final /* synthetic */ k4i I = new k4i(13);

    public k4i() {
        this.a = (byte) 25;
        new TreeMap(String.CASE_INSENSITIVE_ORDER).clear();
    }

    public static ch6 e(bh6 bh6Var, ne neVar) {
        IOException iOException = (IOException) neVar.c;
        if (!(iOException instanceof ap5)) {
            return null;
        }
        int i = ((ap5) iOException).c;
        if (i != 403 && i != 404 && i != 410 && i != 416 && i != 500 && i != 503) {
            return null;
        }
        if (bh6Var.e) {
            if (bh6Var.a(2)) {
                return new ch6(2, 60000L);
            }
            if (bh6Var.a(1)) {
                return new ch6(1, 300000L);
            }
            return null;
        }
        if (bh6Var.a(1)) {
            return new ch6(1, 300000L);
        }
        if (bh6Var.a(2)) {
            return new ch6(2, 60000L);
        }
        return null;
    }

    public static long g(ne neVar) {
        for (Throwable th = (IOException) neVar.c; th != null; th = th.getCause()) {
            if ((th instanceof c78) || (th instanceof FileNotFoundException) || (th instanceof xo5) || (th instanceof lh6)) {
                return -9223372036854775807L;
            }
            if ((th instanceof k93) && ((k93) th).a == 2008) {
                return -9223372036854775807L;
            }
        }
        return Math.min((neVar.b - 1) * 1000, 5000);
    }

    public static short h(short s2, short s3) {
        int i = s2 + 32768;
        int i2 = s3 + 32768;
        int i3 = (i < 32768 || i2 < 32768) ? (i * i2) / 32768 : (((i + i2) << 1) - ((i * i2) / 32768)) - 65535;
        return (short) ((i3 != 65536 ? i3 : 65535) - 32768);
    }

    public static synchronized void k() {
        synchronized (k4i.class) {
            if (b == null) {
                b = new k4i((byte) 0);
            }
        }
    }

    @Override // k50
    public final int F1(int i, int i2, int i3) {
        switch (this.a) {
            case 19:
                return i / 2;
            default:
                return i << 1;
        }
    }

    @Override // k50
    public final void I0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int i3 = 0;
        switch (this.a) {
            case 19:
                int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
                while (i3 < min) {
                    shortBuffer2.put(h(shortBuffer.get(), shortBuffer.get()));
                    i3++;
                }
                break;
            default:
                int min2 = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
                while (i3 < min2) {
                    short s2 = shortBuffer.get();
                    shortBuffer2.put(s2);
                    shortBuffer2.put(s2);
                    i3++;
                }
                break;
        }
    }

    @Override // oef
    public final kef L0(Class cls, z33 z33Var) {
        z33Var.getClass();
        return new ev4(true);
    }

    @Override // xh9
    public final void accept(Object obj, Object obj2) {
        vpg vpgVar = (vpg) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        m66 m66Var = new m66(Long.MAX_VALUE, 0, false, null, null);
        yoh yohVar = vpgVar.B;
        sc4 sc4Var = null;
        sc4[] sc4VarArr = yohVar == null ? null : yohVar.b;
        if (sc4VarArr != null) {
            int length = sc4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                sc4 sc4Var2 = sc4VarArr[i];
                if ("get_last_location_with_request".equals(sc4Var2.a)) {
                    sc4Var = sc4Var2;
                    break;
                }
                i++;
            }
            if (sc4Var != null && sc4Var.b() >= 1) {
                b5i b5iVar = (b5i) vpgVar.k();
                nmg nmgVar = new nmg(taskCompletionSource, (byte) 0);
                Parcel R = b5iVar.R();
                int i2 = xig.a;
                R.writeInt(1);
                m66Var.writeToParcel(R, 0);
                xig.c(R, nmgVar);
                b5iVar.V(R, 82);
                return;
            }
        }
        b5i b5iVar2 = (b5i) vpgVar.k();
        Parcel R2 = b5iVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                b5iVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) xig.a(obtain, Location.CREATOR);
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

    @Override // dye
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // ug4
    public final String b() {
        return null;
    }

    public final pxh c(dt4 dt4Var) {
        byte b2;
        byte b3;
        String str = dt4Var.t;
        if (str != null) {
            b2 = 1;
            b3 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new ct(b3);
                case "application/x-icy":
                    return new es5();
                case "application/id3":
                    return new js5(null);
                case "application/x-emsg":
                    return new ct(b2);
                case "application/x-scte35":
                    return new exa();
            }
        }
        ji6.l(h50.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:10:0x0075). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(FileOutputStream fileOutputStream, uy2 uy2Var) {
        ip7 ip7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        ip7 ip7Var2;
        if (uy2Var instanceof ip7) {
            ip7Var = (ip7) uy2Var;
            int i2 = ip7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ip7Var.e = i2 - TLObject.FLAG_31;
                Object obj = ip7Var.c;
                i = ip7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = ip7Var.b;
                    FileOutputStream fileOutputStream3 = ip7Var.a;
                    gwh.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    ip7Var2 = ip7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || ilb.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        ip7Var2.a = fileOutputStream2;
                        ip7Var2.b = j;
                        ip7Var2.e = 1;
                        Object a = xgh.a(j, ip7Var2);
                        qz2 qz2Var = qz2.a;
                        if (a == qz2Var) {
                            return qz2Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                gwh.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                ip7Var2 = ip7Var;
                if (j <= 60000) {
                }
            }
        }
        ip7Var = new ip7(this, uy2Var);
        Object obj2 = ip7Var.c;
        i = ip7Var.e;
        if (i == 0) {
        }
    }

    public final int f(int i) {
        return i == 7 ? 6 : 3;
    }

    @Override // m59
    public final Object get() {
        return new bl5(Executors.newSingleThreadExecutor(), (byte) 1);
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
    public final Object i(List list, r93 r93Var, vy2 vy2Var) {
        w83 w83Var;
        int i;
        List list2;
        Iterator it;
        ug9 ug9Var;
        Throwable th;
        if (vy2Var instanceof w83) {
            w83Var = (w83) vy2Var;
            int i2 = w83Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                w83Var.e = i2 - TLObject.FLAG_31;
                Object obj = w83Var.c;
                i = w83Var.e;
                Object obj2 = qz2.a;
                if (i != 0) {
                    gwh.b(obj);
                    ArrayList arrayList = new ArrayList();
                    y83 y83Var = new y83(list, arrayList, null);
                    w83Var.a = arrayList;
                    w83Var.e = 1;
                    if (r93Var.a(y83Var, w83Var) != obj2) {
                        list2 = arrayList;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i != 2) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = w83Var.b;
                    ug9Var = (ug9) w83Var.a;
                    try {
                        gwh.b(obj);
                    } catch (Throwable th2) {
                        Object obj3 = ug9Var.a;
                        if (obj3 == null) {
                            ug9Var.a = th2;
                        } else {
                            dkh.a((Throwable) obj3, th2);
                        }
                    }
                    while (it.hasNext()) {
                        ww4 ww4Var = (ww4) it.next();
                        w83Var.a = ug9Var;
                        w83Var.b = it;
                        w83Var.e = 2;
                        if (ww4Var.invoke(w83Var) == obj2) {
                            return obj2;
                        }
                    }
                    th = (Throwable) ug9Var.a;
                    if (th == null) {
                        return j4f.a;
                    }
                    throw th;
                }
                list2 = (List) w83Var.a;
                gwh.b(obj);
                ug9 ug9Var2 = new ug9();
                it = list2.iterator();
                ug9Var = ug9Var2;
                while (it.hasNext()) {
                }
                th = (Throwable) ug9Var.a;
                if (th == null) {
                }
            }
        }
        w83Var = new w83(this, vy2Var);
        Object obj4 = w83Var.c;
        i = w83Var.e;
        Object obj22 = qz2.a;
        if (i != 0) {
        }
        ug9 ug9Var22 = new ug9();
        it = list2.iterator();
        ug9Var = ug9Var22;
        while (it.hasNext()) {
        }
        th = (Throwable) ug9Var.a;
        if (th == null) {
        }
    }

    public final boolean j(dt4 dt4Var) {
        String str = dt4Var.t;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    @Override // oef
    public final /* synthetic */ kef q1(ek2 ek2Var, z33 z33Var) {
        return emb.a(this, ek2Var, z33Var);
    }

    @Override // ps2
    public final Object r0(un2 un2Var) {
        Object i = un2Var.i(new z89(mf0.class, Executor.class));
        i.getClass();
        return new v84((Executor) i);
    }

    public /* synthetic */ k4i(byte b2) {
        this.a = b2;
    }

    @Override // j55
    public final void C() {
    }

    @Override // j55
    public final void E0() {
    }

    @Override // ug4
    public final void a() {
    }

    @Override // j55
    public final void I(m55 m55Var) {
    }
}
