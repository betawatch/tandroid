// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class f69 extends x7g {
    public boolean b;
    public v7g c;
    public final ArrayList d;
    public final k98 e;
    public final Object f;
    public Timer h;
    public ox3 n;
    public short r;
    public boolean s;

    public f69(r7g r7gVar) {
        super("ReadingThread", r7gVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = r7gVar.u;
    }

    @Override // x7g
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            s7g s7gVar = new s7g(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            mi4 mi4Var = this.a.d;
            mi4Var.i(s7gVar);
            ArrayList arrayList = (ArrayList) mi4Var.I();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y65 y65Var = (y65) obj;
                try {
                    try {
                        y65Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    y65Var.getClass();
                }
            }
        }
        r7g r7gVar = this.a;
        v7g v7gVar = this.c;
        synchronized (r7gVar.g) {
            r7gVar.q = true;
            r7gVar.s = v7gVar;
            if (r7gVar.r) {
                r7gVar.d();
            }
        }
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.a.d.I();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y65 y65Var = (y65) obj;
            try {
                try {
                    y65Var.getClass();
                } catch (Throwable unused) {
                    y65Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        r7g r7gVar = this.a;
        r7gVar.getClass();
        mi4 mi4Var = r7gVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = gh7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) mi4Var.I();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                y65 y65Var = (y65) obj;
                try {
                    try {
                        y65Var.b((r7g) mi4Var.c, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    y65Var.getClass();
                }
            }
        } catch (Throwable th) {
            r7gVar.d.i(new s7g(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) mi4Var.I();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                y65 y65Var2 = (y65) obj2;
                try {
                    try {
                        y65Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    y65Var2.getClass();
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
            ox3 ox3Var = this.n;
            if (ox3Var != null) {
                ox3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (s7g e) {
            r7g r7gVar = this.a;
            r7gVar.d.i(e);
            ArrayList arrayList = (ArrayList) r7gVar.d.I();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y65 y65Var = (y65) obj;
                try {
                    try {
                        y65Var.getClass();
                    } catch (Throwable unused) {
                        y65Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            r7gVar.g(v7g.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(v7g v7gVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.I();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            y65 y65Var = (y65) obj;
            try {
                try {
                    y65Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                y65Var.getClass();
            }
        }
        int i3 = v7gVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            r7g r7gVar = this.a;
            ArrayList arrayList3 = (ArrayList) r7gVar.d.I();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                y65 y65Var2 = (y65) obj2;
                try {
                    try {
                        y65Var2.getClass();
                    } catch (Throwable unused3) {
                        y65Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(v7gVar);
            if (v7gVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((v7g) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    s7g s7gVar = new s7g(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.i(s7gVar);
                    ArrayList arrayList4 = (ArrayList) r7gVar.d.I();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        y65 y65Var3 = (y65) obj4;
                        try {
                            try {
                                y65Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            y65Var3.getClass();
                        }
                    }
                    r7gVar.g(v7g.a(1009, s7gVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((v7g) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((v7g) arrayList2.get(0)).e == 1) {
                    c(e2);
                } else {
                    b();
                }
                arrayList2.clear();
            }
            return true;
        }
        if (i3 == 1) {
            ArrayList arrayList5 = (ArrayList) this.a.d.I();
            int size5 = arrayList5.size();
            while (i < size5) {
                Object obj5 = arrayList5.get(i);
                i++;
                y65 y65Var4 = (y65) obj5;
                try {
                    try {
                        y65Var4.getClass();
                    } catch (Throwable unused7) {
                        y65Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (v7gVar.a) {
                byte[] bArr3 = v7gVar.g;
                if (this.e != null && v7gVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(v7gVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    a29 a29Var = this.a.b;
                    this.c = v7gVar;
                    synchronized (a29Var) {
                        int i7 = a29Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            a29Var.b = 4;
                            if (a29Var.c == 1) {
                                a29Var.c = 2;
                            }
                            this.a.g(v7gVar);
                        }
                    }
                    if (z) {
                        this.a.d.j();
                    }
                    ArrayList arrayList6 = (ArrayList) this.a.d.I();
                    int size6 = arrayList6.size();
                    int i8 = 0;
                    while (i8 < size6) {
                        Object obj6 = arrayList6.get(i8);
                        i8++;
                        y65 y65Var5 = (y65) obj6;
                        try {
                            try {
                                y65Var5.getClass();
                            } catch (Throwable unused9) {
                                y65Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    r7g r7gVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) r7gVar2.d.I();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        y65 y65Var6 = (y65) obj7;
                        try {
                            try {
                                y65Var6.getClass();
                            } catch (Throwable unused11) {
                                y65Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = v7gVar.g;
                    v7g v7gVar2 = new v7g();
                    v7gVar2.a = true;
                    v7gVar2.e = 10;
                    v7gVar2.c(bArr4);
                    r7gVar2.g(v7gVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.I();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        y65 y65Var7 = (y65) obj8;
                        try {
                            try {
                                y65Var7.getClass();
                            } catch (Throwable unused13) {
                                y65Var7.getClass();
                            }
                        } catch (Throwable unused14) {
                        }
                    }
                default:
                    return true;
            }
        } else {
            ArrayList arrayList9 = (ArrayList) this.a.d.I();
            int size9 = arrayList9.size();
            while (i < size9) {
                Object obj9 = arrayList9.get(i);
                i++;
                y65 y65Var8 = (y65) obj9;
                try {
                    try {
                        y65Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    y65Var8.getClass();
                }
            }
            if (v7gVar.a) {
                byte[] bArr5 = v7gVar.g;
                if (this.e != null && v7gVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(v7gVar);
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
        s7g s7gVar;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    r7g r7gVar = this.a;
                    v7g v7gVar = null;
                    try {
                        v7g d = r7gVar.h.d();
                        j(d);
                        v7gVar = d;
                    } catch (InterruptedIOException e) {
                        if (!this.b) {
                            s7gVar = new s7g(24, "Interruption occurred while a frame was being read from the web socket: " + e.getMessage(), e);
                            e = s7gVar;
                            if (e instanceof np7) {
                                this.s = true;
                                r7gVar.getClass();
                            } else {
                                this.a.d.i(e);
                                ArrayList arrayList = (ArrayList) r7gVar.d.I();
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    y65 y65Var = (y65) obj;
                                    try {
                                        try {
                                            y65Var.getClass();
                                        } catch (Throwable unused) {
                                            y65Var.getClass();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            F = qm8.F(e.a);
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
                            r7gVar.g(v7g.a(i2, e.getMessage()));
                        }
                    } catch (IOException e2) {
                        if (!this.b || !isInterrupted()) {
                            s7gVar = new s7g(25, "An I/O error occurred while a frame was being read from the web socket: " + e2.getMessage(), e2);
                            e = s7gVar;
                            if (e instanceof np7) {
                            }
                            F = qm8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            r7gVar.g(v7g.a(i22, e.getMessage()));
                        }
                    } catch (s7g e3) {
                        e = e3;
                        if (e instanceof np7) {
                        }
                        F = qm8.F(e.a);
                        int i222 = 1002;
                        if (F != 47) {
                        }
                        r7gVar.g(v7g.a(i222, e.getMessage()));
                    }
                    if (v7gVar != null && f(v7gVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    v7g d2 = this.a.h.d();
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
            ox3 ox3Var = this.n;
            if (ox3Var != null) {
                ox3Var.cancel();
                this.n = null;
            }
            this.n = new ox3(this, (byte) 2);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(v7g v7gVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = v7gVar.e) == 1 || i == 2)) && v7gVar.b) {
            throw new s7g(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (v7gVar.c) {
            throw new s7g(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (v7gVar.d) {
            throw new s7g(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = v7gVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new s7g(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(v7gVar.e));
            }
        }
        if (v7gVar.f) {
            throw new s7g(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = v7gVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new s7g(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new s7g(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!v7gVar.a) {
            throw new s7g(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = v7gVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new s7g(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
