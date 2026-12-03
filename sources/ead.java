// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ead extends n5d {
    public final LinkedList b;
    public final sb8 c;
    public boolean d;
    public l5d e;
    public boolean f;

    public ead(h5d h5dVar) {
        super("WritingThread", h5dVar, 2);
        this.b = new LinkedList();
        this.c = h5dVar.u;
    }

    @Override // n5d
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            i5d i5dVar = new i5d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            pk4 pk4Var = this.a.d;
            pk4Var.f(i5dVar);
            ArrayList arrayList = (ArrayList) pk4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                k75 k75Var = (k75) obj;
                try {
                    try {
                        k75Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    k75Var.getClass();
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
            i5d i5dVar = new i5d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            pk4 pk4Var = this.a.d;
            pk4Var.f(i5dVar);
            ArrayList arrayList = (ArrayList) pk4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                k75 k75Var = (k75) obj;
                try {
                    try {
                        k75Var.getClass();
                    } catch (Throwable unused) {
                        k75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw i5dVar;
        }
    }

    public final void c() {
        boolean z;
        h5d h5dVar = this.a;
        synchronized (h5dVar.g) {
            h5dVar.p = true;
            z = h5dVar.o;
        }
        h5dVar.a();
        if (z) {
            h5dVar.f();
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
                    } catch (i5d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (i5d unused3) {
                return;
            }
        }
    }

    public final void d() {
        h5d h5dVar = this.a;
        l5d l5dVar = this.e;
        synchronized (h5dVar.g) {
            h5dVar.r = true;
            h5dVar.t = l5dVar;
            if (h5dVar.q) {
                h5dVar.d();
            }
        }
    }

    public final void e(l5d l5dVar) {
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = l5dVar.e;
                if (!(8 <= i && i <= 15)) {
                    this.a.getClass();
                }
            }
            int i2 = l5dVar.e;
            if (i2 == 9 || i2 == 10) {
                LinkedList linkedList = this.b;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((l5d) it.next()).e;
                    if (!(i4 == 9 || i4 == 10)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                linkedList.add(i3, l5dVar);
            } else {
                this.b.addLast(l5dVar);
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

    public final void g(l5d l5dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        sb8 sb8Var = this.c;
        boolean z = true;
        if (sb8Var != null && (((i = l5dVar.e) == 1 || i == 2) && l5dVar.a && !l5dVar.b && (bArr = l5dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = sb8Var.b(bArr);
            } catch (i5d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                l5dVar.c(bArr2);
                l5dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            k75 k75Var = (k75) obj;
            try {
                try {
                    k75Var.getClass();
                } catch (Throwable unused2) {
                    k75Var.getClass();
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
                k75 k75Var2 = (k75) obj2;
                try {
                    try {
                        k75Var2.getClass();
                    } catch (Throwable unused4) {
                        k75Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = l5dVar.e;
        if (i4 == 8) {
            this.e = l5dVar;
        }
        if (i4 == 8) {
            v59 v59Var = this.a.b;
            synchronized (v59Var) {
                int i5 = v59Var.b;
                if (i5 == 4 || i5 == 5) {
                    z = false;
                } else {
                    v59Var.b = 4;
                    if (v59Var.c == 1) {
                        v59Var.c = 3;
                    }
                }
            }
            if (z) {
                this.a.d.g();
            }
        }
        try {
            this.a.i.a(l5dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                k75 k75Var3 = (k75) obj3;
                try {
                    try {
                        k75Var3.getClass();
                    } catch (Throwable unused6) {
                        k75Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            i5d i5dVar = new i5d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            pk4 pk4Var = this.a.d;
            pk4Var.f(i5dVar);
            ArrayList arrayList4 = (ArrayList) pk4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                k75 k75Var4 = (k75) obj4;
                try {
                    try {
                        k75Var4.getClass();
                    } catch (Throwable unused8) {
                        k75Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw i5dVar;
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
                l5d l5dVar = (l5d) this.b.poll();
                notifyAll();
                if (l5dVar == null) {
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
