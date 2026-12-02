// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class g9d extends q4d {
    public final LinkedList b;
    public final db8 c;
    public boolean d;
    public o4d e;
    public boolean f;

    public g9d(k4d k4dVar) {
        super("WritingThread", k4dVar, 2);
        this.b = new LinkedList();
        this.c = k4dVar.u;
    }

    @Override // q4d
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            l4d l4dVar = new l4d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            wj4 wj4Var = this.a.d;
            wj4Var.f(l4dVar);
            ArrayList arrayList = (ArrayList) wj4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                q65 q65Var = (q65) obj;
                try {
                    try {
                        q65Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    q65Var.getClass();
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
            l4d l4dVar = new l4d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            wj4 wj4Var = this.a.d;
            wj4Var.f(l4dVar);
            ArrayList arrayList = (ArrayList) wj4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                q65 q65Var = (q65) obj;
                try {
                    try {
                        q65Var.getClass();
                    } catch (Throwable unused) {
                        q65Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw l4dVar;
        }
    }

    public final void c() {
        boolean z;
        k4d k4dVar = this.a;
        synchronized (k4dVar.g) {
            k4dVar.p = true;
            z = k4dVar.o;
        }
        k4dVar.a();
        if (z) {
            k4dVar.f();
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
                    } catch (l4d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (l4d unused3) {
                return;
            }
        }
    }

    public final void d() {
        k4d k4dVar = this.a;
        o4d o4dVar = this.e;
        synchronized (k4dVar.g) {
            k4dVar.r = true;
            k4dVar.t = o4dVar;
            if (k4dVar.q) {
                k4dVar.d();
            }
        }
    }

    public final void e(o4d o4dVar) {
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = o4dVar.e;
                if (!(8 <= i && i <= 15)) {
                    this.a.getClass();
                }
            }
            int i2 = o4dVar.e;
            if (i2 == 9 || i2 == 10) {
                LinkedList linkedList = this.b;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((o4d) it.next()).e;
                    if (!(i4 == 9 || i4 == 10)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                linkedList.add(i3, o4dVar);
            } else {
                this.b.addLast(o4dVar);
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

    public final void g(o4d o4dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        db8 db8Var = this.c;
        boolean z = true;
        if (db8Var != null && (((i = o4dVar.e) == 1 || i == 2) && o4dVar.a && !o4dVar.b && (bArr = o4dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = db8Var.b(bArr);
            } catch (l4d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                o4dVar.c(bArr2);
                o4dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            q65 q65Var = (q65) obj;
            try {
                try {
                    q65Var.getClass();
                } catch (Throwable unused2) {
                    q65Var.getClass();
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
                q65 q65Var2 = (q65) obj2;
                try {
                    try {
                        q65Var2.getClass();
                    } catch (Throwable unused4) {
                        q65Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = o4dVar.e;
        if (i4 == 8) {
            this.e = o4dVar;
        }
        if (i4 == 8) {
            e59 e59Var = this.a.b;
            synchronized (e59Var) {
                int i5 = e59Var.b;
                if (i5 == 4 || i5 == 5) {
                    z = false;
                } else {
                    e59Var.b = 4;
                    if (e59Var.c == 1) {
                        e59Var.c = 3;
                    }
                }
            }
            if (z) {
                this.a.d.g();
            }
        }
        try {
            this.a.i.a(o4dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                q65 q65Var3 = (q65) obj3;
                try {
                    try {
                        q65Var3.getClass();
                    } catch (Throwable unused6) {
                        q65Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            l4d l4dVar = new l4d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            wj4 wj4Var = this.a.d;
            wj4Var.f(l4dVar);
            ArrayList arrayList4 = (ArrayList) wj4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                q65 q65Var4 = (q65) obj4;
                try {
                    try {
                        q65Var4.getClass();
                    } catch (Throwable unused8) {
                        q65Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw l4dVar;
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
                o4d o4dVar = (o4d) this.b.poll();
                notifyAll();
                if (o4dVar == null) {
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
