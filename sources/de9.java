// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class de9 extends z9d {
    public boolean b;
    public x9d c;
    public final ArrayList d;
    public final jf8 e;
    public final Object f;
    public Timer h;
    public wz3 n;
    public short r;
    public boolean s;

    public de9(t9d t9dVar) {
        super("ReadingThread", t9dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = t9dVar.u;
    }

    @Override // z9d
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            u9d u9dVar = new u9d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            vl4 vl4Var = this.a.d;
            vl4Var.d(u9dVar);
            ArrayList arrayList = (ArrayList) vl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                x95 x95Var = (x95) obj;
                try {
                    try {
                        x95Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    x95Var.getClass();
                }
            }
        }
        t9d t9dVar = this.a;
        x9d x9dVar = this.c;
        synchronized (t9dVar.g) {
            t9dVar.q = true;
            t9dVar.s = x9dVar;
            if (t9dVar.r) {
                t9dVar.d();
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
            x95 x95Var = (x95) obj;
            try {
                try {
                    x95Var.getClass();
                } catch (Throwable unused) {
                    x95Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        t9d t9dVar = this.a;
        t9dVar.getClass();
        vl4 vl4Var = t9dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = xm7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) vl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                x95 x95Var = (x95) obj;
                try {
                    try {
                        x95Var.b((t9d) vl4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    x95Var.getClass();
                }
            }
        } catch (Throwable th) {
            t9dVar.d.d(new u9d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) vl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                x95 x95Var2 = (x95) obj2;
                try {
                    try {
                        x95Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    x95Var2.getClass();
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
            wz3 wz3Var = this.n;
            if (wz3Var != null) {
                wz3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (u9d e) {
            t9d t9dVar = this.a;
            t9dVar.d.d(e);
            ArrayList arrayList = (ArrayList) t9dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                x95 x95Var = (x95) obj;
                try {
                    try {
                        x95Var.getClass();
                    } catch (Throwable unused) {
                        x95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            t9dVar.g(x9d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(x9d x9dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            x95 x95Var = (x95) obj;
            try {
                try {
                    x95Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                x95Var.getClass();
            }
        }
        int i3 = x9dVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            t9d t9dVar = this.a;
            ArrayList arrayList3 = (ArrayList) t9dVar.d.u();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                x95 x95Var2 = (x95) obj2;
                try {
                    try {
                        x95Var2.getClass();
                    } catch (Throwable unused3) {
                        x95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(x9dVar);
            if (x9dVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((x9d) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    u9d u9dVar = new u9d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.d(u9dVar);
                    ArrayList arrayList4 = (ArrayList) t9dVar.d.u();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        x95 x95Var3 = (x95) obj4;
                        try {
                            try {
                                x95Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            x95Var3.getClass();
                        }
                    }
                    t9dVar.g(x9d.a(1009, u9dVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((x9d) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((x9d) arrayList2.get(0)).e == 1) {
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
                x95 x95Var4 = (x95) obj5;
                try {
                    try {
                        x95Var4.getClass();
                    } catch (Throwable unused7) {
                        x95Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (x9dVar.a) {
                byte[] bArr3 = x9dVar.g;
                if (this.e != null && x9dVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(x9dVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    o99 o99Var = this.a.b;
                    this.c = x9dVar;
                    synchronized (o99Var) {
                        int i7 = o99Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            o99Var.b = 4;
                            if (o99Var.c == 1) {
                                o99Var.c = 2;
                            }
                            this.a.g(x9dVar);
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
                        x95 x95Var5 = (x95) obj6;
                        try {
                            try {
                                x95Var5.getClass();
                            } catch (Throwable unused9) {
                                x95Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    t9d t9dVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) t9dVar2.d.u();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        x95 x95Var6 = (x95) obj7;
                        try {
                            try {
                                x95Var6.getClass();
                            } catch (Throwable unused11) {
                                x95Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = x9dVar.g;
                    x9d x9dVar2 = new x9d();
                    x9dVar2.a = true;
                    x9dVar2.e = 10;
                    x9dVar2.c(bArr4);
                    t9dVar2.g(x9dVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.u();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        x95 x95Var7 = (x95) obj8;
                        try {
                            try {
                                x95Var7.getClass();
                            } catch (Throwable unused13) {
                                x95Var7.getClass();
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
                x95 x95Var8 = (x95) obj9;
                try {
                    try {
                        x95Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    x95Var8.getClass();
                }
            }
            if (x9dVar.a) {
                byte[] bArr5 = x9dVar.g;
                if (this.e != null && x9dVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(x9dVar);
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        u9d u9dVar;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    t9d t9dVar = this.a;
                    x9d x9dVar = null;
                    try {
                        x9d c = t9dVar.h.c();
                        j(c);
                        x9dVar = c;
                    } catch (InterruptedIOException e) {
                        if (!this.b) {
                            u9dVar = new u9d(24, "Interruption occurred while a frame was being read from the web socket: " + e.getMessage(), e);
                            e = u9dVar;
                            if (e instanceof wu7) {
                                this.s = true;
                                t9dVar.getClass();
                            } else {
                                this.a.d.d(e);
                                ArrayList arrayList = (ArrayList) t9dVar.d.u();
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    x95 x95Var = (x95) obj;
                                    try {
                                        try {
                                            x95Var.getClass();
                                        } catch (Throwable unused) {
                                            x95Var.getClass();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            F = ct8.F(e.a);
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
                            t9dVar.g(x9d.a(i2, e.getMessage()));
                        }
                    } catch (IOException e2) {
                        if (!this.b || !isInterrupted()) {
                            u9dVar = new u9d(25, "An I/O error occurred while a frame was being read from the web socket: " + e2.getMessage(), e2);
                            e = u9dVar;
                            if (e instanceof wu7) {
                            }
                            F = ct8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            t9dVar.g(x9d.a(i22, e.getMessage()));
                        }
                    } catch (u9d e3) {
                        e = e3;
                        if (e instanceof wu7) {
                        }
                        F = ct8.F(e.a);
                        int i222 = 1002;
                        if (F != 47) {
                        }
                        t9dVar.g(x9d.a(i222, e.getMessage()));
                    }
                    if (x9dVar != null && f(x9dVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    x9d c2 = this.a.h.c();
                    if (c2.e == 8) {
                        this.c = c2;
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
            wz3 wz3Var = this.n;
            if (wz3Var != null) {
                wz3Var.cancel();
                this.n = null;
            }
            this.n = new wz3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(x9d x9dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = x9dVar.e) == 1 || i == 2)) && x9dVar.b) {
            throw new u9d(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (x9dVar.c) {
            throw new u9d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (x9dVar.d) {
            throw new u9d(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = x9dVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new u9d(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(x9dVar.e));
            }
        }
        if (x9dVar.f) {
            throw new u9d(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = x9dVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new u9d(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new u9d(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!x9dVar.a) {
            throw new u9d(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = x9dVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new u9d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
