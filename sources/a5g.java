// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class a5g extends k0g {
    public final LinkedList b;
    public final yg8 c;
    public boolean d;
    public i0g e;
    public boolean f;

    public a5g(e0g e0gVar) {
        super("WritingThread", e0gVar, 2);
        this.b = new LinkedList();
        this.c = e0gVar.u;
    }

    @Override // k0g
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            f0g f0gVar = new f0g(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            tm4 tm4Var = this.a.d;
            tm4Var.e(f0gVar);
            ArrayList arrayList = (ArrayList) tm4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ob5 ob5Var = (ob5) obj;
                try {
                    try {
                        ob5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    ob5Var.getClass();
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
            f0g f0gVar = new f0g(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            tm4 tm4Var = this.a.d;
            tm4Var.e(f0gVar);
            ArrayList arrayList = (ArrayList) tm4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ob5 ob5Var = (ob5) obj;
                try {
                    try {
                        ob5Var.getClass();
                    } catch (Throwable unused) {
                        ob5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw f0gVar;
        }
    }

    public final void c() {
        boolean z;
        e0g e0gVar = this.a;
        synchronized (e0gVar.g) {
            e0gVar.p = true;
            z = e0gVar.o;
        }
        e0gVar.a();
        if (z) {
            e0gVar.f();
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
                    } catch (f0g unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (f0g unused3) {
                return;
            }
        }
    }

    public final void d() {
        e0g e0gVar = this.a;
        i0g i0gVar = this.e;
        synchronized (e0gVar.g) {
            e0gVar.r = true;
            e0gVar.t = i0gVar;
            if (e0gVar.q) {
                e0gVar.d();
            }
        }
    }

    public final void e(i0g i0gVar) {
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = i0gVar.e;
                if (!(8 <= i && i <= 15)) {
                    this.a.getClass();
                }
            }
            int i2 = i0gVar.e;
            if (i2 == 9 || i2 == 10) {
                LinkedList linkedList = this.b;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((i0g) it.next()).e;
                    if (!(i4 == 9 || i4 == 10)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                linkedList.add(i3, i0gVar);
            } else {
                this.b.addLast(i0gVar);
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

    public final void g(i0g i0gVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        yg8 yg8Var = this.c;
        boolean z = true;
        if (yg8Var != null && (((i = i0gVar.e) == 1 || i == 2) && i0gVar.a && !i0gVar.b && (bArr = i0gVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = yg8Var.b(bArr);
            } catch (f0g unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                i0gVar.c(bArr2);
                i0gVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ob5 ob5Var = (ob5) obj;
            try {
                try {
                    ob5Var.getClass();
                } catch (Throwable unused2) {
                    ob5Var.getClass();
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
                ob5 ob5Var2 = (ob5) obj2;
                try {
                    try {
                        ob5Var2.getClass();
                    } catch (Throwable unused4) {
                        ob5Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = i0gVar.e;
        if (i4 == 8) {
            this.e = i0gVar;
        }
        if (i4 == 8) {
            ua9 ua9Var = this.a.b;
            synchronized (ua9Var) {
                int i5 = ua9Var.b;
                if (i5 == 4 || i5 == 5) {
                    z = false;
                } else {
                    ua9Var.b = 4;
                    if (ua9Var.c == 1) {
                        ua9Var.c = 3;
                    }
                }
            }
            if (z) {
                this.a.d.f();
            }
        }
        try {
            this.a.i.a(i0gVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                ob5 ob5Var3 = (ob5) obj3;
                try {
                    try {
                        ob5Var3.getClass();
                    } catch (Throwable unused6) {
                        ob5Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            f0g f0gVar = new f0g(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            tm4 tm4Var = this.a.d;
            tm4Var.e(f0gVar);
            ArrayList arrayList4 = (ArrayList) tm4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                ob5 ob5Var4 = (ob5) obj4;
                try {
                    try {
                        ob5Var4.getClass();
                    } catch (Throwable unused8) {
                        ob5Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw f0gVar;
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
                i0g i0gVar = (i0g) this.b.poll();
                notifyAll();
                if (i0gVar == null) {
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
