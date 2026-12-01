// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class f9d extends o4d {
    public final LinkedList b;
    public final cb8 c;
    public boolean d;
    public m4d e;
    public boolean f;

    public f9d(i4d i4dVar) {
        super("WritingThread", i4dVar, 2);
        this.b = new LinkedList();
        this.c = i4dVar.u;
    }

    @Override // o4d
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            j4d j4dVar = new j4d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            wj4 wj4Var = this.a.d;
            wj4Var.f(j4dVar);
            ArrayList arrayList = (ArrayList) wj4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                r65 r65Var = (r65) obj;
                try {
                    try {
                        r65Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    r65Var.getClass();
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
            j4d j4dVar = new j4d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            wj4 wj4Var = this.a.d;
            wj4Var.f(j4dVar);
            ArrayList arrayList = (ArrayList) wj4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                r65 r65Var = (r65) obj;
                try {
                    try {
                        r65Var.getClass();
                    } catch (Throwable unused) {
                        r65Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw j4dVar;
        }
    }

    public final void c() {
        boolean z;
        i4d i4dVar = this.a;
        synchronized (i4dVar.g) {
            i4dVar.p = true;
            z = i4dVar.o;
        }
        i4dVar.a();
        if (z) {
            i4dVar.f();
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
                    } catch (j4d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (j4d unused3) {
                return;
            }
        }
    }

    public final void d() {
        i4d i4dVar = this.a;
        m4d m4dVar = this.e;
        synchronized (i4dVar.g) {
            i4dVar.r = true;
            i4dVar.t = m4dVar;
            if (i4dVar.q) {
                i4dVar.d();
            }
        }
    }

    public final void e(m4d m4dVar) {
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = m4dVar.e;
                if (!(8 <= i && i <= 15)) {
                    this.a.getClass();
                }
            }
            int i2 = m4dVar.e;
            if (i2 == 9 || i2 == 10) {
                LinkedList linkedList = this.b;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((m4d) it.next()).e;
                    if (!(i4 == 9 || i4 == 10)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                linkedList.add(i3, m4dVar);
            } else {
                this.b.addLast(m4dVar);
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

    public final void g(m4d m4dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        cb8 cb8Var = this.c;
        boolean z = true;
        if (cb8Var != null && (((i = m4dVar.e) == 1 || i == 2) && m4dVar.a && !m4dVar.b && (bArr = m4dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = cb8Var.b(bArr);
            } catch (j4d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                m4dVar.c(bArr2);
                m4dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            r65 r65Var = (r65) obj;
            try {
                try {
                    r65Var.getClass();
                } catch (Throwable unused2) {
                    r65Var.getClass();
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
                r65 r65Var2 = (r65) obj2;
                try {
                    try {
                        r65Var2.getClass();
                    } catch (Throwable unused4) {
                        r65Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = m4dVar.e;
        if (i4 == 8) {
            this.e = m4dVar;
        }
        if (i4 == 8) {
            c59 c59Var = this.a.b;
            synchronized (c59Var) {
                int i5 = c59Var.b;
                if (i5 == 4 || i5 == 5) {
                    z = false;
                } else {
                    c59Var.b = 4;
                    if (c59Var.c == 1) {
                        c59Var.c = 3;
                    }
                }
            }
            if (z) {
                this.a.d.g();
            }
        }
        try {
            this.a.i.a(m4dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                r65 r65Var3 = (r65) obj3;
                try {
                    try {
                        r65Var3.getClass();
                    } catch (Throwable unused6) {
                        r65Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            j4d j4dVar = new j4d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            wj4 wj4Var = this.a.d;
            wj4Var.f(j4dVar);
            ArrayList arrayList4 = (ArrayList) wj4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                r65 r65Var4 = (r65) obj4;
                try {
                    try {
                        r65Var4.getClass();
                    } catch (Throwable unused8) {
                        r65Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw j4dVar;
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
                m4d m4dVar = (m4d) this.b.poll();
                notifyAll();
                if (m4dVar == null) {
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
