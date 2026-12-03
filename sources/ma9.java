// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ma9 extends o5d {
    public boolean b;
    public m5d c;
    public final ArrayList d;
    public final tb8 e;
    public final Object f;
    public Timer h;
    public zy3 n;
    public short r;
    public boolean s;

    public ma9(i5d i5dVar) {
        super("ReadingThread", i5dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = i5dVar.u;
    }

    @Override // o5d
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            j5d j5dVar = new j5d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            qk4 qk4Var = this.a.d;
            qk4Var.f(j5dVar);
            ArrayList arrayList = (ArrayList) qk4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                m75 m75Var = (m75) obj;
                try {
                    try {
                        m75Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    m75Var.getClass();
                }
            }
        }
        i5d i5dVar = this.a;
        m5d m5dVar = this.c;
        synchronized (i5dVar.g) {
            i5dVar.q = true;
            i5dVar.s = m5dVar;
            if (i5dVar.r) {
                i5dVar.d();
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
            m75 m75Var = (m75) obj;
            try {
                try {
                    m75Var.getClass();
                } catch (Throwable unused) {
                    m75Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        i5d i5dVar = this.a;
        i5dVar.getClass();
        qk4 qk4Var = i5dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = nk7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) qk4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                m75 m75Var = (m75) obj;
                try {
                    try {
                        m75Var.b((i5d) qk4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    m75Var.getClass();
                }
            }
        } catch (Throwable th) {
            i5dVar.d.f(new j5d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) qk4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                m75 m75Var2 = (m75) obj2;
                try {
                    try {
                        m75Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    m75Var2.getClass();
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
            zy3 zy3Var = this.n;
            if (zy3Var != null) {
                zy3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (j5d e) {
            i5d i5dVar = this.a;
            i5dVar.d.f(e);
            ArrayList arrayList = (ArrayList) i5dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                m75 m75Var = (m75) obj;
                try {
                    try {
                        m75Var.getClass();
                    } catch (Throwable unused) {
                        m75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            i5dVar.g(m5d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(m5d m5dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            m75 m75Var = (m75) obj;
            try {
                try {
                    m75Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                m75Var.getClass();
            }
        }
        int i3 = m5dVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            i5d i5dVar = this.a;
            ArrayList arrayList3 = (ArrayList) i5dVar.d.u();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                m75 m75Var2 = (m75) obj2;
                try {
                    try {
                        m75Var2.getClass();
                    } catch (Throwable unused3) {
                        m75Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(m5dVar);
            if (m5dVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((m5d) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    j5d j5dVar = new j5d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.f(j5dVar);
                    ArrayList arrayList4 = (ArrayList) i5dVar.d.u();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        m75 m75Var3 = (m75) obj4;
                        try {
                            try {
                                m75Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            m75Var3.getClass();
                        }
                    }
                    i5dVar.g(m5d.a(1009, j5dVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((m5d) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((m5d) arrayList2.get(0)).e == 1) {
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
                m75 m75Var4 = (m75) obj5;
                try {
                    try {
                        m75Var4.getClass();
                    } catch (Throwable unused7) {
                        m75Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (m5dVar.a) {
                byte[] bArr3 = m5dVar.g;
                if (this.e != null && m5dVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(m5dVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    w59 w59Var = this.a.b;
                    this.c = m5dVar;
                    synchronized (w59Var) {
                        int i7 = w59Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            w59Var.b = 4;
                            if (w59Var.c == 1) {
                                w59Var.c = 2;
                            }
                            this.a.g(m5dVar);
                        }
                    }
                    if (z) {
                        this.a.d.g();
                    }
                    ArrayList arrayList6 = (ArrayList) this.a.d.u();
                    int size6 = arrayList6.size();
                    int i8 = 0;
                    while (i8 < size6) {
                        Object obj6 = arrayList6.get(i8);
                        i8++;
                        m75 m75Var5 = (m75) obj6;
                        try {
                            try {
                                m75Var5.getClass();
                            } catch (Throwable unused9) {
                                m75Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    i5d i5dVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) i5dVar2.d.u();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        m75 m75Var6 = (m75) obj7;
                        try {
                            try {
                                m75Var6.getClass();
                            } catch (Throwable unused11) {
                                m75Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = m5dVar.g;
                    m5d m5dVar2 = new m5d();
                    m5dVar2.a = true;
                    m5dVar2.e = 10;
                    m5dVar2.c(bArr4);
                    i5dVar2.g(m5dVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.u();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        m75 m75Var7 = (m75) obj8;
                        try {
                            try {
                                m75Var7.getClass();
                            } catch (Throwable unused13) {
                                m75Var7.getClass();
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
                m75 m75Var8 = (m75) obj9;
                try {
                    try {
                        m75Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    m75Var8.getClass();
                }
            }
            if (m5dVar.a) {
                byte[] bArr5 = m5dVar.g;
                if (this.e != null && m5dVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(m5dVar);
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
        j5d j5dVar;
        j5d e;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    i5d i5dVar = this.a;
                    m5d m5dVar = null;
                    try {
                        m5d c = i5dVar.h.c();
                        j(c);
                        m5dVar = c;
                    } catch (j5d e2) {
                        e = e2;
                        if (e instanceof kr7) {
                            this.s = true;
                            i5dVar.getClass();
                        } else {
                            this.a.d.f(e);
                            ArrayList arrayList = (ArrayList) i5dVar.d.u();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                m75 m75Var = (m75) obj;
                                try {
                                    try {
                                        m75Var.getClass();
                                    } catch (Throwable unused) {
                                        m75Var.getClass();
                                    }
                                } catch (Throwable unused2) {
                                }
                            }
                        }
                        F = op8.F(e.a);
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
                        i5dVar.g(m5d.a(i2, e.getMessage()));
                    } catch (InterruptedIOException e3) {
                        if (!this.b) {
                            j5dVar = new j5d(24, "Interruption occurred while a frame was being read from the web socket: " + e3.getMessage(), e3);
                            e = j5dVar;
                            if (e instanceof kr7) {
                            }
                            F = op8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            i5dVar.g(m5d.a(i22, e.getMessage()));
                        }
                    } catch (IOException e4) {
                        if (!this.b || !isInterrupted()) {
                            j5dVar = new j5d(25, "An I/O error occurred while a frame was being read from the web socket: " + e4.getMessage(), e4);
                            e = j5dVar;
                            if (e instanceof kr7) {
                            }
                            F = op8.F(e.a);
                            int i222 = 1002;
                            if (F != 47) {
                            }
                            i5dVar.g(m5d.a(i222, e.getMessage()));
                        }
                    }
                    if (m5dVar != null && f(m5dVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    m5d c2 = this.a.h.c();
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
            zy3 zy3Var = this.n;
            if (zy3Var != null) {
                zy3Var.cancel();
                this.n = null;
            }
            this.n = new zy3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(m5d m5dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = m5dVar.e) == 1 || i == 2)) && m5dVar.b) {
            throw new j5d(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (m5dVar.c) {
            throw new j5d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (m5dVar.d) {
            throw new j5d(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = m5dVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new j5d(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(m5dVar.e));
            }
        }
        if (m5dVar.f) {
            throw new j5d(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = m5dVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new j5d(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new j5d(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!m5dVar.a) {
            throw new j5d(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = m5dVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new j5d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
