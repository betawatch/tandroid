// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qrd extends zmd {
    public final LinkedList b;
    public final on8 c;
    public boolean d;
    public xmd e;
    public boolean f;

    public qrd(tmd tmdVar) {
        super("WritingThread", tmdVar, 2);
        this.b = new LinkedList();
        this.c = tmdVar.u;
    }

    @Override // zmd
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            umd umdVar = new umd(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            vq4 vq4Var = this.a.d;
            vq4Var.d(umdVar);
            ArrayList arrayList = (ArrayList) vq4Var.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yf5 yf5Var = (yf5) obj;
                try {
                    try {
                        yf5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    yf5Var.getClass();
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
            umd umdVar = new umd(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            vq4 vq4Var = this.a.d;
            vq4Var.d(umdVar);
            ArrayList arrayList = (ArrayList) vq4Var.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yf5 yf5Var = (yf5) obj;
                try {
                    try {
                        yf5Var.getClass();
                    } catch (Throwable unused) {
                        yf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw umdVar;
        }
    }

    public final void c() {
        boolean z;
        tmd tmdVar = this.a;
        synchronized (tmdVar.g) {
            tmdVar.p = true;
            z = tmdVar.o;
        }
        tmdVar.a();
        if (z) {
            tmdVar.f();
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
                    } catch (umd unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (umd unused3) {
                return;
            }
        }
    }

    public final void d() {
        tmd tmdVar = this.a;
        xmd xmdVar = this.e;
        synchronized (tmdVar.g) {
            tmdVar.r = true;
            tmdVar.t = xmdVar;
            if (tmdVar.q) {
                tmdVar.d();
            }
        }
    }

    public final void e(xmd xmdVar) {
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = xmdVar.e;
                if (!(8 <= i && i <= 15)) {
                    this.a.getClass();
                }
            }
            int i2 = xmdVar.e;
            if (i2 == 9 || i2 == 10) {
                LinkedList linkedList = this.b;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((xmd) it.next()).e;
                    if (!(i4 == 9 || i4 == 10)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                linkedList.add(i3, xmdVar);
            } else {
                this.b.addLast(xmdVar);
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

    public final void g(xmd xmdVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        on8 on8Var = this.c;
        boolean z = true;
        if (on8Var != null && (((i = xmdVar.e) == 1 || i == 2) && xmdVar.a && !xmdVar.b && (bArr = xmdVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = on8Var.b(bArr);
            } catch (umd unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                xmdVar.c(bArr2);
                xmdVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.r();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            yf5 yf5Var = (yf5) obj;
            try {
                try {
                    yf5Var.getClass();
                } catch (Throwable unused2) {
                    yf5Var.getClass();
                }
            } catch (Throwable unused3) {
            }
        }
        if (this.e != null) {
            ArrayList arrayList2 = (ArrayList) this.a.d.r();
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                yf5 yf5Var2 = (yf5) obj2;
                try {
                    try {
                        yf5Var2.getClass();
                    } catch (Throwable unused4) {
                        yf5Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = xmdVar.e;
        if (i4 == 8) {
            this.e = xmdVar;
        }
        if (i4 == 8) {
            gi9 gi9Var = this.a.b;
            synchronized (gi9Var) {
                int i5 = gi9Var.b;
                if (i5 == 4 || i5 == 5) {
                    z = false;
                } else {
                    gi9Var.b = 4;
                    if (gi9Var.c == 1) {
                        gi9Var.c = 3;
                    }
                }
            }
            if (z) {
                this.a.d.e();
            }
        }
        try {
            this.a.i.a(xmdVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.r();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                yf5 yf5Var3 = (yf5) obj3;
                try {
                    try {
                        yf5Var3.getClass();
                    } catch (Throwable unused6) {
                        yf5Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            umd umdVar = new umd(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            vq4 vq4Var = this.a.d;
            vq4Var.d(umdVar);
            ArrayList arrayList4 = (ArrayList) vq4Var.r();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                yf5 yf5Var4 = (yf5) obj4;
                try {
                    try {
                        yf5Var4.getClass();
                    } catch (Throwable unused8) {
                        yf5Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw umdVar;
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
                xmd xmdVar = (xmd) this.b.poll();
                notifyAll();
                if (xmdVar == null) {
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
