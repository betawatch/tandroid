// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mcg extends x7g {
    public final LinkedList b;
    public final k98 c;
    public boolean d;
    public v7g e;
    public boolean f;

    public mcg(r7g r7gVar) {
        super("WritingThread", r7gVar, 2);
        this.b = new LinkedList();
        this.c = r7gVar.u;
    }

    @Override // x7g
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            s7g s7gVar = new s7g(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            mi4 mi4Var = this.a.d;
            mi4Var.i(s7gVar);
            ArrayList arrayList = (ArrayList) mi4Var.I();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y65 y65Var = (y65) obj;
                try {
                    try {
                        y65Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    y65Var.getClass();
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
            s7g s7gVar = new s7g(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            mi4 mi4Var = this.a.d;
            mi4Var.i(s7gVar);
            ArrayList arrayList = (ArrayList) mi4Var.I();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y65 y65Var = (y65) obj;
                try {
                    try {
                        y65Var.getClass();
                    } catch (Throwable unused) {
                        y65Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw s7gVar;
        }
    }

    public final void c() {
        boolean z;
        r7g r7gVar = this.a;
        synchronized (r7gVar.g) {
            r7gVar.p = true;
            z = r7gVar.o;
        }
        r7gVar.a();
        if (z) {
            r7gVar.f();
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
                    } catch (s7g unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (s7g unused3) {
                return;
            }
        }
    }

    public final void d() {
        r7g r7gVar = this.a;
        v7g v7gVar = this.e;
        synchronized (r7gVar.g) {
            r7gVar.r = true;
            r7gVar.t = v7gVar;
            if (r7gVar.q) {
                r7gVar.d();
            }
        }
    }

    public final void e(v7g v7gVar) {
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = v7gVar.e;
                if (!(8 <= i && i <= 15)) {
                    this.a.getClass();
                }
            }
            int i2 = v7gVar.e;
            if (i2 == 9 || i2 == 10) {
                LinkedList linkedList = this.b;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((v7g) it.next()).e;
                    if (!(i4 == 9 || i4 == 10)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                linkedList.add(i3, v7gVar);
            } else {
                this.b.addLast(v7gVar);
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

    public final void g(v7g v7gVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        k98 k98Var = this.c;
        boolean z = true;
        if (k98Var != null && (((i = v7gVar.e) == 1 || i == 2) && v7gVar.a && !v7gVar.b && (bArr = v7gVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = k98Var.b(bArr);
            } catch (s7g unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                v7gVar.c(bArr2);
                v7gVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.I();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            y65 y65Var = (y65) obj;
            try {
                try {
                    y65Var.getClass();
                } catch (Throwable unused2) {
                    y65Var.getClass();
                }
            } catch (Throwable unused3) {
            }
        }
        if (this.e != null) {
            ArrayList arrayList2 = (ArrayList) this.a.d.I();
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                y65 y65Var2 = (y65) obj2;
                try {
                    try {
                        y65Var2.getClass();
                    } catch (Throwable unused4) {
                        y65Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = v7gVar.e;
        if (i4 == 8) {
            this.e = v7gVar;
        }
        if (i4 == 8) {
            a29 a29Var = this.a.b;
            synchronized (a29Var) {
                int i5 = a29Var.b;
                if (i5 == 4 || i5 == 5) {
                    z = false;
                } else {
                    a29Var.b = 4;
                    if (a29Var.c == 1) {
                        a29Var.c = 3;
                    }
                }
            }
            if (z) {
                this.a.d.j();
            }
        }
        try {
            this.a.i.a(v7gVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.I();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                y65 y65Var3 = (y65) obj3;
                try {
                    try {
                        y65Var3.getClass();
                    } catch (Throwable unused6) {
                        y65Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            s7g s7gVar = new s7g(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            mi4 mi4Var = this.a.d;
            mi4Var.i(s7gVar);
            ArrayList arrayList4 = (ArrayList) mi4Var.I();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                y65 y65Var4 = (y65) obj4;
                try {
                    try {
                        y65Var4.getClass();
                    } catch (Throwable unused8) {
                        y65Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw s7gVar;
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
                v7g v7gVar = (v7g) this.b.poll();
                notifyAll();
                if (v7gVar == null) {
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
