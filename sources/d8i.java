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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class d8i implements qs2, pj9, g1f, k55, yy2, k50, e79, lif, vg4, z33 {
    public static d8i J;
    public static d8i b;
    public final /* synthetic */ byte a;
    public static final d8i c = new d8i(1);
    public static final d8i d = new d8i(2);
    public static final d8i e = new d8i(3);
    public static final /* synthetic */ d8i f = new d8i(4);
    public static final d8i h = new d8i(5);
    public static final d8i n = new d8i(6);
    public static final d8i r = new d8i(7);
    public static final d8i s = new d8i(8);
    public static final d8i w = new d8i(9);
    public static final d8i x = new d8i(10);
    public static final d8i y = new d8i(11);
    public static final d8i H = new d8i(12);
    public static final /* synthetic */ d8i I = new d8i(13);

    public d8i() {
        this.a = (byte) 25;
        new TreeMap(String.CASE_INSENSITIVE_ORDER).clear();
    }

    public static gh6 e(fh6 fh6Var, ne neVar) {
        IOException iOException = (IOException) neVar.c;
        if (!(iOException instanceof cp5)) {
            return null;
        }
        int i = ((cp5) iOException).c;
        if (i != 403 && i != 404 && i != 410 && i != 416 && i != 500 && i != 503) {
            return null;
        }
        if (fh6Var.e) {
            if (fh6Var.a(2)) {
                return new gh6(2, 60000L);
            }
            if (fh6Var.a(1)) {
                return new gh6(1, 300000L);
            }
            return null;
        }
        if (fh6Var.a(1)) {
            return new gh6(1, 300000L);
        }
        if (fh6Var.a(2)) {
            return new gh6(2, 60000L);
        }
        return null;
    }

    public static long g(ne neVar) {
        for (Throwable th = (IOException) neVar.c; th != null; th = th.getCause()) {
            if ((th instanceof u88) || (th instanceof FileNotFoundException) || (th instanceof zo5) || (th instanceof ph6)) {
                return -9223372036854775807L;
            }
            if ((th instanceof l93) && ((l93) th).a == 2008) {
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
        synchronized (d8i.class) {
            if (b == null) {
                b = new d8i((byte) 0);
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

    @Override // lif
    public final hif M0(Class cls, a43 a43Var) {
        a43Var.getClass();
        return new fv4(true);
    }

    @Override // pj9
    public final void accept(Object obj, Object obj2) {
        qtg qtgVar = (qtg) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        p66 p66Var = new p66(Long.MAX_VALUE, 0, false, null, null);
        ssh sshVar = qtgVar.B;
        tc4 tc4Var = null;
        tc4[] tc4VarArr = sshVar == null ? null : sshVar.b;
        if (tc4VarArr != null) {
            int length = tc4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                tc4 tc4Var2 = tc4VarArr[i];
                if ("get_last_location_with_request".equals(tc4Var2.a)) {
                    tc4Var = tc4Var2;
                    break;
                }
                i++;
            }
            if (tc4Var != null && tc4Var.b() >= 1) {
                u8i u8iVar = (u8i) qtgVar.k();
                hqg hqgVar = new hqg(taskCompletionSource, (byte) 0);
                Parcel R = u8iVar.R();
                int i2 = rmg.a;
                R.writeInt(1);
                p66Var.writeToParcel(R, 0);
                rmg.c(R, hqgVar);
                u8iVar.V(R, 82);
                return;
            }
        }
        u8i u8iVar2 = (u8i) qtgVar.k();
        Parcel R2 = u8iVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                u8iVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) rmg.a(obtain, Location.CREATOR);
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

    @Override // g1f
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // vg4
    public final String b() {
        return null;
    }

    public final h1i c(et4 et4Var) {
        byte b2;
        byte b3;
        String str = et4Var.t;
        if (str != null) {
            b2 = 1;
            b3 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new ct(b3);
                case "application/x-icy":
                    return new gs5();
                case "application/id3":
                    return new ls5(null);
                case "application/x-emsg":
                    return new ct(b2);
                case "application/x-scte35":
                    return new zya();
            }
        }
        ej6.j(h50.i("Attempted to create decoder for unsupported MIME type: ", str));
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
    public final Object d(FileOutputStream fileOutputStream, wy2 wy2Var) {
        nq7 nq7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        nq7 nq7Var2;
        if (wy2Var instanceof nq7) {
            nq7Var = (nq7) wy2Var;
            int i2 = nq7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                nq7Var.e = i2 - TLObject.FLAG_31;
                Object obj = nq7Var.c;
                i = nq7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = nq7Var.b;
                    FileOutputStream fileOutputStream3 = nq7Var.a;
                    wzh.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    nq7Var2 = nq7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || inb.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        nq7Var2.a = fileOutputStream2;
                        nq7Var2.b = j;
                        nq7Var2.e = 1;
                        Object a = qkh.a(j, nq7Var2);
                        sz2 sz2Var = sz2.a;
                        if (a == sz2Var) {
                            return sz2Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                wzh.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                nq7Var2 = nq7Var;
                if (j <= 60000) {
                }
            }
        }
        nq7Var = new nq7(this, wy2Var);
        Object obj2 = nq7Var.c;
        i = nq7Var.e;
        if (i == 0) {
        }
    }

    public final int f(int i) {
        return i == 7 ? 6 : 3;
    }

    @Override // e79
    public final Object get() {
        return new dl5(Executors.newSingleThreadExecutor(), (byte) 1);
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
    public final Object i(List list, s93 s93Var, xy2 xy2Var) {
        x83 x83Var;
        int i;
        List list2;
        Iterator it;
        mi9 mi9Var;
        Throwable th;
        if (xy2Var instanceof x83) {
            x83Var = (x83) xy2Var;
            int i2 = x83Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                x83Var.e = i2 - TLObject.FLAG_31;
                Object obj = x83Var.c;
                i = x83Var.e;
                Object obj2 = sz2.a;
                if (i != 0) {
                    wzh.b(obj);
                    ArrayList arrayList = new ArrayList();
                    z83 z83Var = new z83(list, arrayList, null);
                    x83Var.a = arrayList;
                    x83Var.e = 1;
                    if (s93Var.a(z83Var, x83Var) != obj2) {
                        list2 = arrayList;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i != 2) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = x83Var.b;
                    mi9Var = (mi9) x83Var.a;
                    try {
                        wzh.b(obj);
                    } catch (Throwable th2) {
                        Object obj3 = mi9Var.a;
                        if (obj3 == null) {
                            mi9Var.a = th2;
                        } else {
                            unh.a((Throwable) obj3, th2);
                        }
                    }
                    while (it.hasNext()) {
                        xw4 xw4Var = (xw4) it.next();
                        x83Var.a = mi9Var;
                        x83Var.b = it;
                        x83Var.e = 2;
                        if (xw4Var.invoke(x83Var) == obj2) {
                            return obj2;
                        }
                    }
                    th = (Throwable) mi9Var.a;
                    if (th == null) {
                        return a8f.a;
                    }
                    throw th;
                }
                list2 = (List) x83Var.a;
                wzh.b(obj);
                mi9 mi9Var2 = new mi9();
                it = list2.iterator();
                mi9Var = mi9Var2;
                while (it.hasNext()) {
                }
                th = (Throwable) mi9Var.a;
                if (th == null) {
                }
            }
        }
        x83Var = new x83(this, xy2Var);
        Object obj4 = x83Var.c;
        i = x83Var.e;
        Object obj22 = sz2.a;
        if (i != 0) {
        }
        mi9 mi9Var22 = new mi9();
        it = list2.iterator();
        mi9Var = mi9Var22;
        while (it.hasNext()) {
        }
        th = (Throwable) mi9Var.a;
        if (th == null) {
        }
    }

    public final boolean j(et4 et4Var) {
        String str = et4Var.t;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    @Override // qs2
    public final Object q0(vn2 vn2Var) {
        Object i = vn2Var.i(new sa9(mf0.class, Executor.class));
        i.getClass();
        return new w84((Executor) i);
    }

    @Override // lif
    public final /* synthetic */ hif r1(fk2 fk2Var, a43 a43Var) {
        return mob.a(this, fk2Var, a43Var);
    }

    public /* synthetic */ d8i(byte b2) {
        this.a = b2;
    }

    @Override // k55
    public final void C() {
    }

    @Override // k55
    public final void F0() {
    }

    @Override // vg4
    public final void a() {
    }

    @Override // k55
    public final void I(n55 n55Var) {
    }
}
