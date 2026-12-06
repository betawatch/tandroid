// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cc9 extends k7d {
    public boolean b;
    public i7d c;
    public final ArrayList d;
    public final id8 e;
    public final Object f;
    public Timer h;
    public ez3 n;
    public short r;
    public boolean s;

    public cc9(e7d e7dVar) {
        super("ReadingThread", e7dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = e7dVar.u;
    }

    @Override // k7d
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            f7d f7dVar = new f7d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            dl4 dl4Var = this.a.d;
            dl4Var.d(f7dVar);
            ArrayList arrayList = (ArrayList) dl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a85 a85Var = (a85) obj;
                try {
                    try {
                        a85Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    a85Var.getClass();
                }
            }
        }
        e7d e7dVar = this.a;
        i7d i7dVar = this.c;
        synchronized (e7dVar.g) {
            e7dVar.q = true;
            e7dVar.s = i7dVar;
            if (e7dVar.r) {
                e7dVar.d();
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
            a85 a85Var = (a85) obj;
            try {
                try {
                    a85Var.getClass();
                } catch (Throwable unused) {
                    a85Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        e7d e7dVar = this.a;
        e7dVar.getClass();
        dl4 dl4Var = e7dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = el7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) dl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                a85 a85Var = (a85) obj;
                try {
                    try {
                        a85Var.b((e7d) dl4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    a85Var.getClass();
                }
            }
        } catch (Throwable th) {
            e7dVar.d.d(new f7d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) dl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                a85 a85Var2 = (a85) obj2;
                try {
                    try {
                        a85Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    a85Var2.getClass();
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
            ez3 ez3Var = this.n;
            if (ez3Var != null) {
                ez3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (f7d e) {
            e7d e7dVar = this.a;
            e7dVar.d.d(e);
            ArrayList arrayList = (ArrayList) e7dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a85 a85Var = (a85) obj;
                try {
                    try {
                        a85Var.getClass();
                    } catch (Throwable unused) {
                        a85Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            e7dVar.g(i7d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(i7d i7dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            a85 a85Var = (a85) obj;
            try {
                try {
                    a85Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                a85Var.getClass();
            }
        }
        int i3 = i7dVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            e7d e7dVar = this.a;
            ArrayList arrayList3 = (ArrayList) e7dVar.d.u();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                a85 a85Var2 = (a85) obj2;
                try {
                    try {
                        a85Var2.getClass();
                    } catch (Throwable unused3) {
                        a85Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(i7dVar);
            if (i7dVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((i7d) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    f7d f7dVar = new f7d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.d(f7dVar);
                    ArrayList arrayList4 = (ArrayList) e7dVar.d.u();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        a85 a85Var3 = (a85) obj4;
                        try {
                            try {
                                a85Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            a85Var3.getClass();
                        }
                    }
                    e7dVar.g(i7d.a(1009, f7dVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((i7d) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((i7d) arrayList2.get(0)).e == 1) {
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
                a85 a85Var4 = (a85) obj5;
                try {
                    try {
                        a85Var4.getClass();
                    } catch (Throwable unused7) {
                        a85Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (i7dVar.a) {
                byte[] bArr3 = i7dVar.g;
                if (this.e != null && i7dVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(i7dVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    n79 n79Var = this.a.b;
                    this.c = i7dVar;
                    synchronized (n79Var) {
                        int i7 = n79Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            n79Var.b = 4;
                            if (n79Var.c == 1) {
                                n79Var.c = 2;
                            }
                            this.a.g(i7dVar);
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
                        a85 a85Var5 = (a85) obj6;
                        try {
                            try {
                                a85Var5.getClass();
                            } catch (Throwable unused9) {
                                a85Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    e7d e7dVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) e7dVar2.d.u();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        a85 a85Var6 = (a85) obj7;
                        try {
                            try {
                                a85Var6.getClass();
                            } catch (Throwable unused11) {
                                a85Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = i7dVar.g;
                    i7d i7dVar2 = new i7d();
                    i7dVar2.a = true;
                    i7dVar2.e = 10;
                    i7dVar2.c(bArr4);
                    e7dVar2.g(i7dVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.u();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        a85 a85Var7 = (a85) obj8;
                        try {
                            try {
                                a85Var7.getClass();
                            } catch (Throwable unused13) {
                                a85Var7.getClass();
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
                a85 a85Var8 = (a85) obj9;
                try {
                    try {
                        a85Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    a85Var8.getClass();
                }
            }
            if (i7dVar.a) {
                byte[] bArr5 = i7dVar.g;
                if (this.e != null && i7dVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(i7dVar);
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
        f7d f7dVar;
        f7d e;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    e7d e7dVar = this.a;
                    i7d i7dVar = null;
                    try {
                        i7d c = e7dVar.h.c();
                        j(c);
                        i7dVar = c;
                    } catch (f7d e2) {
                        e = e2;
                        if (e instanceof et7) {
                            this.s = true;
                            e7dVar.getClass();
                        } else {
                            this.a.d.d(e);
                            ArrayList arrayList = (ArrayList) e7dVar.d.u();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                a85 a85Var = (a85) obj;
                                try {
                                    try {
                                        a85Var.getClass();
                                    } catch (Throwable unused) {
                                        a85Var.getClass();
                                    }
                                } catch (Throwable unused2) {
                                }
                            }
                        }
                        F = er8.F(e.a);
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
                        e7dVar.g(i7d.a(i2, e.getMessage()));
                    } catch (InterruptedIOException e3) {
                        if (!this.b) {
                            f7dVar = new f7d(24, "Interruption occurred while a frame was being read from the web socket: " + e3.getMessage(), e3);
                            e = f7dVar;
                            if (e instanceof et7) {
                            }
                            F = er8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            e7dVar.g(i7d.a(i22, e.getMessage()));
                        }
                    } catch (IOException e4) {
                        if (!this.b || !isInterrupted()) {
                            f7dVar = new f7d(25, "An I/O error occurred while a frame was being read from the web socket: " + e4.getMessage(), e4);
                            e = f7dVar;
                            if (e instanceof et7) {
                            }
                            F = er8.F(e.a);
                            int i222 = 1002;
                            if (F != 47) {
                            }
                            e7dVar.g(i7d.a(i222, e.getMessage()));
                        }
                    }
                    if (i7dVar != null && f(i7dVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    i7d c2 = this.a.h.c();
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
            ez3 ez3Var = this.n;
            if (ez3Var != null) {
                ez3Var.cancel();
                this.n = null;
            }
            this.n = new ez3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(i7d i7dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = i7dVar.e) == 1 || i == 2)) && i7dVar.b) {
            throw new f7d(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (i7dVar.c) {
            throw new f7d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (i7dVar.d) {
            throw new f7d(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = i7dVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new f7d(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(i7dVar.e));
            }
        }
        if (i7dVar.f) {
            throw new f7d(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = i7dVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new f7d(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new f7d(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!i7dVar.a) {
            throw new f7d(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = i7dVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new f7d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
