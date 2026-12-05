package org.telegram.utils.twidget;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.utils.twidget.WidgetEngineService;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class x extends b {
    public static final x w = new x();
    public static final qc x = new qc(1);
    public static volatile int y = -1;
    public static volatile boolean z = true;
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
    public volatile String s;
    public boolean t;
    public final u8d u;
    public final u8d v;
    public final Object a = new Object();
    public final Handler b = new Handler(Looper.getMainLooper());
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ConcurrentHashMap g = new ConcurrentHashMap();
    public final AtomicLong h = new AtomicLong();
    public final Semaphore i = new Semaphore(12);
    public boolean l = true;

    /* JADX WARN: Type inference failed for: r0v10, types: [u8d] */
    /* JADX WARN: Type inference failed for: r0v9, types: [u8d] */
    public x() {
        this.q = Build.VERSION.SDK_INT >= 29;
        final byte b = 0;
        this.u = new Runnable(this) { // from class: u8d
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
                        xVar.p((w8d) arrayList.get(arrayList.size() - 1));
                    }
                    xVar.w();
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
                                w8d w8dVar = (w8d) obj;
                                if (w8dVar.e == 0) {
                                    xVar.p(w8dVar);
                                }
                            }
                            return;
                        }
                }
            }
        };
        final byte b2 = 1;
        this.v = new Runnable(this) { // from class: u8d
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
                        xVar.p((w8d) arrayList.get(arrayList.size() - 1));
                    }
                    xVar.w();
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
                                w8d w8dVar = (w8d) obj;
                                if (w8dVar.e == 0) {
                                    xVar.p(w8dVar);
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
        mp5 mp5Var = wVar == null ? null : wVar.a.d;
        if (mp5Var != null) {
            try {
                mp5Var.l(wVar.c, j2, i, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x01ea, code lost:
    
        throw new java.lang.IllegalStateException("Widget engine did not start");
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0063, code lost:
    
        r19 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0069, code lost:
    
        if (r15.d != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006e, code lost:
    
        r25 = r25 | r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0072, code lost:
    
        if (r15.d != null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0076, code lost:
    
        if (r15.n != false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
    
        r13 = r19 - android.os.SystemClock.elapsedRealtime();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0080, code lost:
    
        if (r13 <= 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0082, code lost:
    
        r26.a.wait(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0088, code lost:
    
        r13 = r15.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008a, code lost:
    
        if (r13 != null) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008c, code lost:
    
        r15.f--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0093, code lost:
    
        if (r15.n != false) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0097, code lost:
    
        if (r15.b == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0099, code lost:
    
        r26.q = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009b, code lost:
    
        p(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x006d, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00aa, code lost:
    
        if (r13 == null) goto L104;
     */
    @Override // org.telegram.utils.twidget.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long b(Context context, String str, String str2, float f, float f2, int i, String str3, String str4, String str5, String str6, boolean z2, WidgetSandboxBackend widgetSandboxBackend) {
        boolean z3;
        mp5 mp5Var;
        w8d w8dVar;
        byte b;
        w8d w8dVar2;
        Charset charset;
        boolean z4;
        w8d n;
        String str7 = this.s;
        if (str7 != null) {
            xob.c(str7);
            return 0L;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = widgetSandboxBackend.session().z;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        try {
            synchronized (this.a) {
                if (this.j == null) {
                    this.j = context.getApplicationContext();
                }
                int i3 = 0;
                z3 = false;
                mp5Var = null;
                w8dVar = null;
                while (true) {
                    b = 2;
                    if (i3 >= 2 || mp5Var != null) {
                        break;
                    }
                    if (this.s != null) {
                        throw new IllegalStateException(this.s);
                    }
                    long elapsedRealtime = SystemClock.elapsedRealtime() + 10000;
                    while (true) {
                        n = n(arrayList, j);
                        if (n != null) {
                            break;
                        }
                        long elapsedRealtime2 = elapsedRealtime - SystemClock.elapsedRealtime();
                        if (elapsedRealtime2 <= 0) {
                            throw new IllegalStateException("Widget engine: every process shows another bot's widget");
                        }
                        this.a.wait(Math.min(elapsedRealtime2, 500L));
                        elapsedRealtime = elapsedRealtime;
                    }
                    i3++;
                    w8dVar = n;
                }
            }
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                ((w) obj).b.session().b(true);
            }
            long uptimeMillis2 = SystemClock.uptimeMillis() - uptimeMillis;
            this.b.removeCallbacks(this.u);
            this.b.postDelayed(this.u, 250L);
            w wVar = new w(this, w8dVar, widgetSandboxBackend);
            n8d n8dVar = new n8d(this, w8dVar, b);
            this.b.postDelayed(n8dVar, 15000L);
            try {
                try {
                    boolean z5 = e21.a;
                    charset = StandardCharsets.UTF_8;
                    w8dVar2 = w8dVar;
                } catch (Exception e) {
                    e = e;
                    w8dVar2 = w8dVar;
                }
                try {
                    long G = mp5Var.G(str.getBytes(charset), str2.getBytes(charset), f, f2, i, str3.getBytes(charset), str4.getBytes(charset), str5.getBytes(charset), str6.getBytes(charset), z2, wVar);
                    this.b.removeCallbacks(n8dVar);
                    wVar.c = G;
                    if (e21.a) {
                        StringBuilder sb = new StringBuilder("create ");
                        sb.append(SystemClock.uptimeMillis() - uptimeMillis);
                        sb.append(" ms in process ");
                        sb.append(w8dVar2.a);
                        sb.append(z3 ? xq8.n(uptimeMillis2, " (", " ms to its start)") : "");
                        Log.d("WidgetEngine", sb.toString());
                    }
                    long incrementAndGet = this.h.incrementAndGet();
                    this.g.put(Long.valueOf(incrementAndGet), wVar);
                    synchronized (this.a) {
                        w8dVar2.f--;
                        this.n = 0;
                        z4 = w8dVar2.n && this.g.remove(Long.valueOf(incrementAndGet)) != null;
                    }
                    if (z4) {
                        widgetSandboxBackend.session().b(false);
                    }
                    return incrementAndGet;
                } catch (Exception e2) {
                    e = e2;
                    String message = e instanceof IllegalStateException ? e.getMessage() : null;
                    synchronized (this.a) {
                        w8dVar2.f--;
                        u(w8dVar2);
                        if ("Widget engine: no seccomp filter on this device".equals(message)) {
                            t("Widget engine: no seccomp filter on this device", "the kernel has no seccomp filter for the engine's process");
                        } else if (message != null && message.startsWith("Widget engine: libtwidget did not load")) {
                            t("Widget engine: libtwidget did not load", message);
                        }
                    }
                    throw e;
                }
            } catch (Throwable th) {
                this.b.removeCallbacks(n8dVar);
                throw th;
            }
        } catch (Throwable th2) {
            int size2 = arrayList.size();
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                ((w) obj2).b.session().b(true);
            }
            throw th2;
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void c(long j, byte[] bArr) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        mp5 mp5Var = wVar == null ? null : wVar.a.d;
        if (mp5Var != null) {
            try {
                mp5Var.s(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void d(long j) {
        w wVar = (w) this.g.remove(Long.valueOf(j));
        if (wVar != null) {
            mp5 mp5Var = wVar.a.d;
            if (mp5Var != null) {
                try {
                    mp5Var.r(wVar.c);
                } catch (RemoteException unused) {
                }
            }
            synchronized (this.a) {
                u(wVar.a);
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void e(long j, int i, float f, float f2, int i2) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        mp5 mp5Var = wVar == null ? null : wVar.a.d;
        if (mp5Var != null) {
            try {
                mp5Var.K(wVar.c, i, f, f2, i2);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void f(long j) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        if (wVar != null) {
            r(wVar.a, "did not answer a tick");
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void g(long j) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        mp5 mp5Var = wVar == null ? null : wVar.a.d;
        if (mp5Var != null) {
            try {
                mp5Var.H(wVar.c);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void h(long j, byte[] bArr) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        mp5 mp5Var = wVar == null ? null : wVar.a.d;
        if (mp5Var != null) {
            try {
                mp5Var.M(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void i(long j, byte[] bArr) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        mp5 mp5Var = wVar == null ? null : wVar.a.d;
        if (mp5Var != null) {
            try {
                mp5Var.u(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void j(long j, float f, boolean z2, boolean z3, boolean z4) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        mp5 mp5Var = wVar == null ? null : wVar.a.d;
        if (mp5Var != null) {
            try {
                mp5Var.k(wVar.c, f, z2, z3, z4);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void k(long j, int i, float f, float f2, int i2, boolean z2, boolean z3, int i3, int i4) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        mp5 mp5Var = wVar == null ? null : wVar.a.d;
        if (mp5Var != null) {
            try {
                mp5Var.x(wVar.c, i, f, f2, i2, z2, z3, i3, i4);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void l(long j, boolean z2) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        mp5 mp5Var = wVar == null ? null : wVar.a.d;
        if (mp5Var != null) {
            try {
                mp5Var.A(wVar.c, z2);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void m(long j, float f) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        mp5 mp5Var = wVar == null ? null : wVar.a.d;
        if (mp5Var != null) {
            try {
                mp5Var.D(wVar.c, f);
            } catch (RemoteException unused) {
            }
        }
    }

    public final w8d n(ArrayList arrayList, long j) {
        long j2;
        w8d w8dVar;
        long j3;
        int i;
        long j4;
        int i2;
        int i3;
        int s = s();
        long j5 = 0;
        int i4 = 0;
        int i5 = 1;
        if (s > 1) {
            if (j != 0) {
                ArrayList arrayList2 = this.c;
                int size = arrayList2.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    w8dVar = (w8d) obj;
                    if (w8dVar.e == 0 && w8dVar.h) {
                        j3 = j5;
                        if (w8dVar.s == j && w8dVar.d != null) {
                            break;
                        }
                    } else {
                        j3 = j5;
                    }
                    j5 = j3;
                }
            }
            j3 = j5;
            w8dVar = null;
            if (w8dVar == null && !this.d.isEmpty()) {
                w8d w8dVar2 = (w8d) this.d.get(0);
                ArrayList arrayList3 = this.d;
                int size2 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        w8dVar = w8dVar2;
                        break;
                    }
                    Object obj2 = arrayList3.get(i7);
                    i7++;
                    w8d w8dVar3 = (w8d) obj2;
                    if (w8dVar3.d != null) {
                        w8dVar = w8dVar3;
                        break;
                    }
                }
                this.d.remove(w8dVar);
            }
            if (w8dVar == null) {
                if (this.c.size() >= s) {
                    ArrayList arrayList4 = this.c;
                    int size3 = arrayList4.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= size3) {
                            break;
                        }
                        Object obj3 = arrayList4.get(i8);
                        i8++;
                        w8d w8dVar4 = (w8d) obj3;
                        if (w8dVar4.e == 0 && w8dVar4.h) {
                            p(w8dVar4);
                            break;
                        }
                    }
                }
                if (this.c.size() < s) {
                    w8dVar = v(false);
                }
            }
            if (w8dVar == null && j != 0) {
                ArrayList arrayList5 = this.c;
                int size4 = arrayList5.size();
                int i9 = 0;
                while (i9 < size4) {
                    Object obj4 = arrayList5.get(i9);
                    i9++;
                    w8d w8dVar5 = (w8d) obj4;
                    if (w8dVar5.h && w8dVar5.s == j && (w8dVar5.c || w8dVar5.e < 4)) {
                        if (w8dVar == null || w8dVar5.e < w8dVar.e) {
                            w8dVar = w8dVar5;
                        }
                    }
                }
            }
            if (w8dVar == null) {
                ArrayList arrayList6 = this.c;
                int size5 = arrayList6.size();
                int i10 = 0;
                w8d w8dVar6 = null;
                w8d w8dVar7 = null;
                while (i10 < size5) {
                    Object obj5 = arrayList6.get(i10);
                    int i11 = i10 + 1;
                    w8d w8dVar8 = (w8d) obj5;
                    if (w8dVar8.h && w8dVar8.e != 0 && w8dVar8.f <= 0) {
                        Iterator it = this.g.values().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                w wVar = (w) it.next();
                                if (wVar.a == w8dVar8) {
                                    z session = wVar.b.session();
                                    if (session.L && !session.A) {
                                        if (w8dVar8.s != j3) {
                                            ArrayList arrayList7 = this.c;
                                            int size6 = arrayList7.size();
                                            int i12 = i4;
                                            int i13 = i12;
                                            while (i12 < size6) {
                                                Object obj6 = arrayList7.get(i12);
                                                int i14 = i12 + 1;
                                                long j6 = j3;
                                                w8d w8dVar9 = (w8d) obj6;
                                                if (w8dVar9.h) {
                                                    i3 = i11;
                                                    long j7 = w8dVar9.s;
                                                    i2 = i14;
                                                    if (j7 == w8dVar8.s) {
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
                                            if (i13 > i5 && (w8dVar7 == null || w8dVar8.e < w8dVar7.e)) {
                                                w8dVar7 = w8dVar8;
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
                                if (w8dVar6 == null || w8dVar8.e < w8dVar6.e) {
                                    w8dVar6 = w8dVar8;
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
                if (w8dVar6 == null) {
                    w8dVar6 = w8dVar7;
                }
                if (w8dVar6 == null) {
                    return null;
                }
                Iterator it2 = this.g.entrySet().iterator();
                while (it2.hasNext()) {
                    w wVar2 = (w) ((Map.Entry) it2.next()).getValue();
                    if (wVar2.a == w8dVar6) {
                        arrayList.add(wVar2);
                        it2.remove();
                    }
                }
                if (e21.a) {
                    Log.d("WidgetEngine", "process " + w8dVar6.a + " with " + w8dVar6.e + " sessions makes room for another bot");
                }
                p(w8dVar6);
                w8dVar = v(false);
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
                w8d w8dVar10 = (w8d) obj7;
                if (w8dVar10.c || w8dVar10.e < 4) {
                    w8dVar = w8dVar10;
                    break;
                }
            }
            w8dVar = null;
            if (w8dVar == null) {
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
                        xob.c("Widget engine did not start");
                        return null;
                    }
                }
                w8dVar = v(false);
            }
        }
        this.b.removeCallbacks(w8dVar.y);
        if (!w8dVar.h) {
            w8dVar.s = j;
        } else if (w8dVar.s != j) {
            w8dVar.s = j2;
        }
        w8dVar.h = true;
        w8dVar.e++;
        w8dVar.f++;
        return w8dVar;
    }

    public final void o() {
        Context context;
        if (this.t || (context = this.j) == null) {
            return;
        }
        this.t = true;
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if ((applicationInfo.flags & TLObject.FLAG_28) == 0 || applicationInfo.nativeLibraryDir == null || new File(applicationInfo.nativeLibraryDir, "libtwidget.so").isFile()) {
                return;
            }
            t("Widget engine: libtwidget did not load", "Widget engine: libtwidget did not load: no libtwidget.so in " + applicationInfo.nativeLibraryDir);
        } catch (RuntimeException e) {
            ef4.g(e, true);
        }
    }

    public final void p(w8d w8dVar) {
        if (w8dVar.n) {
            return;
        }
        w8dVar.n = true;
        if (w8dVar.d != null && w8dVar.d.asBinder().isBinderAlive()) {
            this.p = SystemClock.elapsedRealtime() + 1000;
        }
        w8dVar.d = null;
        this.c.remove(w8dVar);
        this.d.remove(w8dVar);
        this.b.removeCallbacks(w8dVar.y);
        try {
            this.j.unbindService(w8dVar);
        } catch (RuntimeException unused) {
        }
        this.a.notifyAll();
    }

    public final /* synthetic */ void q(w8d w8dVar, String str) {
        String str2 = "";
        try {
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.j.getSystemService("activity")).getHistoricalProcessExitReasons(this.j.getPackageName(), w8dVar.w, 1);
            if (!historicalProcessExitReasons.isEmpty()) {
                ApplicationExitInfo b = zv9.b(historicalProcessExitReasons.get(0));
                str2 = ": exit reason " + b.getReason() + ", status " + b.getStatus() + ", " + b.getDescription() + ", rss " + (b.getRss() >> 10) + " MB";
            }
        } catch (Exception unused) {
        }
        Log.w("WidgetEngine", "process " + w8dVar.a + str2);
        ef4.b(str.concat(str2));
    }

    public final void r(w8d w8dVar, String str) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.a) {
            if (w8dVar.n) {
                return;
            }
            Iterator it = this.g.entrySet().iterator();
            while (it.hasNext()) {
                w wVar = (w) ((Map.Entry) it.next()).getValue();
                if (wVar.a == w8dVar) {
                    arrayList.add(wVar);
                    it.remove();
                }
            }
            if (str != null) {
                if (w8dVar.d == null && w8dVar.b) {
                    this.q = false;
                }
                if (!w8dVar.h) {
                    int i = this.n + 1;
                    this.n = i;
                    if (i >= 3) {
                        this.o = SystemClock.elapsedRealtime() + 60000;
                    }
                }
            }
            p(w8dVar);
            w();
            if (str != null) {
                String str2 = "widget engine process " + w8dVar.a + " " + str + " with " + arrayList.size() + " sessions";
                Log.w("WidgetEngine", str2);
                if (Build.VERSION.SDK_INT < 30 || w8dVar.w == 0 || this.j == null) {
                    ef4.b(str2);
                } else {
                    Utilities.e.c(new tyc(this, w8dVar, str2, (byte) 11), 700L);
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

    public final int s() {
        int i;
        Context context;
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = y;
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
                    i = kh7.s1(nic.t0).n4.E0.f();
                } catch (Exception unused) {
                    i = 6;
                }
                return Math.max(1, Math.min(8, i));
            }
        }
        return 1;
    }

    public final void t(String str, String str2) {
        if (this.s == null) {
            this.s = str;
            if ("Widget engine: libtwidget did not load".equals(str)) {
                ef4.g(new IllegalStateException("widgets are off: ".concat(str2)), true);
            } else {
                ef4.d("widgets are off: ".concat(str2));
            }
            ArrayList arrayList = new ArrayList(this.c);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                w8d w8dVar = (w8d) obj;
                if (w8dVar.e == 0) {
                    p(w8dVar);
                }
            }
        }
    }

    public final void u(w8d w8dVar) {
        boolean z2 = w8dVar.n;
        i5d i5dVar = w8dVar.y;
        if (z2) {
            return;
        }
        int i = w8dVar.e - 1;
        w8dVar.e = i;
        if (i <= 0) {
            this.a.notifyAll();
            Handler handler = this.b;
            handler.removeCallbacks(i5dVar);
            if (s() <= 1) {
                if (this.k && this.l) {
                    return;
                }
                handler.postDelayed(i5dVar, 30000L);
                return;
            }
            if (w8dVar.s != 0) {
                handler.postDelayed(i5dVar, 5000L);
            } else {
                p(w8dVar);
                w();
            }
        }
    }

    public final w8d v(boolean z2) {
        boolean z3;
        o();
        if (this.s != null) {
            xob.c(this.s);
            return null;
        }
        boolean z4 = this.q && z;
        boolean z5 = s() <= 1;
        int i = this.m + 1;
        this.m = i;
        w8d w8dVar = new w8d(this, i, z4, z5);
        w8dVar.r = z2;
        Intent intent = new Intent(this.j, (Class<?>) (z4 ? WidgetEngineService.Forked.class : WidgetEngineService.class));
        intent.putExtra("shared", z5);
        boolean z6 = e21.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            Context context = this.j;
            if (i2 >= 29) {
                z3 = context.bindIsolatedService(intent, 65, "w" + w8dVar.a, x, w8dVar);
            } else {
                z3 = context.bindService(intent, w8dVar, 65);
            }
        } catch (RuntimeException e) {
            ef4.g(e, true);
            z3 = false;
        }
        if (z3) {
            this.c.add(w8dVar);
            return w8dVar;
        }
        try {
            this.j.unbindService(w8dVar);
        } catch (RuntimeException unused) {
        }
        if (z4) {
            this.q = false;
            return v(z2);
        }
        xob.c("Widget engine service is unavailable");
        return null;
    }

    public final void w() {
        if (this.j != null && this.k && this.l) {
            o();
            if (this.s == null) {
                int s = s();
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (Build.VERSION.SDK_INT < 29 && elapsedRealtime < this.p) {
                        this.b.removeCallbacks(this.u);
                        this.b.postDelayed(this.u, (this.p - elapsedRealtime) + 20);
                        return;
                    }
                    boolean z2 = this.n < 3 || elapsedRealtime >= this.o;
                    if (s <= 1) {
                        if (this.c.isEmpty() && z2) {
                            v(true);
                            return;
                        }
                        return;
                    }
                    int i = elapsedRealtime < this.f ? this.e : 1;
                    while (this.d.size() < i && this.c.size() < s && z2) {
                        this.d.add(v(true));
                    }
                } catch (RuntimeException e) {
                    ef4.g(e, true);
                }
            }
        }
    }
}
