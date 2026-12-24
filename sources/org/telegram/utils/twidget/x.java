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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class x extends b {
    public static final x w = new x();
    public static final oc x = new oc(1);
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
    public final pod u;
    public final pod v;
    public final Object a = new Object();
    public final Handler b = new Handler(Looper.getMainLooper());
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ConcurrentHashMap g = new ConcurrentHashMap();
    public final AtomicLong h = new AtomicLong();
    public final Semaphore i = new Semaphore(12);
    public boolean l = true;

    /* JADX WARN: Type inference failed for: r0v10, types: [pod] */
    /* JADX WARN: Type inference failed for: r0v9, types: [pod] */
    public x() {
        this.q = Build.VERSION.SDK_INT >= 29;
        final byte b = 0;
        this.u = new Runnable(this) { // from class: pod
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
                        xVar.p((sod) arrayList.get(arrayList.size() - 1));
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
                                sod sodVar = (sod) obj;
                                if (sodVar.e == 0) {
                                    xVar.p(sodVar);
                                }
                            }
                            return;
                        }
                }
            }
        };
        final byte b2 = 1;
        this.v = new Runnable(this) { // from class: pod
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
                        xVar.p((sod) arrayList.get(arrayList.size() - 1));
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
                                sod sodVar = (sod) obj;
                                if (sodVar.e == 0) {
                                    xVar.p(sodVar);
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
        vx5 vx5Var = wVar == null ? null : wVar.a.d;
        if (vx5Var != null) {
            try {
                vx5Var.l(wVar.c, j2, i, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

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
    /* JADX WARN: Code restructure failed: missing block: B:49:0x009e, code lost:
    
        r0 = r0 + 1;
        r14 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x006d, code lost:
    
        r2 = false;
     */
    @Override // org.telegram.utils.twidget.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long b(Context context, String str, String str2, float f, float f2, int i, String str3, String str4, String str5, String str6, boolean z2, WidgetSandboxBackend widgetSandboxBackend) {
        boolean z3;
        vx5 vx5Var;
        sod sodVar;
        sod sodVar2;
        boolean z4;
        String str7 = this.s;
        if (str7 != null) {
            w5c.h(str7);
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
                vx5Var = null;
                sodVar = null;
                while (i3 < 2 && vx5Var == null) {
                    if (this.s != null) {
                        throw new IllegalStateException(this.s);
                    }
                    long elapsedRealtime = SystemClock.elapsedRealtime() + 10000;
                    while (true) {
                        sod n = n(arrayList, j);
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
                }
                if (vx5Var == null) {
                    throw new IllegalStateException("Widget engine did not start");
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
            w wVar = new w(this, sodVar, widgetSandboxBackend);
            ykd ykdVar = new ykd(this, sodVar, (byte) 14);
            this.b.postDelayed(ykdVar, 15000L);
            try {
                try {
                    boolean z5 = g41.a;
                    Charset charset = StandardCharsets.UTF_8;
                    sodVar2 = sodVar;
                    try {
                        long G = vx5Var.G(str.getBytes(charset), str2.getBytes(charset), f, f2, i, str3.getBytes(charset), str4.getBytes(charset), str5.getBytes(charset), str6.getBytes(charset), z2, wVar);
                        this.b.removeCallbacks(ykdVar);
                        wVar.c = G;
                        if (g41.a) {
                            StringBuilder sb = new StringBuilder("create ");
                            sb.append(SystemClock.uptimeMillis() - uptimeMillis);
                            sb.append(" ms in process ");
                            sb.append(sodVar2.a);
                            sb.append(z3 ? j19.n(uptimeMillis2, " (", " ms to its start)") : "");
                            Log.d("WidgetEngine", sb.toString());
                        }
                        long incrementAndGet = this.h.incrementAndGet();
                        this.g.put(Long.valueOf(incrementAndGet), wVar);
                        synchronized (this.a) {
                            sodVar2.f--;
                            this.n = 0;
                            z4 = sodVar2.n && this.g.remove(Long.valueOf(incrementAndGet)) != null;
                        }
                        if (z4) {
                            widgetSandboxBackend.session().b(false);
                        }
                        return incrementAndGet;
                    } catch (Exception e) {
                        e = e;
                        String message = e instanceof IllegalStateException ? e.getMessage() : null;
                        synchronized (this.a) {
                            sodVar2.f--;
                            u(sodVar2);
                            if ("Widget engine: no seccomp filter on this device".equals(message)) {
                                t("Widget engine: no seccomp filter on this device", "the kernel has no seccomp filter for the engine's process");
                            } else if (message != null && message.startsWith("Widget engine: libtwidget did not load")) {
                                t("Widget engine: libtwidget did not load", message);
                            }
                        }
                        throw e;
                    }
                } catch (Throwable th) {
                    this.b.removeCallbacks(ykdVar);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                sodVar2 = sodVar;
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
        vx5 vx5Var = wVar == null ? null : wVar.a.d;
        if (vx5Var != null) {
            try {
                vx5Var.s(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void d(long j) {
        w wVar = (w) this.g.remove(Long.valueOf(j));
        if (wVar != null) {
            vx5 vx5Var = wVar.a.d;
            if (vx5Var != null) {
                try {
                    vx5Var.r(wVar.c);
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
        vx5 vx5Var = wVar == null ? null : wVar.a.d;
        if (vx5Var != null) {
            try {
                vx5Var.K(wVar.c, i, f, f2, i2);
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
        vx5 vx5Var = wVar == null ? null : wVar.a.d;
        if (vx5Var != null) {
            try {
                vx5Var.H(wVar.c);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void h(long j, byte[] bArr) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        vx5 vx5Var = wVar == null ? null : wVar.a.d;
        if (vx5Var != null) {
            try {
                vx5Var.M(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void i(long j, byte[] bArr) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        vx5 vx5Var = wVar == null ? null : wVar.a.d;
        if (vx5Var != null) {
            try {
                vx5Var.u(wVar.c, bArr);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void j(long j, float f, boolean z2, boolean z3, boolean z4) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        vx5 vx5Var = wVar == null ? null : wVar.a.d;
        if (vx5Var != null) {
            try {
                vx5Var.k(wVar.c, f, z2, z3, z4);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void k(long j, int i, float f, float f2, int i2, boolean z2, boolean z3, int i3, int i4) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        vx5 vx5Var = wVar == null ? null : wVar.a.d;
        if (vx5Var != null) {
            try {
                vx5Var.x(wVar.c, i, f, f2, i2, z2, z3, i3, i4);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void l(long j, boolean z2) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        vx5 vx5Var = wVar == null ? null : wVar.a.d;
        if (vx5Var != null) {
            try {
                vx5Var.A(wVar.c, z2);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // org.telegram.utils.twidget.b
    public final void m(long j, float f) {
        w wVar = (w) this.g.get(Long.valueOf(j));
        vx5 vx5Var = wVar == null ? null : wVar.a.d;
        if (vx5Var != null) {
            try {
                vx5Var.D(wVar.c, f);
            } catch (RemoteException unused) {
            }
        }
    }

    public final sod n(ArrayList arrayList, long j) {
        long j2;
        sod sodVar;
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
                    sodVar = (sod) obj;
                    if (sodVar.e == 0 && sodVar.h) {
                        j3 = j5;
                        if (sodVar.s == j && sodVar.d != null) {
                            break;
                        }
                    } else {
                        j3 = j5;
                    }
                    j5 = j3;
                }
            }
            j3 = j5;
            sodVar = null;
            if (sodVar == null && !this.d.isEmpty()) {
                sod sodVar2 = (sod) this.d.get(0);
                ArrayList arrayList3 = this.d;
                int size2 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        sodVar = sodVar2;
                        break;
                    }
                    Object obj2 = arrayList3.get(i7);
                    i7++;
                    sod sodVar3 = (sod) obj2;
                    if (sodVar3.d != null) {
                        sodVar = sodVar3;
                        break;
                    }
                }
                this.d.remove(sodVar);
            }
            if (sodVar == null) {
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
                        sod sodVar4 = (sod) obj3;
                        if (sodVar4.e == 0 && sodVar4.h) {
                            p(sodVar4);
                            break;
                        }
                    }
                }
                if (this.c.size() < s) {
                    sodVar = v(false);
                }
            }
            if (sodVar == null && j != 0) {
                ArrayList arrayList5 = this.c;
                int size4 = arrayList5.size();
                int i9 = 0;
                while (i9 < size4) {
                    Object obj4 = arrayList5.get(i9);
                    i9++;
                    sod sodVar5 = (sod) obj4;
                    if (sodVar5.h && sodVar5.s == j && (sodVar5.c || sodVar5.e < 4)) {
                        if (sodVar == null || sodVar5.e < sodVar.e) {
                            sodVar = sodVar5;
                        }
                    }
                }
            }
            if (sodVar == null) {
                ArrayList arrayList6 = this.c;
                int size5 = arrayList6.size();
                int i10 = 0;
                sod sodVar6 = null;
                sod sodVar7 = null;
                while (i10 < size5) {
                    Object obj5 = arrayList6.get(i10);
                    int i11 = i10 + 1;
                    sod sodVar8 = (sod) obj5;
                    if (sodVar8.h && sodVar8.e != 0 && sodVar8.f <= 0) {
                        Iterator it = this.g.values().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                w wVar = (w) it.next();
                                if (wVar.a == sodVar8) {
                                    z session = wVar.b.session();
                                    if (session.L && !session.A) {
                                        if (sodVar8.s != j3) {
                                            ArrayList arrayList7 = this.c;
                                            int size6 = arrayList7.size();
                                            int i12 = i4;
                                            int i13 = i12;
                                            while (i12 < size6) {
                                                Object obj6 = arrayList7.get(i12);
                                                int i14 = i12 + 1;
                                                long j6 = j3;
                                                sod sodVar9 = (sod) obj6;
                                                if (sodVar9.h) {
                                                    i3 = i11;
                                                    long j7 = sodVar9.s;
                                                    i2 = i14;
                                                    if (j7 == sodVar8.s) {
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
                                            if (i13 > i5 && (sodVar7 == null || sodVar8.e < sodVar7.e)) {
                                                sodVar7 = sodVar8;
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
                                if (sodVar6 == null || sodVar8.e < sodVar6.e) {
                                    sodVar6 = sodVar8;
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
                if (sodVar6 == null) {
                    sodVar6 = sodVar7;
                }
                if (sodVar6 == null) {
                    return null;
                }
                Iterator it2 = this.g.entrySet().iterator();
                while (it2.hasNext()) {
                    w wVar2 = (w) ((Map.Entry) it2.next()).getValue();
                    if (wVar2.a == sodVar6) {
                        arrayList.add(wVar2);
                        it2.remove();
                    }
                }
                if (g41.a) {
                    Log.d("WidgetEngine", "process " + sodVar6.a + " with " + sodVar6.e + " sessions makes room for another bot");
                }
                p(sodVar6);
                sodVar = v(false);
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
                sod sodVar10 = (sod) obj7;
                if (sodVar10.c || sodVar10.e < 4) {
                    sodVar = sodVar10;
                    break;
                }
            }
            sodVar = null;
            if (sodVar == null) {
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
                        w5c.h("Widget engine did not start");
                        return null;
                    }
                }
                sodVar = v(false);
            }
        }
        this.b.removeCallbacks(sodVar.y);
        if (!sodVar.h) {
            sodVar.s = j;
        } else if (sodVar.s != j) {
            sodVar.s = j2;
        }
        sodVar.h = true;
        sodVar.e++;
        sodVar.f++;
        return sodVar;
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
            tk4.g(e, true);
        }
    }

    public final void p(sod sodVar) {
        if (sodVar.n) {
            return;
        }
        sodVar.n = true;
        if (sodVar.d != null && sodVar.d.asBinder().isBinderAlive()) {
            this.p = SystemClock.elapsedRealtime() + 1000;
        }
        sodVar.d = null;
        this.c.remove(sodVar);
        this.d.remove(sodVar);
        this.b.removeCallbacks(sodVar.y);
        try {
            this.j.unbindService(sodVar);
        } catch (RuntimeException unused) {
        }
        this.a.notifyAll();
    }

    public final /* synthetic */ void q(sod sodVar, String str) {
        String str2 = "";
        try {
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.j.getSystemService("activity")).getHistoricalProcessExitReasons(this.j.getPackageName(), sodVar.w, 1);
            if (!historicalProcessExitReasons.isEmpty()) {
                ApplicationExitInfo a = vga.a(historicalProcessExitReasons.get(0));
                str2 = ": exit reason " + a.getReason() + ", status " + a.getStatus() + ", " + a.getDescription() + ", rss " + (a.getRss() >> 10) + " MB";
            }
        } catch (Exception unused) {
        }
        Log.w("WidgetEngine", "process " + sodVar.a + str2);
        tk4.b(str.concat(str2));
    }

    public final void r(sod sodVar, String str) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.a) {
            if (sodVar.n) {
                return;
            }
            Iterator it = this.g.entrySet().iterator();
            while (it.hasNext()) {
                w wVar = (w) ((Map.Entry) it.next()).getValue();
                if (wVar.a == sodVar) {
                    arrayList.add(wVar);
                    it.remove();
                }
            }
            if (str != null) {
                if (sodVar.d == null && sodVar.b) {
                    this.q = false;
                }
                if (!sodVar.h) {
                    int i = this.n + 1;
                    this.n = i;
                    if (i >= 3) {
                        this.o = SystemClock.elapsedRealtime() + 60000;
                    }
                }
            }
            p(sodVar);
            w();
            if (str != null) {
                String str2 = "widget engine process " + sodVar.a + " " + str + " with " + arrayList.size() + " sessions";
                Log.w("WidgetEngine", str2);
                if (Build.VERSION.SDK_INT < 30 || sodVar.w == 0 || this.j == null) {
                    tk4.b(str2);
                } else {
                    Utilities.e.c(new d0d(this, sodVar, str2, (byte) 27), 700L);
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
                    i = pq7.v1(hwc.w0).r4.I0.f();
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
                tk4.g(new IllegalStateException("widgets are off: ".concat(str2)), true);
            } else {
                tk4.d("widgets are off: ".concat(str2));
            }
            ArrayList arrayList = new ArrayList(this.c);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                sod sodVar = (sod) obj;
                if (sodVar.e == 0) {
                    p(sodVar);
                }
            }
        }
    }

    public final void u(sod sodVar) {
        boolean z2 = sodVar.n;
        rod rodVar = sodVar.y;
        if (z2) {
            return;
        }
        int i = sodVar.e - 1;
        sodVar.e = i;
        if (i <= 0) {
            this.a.notifyAll();
            Handler handler = this.b;
            handler.removeCallbacks(rodVar);
            if (s() <= 1) {
                if (this.k && this.l) {
                    return;
                }
                handler.postDelayed(rodVar, 30000L);
                return;
            }
            if (sodVar.s != 0) {
                handler.postDelayed(rodVar, 5000L);
            } else {
                p(sodVar);
                w();
            }
        }
    }

    public final sod v(boolean z2) {
        boolean z3;
        o();
        if (this.s != null) {
            w5c.h(this.s);
            return null;
        }
        boolean z4 = this.q && z;
        boolean z5 = s() <= 1;
        int i = this.m + 1;
        this.m = i;
        sod sodVar = new sod(this, i, z4, z5);
        sodVar.r = z2;
        Intent intent = new Intent(this.j, (Class<?>) (z4 ? WidgetEngineService.Forked.class : WidgetEngineService.class));
        intent.putExtra("shared", z5);
        boolean z6 = g41.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            Context context = this.j;
            if (i2 >= 29) {
                z3 = context.bindIsolatedService(intent, 65, "w" + sodVar.a, x, sodVar);
            } else {
                z3 = context.bindService(intent, sodVar, 65);
            }
        } catch (RuntimeException e) {
            tk4.g(e, true);
            z3 = false;
        }
        if (z3) {
            this.c.add(sodVar);
            return sodVar;
        }
        try {
            this.j.unbindService(sodVar);
        } catch (RuntimeException unused) {
        }
        if (z4) {
            this.q = false;
            return v(z2);
        }
        w5c.h("Widget engine service is unavailable");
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
                    tk4.g(e, true);
                }
            }
        }
    }
}
