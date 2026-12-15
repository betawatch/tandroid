// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class oed extends bad {
    public final LinkedList b;
    public final kf8 c;
    public boolean d;
    public z9d e;
    public boolean f;

    public oed(v9d v9dVar) {
        super("WritingThread", v9dVar, 2);
        this.b = new LinkedList();
        this.c = v9dVar.u;
    }

    @Override // bad
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            w9d w9dVar = new w9d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            wl4 wl4Var = this.a.d;
            wl4Var.d(w9dVar);
            ArrayList arrayList = (ArrayList) wl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y95 y95Var = (y95) obj;
                try {
                    try {
                        y95Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    y95Var.getClass();
                }
            }
        }
        synchronized (this) {
            this.f = true;
            notifyAll();
        }
        d();
    }

    public final void b() {
        try {
            this.a.i.flush();
            synchronized (this) {
            }
        } catch (IOException e) {
            w9d w9dVar = new w9d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            wl4 wl4Var = this.a.d;
            wl4Var.d(w9dVar);
            ArrayList arrayList = (ArrayList) wl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y95 y95Var = (y95) obj;
                try {
                    try {
                        y95Var.getClass();
                    } catch (Throwable unused) {
                        y95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw w9dVar;
        }
    }

    public final void c() {
        boolean z;
        v9d v9dVar = this.a;
        synchronized (v9dVar.g) {
            v9dVar.p = true;
            z = v9dVar.o;
        }
        v9dVar.a();
        if (z) {
            v9dVar.f();
        }
        while (true) {
            int i = i();
            if (i != 1) {
                if (i == 3) {
                    try {
                        this.a.i.flush();
                    } catch (IOException unused) {
                    }
                } else if (i != 2) {
                    try {
                        h(false);
                    } catch (w9d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (w9d unused3) {
                return;
            }
        }
    }

    public final void d() {
        v9d v9dVar = this.a;
        z9d z9dVar = this.e;
        synchronized (v9dVar.g) {
            v9dVar.r = true;
            v9dVar.t = z9dVar;
            if (v9dVar.q) {
                v9dVar.d();
            }
        }
    }

    public final void e(z9d z9dVar) {
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = z9dVar.e;
                if (!(8 <= i && i <= 15)) {
                    this.a.getClass();
                }
            }
            int i2 = z9dVar.e;
            if (i2 == 9 || i2 == 10) {
                LinkedList linkedList = this.b;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((z9d) it.next()).e;
                    if (!(i4 == 9 || i4 == 10)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                linkedList.add(i3, z9dVar);
            } else {
                this.b.addLast(z9dVar);
            }
            notifyAll();
        }
    }

    public final void f() {
        synchronized (this) {
            this.d = true;
            notifyAll();
        }
    }

    public final void g(z9d z9dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        kf8 kf8Var = this.c;
        boolean z = true;
        if (kf8Var != null && (((i = z9dVar.e) == 1 || i == 2) && z9dVar.a && !z9dVar.b && (bArr = z9dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = kf8Var.b(bArr);
            } catch (w9d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                z9dVar.c(bArr2);
                z9dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            y95 y95Var = (y95) obj;
            try {
                try {
                    y95Var.getClass();
                } catch (Throwable unused2) {
                    y95Var.getClass();
                }
            } catch (Throwable unused3) {
            }
        }
        if (this.e != null) {
            ArrayList arrayList2 = (ArrayList) this.a.d.u();
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                y95 y95Var2 = (y95) obj2;
                try {
                    try {
                        y95Var2.getClass();
                    } catch (Throwable unused4) {
                        y95Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = z9dVar.e;
        if (i4 == 8) {
            this.e = z9dVar;
        }
        if (i4 == 8) {
            p99 p99Var = this.a.b;
            synchronized (p99Var) {
                int i5 = p99Var.b;
                if (i5 == 4 || i5 == 5) {
                    z = false;
                } else {
                    p99Var.b = 4;
                    if (p99Var.c == 1) {
                        p99Var.c = 3;
                    }
                }
            }
            if (z) {
                this.a.d.f();
            }
        }
        try {
            this.a.i.a(z9dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                y95 y95Var3 = (y95) obj3;
                try {
                    try {
                        y95Var3.getClass();
                    } catch (Throwable unused6) {
                        y95Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            w9d w9dVar = new w9d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            wl4 wl4Var = this.a.d;
            wl4Var.d(w9dVar);
            ArrayList arrayList4 = (ArrayList) wl4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                y95 y95Var4 = (y95) obj4;
                try {
                    try {
                        y95Var4.getClass();
                    } catch (Throwable unused8) {
                        y95Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw w9dVar;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if (r2 != 10) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        b();
        r0 = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r9 != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        r8.a.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        r2 = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (1000 >= (r2 - r0)) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        b();
        r0 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001f, code lost:
    
        g(r2);
        r2 = r2.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
    
        if (r2 == 9) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        while (true) {
            synchronized (this) {
                z9d z9dVar = (z9d) this.b.poll();
                notifyAll();
                if (z9dVar == null) {
                    break;
                }
            }
        }
        if (!z) {
            this.a.getClass();
        }
        b();
    }

    public final int i() {
        synchronized (this) {
            if (this.d) {
                return 1;
            }
            if (this.e != null) {
                return 1;
            }
            if (this.b.size() == 0) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
            if (this.d) {
                return 1;
            }
            return this.b.size() == 0 ? 2 : 0;
        }
    }
}
