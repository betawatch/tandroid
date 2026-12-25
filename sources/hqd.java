// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hqd extends rld {
    public final LinkedList b;
    public final om8 c;
    public boolean d;
    public pld e;
    public boolean f;

    public hqd(lld lldVar) {
        super("WritingThread", lldVar, 2);
        this.b = new LinkedList();
        this.c = lldVar.u;
    }

    @Override // rld
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            mld mldVar = new mld(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            tq4 tq4Var = this.a.d;
            tq4Var.d(mldVar);
            ArrayList arrayList = (ArrayList) tq4Var.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                uf5 uf5Var = (uf5) obj;
                try {
                    try {
                        uf5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    uf5Var.getClass();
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
            mld mldVar = new mld(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            tq4 tq4Var = this.a.d;
            tq4Var.d(mldVar);
            ArrayList arrayList = (ArrayList) tq4Var.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                uf5 uf5Var = (uf5) obj;
                try {
                    try {
                        uf5Var.getClass();
                    } catch (Throwable unused) {
                        uf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw mldVar;
        }
    }

    public final void c() {
        boolean z;
        lld lldVar = this.a;
        synchronized (lldVar.g) {
            lldVar.p = true;
            z = lldVar.o;
        }
        lldVar.a();
        if (z) {
            lldVar.f();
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
                    } catch (mld unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (mld unused3) {
                return;
            }
        }
    }

    public final void d() {
        lld lldVar = this.a;
        pld pldVar = this.e;
        synchronized (lldVar.g) {
            lldVar.r = true;
            lldVar.t = pldVar;
            if (lldVar.q) {
                lldVar.d();
            }
        }
    }

    public final void e(pld pldVar) {
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = pldVar.e;
                if (!(8 <= i && i <= 15)) {
                    this.a.getClass();
                }
            }
            int i2 = pldVar.e;
            if (i2 == 9 || i2 == 10) {
                LinkedList linkedList = this.b;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((pld) it.next()).e;
                    if (!(i4 == 9 || i4 == 10)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                linkedList.add(i3, pldVar);
            } else {
                this.b.addLast(pldVar);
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

    public final void g(pld pldVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        om8 om8Var = this.c;
        boolean z = true;
        if (om8Var != null && (((i = pldVar.e) == 1 || i == 2) && pldVar.a && !pldVar.b && (bArr = pldVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = om8Var.b(bArr);
            } catch (mld unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                pldVar.c(bArr2);
                pldVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.r();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            uf5 uf5Var = (uf5) obj;
            try {
                try {
                    uf5Var.getClass();
                } catch (Throwable unused2) {
                    uf5Var.getClass();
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
                uf5 uf5Var2 = (uf5) obj2;
                try {
                    try {
                        uf5Var2.getClass();
                    } catch (Throwable unused4) {
                        uf5Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = pldVar.e;
        if (i4 == 8) {
            this.e = pldVar;
        }
        if (i4 == 8) {
            gh9 gh9Var = this.a.b;
            synchronized (gh9Var) {
                int i5 = gh9Var.b;
                if (i5 == 4 || i5 == 5) {
                    z = false;
                } else {
                    gh9Var.b = 4;
                    if (gh9Var.c == 1) {
                        gh9Var.c = 3;
                    }
                }
            }
            if (z) {
                this.a.d.e();
            }
        }
        try {
            this.a.i.a(pldVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.r();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                uf5 uf5Var3 = (uf5) obj3;
                try {
                    try {
                        uf5Var3.getClass();
                    } catch (Throwable unused6) {
                        uf5Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            mld mldVar = new mld(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            tq4 tq4Var = this.a.d;
            tq4Var.d(mldVar);
            ArrayList arrayList4 = (ArrayList) tq4Var.r();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                uf5 uf5Var4 = (uf5) obj4;
                try {
                    try {
                        uf5Var4.getClass();
                    } catch (Throwable unused8) {
                        uf5Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw mldVar;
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
                pld pldVar = (pld) this.b.poll();
                notifyAll();
                if (pldVar == null) {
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
