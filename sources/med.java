// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class med extends z9d {
    public final LinkedList b;
    public final jf8 c;
    public boolean d;
    public x9d e;
    public boolean f;

    public med(t9d t9dVar) {
        super("WritingThread", t9dVar, 2);
        this.b = new LinkedList();
        this.c = t9dVar.u;
    }

    @Override // z9d
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            u9d u9dVar = new u9d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            vl4 vl4Var = this.a.d;
            vl4Var.d(u9dVar);
            ArrayList arrayList = (ArrayList) vl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                x95 x95Var = (x95) obj;
                try {
                    try {
                        x95Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    x95Var.getClass();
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
            u9d u9dVar = new u9d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            vl4 vl4Var = this.a.d;
            vl4Var.d(u9dVar);
            ArrayList arrayList = (ArrayList) vl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                x95 x95Var = (x95) obj;
                try {
                    try {
                        x95Var.getClass();
                    } catch (Throwable unused) {
                        x95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw u9dVar;
        }
    }

    public final void c() {
        boolean z;
        t9d t9dVar = this.a;
        synchronized (t9dVar.g) {
            t9dVar.p = true;
            z = t9dVar.o;
        }
        t9dVar.a();
        if (z) {
            t9dVar.f();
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
                    } catch (u9d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (u9d unused3) {
                return;
            }
        }
    }

    public final void d() {
        t9d t9dVar = this.a;
        x9d x9dVar = this.e;
        synchronized (t9dVar.g) {
            t9dVar.r = true;
            t9dVar.t = x9dVar;
            if (t9dVar.q) {
                t9dVar.d();
            }
        }
    }

    public final void e(x9d x9dVar) {
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = x9dVar.e;
                if (!(8 <= i && i <= 15)) {
                    this.a.getClass();
                }
            }
            int i2 = x9dVar.e;
            if (i2 == 9 || i2 == 10) {
                LinkedList linkedList = this.b;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((x9d) it.next()).e;
                    if (!(i4 == 9 || i4 == 10)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                linkedList.add(i3, x9dVar);
            } else {
                this.b.addLast(x9dVar);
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

    public final void g(x9d x9dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        jf8 jf8Var = this.c;
        boolean z = true;
        if (jf8Var != null && (((i = x9dVar.e) == 1 || i == 2) && x9dVar.a && !x9dVar.b && (bArr = x9dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = jf8Var.b(bArr);
            } catch (u9d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                x9dVar.c(bArr2);
                x9dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            x95 x95Var = (x95) obj;
            try {
                try {
                    x95Var.getClass();
                } catch (Throwable unused2) {
                    x95Var.getClass();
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
                x95 x95Var2 = (x95) obj2;
                try {
                    try {
                        x95Var2.getClass();
                    } catch (Throwable unused4) {
                        x95Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = x9dVar.e;
        if (i4 == 8) {
            this.e = x9dVar;
        }
        if (i4 == 8) {
            o99 o99Var = this.a.b;
            synchronized (o99Var) {
                int i5 = o99Var.b;
                if (i5 == 4 || i5 == 5) {
                    z = false;
                } else {
                    o99Var.b = 4;
                    if (o99Var.c == 1) {
                        o99Var.c = 3;
                    }
                }
            }
            if (z) {
                this.a.d.f();
            }
        }
        try {
            this.a.i.a(x9dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                x95 x95Var3 = (x95) obj3;
                try {
                    try {
                        x95Var3.getClass();
                    } catch (Throwable unused6) {
                        x95Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            u9d u9dVar = new u9d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            vl4 vl4Var = this.a.d;
            vl4Var.d(u9dVar);
            ArrayList arrayList4 = (ArrayList) vl4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                x95 x95Var4 = (x95) obj4;
                try {
                    try {
                        x95Var4.getClass();
                    } catch (Throwable unused8) {
                        x95Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw u9dVar;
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
                x9d x9dVar = (x9d) this.b.poll();
                notifyAll();
                if (x9dVar == null) {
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
