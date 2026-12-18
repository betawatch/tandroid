// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bl9 extends kkd {
    public boolean b;
    public ikd c;
    public final ArrayList d;
    public final cm8 e;
    public final Object f;
    public Timer h;
    public r24 n;
    public short r;
    public boolean s;

    public bl9(ekd ekdVar) {
        super("ReadingThread", ekdVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = ekdVar.u;
    }

    @Override // kkd
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            fkd fkdVar = new fkd(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            pp4 pp4Var = this.a.d;
            pp4Var.d(fkdVar);
            ArrayList arrayList = (ArrayList) pp4Var.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oe5 oe5Var = (oe5) obj;
                try {
                    try {
                        oe5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    oe5Var.getClass();
                }
            }
        }
        ekd ekdVar = this.a;
        ikd ikdVar = this.c;
        synchronized (ekdVar.g) {
            ekdVar.q = true;
            ekdVar.s = ikdVar;
            if (ekdVar.r) {
                ekdVar.d();
            }
        }
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.a.d.r();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oe5 oe5Var = (oe5) obj;
            try {
                try {
                    oe5Var.getClass();
                } catch (Throwable unused) {
                    oe5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        ekd ekdVar = this.a;
        ekdVar.getClass();
        pp4 pp4Var = ekdVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = rs7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) pp4Var.r();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                oe5 oe5Var = (oe5) obj;
                try {
                    try {
                        oe5Var.b((ekd) pp4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    oe5Var.getClass();
                }
            }
        } catch (Throwable th) {
            ekdVar.d.d(new fkd(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) pp4Var.r();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                oe5 oe5Var2 = (oe5) obj2;
                try {
                    try {
                        oe5Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    oe5Var2.getClass();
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
            r24 r24Var = this.n;
            if (r24Var != null) {
                r24Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (fkd e) {
            ekd ekdVar = this.a;
            ekdVar.d.d(e);
            ArrayList arrayList = (ArrayList) ekdVar.d.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oe5 oe5Var = (oe5) obj;
                try {
                    try {
                        oe5Var.getClass();
                    } catch (Throwable unused) {
                        oe5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            ekdVar.g(ikd.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(ikd ikdVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.r();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            oe5 oe5Var = (oe5) obj;
            try {
                try {
                    oe5Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                oe5Var.getClass();
            }
        }
        int i3 = ikdVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            ekd ekdVar = this.a;
            ArrayList arrayList3 = (ArrayList) ekdVar.d.r();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                oe5 oe5Var2 = (oe5) obj2;
                try {
                    try {
                        oe5Var2.getClass();
                    } catch (Throwable unused3) {
                        oe5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(ikdVar);
            if (ikdVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((ikd) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    fkd fkdVar = new fkd(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.d(fkdVar);
                    ArrayList arrayList4 = (ArrayList) ekdVar.d.r();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        oe5 oe5Var3 = (oe5) obj4;
                        try {
                            try {
                                oe5Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            oe5Var3.getClass();
                        }
                    }
                    ekdVar.g(ikd.a(1009, fkdVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((ikd) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((ikd) arrayList2.get(0)).e == 1) {
                    c(e2);
                } else {
                    b();
                }
                arrayList2.clear();
            }
            return true;
        }
        if (i3 == 1) {
            ArrayList arrayList5 = (ArrayList) this.a.d.r();
            int size5 = arrayList5.size();
            while (i < size5) {
                Object obj5 = arrayList5.get(i);
                i++;
                oe5 oe5Var4 = (oe5) obj5;
                try {
                    try {
                        oe5Var4.getClass();
                    } catch (Throwable unused7) {
                        oe5Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (ikdVar.a) {
                byte[] bArr3 = ikdVar.g;
                if (this.e != null && ikdVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(ikdVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    mg9 mg9Var = this.a.b;
                    this.c = ikdVar;
                    synchronized (mg9Var) {
                        int i7 = mg9Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            mg9Var.b = 4;
                            if (mg9Var.c == 1) {
                                mg9Var.c = 2;
                            }
                            this.a.g(ikdVar);
                        }
                    }
                    if (z) {
                        this.a.d.e();
                    }
                    ArrayList arrayList6 = (ArrayList) this.a.d.r();
                    int size6 = arrayList6.size();
                    int i8 = 0;
                    while (i8 < size6) {
                        Object obj6 = arrayList6.get(i8);
                        i8++;
                        oe5 oe5Var5 = (oe5) obj6;
                        try {
                            try {
                                oe5Var5.getClass();
                            } catch (Throwable unused9) {
                                oe5Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    ekd ekdVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) ekdVar2.d.r();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        oe5 oe5Var6 = (oe5) obj7;
                        try {
                            try {
                                oe5Var6.getClass();
                            } catch (Throwable unused11) {
                                oe5Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = ikdVar.g;
                    ikd ikdVar2 = new ikd();
                    ikdVar2.a = true;
                    ikdVar2.e = 10;
                    ikdVar2.c(bArr4);
                    ekdVar2.g(ikdVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.r();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        oe5 oe5Var7 = (oe5) obj8;
                        try {
                            try {
                                oe5Var7.getClass();
                            } catch (Throwable unused13) {
                                oe5Var7.getClass();
                            }
                        } catch (Throwable unused14) {
                        }
                    }
                default:
                    return true;
            }
        } else {
            ArrayList arrayList9 = (ArrayList) this.a.d.r();
            int size9 = arrayList9.size();
            while (i < size9) {
                Object obj9 = arrayList9.get(i);
                i++;
                oe5 oe5Var8 = (oe5) obj9;
                try {
                    try {
                        oe5Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    oe5Var8.getClass();
                }
            }
            if (ikdVar.a) {
                byte[] bArr5 = ikdVar.g;
                if (this.e != null && ikdVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(ikdVar);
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
        fkd fkdVar;
        fkd e;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    ekd ekdVar = this.a;
                    ikd ikdVar = null;
                    try {
                        ikd c = ekdVar.h.c();
                        j(c);
                        ikdVar = c;
                    } catch (fkd e2) {
                        e = e2;
                        if (e instanceof z08) {
                            this.s = true;
                            ekdVar.getClass();
                        } else {
                            this.a.d.d(e);
                            ArrayList arrayList = (ArrayList) ekdVar.d.r();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                oe5 oe5Var = (oe5) obj;
                                try {
                                    try {
                                        oe5Var.getClass();
                                    } catch (Throwable unused) {
                                        oe5Var.getClass();
                                    }
                                } catch (Throwable unused2) {
                                }
                            }
                        }
                        F = wz8.F(e.a);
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
                        ekdVar.g(ikd.a(i2, e.getMessage()));
                    } catch (InterruptedIOException e3) {
                        if (!this.b) {
                            fkdVar = new fkd(24, "Interruption occurred while a frame was being read from the web socket: " + e3.getMessage(), e3);
                            e = fkdVar;
                            if (e instanceof z08) {
                            }
                            F = wz8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            ekdVar.g(ikd.a(i22, e.getMessage()));
                        }
                    } catch (IOException e4) {
                        if (!this.b || !isInterrupted()) {
                            fkdVar = new fkd(25, "An I/O error occurred while a frame was being read from the web socket: " + e4.getMessage(), e4);
                            e = fkdVar;
                            if (e instanceof z08) {
                            }
                            F = wz8.F(e.a);
                            int i222 = 1002;
                            if (F != 47) {
                            }
                            ekdVar.g(ikd.a(i222, e.getMessage()));
                        }
                    }
                    if (ikdVar != null && f(ikdVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    ikd c2 = this.a.h.c();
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
            r24 r24Var = this.n;
            if (r24Var != null) {
                r24Var.cancel();
                this.n = null;
            }
            this.n = new r24(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(ikd ikdVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = ikdVar.e) == 1 || i == 2)) && ikdVar.b) {
            throw new fkd(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (ikdVar.c) {
            throw new fkd(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (ikdVar.d) {
            throw new fkd(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = ikdVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new fkd(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(ikdVar.e));
            }
        }
        if (ikdVar.f) {
            throw new fkd(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = ikdVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new fkd(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new fkd(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!ikdVar.a) {
            throw new fkd(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = ikdVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new fkd(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
