// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class k79 extends u1d {
    public boolean b;
    public s1d c;
    public final ArrayList d;
    public final r88 e;
    public final Object f;
    public Timer h;
    public ex3 n;
    public short r;
    public boolean s;

    public k79(o1d o1dVar) {
        super("ReadingThread", o1dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = o1dVar.u;
    }

    @Override // u1d
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            p1d p1dVar = new p1d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            si4 si4Var = this.a.d;
            si4Var.d(p1dVar);
            ArrayList arrayList = (ArrayList) si4Var.s();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p45 p45Var = (p45) obj;
                try {
                    try {
                        p45Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    p45Var.getClass();
                }
            }
        }
        o1d o1dVar = this.a;
        s1d s1dVar = this.c;
        synchronized (o1dVar.g) {
            o1dVar.q = true;
            o1dVar.s = s1dVar;
            if (o1dVar.r) {
                o1dVar.d();
            }
        }
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.a.d.s();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p45 p45Var = (p45) obj;
            try {
                try {
                    p45Var.getClass();
                } catch (Throwable unused) {
                    p45Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        o1d o1dVar = this.a;
        o1dVar.getClass();
        si4 si4Var = o1dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = ph7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) si4Var.s();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                p45 p45Var = (p45) obj;
                try {
                    try {
                        p45Var.b((o1d) si4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    p45Var.getClass();
                }
            }
        } catch (Throwable th) {
            o1dVar.d.d(new p1d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) si4Var.s();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                p45 p45Var2 = (p45) obj2;
                try {
                    try {
                        p45Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    p45Var2.getClass();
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
            ex3 ex3Var = this.n;
            if (ex3Var != null) {
                ex3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (p1d e) {
            o1d o1dVar = this.a;
            o1dVar.d.d(e);
            ArrayList arrayList = (ArrayList) o1dVar.d.s();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p45 p45Var = (p45) obj;
                try {
                    try {
                        p45Var.getClass();
                    } catch (Throwable unused) {
                        p45Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            o1dVar.g(s1d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(s1d s1dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.s();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            p45 p45Var = (p45) obj;
            try {
                try {
                    p45Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                p45Var.getClass();
            }
        }
        int i3 = s1dVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            o1d o1dVar = this.a;
            ArrayList arrayList3 = (ArrayList) o1dVar.d.s();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                p45 p45Var2 = (p45) obj2;
                try {
                    try {
                        p45Var2.getClass();
                    } catch (Throwable unused3) {
                        p45Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(s1dVar);
            if (s1dVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((s1d) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    p1d p1dVar = new p1d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.d(p1dVar);
                    ArrayList arrayList4 = (ArrayList) o1dVar.d.s();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        p45 p45Var3 = (p45) obj4;
                        try {
                            try {
                                p45Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            p45Var3.getClass();
                        }
                    }
                    o1dVar.g(s1d.a(1009, p1dVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((s1d) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((s1d) arrayList2.get(0)).e == 1) {
                    c(e2);
                } else {
                    b();
                }
                arrayList2.clear();
            }
            return true;
        }
        if (i3 == 1) {
            ArrayList arrayList5 = (ArrayList) this.a.d.s();
            int size5 = arrayList5.size();
            while (i < size5) {
                Object obj5 = arrayList5.get(i);
                i++;
                p45 p45Var4 = (p45) obj5;
                try {
                    try {
                        p45Var4.getClass();
                    } catch (Throwable unused7) {
                        p45Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (s1dVar.a) {
                byte[] bArr3 = s1dVar.g;
                if (this.e != null && s1dVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(s1dVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    u29 u29Var = this.a.b;
                    this.c = s1dVar;
                    synchronized (u29Var) {
                        int i7 = u29Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            u29Var.b = 4;
                            if (u29Var.c == 1) {
                                u29Var.c = 2;
                            }
                            this.a.g(s1dVar);
                        }
                    }
                    if (z) {
                        this.a.d.e();
                    }
                    ArrayList arrayList6 = (ArrayList) this.a.d.s();
                    int size6 = arrayList6.size();
                    int i8 = 0;
                    while (i8 < size6) {
                        Object obj6 = arrayList6.get(i8);
                        i8++;
                        p45 p45Var5 = (p45) obj6;
                        try {
                            try {
                                p45Var5.getClass();
                            } catch (Throwable unused9) {
                                p45Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    o1d o1dVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) o1dVar2.d.s();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        p45 p45Var6 = (p45) obj7;
                        try {
                            try {
                                p45Var6.getClass();
                            } catch (Throwable unused11) {
                                p45Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = s1dVar.g;
                    s1d s1dVar2 = new s1d();
                    s1dVar2.a = true;
                    s1dVar2.e = 10;
                    s1dVar2.c(bArr4);
                    o1dVar2.g(s1dVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.s();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        p45 p45Var7 = (p45) obj8;
                        try {
                            try {
                                p45Var7.getClass();
                            } catch (Throwable unused13) {
                                p45Var7.getClass();
                            }
                        } catch (Throwable unused14) {
                        }
                    }
                default:
                    return true;
            }
        } else {
            ArrayList arrayList9 = (ArrayList) this.a.d.s();
            int size9 = arrayList9.size();
            while (i < size9) {
                Object obj9 = arrayList9.get(i);
                i++;
                p45 p45Var8 = (p45) obj9;
                try {
                    try {
                        p45Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    p45Var8.getClass();
                }
            }
            if (s1dVar.a) {
                byte[] bArr5 = s1dVar.g;
                if (this.e != null && s1dVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(s1dVar);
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
        p1d p1dVar;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    o1d o1dVar = this.a;
                    s1d s1dVar = null;
                    try {
                        s1d c = o1dVar.h.c();
                        j(c);
                        s1dVar = c;
                    } catch (InterruptedIOException e) {
                        if (!this.b) {
                            p1dVar = new p1d(24, "Interruption occurred while a frame was being read from the web socket: " + e.getMessage(), e);
                            e = p1dVar;
                            if (e instanceof ko7) {
                                this.s = true;
                                o1dVar.getClass();
                            } else {
                                this.a.d.d(e);
                                ArrayList arrayList = (ArrayList) o1dVar.d.s();
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    p45 p45Var = (p45) obj;
                                    try {
                                        try {
                                            p45Var.getClass();
                                        } catch (Throwable unused) {
                                            p45Var.getClass();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            F = km8.F(e.a);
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
                            o1dVar.g(s1d.a(i2, e.getMessage()));
                        }
                    } catch (IOException e2) {
                        if (!this.b || !isInterrupted()) {
                            p1dVar = new p1d(25, "An I/O error occurred while a frame was being read from the web socket: " + e2.getMessage(), e2);
                            e = p1dVar;
                            if (e instanceof ko7) {
                            }
                            F = km8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            o1dVar.g(s1d.a(i22, e.getMessage()));
                        }
                    } catch (p1d e3) {
                        e = e3;
                        if (e instanceof ko7) {
                        }
                        F = km8.F(e.a);
                        int i222 = 1002;
                        if (F != 47) {
                        }
                        o1dVar.g(s1d.a(i222, e.getMessage()));
                    }
                    if (s1dVar != null && f(s1dVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    s1d c2 = this.a.h.c();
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
            ex3 ex3Var = this.n;
            if (ex3Var != null) {
                ex3Var.cancel();
                this.n = null;
            }
            this.n = new ex3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(s1d s1dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = s1dVar.e) == 1 || i == 2)) && s1dVar.b) {
            throw new p1d(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (s1dVar.c) {
            throw new p1d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (s1dVar.d) {
            throw new p1d(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = s1dVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new p1d(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(s1dVar.e));
            }
        }
        if (s1dVar.f) {
            throw new p1d(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = s1dVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new p1d(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new p1d(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!s1dVar.a) {
            throw new p1d(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = s1dVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new p1d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
