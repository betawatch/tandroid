// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class g9f extends q4f {
    public final LinkedList b;
    public final km8 c;
    public boolean d;
    public o4f e;
    public boolean f;

    public g9f(k4f k4fVar) {
        super("WritingThread", k4fVar, 2);
        this.b = new LinkedList();
        this.c = k4fVar.u;
    }

    @Override // q4f
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            l4f l4fVar = new l4f(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            lq4 lq4Var = this.a.d;
            lq4Var.d(l4fVar);
            ArrayList arrayList = (ArrayList) lq4Var.q();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                of5 of5Var = (of5) obj;
                try {
                    try {
                        of5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    of5Var.getClass();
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
            l4f l4fVar = new l4f(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            lq4 lq4Var = this.a.d;
            lq4Var.d(l4fVar);
            ArrayList arrayList = (ArrayList) lq4Var.q();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                of5 of5Var = (of5) obj;
                try {
                    try {
                        of5Var.getClass();
                    } catch (Throwable unused) {
                        of5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw l4fVar;
        }
    }

    public final void c() {
        boolean z;
        k4f k4fVar = this.a;
        synchronized (k4fVar.g) {
            k4fVar.p = true;
            z = k4fVar.o;
        }
        k4fVar.a();
        if (z) {
            k4fVar.f();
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
                    } catch (l4f unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (l4f unused3) {
                return;
            }
        }
    }

    public final void d() {
        k4f k4fVar = this.a;
        o4f o4fVar = this.e;
        synchronized (k4fVar.g) {
            k4fVar.r = true;
            k4fVar.t = o4fVar;
            if (k4fVar.q) {
                k4fVar.d();
            }
        }
    }

    public final void e(o4f o4fVar) {
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = o4fVar.e;
                if (!(8 <= i && i <= 15)) {
                    this.a.getClass();
                }
            }
            int i2 = o4fVar.e;
            if (i2 == 9 || i2 == 10) {
                LinkedList linkedList = this.b;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((o4f) it.next()).e;
                    if (!(i4 == 9 || i4 == 10)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                linkedList.add(i3, o4fVar);
            } else {
                this.b.addLast(o4fVar);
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

    public final void g(o4f o4fVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        km8 km8Var = this.c;
        boolean z = true;
        if (km8Var != null && (((i = o4fVar.e) == 1 || i == 2) && o4fVar.a && !o4fVar.b && (bArr = o4fVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = km8Var.b(bArr);
            } catch (l4f unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                o4fVar.c(bArr2);
                o4fVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.q();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            of5 of5Var = (of5) obj;
            try {
                try {
                    of5Var.getClass();
                } catch (Throwable unused2) {
                    of5Var.getClass();
                }
            } catch (Throwable unused3) {
            }
        }
        if (this.e != null) {
            ArrayList arrayList2 = (ArrayList) this.a.d.q();
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                of5 of5Var2 = (of5) obj2;
                try {
                    try {
                        of5Var2.getClass();
                    } catch (Throwable unused4) {
                        of5Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = o4fVar.e;
        if (i4 == 8) {
            this.e = o4fVar;
        }
        if (i4 == 8) {
            bh9 bh9Var = this.a.b;
            synchronized (bh9Var) {
                int i5 = bh9Var.b;
                if (i5 == 4 || i5 == 5) {
                    z = false;
                } else {
                    bh9Var.b = 4;
                    if (bh9Var.c == 1) {
                        bh9Var.c = 3;
                    }
                }
            }
            if (z) {
                this.a.d.e();
            }
        }
        try {
            this.a.i.a(o4fVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.q();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                of5 of5Var3 = (of5) obj3;
                try {
                    try {
                        of5Var3.getClass();
                    } catch (Throwable unused6) {
                        of5Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            l4f l4fVar = new l4f(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            lq4 lq4Var = this.a.d;
            lq4Var.d(l4fVar);
            ArrayList arrayList4 = (ArrayList) lq4Var.q();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                of5 of5Var4 = (of5) obj4;
                try {
                    try {
                        of5Var4.getClass();
                    } catch (Throwable unused8) {
                        of5Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw l4fVar;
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
                o4f o4fVar = (o4f) this.b.poll();
                notifyAll();
                if (o4fVar == null) {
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
