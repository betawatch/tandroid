package org.telegram.utils.twidget;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.WidgetEngineService;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class x extends b {
    public static final x v = new x();
    public static final pc w = new pc(1);
    public static volatile int x = -1;
    public static volatile boolean y = true;
    public int e;
    public long f;
    public Context j;
    public boolean k;
    public int m;
    public int n;
    public long o;
    public long p;
    public boolean q;
    public Boolean r;
    public volatile boolean s;
    public final d7d t;
    public final d7d u;
    public final Object a = new Object();
    public final Handler b = new Handler(Looper.getMainLooper());
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ConcurrentHashMap g = new ConcurrentHashMap();
    public final AtomicLong h = new AtomicLong();
    public final Semaphore i = new Semaphore(12);
    public boolean l = true;

    /* JADX WARN: Type inference failed for: r0v10, types: [d7d] */
    /* JADX WARN: Type inference failed for: r0v9, types: [d7d] */
    public x() {
        this.q = Build.VERSION.SDK_INT >= 29;
        final byte b = 0;
        this.t = new Runnable(this) { // from class: d7d
            public final /* synthetic */ x b;

            {
                this.b = this;
            }

            private final void a() {
                x xVar = this.b;
                synchronized (xVar.a) {
                    int i = SystemClock.elapsedRealtime() < xVar.f ? xVar.e : 1;
                    while (xVar.d.size() > i) {
                        ArrayList arrayList = xVar.d;
                        xVar.o((f7d) arrayList.get(arrayList.size() - 1));
                    }
                    xVar.u();
                }
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b) {
                    case 0:
                        a();
                        return;
                    default:
                        x xVar = this.b;
                        synchronized (xVar.a) {
                            if (xVar.l) {
                                return;
                            }
                            ArrayList arrayList = new ArrayList(xVar.c);
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                f7d f7dVar = (f7d) obj;
                                if (f7dVar.e == 0) {
                                    xVar.o(f7dVar);
                                }
                            }
                            return;
                        }
                }
            }
        };
        final byte b2 = 1;
        this.u = new Runnable(this) { // from class: d7d
            public final /* synthetic */ x b;

            {
                this.b = this;
            }

            private final void a() {
                x xVar = this.b;
                synchronized (xVar.a) {
                    int i = SystemClock.elapsedRealtime() < xVar.f ? xVar.e : 1;
                    while (xVar.d.size() > i) {
                        ArrayList arrayList = xVar.d;
                        xVar.o((f7d) arrayList.get(arrayList.size() - 1));
                    }
                    xVar.u();
                }
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b2) {
                    case 0:
                        a();
                        return;
                    default:
                        x xVar = this.b;
                        synchronized (xVar.a) {
                            if (xVar.l) {
                                return;
                            }
                            ArrayList arrayList = new ArrayList(xVar.c);
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                f7d f7dVar = (f7d) obj;
                                if (f7dVar.e == 0) {
                                    xVar.o(f7dVar);
                                }
                            }
                            return;
                        }
                }
            }
        };
    }

    @Override // org.telegram.utils.twidget.b
    public final void a(long j, long j2, int i, byte[] bArr) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        ep5 ep5Var = wVar == null ? null : wVar.a.d;
        if (ep5Var != null) {
            try {
                ep5Var.l(wVar.c, j2, i, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0065, code lost:
    
        r16 = r2;
        r18 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006c, code lost:
    
        if (r14.d != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0071, code lost:
    
        r24 = r24 | r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0075, code lost:
    
        if (r14.d != null) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0079, code lost:
    
        if (r14.n != false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007b, code lost:
    
        r10 = r12 - android.os.SystemClock.elapsedRealtime();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0083, code lost:
    
        if (r10 <= r16) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0085, code lost:
    
        r25.a.wait(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008b, code lost:
    
        r12 = r14.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008d, code lost:
    
        if (r12 != null) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x008f, code lost:
    
        r14.f--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0096, code lost:
    
        if (r14.n != false) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x009a, code lost:
    
        if (r14.b == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009c, code lost:
    
        r25.q = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x009e, code lost:
    
        o(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a1, code lost:
    
        r0 = r0 + 1;
        r13 = r14;
        r2 = r16;
        r11 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0070, code lost:
    
        r2 = false;
     */
    @Override // org.telegram.utils.twidget.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long b(Context context, String str, String str2, float f, float f2, int i, String str3, String str4, String str5, String str6, boolean z, WidgetSandboxBackend widgetSandboxBackend) {
        Object obj;
        f7d f7dVar;
        byte[] bytes;
        byte[] bytes2;
        byte[] bytes3;
        byte[] bytes4;
        byte[] bytes5;
        byte[] bytes6;
        boolean z2;
        long j = 0;
        if (this.s) {
            knb.g("Widget engine: no seccomp filter on this device");
            return 0L;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j2 = widgetSandboxBackend.session().z;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        try {
            Object obj2 = this.a;
            synchronized (obj2) {
                try {
                    if (this.j == null) {
                        this.j = context.getApplicationContext();
                    }
                    ep5 ep5Var = null;
                    f7d f7dVar2 = null;
                    int i3 = 0;
                    boolean z3 = false;
                    while (i3 < 2 && ep5Var == null) {
                        long elapsedRealtime = SystemClock.elapsedRealtime() + 10000;
                        while (true) {
                            f7d n = n(arrayList, j2);
                            if (n != null) {
                                break;
                            }
                            long elapsedRealtime2 = elapsedRealtime - SystemClock.elapsedRealtime();
                            if (elapsedRealtime2 <= j) {
                                throw new IllegalStateException("Widget engine: every process shows another bot's widget");
                            }
                            long j3 = j;
                            obj = obj2;
                            try {
                                this.a.wait(Math.min(elapsedRealtime2, 500L));
                                j = j3;
                                obj2 = obj;
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        }
                    }
                    Object obj3 = obj2;
                    boolean z4 = true;
                    if (ep5Var == null) {
                        throw new IllegalStateException("Widget engine did not start");
                    }
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj4 = arrayList.get(i4);
                        i4++;
                        ((w) obj4).b.session().b(z4);
                        z4 = true;
                    }
                    long uptimeMillis2 = SystemClock.uptimeMillis() - uptimeMillis;
                    this.b.removeCallbacks(this.t);
                    this.b.postDelayed(this.t, 250L);
                    w wVar = new w(this, f7dVar2, widgetSandboxBackend);
                    qzc qzcVar = new qzc(this, f7dVar2, (byte) 21);
                    this.b.postDelayed(qzcVar, 15000L);
                    try {
                        try {
                            boolean z5 = d21.a;
                            Charset charset = StandardCharsets.UTF_8;
                            bytes = str.getBytes(charset);
                            bytes2 = str2.getBytes(charset);
                            bytes3 = str3.getBytes(charset);
                            bytes4 = str4.getBytes(charset);
                            bytes5 = str5.getBytes(charset);
                            bytes6 = str6.getBytes(charset);
                            f7dVar = f7dVar2;
                        } catch (Exception e) {
                            e = e;
                            f7dVar = f7dVar2;
                        }
                        try {
                            long G = ep5Var.G(bytes, bytes2, f, f2, i, bytes3, bytes4, bytes5, bytes6, z, wVar);
                            this.b.removeCallbacks(qzcVar);
                            wVar.c = G;
                            if (d21.a) {
                                StringBuilder sb = new StringBuilder("create ");
                                sb.append(SystemClock.uptimeMillis() - uptimeMillis);
                                sb.append(" ms in process ");
                                sb.append(f7dVar.a);
                                sb.append(z3 ? op8.n(uptimeMillis2, " (", " ms to its start)") : "");
                                Log.d("WidgetEngine", sb.toString());
                            }
                            long incrementAndGet = this.h.incrementAndGet();
                            this.g.put(Long.valueOf(incrementAndGet), wVar);
                            synchronized (this.a) {
                                f7dVar.f--;
                                this.n = 0;
                                z2 = f7dVar.n && this.g.remove(Long.valueOf(incrementAndGet)) != null;
                            }
                            if (z2) {
                                widgetSandboxBackend.session().b(false);
                            }
                            return incrementAndGet;
                        } catch (Exception e2) {
                            e = e2;
                            boolean z6 = (e instanceof IllegalStateException) && "Widget engine: no seccomp filter on this device".equals(e.getMessage());
                            synchronized (this.a) {
                                f7dVar.f--;
                                s(f7dVar);
                                if (z6 && !this.s) {
                                    this.s = true;
                                    ve4.d("widgets are off: the kernel has no seccomp filter for the engine's process");
                                    ArrayList arrayList2 = new ArrayList(this.c);
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        Object obj5 = arrayList2.get(i2);
                                        i2++;
                                        f7d f7dVar3 = (f7d) obj5;
                                        if (f7dVar3.e == 0) {
                                            o(f7dVar3);
                                        }
                                    }
                                }
                            }
                            throw e;
                        }
                    } catch (Throwable th2) {
                        this.b.removeCallbacks(qzcVar);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    obj = obj2;
                }
            }
        } catch (Throwable th4) {
            int size3 = arrayList.size();
            while (i2 < size3) {
                Object obj6 = arrayList.get(i2);
                i2++;
                ((w) obj6).b.session().b(true);
            }
            throw th4;
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void c(long j, byte[] bArr) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        ep5 ep5Var = wVar == null ? null : wVar.a.d;
        if (ep5Var != null) {
            try {
                ep5Var.s(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void d(long j) {
        w wVar = (w) this.g.remove(Long.valueOf(j));
        if (wVar != null) {
            ep5 ep5Var = wVar.a.d;
            if (ep5Var != null) {
                try {
                    ep5Var.r(wVar.c);
                } catch (RemoteException unused) {
                }
            }
            synchronized (this.a) {
                s(wVar.a);
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void e(long j, int i, float f, float f2, int i2) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        ep5 ep5Var = wVar == null ? null : wVar.a.d;
        if (ep5Var != null) {
            try {
                ep5Var.K(wVar.c, i, f, f2, i2);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void f(long j) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar != null) {
            q(wVar.a, "did not answer a tick");
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void g(long j) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        ep5 ep5Var = wVar == null ? null : wVar.a.d;
        if (ep5Var != null) {
            try {
                ep5Var.H(wVar.c);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void h(long j, byte[] bArr) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        ep5 ep5Var = wVar == null ? null : wVar.a.d;
        if (ep5Var != null) {
            try {
                ep5Var.M(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void i(long j, byte[] bArr) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        ep5 ep5Var = wVar == null ? null : wVar.a.d;
        if (ep5Var != null) {
            try {
                ep5Var.u(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void j(long j, float f, boolean z, boolean z2, boolean z3) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        ep5 ep5Var = wVar == null ? null : wVar.a.d;
        if (ep5Var != null) {
            try {
                ep5Var.k(wVar.c, f, z, z2, z3);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void k(long j, int i, float f, float f2, int i2, boolean z, boolean z2, int i3, int i4) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        ep5 ep5Var = wVar == null ? null : wVar.a.d;
        if (ep5Var != null) {
            try {
                ep5Var.x(wVar.c, i, f, f2, i2, z, z2, i3, i4);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void l(long j, boolean z) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        ep5 ep5Var = wVar == null ? null : wVar.a.d;
        if (ep5Var != null) {
            try {
                ep5Var.A(wVar.c, z);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void m(long j, float f) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        ep5 ep5Var = wVar == null ? null : wVar.a.d;
        if (ep5Var != null) {
            try {
                ep5Var.D(wVar.c, f);
            } catch (RemoteException unused) {
            }
        }
    }

    public final f7d n(ArrayList arrayList, long j) {
        long j2;
        f7d f7dVar;
        long j3;
        int i;
        long j4;
        int i2;
        int i3;
        int r = r();
        long j5 = 0;
        int i4 = 0;
        int i5 = 1;
        if (r > 1) {
            if (j != 0) {
                ArrayList arrayList2 = this.c;
                int size = arrayList2.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    f7dVar = (f7d) obj;
                    if (f7dVar.e == 0 && f7dVar.h) {
                        j3 = j5;
                        if (f7dVar.s == j && f7dVar.d != null) {
                            break;
                        }
                    } else {
                        j3 = j5;
                    }
                    j5 = j3;
                }
            }
            j3 = j5;
            f7dVar = null;
            if (f7dVar == null && !this.d.isEmpty()) {
                f7d f7dVar2 = (f7d) this.d.get(0);
                ArrayList arrayList3 = this.d;
                int size2 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        f7dVar = f7dVar2;
                        break;
                    }
                    Object obj2 = arrayList3.get(i7);
                    i7++;
                    f7d f7dVar3 = (f7d) obj2;
                    if (f7dVar3.d != null) {
                        f7dVar = f7dVar3;
                        break;
                    }
                }
                this.d.remove(f7dVar);
            }
            if (f7dVar == null) {
                if (this.c.size() >= r) {
                    ArrayList arrayList4 = this.c;
                    int size3 = arrayList4.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= size3) {
                            break;
                        }
                        Object obj3 = arrayList4.get(i8);
                        i8++;
                        f7d f7dVar4 = (f7d) obj3;
                        if (f7dVar4.e == 0 && f7dVar4.h) {
                            o(f7dVar4);
                            break;
                        }
                    }
                }
                if (this.c.size() < r) {
                    f7dVar = t(false);
                }
            }
            if (f7dVar == null && j != 0) {
                ArrayList arrayList5 = this.c;
                int size4 = arrayList5.size();
                int i9 = 0;
                while (i9 < size4) {
                    Object obj4 = arrayList5.get(i9);
                    i9++;
                    f7d f7dVar5 = (f7d) obj4;
                    if (f7dVar5.h && f7dVar5.s == j && (f7dVar5.c || f7dVar5.e < 4)) {
                        if (f7dVar == null || f7dVar5.e < f7dVar.e) {
                            f7dVar = f7dVar5;
                        }
                    }
                }
            }
            if (f7dVar == null) {
                ArrayList arrayList6 = this.c;
                int size5 = arrayList6.size();
                int i10 = 0;
                f7d f7dVar6 = null;
                f7d f7dVar7 = null;
                while (i10 < size5) {
                    Object obj5 = arrayList6.get(i10);
                    int i11 = i10 + 1;
                    f7d f7dVar8 = (f7d) obj5;
                    if (f7dVar8.h && f7dVar8.e != 0 && f7dVar8.f <= 0) {
                        Iterator it = this.g.values().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                w wVar = (w) it.next();
                                if (wVar.a == f7dVar8) {
                                    z session = wVar.b.session();
                                    if (session.L && !session.A) {
                                        if (f7dVar8.s != j3) {
                                            ArrayList arrayList7 = this.c;
                                            int size6 = arrayList7.size();
                                            int i12 = i4;
                                            int i13 = i12;
                                            while (i12 < size6) {
                                                Object obj6 = arrayList7.get(i12);
                                                int i14 = i12 + 1;
                                                long j6 = j3;
                                                f7d f7dVar9 = (f7d) obj6;
                                                if (f7dVar9.h) {
                                                    i3 = i11;
                                                    long j7 = f7dVar9.s;
                                                    i2 = i14;
                                                    if (j7 == f7dVar8.s) {
                                                        i13++;
                                                    }
                                                } else {
                                                    i2 = i14;
                                                    i3 = i11;
                                                }
                                                i12 = i2;
                                                i11 = i3;
                                                j3 = j6;
                                                i5 = 1;
                                            }
                                            i = i11;
                                            j4 = j3;
                                            if (i13 > i5 && (f7dVar7 == null || f7dVar8.e < f7dVar7.e)) {
                                                f7dVar7 = f7dVar8;
                                            }
                                        }
                                    }
                                }
                                i11 = i11;
                                j3 = j3;
                                i4 = 0;
                                i5 = 1;
                            } else {
                                i = i11;
                                j4 = j3;
                                if (f7dVar6 == null || f7dVar8.e < f7dVar6.e) {
                                    f7dVar6 = f7dVar8;
                                }
                            }
                        }
                        i10 = i;
                        j3 = j4;
                        i4 = 0;
                        i5 = 1;
                    }
                    i = i11;
                    j4 = j3;
                    i10 = i;
                    j3 = j4;
                    i4 = 0;
                    i5 = 1;
                }
                j2 = j3;
                if (f7dVar6 == null) {
                    f7dVar6 = f7dVar7;
                }
                if (f7dVar6 == null) {
                    return null;
                }
                Iterator it2 = this.g.entrySet().iterator();
                while (it2.hasNext()) {
                    w wVar2 = (w) ((Map.Entry) it2.next()).getValue();
                    if (wVar2.a == f7dVar6) {
                        arrayList.add(wVar2);
                        it2.remove();
                    }
                }
                if (d21.a) {
                    Log.d("WidgetEngine", "process " + f7dVar6.a + " with " + f7dVar6.e + " sessions makes room for another bot");
                }
                o(f7dVar6);
                f7dVar = t(false);
            } else {
                j2 = j3;
            }
        } else {
            j2 = 0;
            ArrayList arrayList8 = this.c;
            int size7 = arrayList8.size();
            int i15 = 0;
            while (i15 < size7) {
                Object obj7 = arrayList8.get(i15);
                i15++;
                f7d f7dVar10 = (f7d) obj7;
                if (f7dVar10.c || f7dVar10.e < 4) {
                    f7dVar = f7dVar10;
                    break;
                }
            }
            f7dVar = null;
            if (f7dVar == null) {
                while (Build.VERSION.SDK_INT < 29) {
                    long elapsedRealtime = this.p - SystemClock.elapsedRealtime();
                    if (elapsedRealtime <= 0) {
                        break;
                    }
                    try {
                        this.a.wait(elapsedRealtime);
                        if (!this.c.isEmpty()) {
                            return n(arrayList, j);
                        }
                    } catch (InterruptedException unused) {
                        knb.g("Widget engine did not start");
                        return null;
                    }
                }
                f7dVar = t(false);
            }
        }
        this.b.removeCallbacks(f7dVar.y);
        if (!f7dVar.h) {
            f7dVar.s = j;
        } else if (f7dVar.s != j) {
            f7dVar.s = j2;
        }
        f7dVar.h = true;
        f7dVar.e++;
        f7dVar.f++;
        return f7dVar;
    }

    public final void o(f7d f7dVar) {
        if (f7dVar.n) {
            return;
        }
        f7dVar.n = true;
        if (f7dVar.d != null && f7dVar.d.asBinder().isBinderAlive()) {
            this.p = SystemClock.elapsedRealtime() + 1000;
        }
        f7dVar.d = null;
        this.c.remove(f7dVar);
        this.d.remove(f7dVar);
        this.b.removeCallbacks(f7dVar.y);
        try {
            this.j.unbindService(f7dVar);
        } catch (RuntimeException unused) {
        }
        this.a.notifyAll();
    }

    public final /* synthetic */ void p(f7d f7dVar, String str) {
        String str2 = "";
        try {
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.j.getSystemService("activity")).getHistoricalProcessExitReasons(this.j.getPackageName(), f7dVar.w, 1);
            if (!historicalProcessExitReasons.isEmpty()) {
                ApplicationExitInfo b = dx9.b(historicalProcessExitReasons.get(0));
                str2 = ": exit reason " + b.getReason() + ", status " + b.getStatus() + ", " + b.getDescription() + ", rss " + (b.getRss() >> 10) + " MB";
            }
        } catch (Exception unused) {
        }
        Log.w("WidgetEngine", "process " + f7dVar.a + str2);
        ve4.b(str.concat(str2));
    }

    public final void q(f7d f7dVar, String str) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.a) {
            if (f7dVar.n) {
                return;
            }
            Iterator it = this.g.entrySet().iterator();
            while (it.hasNext()) {
                w wVar = (w) ((Map.Entry) it.next()).getValue();
                if (wVar.a == f7dVar) {
                    arrayList.add(wVar);
                    it.remove();
                }
            }
            if (str != null) {
                if (f7dVar.d == null && f7dVar.b) {
                    this.q = false;
                }
                if (!f7dVar.h) {
                    int i = this.n + 1;
                    this.n = i;
                    if (i >= 3) {
                        this.o = SystemClock.elapsedRealtime() + 60000;
                    }
                }
            }
            o(f7dVar);
            u();
            if (str != null) {
                String str2 = "widget engine process " + f7dVar.a + " " + str + " with " + arrayList.size() + " sessions";
                Log.w("WidgetEngine", str2);
                if (Build.VERSION.SDK_INT < 30 || f7dVar.w == 0 || this.j == null) {
                    ve4.b(str2);
                } else {
                    Utilities.e.d(new lyc(this, f7dVar, str2, (byte) 9), 700L);
                }
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((w) obj).b.session().b(false);
            }
        }
    }

    public final int r() {
        int i;
        Context context;
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = x;
            if (i2 >= 0) {
                return Math.max(1, Math.min(8, i2));
            }
            Boolean bool = this.r;
            if (bool == null && (context = this.j) != null) {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                bool = Boolean.valueOf(activityManager != null && activityManager.isLowRamDevice());
                this.r = bool;
            }
            if (bool == null || !bool.booleanValue()) {
                try {
                    i = zg7.s1(ygc.t0).l4.C0.f();
                } catch (Exception unused) {
                    i = 6;
                }
                return Math.max(1, Math.min(8, i));
            }
        }
        return 1;
    }

    public final void s(f7d f7dVar) {
        boolean z = f7dVar.n;
        a7d a7dVar = f7dVar.y;
        if (z) {
            return;
        }
        int i = f7dVar.e - 1;
        f7dVar.e = i;
        if (i <= 0) {
            this.a.notifyAll();
            Handler handler = this.b;
            handler.removeCallbacks(a7dVar);
            if (r() <= 1) {
                if (this.k && this.l) {
                    return;
                }
                handler.postDelayed(a7dVar, 30000L);
                return;
            }
            if (f7dVar.s != 0) {
                handler.postDelayed(a7dVar, 5000L);
            } else {
                o(f7dVar);
                u();
            }
        }
    }

    public final f7d t(boolean z) {
        boolean z2;
        boolean z3 = this.q && y;
        boolean z4 = r() <= 1;
        int i = this.m + 1;
        this.m = i;
        f7d f7dVar = new f7d(this, i, z3, z4);
        f7dVar.r = z;
        Intent intent = new Intent(this.j, (Class<?>) (z3 ? WidgetEngineService.Forked.class : WidgetEngineService.class));
        intent.putExtra("shared", z4);
        boolean z5 = d21.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            Context context = this.j;
            if (i2 >= 29) {
                z2 = context.bindIsolatedService(intent, 65, "w" + f7dVar.a, w, f7dVar);
            } else {
                z2 = context.bindService(intent, f7dVar, 65);
            }
        } catch (RuntimeException e) {
            ve4.g(e, true);
            z2 = false;
        }
        if (z2) {
            this.c.add(f7dVar);
            return f7dVar;
        }
        try {
            this.j.unbindService(f7dVar);
        } catch (RuntimeException unused) {
        }
        if (z3) {
            this.q = false;
            return t(z);
        }
        knb.g("Widget engine service is unavailable");
        return null;
    }

    public final void u() {
        if (this.j == null || !this.k || !this.l || this.s) {
            return;
        }
        int r = r();
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Build.VERSION.SDK_INT < 29 && elapsedRealtime < this.p) {
                this.b.removeCallbacks(this.t);
                this.b.postDelayed(this.t, (this.p - elapsedRealtime) + 20);
                return;
            }
            boolean z = this.n < 3 || elapsedRealtime >= this.o;
            if (r <= 1) {
                if (this.c.isEmpty() && z) {
                    t(true);
                    return;
                }
                return;
            }
            int i = elapsedRealtime < this.f ? this.e : 1;
            while (this.d.size() < i && this.c.size() < r && z) {
                this.d.add(t(true));
            }
        } catch (RuntimeException e) {
            ve4.g(e, true);
        }
    }
}
