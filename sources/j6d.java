// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class j6d extends u1d {
    public final LinkedList b;
    public final r88 c;
    public boolean d;
    public s1d e;
    public boolean f;

    public j6d(o1d o1dVar) {
        super("WritingThread", o1dVar, 2);
        this.b = new LinkedList();
        this.c = o1dVar.u;
    }

    @Override // u1d
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            p1d p1dVar = new p1d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            si4 si4Var = this.a.d;
            si4Var.d(p1dVar);
            ArrayList arrayList = (ArrayList) si4Var.s();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p45 p45Var = (p45) obj;
                try {
                    try {
                        p45Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    p45Var.getClass();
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
            p1d p1dVar = new p1d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            si4 si4Var = this.a.d;
            si4Var.d(p1dVar);
            ArrayList arrayList = (ArrayList) si4Var.s();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p45 p45Var = (p45) obj;
                try {
                    try {
                        p45Var.getClass();
                    } catch (Throwable unused) {
                        p45Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw p1dVar;
        }
    }

    public final void c() {
        boolean z;
        o1d o1dVar = this.a;
        synchronized (o1dVar.g) {
            o1dVar.p = true;
            z = o1dVar.o;
        }
        o1dVar.a();
        if (z) {
            o1dVar.f();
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
                    } catch (p1d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (p1d unused3) {
                return;
            }
        }
    }

    public final void d() {
        o1d o1dVar = this.a;
        s1d s1dVar = this.e;
        synchronized (o1dVar.g) {
            o1dVar.r = true;
            o1dVar.t = s1dVar;
            if (o1dVar.q) {
                o1dVar.d();
            }
        }
    }

    public final void e(s1d s1dVar) {
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = s1dVar.e;
                if (!(8 <= i && i <= 15)) {
                    this.a.getClass();
                }
            }
            int i2 = s1dVar.e;
            if (i2 == 9 || i2 == 10) {
                LinkedList linkedList = this.b;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((s1d) it.next()).e;
                    if (!(i4 == 9 || i4 == 10)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                linkedList.add(i3, s1dVar);
            } else {
                this.b.addLast(s1dVar);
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

    public final void g(s1d s1dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        r88 r88Var = this.c;
        boolean z = true;
        if (r88Var != null && (((i = s1dVar.e) == 1 || i == 2) && s1dVar.a && !s1dVar.b && (bArr = s1dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = r88Var.b(bArr);
            } catch (p1d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                s1dVar.c(bArr2);
                s1dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.s();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            p45 p45Var = (p45) obj;
            try {
                try {
                    p45Var.getClass();
                } catch (Throwable unused2) {
                    p45Var.getClass();
                }
            } catch (Throwable unused3) {
            }
        }
        if (this.e != null) {
            ArrayList arrayList2 = (ArrayList) this.a.d.s();
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                p45 p45Var2 = (p45) obj2;
                try {
                    try {
                        p45Var2.getClass();
                    } catch (Throwable unused4) {
                        p45Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = s1dVar.e;
        if (i4 == 8) {
            this.e = s1dVar;
        }
        if (i4 == 8) {
            u29 u29Var = this.a.b;
            synchronized (u29Var) {
                int i5 = u29Var.b;
                if (i5 == 4 || i5 == 5) {
                    z = false;
                } else {
                    u29Var.b = 4;
                    if (u29Var.c == 1) {
                        u29Var.c = 3;
                    }
                }
            }
            if (z) {
                this.a.d.e();
            }
        }
        try {
            this.a.i.a(s1dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.s();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                p45 p45Var3 = (p45) obj3;
                try {
                    try {
                        p45Var3.getClass();
                    } catch (Throwable unused6) {
                        p45Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            p1d p1dVar = new p1d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            si4 si4Var = this.a.d;
            si4Var.d(p1dVar);
            ArrayList arrayList4 = (ArrayList) si4Var.s();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                p45 p45Var4 = (p45) obj4;
                try {
                    try {
                        p45Var4.getClass();
                    } catch (Throwable unused8) {
                        p45Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw p1dVar;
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
                s1d s1dVar = (s1d) this.b.poll();
                notifyAll();
                if (s1dVar == null) {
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
