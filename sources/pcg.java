// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pcg extends d8g {
    public final LinkedList b;
    public final cc8 c;
    public boolean d;
    public b8g e;
    public boolean f;

    public pcg(x7g x7gVar) {
        super("WritingThread", x7gVar, 2);
        this.b = new LinkedList();
        this.c = x7gVar.u;
    }

    @Override // d8g
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            y7g y7gVar = new y7g(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            gk4 gk4Var = this.a.d;
            gk4Var.g(y7gVar);
            ArrayList arrayList = (ArrayList) gk4Var.v();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u85 u85Var = (u85) obj;
                try {
                    try {
                        u85Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    u85Var.getClass();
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
            y7g y7gVar = new y7g(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            gk4 gk4Var = this.a.d;
            gk4Var.g(y7gVar);
            ArrayList arrayList = (ArrayList) gk4Var.v();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u85 u85Var = (u85) obj;
                try {
                    try {
                        u85Var.getClass();
                    } catch (Throwable unused) {
                        u85Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw y7gVar;
        }
    }

    public final void c() {
        boolean z;
        x7g x7gVar = this.a;
        synchronized (x7gVar.g) {
            x7gVar.p = true;
            z = x7gVar.o;
        }
        x7gVar.a();
        if (z) {
            x7gVar.f();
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
                    } catch (y7g unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (y7g unused3) {
                return;
            }
        }
    }

    public final void d() {
        x7g x7gVar = this.a;
        b8g b8gVar = this.e;
        synchronized (x7gVar.g) {
            x7gVar.r = true;
            x7gVar.t = b8gVar;
            if (x7gVar.q) {
                x7gVar.d();
            }
        }
    }

    public final void e(b8g b8gVar) {
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = b8gVar.e;
                if (!(8 <= i && i <= 15)) {
                    this.a.getClass();
                }
            }
            int i2 = b8gVar.e;
            if (i2 == 9 || i2 == 10) {
                LinkedList linkedList = this.b;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((b8g) it.next()).e;
                    if (!(i4 == 9 || i4 == 10)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                linkedList.add(i3, b8gVar);
            } else {
                this.b.addLast(b8gVar);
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

    public final void g(b8g b8gVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        cc8 cc8Var = this.c;
        boolean z = true;
        if (cc8Var != null && (((i = b8gVar.e) == 1 || i == 2) && b8gVar.a && !b8gVar.b && (bArr = b8gVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = cc8Var.b(bArr);
            } catch (y7g unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                b8gVar.c(bArr2);
                b8gVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.v();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            u85 u85Var = (u85) obj;
            try {
                try {
                    u85Var.getClass();
                } catch (Throwable unused2) {
                    u85Var.getClass();
                }
            } catch (Throwable unused3) {
            }
        }
        if (this.e != null) {
            ArrayList arrayList2 = (ArrayList) this.a.d.v();
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                u85 u85Var2 = (u85) obj2;
                try {
                    try {
                        u85Var2.getClass();
                    } catch (Throwable unused4) {
                        u85Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = b8gVar.e;
        if (i4 == 8) {
            this.e = b8gVar;
        }
        if (i4 == 8) {
            n59 n59Var = this.a.b;
            synchronized (n59Var) {
                int i5 = n59Var.b;
                if (i5 == 4 || i5 == 5) {
                    z = false;
                } else {
                    n59Var.b = 4;
                    if (n59Var.c == 1) {
                        n59Var.c = 3;
                    }
                }
            }
            if (z) {
                this.a.d.h();
            }
        }
        try {
            this.a.i.a(b8gVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.v();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                u85 u85Var3 = (u85) obj3;
                try {
                    try {
                        u85Var3.getClass();
                    } catch (Throwable unused6) {
                        u85Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            y7g y7gVar = new y7g(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            gk4 gk4Var = this.a.d;
            gk4Var.g(y7gVar);
            ArrayList arrayList4 = (ArrayList) gk4Var.v();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                u85 u85Var4 = (u85) obj4;
                try {
                    try {
                        u85Var4.getClass();
                    } catch (Throwable unused8) {
                        u85Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw y7gVar;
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
                b8g b8gVar = (b8g) this.b.poll();
                notifyAll();
                if (b8gVar == null) {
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
