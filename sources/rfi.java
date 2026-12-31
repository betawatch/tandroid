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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rfi implements ar2, fe9, q9f, q25, jx2, f50, w19, oqf, rta, m50, l23, zd6 {
    public static rfi a;
    public static final rfi b = new rfi();
    public static final rfi c = new rfi();
    public static final rfi d = new rfi();
    public static final /* synthetic */ rfi e = new rfi();
    public static final rfi f = new rfi();
    public static final rfi h = new rfi();
    public static final rfi n = new rfi();
    public static final rfi r = new rfi();
    public static final rfi s = new rfi();
    public static final rfi w = new rfi();
    public static final rfi x = new rfi();
    public static final rfi y = new rfi();
    public static final /* synthetic */ rfi H = new rfi();

    public static sd6 d(rd6 rd6Var, pe peVar) {
        IOException iOException = (IOException) peVar.c;
        if (!(iOException instanceof yl5)) {
            return null;
        }
        int i = ((yl5) iOException).c;
        if (i != 403 && i != 404 && i != 410 && i != 416 && i != 500 && i != 503) {
            return null;
        }
        if (rd6Var.e) {
            if (rd6Var.a(2)) {
                return new sd6(2, 60000L);
            }
            if (rd6Var.a(1)) {
                return new sd6(1, 300000L);
            }
            return null;
        }
        if (rd6Var.a(1)) {
            return new sd6(1, 300000L);
        }
        if (rd6Var.a(2)) {
            return new sd6(2, 60000L);
        }
        return null;
    }

    public static long f(pe peVar) {
        for (Throwable th = (IOException) peVar.c; th != null; th = th.getCause()) {
            if ((th instanceof k48) || (th instanceof FileNotFoundException) || (th instanceof vl5) || (th instanceof be6)) {
                return -9223372036854775807L;
            }
            if ((th instanceof w73) && ((w73) th).a == 2008) {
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

    public static synchronized void k() {
        synchronized (rfi.class) {
            if (a == null) {
                a = new rfi();
            }
        }
    }

    @Override // f50
    public final void G0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(h(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override // oqf
    public final /* synthetic */ kqf I(ti2 ti2Var, m23 m23Var) {
        return loa.a(this, ti2Var, m23Var);
    }

    @Override // zd6
    public final void a() {
        synchronized (brg.a) {
            Object obj = brg.b;
            synchronized (obj) {
                try {
                    if (brg.c) {
                        return;
                    }
                    long b2 = brg.b();
                    synchronized (obj) {
                        SystemClock.elapsedRealtime();
                        brg.d = b2;
                        brg.c = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // fe9
    public final void accept(Object obj, Object obj2) {
        e1h e1hVar = (e1h) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        e36 e36Var = new e36(Long.MAX_VALUE, 0, false, null, null);
        g0i g0iVar = e1hVar.B;
        sa4 sa4Var = null;
        sa4[] sa4VarArr = g0iVar == null ? null : g0iVar.b;
        if (sa4VarArr != null) {
            int length = sa4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                sa4 sa4Var2 = sa4VarArr[i];
                if ("get_last_location_with_request".equals(sa4Var2.a)) {
                    sa4Var = sa4Var2;
                    break;
                }
                i++;
            }
            if (sa4Var != null && sa4Var.b() >= 1) {
                hgi hgiVar = (hgi) e1hVar.k();
                vxg vxgVar = new vxg(taskCompletionSource, (byte) 0);
                Parcel R = hgiVar.R();
                int i2 = gug.a;
                R.writeInt(1);
                e36Var.writeToParcel(R, 0);
                gug.c(R, vxgVar);
                hgiVar.V(R, 82);
                return;
            }
        }
        hgi hgiVar2 = (hgi) e1hVar.k();
        Parcel R2 = hgiVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                hgiVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) gug.a(obtain, Location.CREATOR);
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

    @Override // q9f
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    public final k9i c(qq4 qq4Var) {
        byte b2;
        byte b3;
        String str = qq4Var.t;
        if (str != null) {
            b2 = 1;
            b3 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new et(b3);
                case "application/x-icy":
                    return new zo5();
                case "application/id3":
                    return new ep5(null);
                case "application/x-emsg":
                    return new et(b2);
                case "application/x-scte35":
                    return new hsa();
            }
        }
        qf6.j(c50.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    public final int e(int i) {
        return i == 7 ? 6 : 3;
    }

    @Override // m50
    public final void g(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            qf6.j("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override // w19
    public final Object get() {
        return new bi5(Executors.newSingleThreadExecutor(), (byte) 1);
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
    public final Object i(List list, d83 d83Var, ix2 ix2Var) {
        i73 i73Var;
        int i;
        List list2;
        Iterator it;
        cd9 cd9Var;
        Throwable th;
        if (ix2Var instanceof i73) {
            i73Var = (i73) ix2Var;
            int i2 = i73Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                i73Var.e = i2 - TLObject.FLAG_31;
                Object obj = i73Var.c;
                i = i73Var.e;
                Object obj2 = dy2.a;
                if (i != 0) {
                    x7i.b(obj);
                    ArrayList arrayList = new ArrayList();
                    k73 k73Var = new k73(list, arrayList, null);
                    i73Var.a = arrayList;
                    i73Var.e = 1;
                    if (d83Var.a(k73Var, i73Var) != obj2) {
                        list2 = arrayList;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i != 2) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = i73Var.b;
                    cd9Var = (cd9) i73Var.a;
                    try {
                        x7i.b(obj);
                    } catch (Throwable th2) {
                        Object obj3 = cd9Var.a;
                        if (obj3 == null) {
                            cd9Var.a = th2;
                        } else {
                            gwh.a((Throwable) obj3, th2);
                        }
                    }
                    while (it.hasNext()) {
                        hu4 hu4Var = (hu4) it.next();
                        i73Var.a = cd9Var;
                        i73Var.b = it;
                        i73Var.e = 2;
                        if (hu4Var.invoke(i73Var) == obj2) {
                            return obj2;
                        }
                    }
                    th = (Throwable) cd9Var.a;
                    if (th == null) {
                        return fgf.a;
                    }
                    throw th;
                }
                list2 = (List) i73Var.a;
                x7i.b(obj);
                cd9 cd9Var2 = new cd9();
                it = list2.iterator();
                cd9Var = cd9Var2;
                while (it.hasNext()) {
                }
                th = (Throwable) cd9Var.a;
                if (th == null) {
                }
            }
        }
        i73Var = new i73(this, ix2Var);
        Object obj4 = i73Var.c;
        i = i73Var.e;
        Object obj22 = dy2.a;
        if (i != 0) {
        }
        cd9 cd9Var22 = new cd9();
        it = list2.iterator();
        cd9Var = cd9Var22;
        while (it.hasNext()) {
        }
        th = (Throwable) cd9Var.a;
        if (th == null) {
        }
    }

    public final boolean j(qq4 qq4Var) {
        String str = qq4Var.t;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    @Override // ar2
    public final Object p0(hm2 hm2Var) {
        Object l = hm2Var.l(new k59(gf0.class, Executor.class));
        l.getClass();
        return new v64((Executor) l);
    }

    @Override // rta
    public final StackTraceElement[] r(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    @Override // f50
    public final int v1(int i, int i2, int i3) {
        return i / 2;
    }

    @Override // oqf
    public final kqf y(Class cls, m23 m23Var) {
        m23Var.getClass();
        return new rs4(true);
    }

    @Override // q25
    public final void C() {
    }

    @Override // zd6
    public final void b() {
    }

    @Override // q25
    public final void t0() {
    }

    @Override // q25
    public final void E(t25 t25Var) {
    }
}
