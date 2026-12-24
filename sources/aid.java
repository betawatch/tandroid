// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class aid extends idd {
    public final LinkedList b;
    public final ah8 c;
    public boolean d;
    public gdd e;
    public boolean f;

    public aid(cdd cddVar) {
        super("WritingThread", cddVar, 2);
        this.b = new LinkedList();
        this.c = cddVar.u;
    }

    @Override // idd
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            ddd dddVar = new ddd(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            sl4 sl4Var = this.a.d;
            sl4Var.e(dddVar);
            ArrayList arrayList = (ArrayList) sl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ha5 ha5Var = (ha5) obj;
                try {
                    try {
                        ha5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    ha5Var.getClass();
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
            ddd dddVar = new ddd(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            sl4 sl4Var = this.a.d;
            sl4Var.e(dddVar);
            ArrayList arrayList = (ArrayList) sl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ha5 ha5Var = (ha5) obj;
                try {
                    try {
                        ha5Var.getClass();
                    } catch (Throwable unused) {
                        ha5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw dddVar;
        }
    }

    public final void c() {
        boolean z;
        cdd cddVar = this.a;
        synchronized (cddVar.g) {
            cddVar.p = true;
            z = cddVar.o;
        }
        cddVar.a();
        if (z) {
            cddVar.f();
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
                    } catch (ddd unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (ddd unused3) {
                return;
            }
        }
    }

    public final void d() {
        cdd cddVar = this.a;
        gdd gddVar = this.e;
        synchronized (cddVar.g) {
            cddVar.r = true;
            cddVar.t = gddVar;
            if (cddVar.q) {
                cddVar.d();
            }
        }
    }

    public final void e(gdd gddVar) {
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = gddVar.e;
                if (!(8 <= i && i <= 15)) {
                    this.a.getClass();
                }
            }
            int i2 = gddVar.e;
            if (i2 == 9 || i2 == 10) {
                LinkedList linkedList = this.b;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((gdd) it.next()).e;
                    if (!(i4 == 9 || i4 == 10)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                linkedList.add(i3, gddVar);
            } else {
                this.b.addLast(gddVar);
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

    public final void g(gdd gddVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        ah8 ah8Var = this.c;
        boolean z = true;
        if (ah8Var != null && (((i = gddVar.e) == 1 || i == 2) && gddVar.a && !gddVar.b && (bArr = gddVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = ah8Var.b(bArr);
            } catch (ddd unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                gddVar.c(bArr2);
                gddVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ha5 ha5Var = (ha5) obj;
            try {
                try {
                    ha5Var.getClass();
                } catch (Throwable unused2) {
                    ha5Var.getClass();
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
                ha5 ha5Var2 = (ha5) obj2;
                try {
                    try {
                        ha5Var2.getClass();
                    } catch (Throwable unused4) {
                        ha5Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = gddVar.e;
        if (i4 == 8) {
            this.e = gddVar;
        }
        if (i4 == 8) {
            mb9 mb9Var = this.a.b;
            synchronized (mb9Var) {
                int i5 = mb9Var.b;
                if (i5 == 4 || i5 == 5) {
                    z = false;
                } else {
                    mb9Var.b = 4;
                    if (mb9Var.c == 1) {
                        mb9Var.c = 3;
                    }
                }
            }
            if (z) {
                this.a.d.f();
            }
        }
        try {
            this.a.i.a(gddVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                ha5 ha5Var3 = (ha5) obj3;
                try {
                    try {
                        ha5Var3.getClass();
                    } catch (Throwable unused6) {
                        ha5Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            ddd dddVar = new ddd(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            sl4 sl4Var = this.a.d;
            sl4Var.e(dddVar);
            ArrayList arrayList4 = (ArrayList) sl4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                ha5 ha5Var4 = (ha5) obj4;
                try {
                    try {
                        ha5Var4.getClass();
                    } catch (Throwable unused8) {
                        ha5Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw dddVar;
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
                gdd gddVar = (gdd) this.b.poll();
                notifyAll();
                if (gddVar == null) {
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
