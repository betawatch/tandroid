// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class f1g extends pwf {
    public final LinkedList b;
    public final gf8 c;
    public boolean d;
    public nwf e;
    public boolean f;

    public f1g(jwf jwfVar) {
        super("WritingThread", jwfVar, 2);
        this.b = new LinkedList();
        this.c = jwfVar.u;
    }

    @Override // pwf
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            kwf kwfVar = new kwf(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            sm4 sm4Var = this.a.d;
            sm4Var.e(kwfVar);
            ArrayList arrayList = (ArrayList) sm4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                mb5 mb5Var = (mb5) obj;
                try {
                    try {
                        mb5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    mb5Var.getClass();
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
            kwf kwfVar = new kwf(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            sm4 sm4Var = this.a.d;
            sm4Var.e(kwfVar);
            ArrayList arrayList = (ArrayList) sm4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                mb5 mb5Var = (mb5) obj;
                try {
                    try {
                        mb5Var.getClass();
                    } catch (Throwable unused) {
                        mb5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw kwfVar;
        }
    }

    public final void c() {
        boolean z;
        jwf jwfVar = this.a;
        synchronized (jwfVar.g) {
            jwfVar.p = true;
            z = jwfVar.o;
        }
        jwfVar.a();
        if (z) {
            jwfVar.f();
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
                    } catch (kwf unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (kwf unused3) {
                return;
            }
        }
    }

    public final void d() {
        jwf jwfVar = this.a;
        nwf nwfVar = this.e;
        synchronized (jwfVar.g) {
            jwfVar.r = true;
            jwfVar.t = nwfVar;
            if (jwfVar.q) {
                jwfVar.d();
            }
        }
    }

    public final void e(nwf nwfVar) {
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = nwfVar.e;
                if (!(8 <= i && i <= 15)) {
                    this.a.getClass();
                }
            }
            int i2 = nwfVar.e;
            if (i2 == 9 || i2 == 10) {
                LinkedList linkedList = this.b;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((nwf) it.next()).e;
                    if (!(i4 == 9 || i4 == 10)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                linkedList.add(i3, nwfVar);
            } else {
                this.b.addLast(nwfVar);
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

    public final void g(nwf nwfVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        gf8 gf8Var = this.c;
        boolean z = true;
        if (gf8Var != null && (((i = nwfVar.e) == 1 || i == 2) && nwfVar.a && !nwfVar.b && (bArr = nwfVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = gf8Var.b(bArr);
            } catch (kwf unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                nwfVar.c(bArr2);
                nwfVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            mb5 mb5Var = (mb5) obj;
            try {
                try {
                    mb5Var.getClass();
                } catch (Throwable unused2) {
                    mb5Var.getClass();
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
                mb5 mb5Var2 = (mb5) obj2;
                try {
                    try {
                        mb5Var2.getClass();
                    } catch (Throwable unused4) {
                        mb5Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = nwfVar.e;
        if (i4 == 8) {
            this.e = nwfVar;
        }
        if (i4 == 8) {
            b99 b99Var = this.a.b;
            synchronized (b99Var) {
                int i5 = b99Var.b;
                if (i5 == 4 || i5 == 5) {
                    z = false;
                } else {
                    b99Var.b = 4;
                    if (b99Var.c == 1) {
                        b99Var.c = 3;
                    }
                }
            }
            if (z) {
                this.a.d.f();
            }
        }
        try {
            this.a.i.a(nwfVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                mb5 mb5Var3 = (mb5) obj3;
                try {
                    try {
                        mb5Var3.getClass();
                    } catch (Throwable unused6) {
                        mb5Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            kwf kwfVar = new kwf(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            sm4 sm4Var = this.a.d;
            sm4Var.e(kwfVar);
            ArrayList arrayList4 = (ArrayList) sm4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                mb5 mb5Var4 = (mb5) obj4;
                try {
                    try {
                        mb5Var4.getClass();
                    } catch (Throwable unused8) {
                        mb5Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw kwfVar;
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
                nwf nwfVar = (nwf) this.b.poll();
                notifyAll();
                if (nwfVar == null) {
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
