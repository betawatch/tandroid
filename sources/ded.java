// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ded extends q9d {
    public final LinkedList b;
    public final gf8 c;
    public boolean d;
    public o9d e;
    public boolean f;

    public ded(k9d k9dVar) {
        super("WritingThread", k9dVar, 2);
        this.b = new LinkedList();
        this.c = k9dVar.u;
    }

    @Override // q9d
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            l9d l9dVar = new l9d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            tl4 tl4Var = this.a.d;
            tl4Var.d(l9dVar);
            ArrayList arrayList = (ArrayList) tl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                v95 v95Var = (v95) obj;
                try {
                    try {
                        v95Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    v95Var.getClass();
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
            l9d l9dVar = new l9d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            tl4 tl4Var = this.a.d;
            tl4Var.d(l9dVar);
            ArrayList arrayList = (ArrayList) tl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                v95 v95Var = (v95) obj;
                try {
                    try {
                        v95Var.getClass();
                    } catch (Throwable unused) {
                        v95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw l9dVar;
        }
    }

    public final void c() {
        boolean z;
        k9d k9dVar = this.a;
        synchronized (k9dVar.g) {
            k9dVar.p = true;
            z = k9dVar.o;
        }
        k9dVar.a();
        if (z) {
            k9dVar.f();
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
                    } catch (l9d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (l9d unused3) {
                return;
            }
        }
    }

    public final void d() {
        k9d k9dVar = this.a;
        o9d o9dVar = this.e;
        synchronized (k9dVar.g) {
            k9dVar.r = true;
            k9dVar.t = o9dVar;
            if (k9dVar.q) {
                k9dVar.d();
            }
        }
    }

    public final void e(o9d o9dVar) {
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = o9dVar.e;
                if (!(8 <= i && i <= 15)) {
                    this.a.getClass();
                }
            }
            int i2 = o9dVar.e;
            if (i2 == 9 || i2 == 10) {
                LinkedList linkedList = this.b;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((o9d) it.next()).e;
                    if (!(i4 == 9 || i4 == 10)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                linkedList.add(i3, o9dVar);
            } else {
                this.b.addLast(o9dVar);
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

    public final void g(o9d o9dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        gf8 gf8Var = this.c;
        boolean z = true;
        if (gf8Var != null && (((i = o9dVar.e) == 1 || i == 2) && o9dVar.a && !o9dVar.b && (bArr = o9dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = gf8Var.b(bArr);
            } catch (l9d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                o9dVar.c(bArr2);
                o9dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            v95 v95Var = (v95) obj;
            try {
                try {
                    v95Var.getClass();
                } catch (Throwable unused2) {
                    v95Var.getClass();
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
                v95 v95Var2 = (v95) obj2;
                try {
                    try {
                        v95Var2.getClass();
                    } catch (Throwable unused4) {
                        v95Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = o9dVar.e;
        if (i4 == 8) {
            this.e = o9dVar;
        }
        if (i4 == 8) {
            l99 l99Var = this.a.b;
            synchronized (l99Var) {
                int i5 = l99Var.b;
                if (i5 == 4 || i5 == 5) {
                    z = false;
                } else {
                    l99Var.b = 4;
                    if (l99Var.c == 1) {
                        l99Var.c = 3;
                    }
                }
            }
            if (z) {
                this.a.d.f();
            }
        }
        try {
            this.a.i.a(o9dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                v95 v95Var3 = (v95) obj3;
                try {
                    try {
                        v95Var3.getClass();
                    } catch (Throwable unused6) {
                        v95Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            l9d l9dVar = new l9d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            tl4 tl4Var = this.a.d;
            tl4Var.d(l9dVar);
            ArrayList arrayList4 = (ArrayList) tl4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                v95 v95Var4 = (v95) obj4;
                try {
                    try {
                        v95Var4.getClass();
                    } catch (Throwable unused8) {
                        v95Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw l9dVar;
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
                o9d o9dVar = (o9d) this.b.poll();
                notifyAll();
                if (o9dVar == null) {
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
