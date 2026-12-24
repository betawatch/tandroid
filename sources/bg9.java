// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class bg9 extends idd {
    public boolean b;
    public gdd c;
    public final ArrayList d;
    public final ah8 e;
    public final Object f;
    public Timer h;
    public xz3 n;
    public short r;
    public boolean s;

    public bg9(cdd cddVar) {
        super("ReadingThread", cddVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = cddVar.u;
    }

    @Override // idd
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            ddd dddVar = new ddd(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            sl4 sl4Var = this.a.d;
            sl4Var.e(dddVar);
            ArrayList arrayList = (ArrayList) sl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ha5 ha5Var = (ha5) obj;
                try {
                    try {
                        ha5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    ha5Var.getClass();
                }
            }
        }
        cdd cddVar = this.a;
        gdd gddVar = this.c;
        synchronized (cddVar.g) {
            cddVar.q = true;
            cddVar.s = gddVar;
            if (cddVar.r) {
                cddVar.d();
            }
        }
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ha5 ha5Var = (ha5) obj;
            try {
                try {
                    ha5Var.getClass();
                } catch (Throwable unused) {
                    ha5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        cdd cddVar = this.a;
        cddVar.getClass();
        sl4 sl4Var = cddVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = co7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) sl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ha5 ha5Var = (ha5) obj;
                try {
                    try {
                        ha5Var.b((cdd) sl4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    ha5Var.getClass();
                }
            }
        } catch (Throwable th) {
            cddVar.d.e(new ddd(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) sl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ha5 ha5Var2 = (ha5) obj2;
                try {
                    try {
                        ha5Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    ha5Var2.getClass();
                }
            }
        }
    }

    public final void d() {
        synchronized (this.f) {
            Timer timer = this.h;
            if (timer != null) {
                timer.cancel();
                this.h = null;
            }
            xz3 xz3Var = this.n;
            if (xz3Var != null) {
                xz3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (ddd e) {
            cdd cddVar = this.a;
            cddVar.d.e(e);
            ArrayList arrayList = (ArrayList) cddVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ha5 ha5Var = (ha5) obj;
                try {
                    try {
                        ha5Var.getClass();
                    } catch (Throwable unused) {
                        ha5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            cddVar.g(gdd.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(gdd gddVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ha5 ha5Var = (ha5) obj;
            try {
                try {
                    ha5Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                ha5Var.getClass();
            }
        }
        int i3 = gddVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            cdd cddVar = this.a;
            ArrayList arrayList3 = (ArrayList) cddVar.d.u();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                ha5 ha5Var2 = (ha5) obj2;
                try {
                    try {
                        ha5Var2.getClass();
                    } catch (Throwable unused3) {
                        ha5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(gddVar);
            if (gddVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((gdd) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    ddd dddVar = new ddd(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.e(dddVar);
                    ArrayList arrayList4 = (ArrayList) cddVar.d.u();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        ha5 ha5Var3 = (ha5) obj4;
                        try {
                            try {
                                ha5Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            ha5Var3.getClass();
                        }
                    }
                    cddVar.g(gdd.a(1009, dddVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((gdd) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((gdd) arrayList2.get(0)).e == 1) {
                    c(e2);
                } else {
                    b();
                }
                arrayList2.clear();
            }
            return true;
        }
        if (i3 == 1) {
            ArrayList arrayList5 = (ArrayList) this.a.d.u();
            int size5 = arrayList5.size();
            while (i < size5) {
                Object obj5 = arrayList5.get(i);
                i++;
                ha5 ha5Var4 = (ha5) obj5;
                try {
                    try {
                        ha5Var4.getClass();
                    } catch (Throwable unused7) {
                        ha5Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (gddVar.a) {
                byte[] bArr3 = gddVar.g;
                if (this.e != null && gddVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(gddVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    mb9 mb9Var = this.a.b;
                    this.c = gddVar;
                    synchronized (mb9Var) {
                        int i7 = mb9Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            mb9Var.b = 4;
                            if (mb9Var.c == 1) {
                                mb9Var.c = 2;
                            }
                            this.a.g(gddVar);
                        }
                    }
                    if (z) {
                        this.a.d.f();
                    }
                    ArrayList arrayList6 = (ArrayList) this.a.d.u();
                    int size6 = arrayList6.size();
                    int i8 = 0;
                    while (i8 < size6) {
                        Object obj6 = arrayList6.get(i8);
                        i8++;
                        ha5 ha5Var5 = (ha5) obj6;
                        try {
                            try {
                                ha5Var5.getClass();
                            } catch (Throwable unused9) {
                                ha5Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    cdd cddVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) cddVar2.d.u();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        ha5 ha5Var6 = (ha5) obj7;
                        try {
                            try {
                                ha5Var6.getClass();
                            } catch (Throwable unused11) {
                                ha5Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = gddVar.g;
                    gdd gddVar2 = new gdd();
                    gddVar2.a = true;
                    gddVar2.e = 10;
                    gddVar2.c(bArr4);
                    cddVar2.g(gddVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.u();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        ha5 ha5Var7 = (ha5) obj8;
                        try {
                            try {
                                ha5Var7.getClass();
                            } catch (Throwable unused13) {
                                ha5Var7.getClass();
                            }
                        } catch (Throwable unused14) {
                        }
                    }
                default:
                    return true;
            }
        } else {
            ArrayList arrayList9 = (ArrayList) this.a.d.u();
            int size9 = arrayList9.size();
            while (i < size9) {
                Object obj9 = arrayList9.get(i);
                i++;
                ha5 ha5Var8 = (ha5) obj9;
                try {
                    try {
                        ha5Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    ha5Var8.getClass();
                }
            }
            if (gddVar.a) {
                byte[] bArr5 = gddVar.g;
                if (this.e != null && gddVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(gddVar);
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        ddd dddVar;
        ddd e;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    cdd cddVar = this.a;
                    gdd gddVar = null;
                    try {
                        gdd d = cddVar.h.d();
                        j(d);
                        gddVar = d;
                    } catch (ddd e2) {
                        e = e2;
                        if (e instanceof cw7) {
                            this.s = true;
                            cddVar.getClass();
                        } else {
                            this.a.d.e(e);
                            ArrayList arrayList = (ArrayList) cddVar.d.u();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                ha5 ha5Var = (ha5) obj;
                                try {
                                    try {
                                        ha5Var.getClass();
                                    } catch (Throwable unused) {
                                        ha5Var.getClass();
                                    }
                                } catch (Throwable unused2) {
                                }
                            }
                        }
                        F = vu8.F(e.a);
                        int i2 = 1002;
                        if (F != 47) {
                            switch (F) {
                                case 19:
                                case 20:
                                    break;
                                case 21:
                                case 22:
                                    i2 = 1009;
                                    break;
                                default:
                                    switch (F) {
                                    }
                                case 23:
                                case 24:
                                    i2 = 1008;
                                    break;
                            }
                        }
                        cddVar.g(gdd.a(i2, e.getMessage()));
                    } catch (InterruptedIOException e3) {
                        if (!this.b) {
                            dddVar = new ddd(24, "Interruption occurred while a frame was being read from the web socket: " + e3.getMessage(), e3);
                            e = dddVar;
                            if (e instanceof cw7) {
                            }
                            F = vu8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            cddVar.g(gdd.a(i22, e.getMessage()));
                        }
                    } catch (IOException e4) {
                        if (!this.b || !isInterrupted()) {
                            dddVar = new ddd(25, "An I/O error occurred while a frame was being read from the web socket: " + e4.getMessage(), e4);
                            e = dddVar;
                            if (e instanceof cw7) {
                            }
                            F = vu8.F(e.a);
                            int i222 = 1002;
                            if (F != 47) {
                            }
                            cddVar.g(gdd.a(i222, e.getMessage()));
                        }
                    }
                    if (gddVar != null && f(gddVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    gdd d2 = this.a.h.d();
                    if (d2.e == 8) {
                        this.c = d2;
                    } else if (isInterrupted()) {
                    }
                } catch (Throwable unused3) {
                }
            }
        }
        d();
    }

    public final void h() {
        synchronized (this) {
            if (this.b) {
                return;
            }
            this.b = true;
            interrupt();
            this.r = (short) 10000;
            i();
        }
    }

    public final void i() {
        synchronized (this.f) {
            Timer timer = this.h;
            if (timer != null) {
                timer.cancel();
                this.h = null;
            }
            xz3 xz3Var = this.n;
            if (xz3Var != null) {
                xz3Var.cancel();
                this.n = null;
            }
            this.n = new xz3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(gdd gddVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = gddVar.e) == 1 || i == 2)) && gddVar.b) {
            throw new ddd(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (gddVar.c) {
            throw new ddd(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (gddVar.d) {
            throw new ddd(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = gddVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new ddd(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(gddVar.e));
            }
        }
        if (gddVar.f) {
            throw new ddd(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = gddVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new ddd(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new ddd(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!gddVar.a) {
            throw new ddd(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = gddVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new ddd(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
