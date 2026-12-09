// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class hd9 extends e8d {
    public boolean b;
    public c8d c;
    public final ArrayList d;
    public final ne8 e;
    public final Object f;
    public Timer h;
    public iz3 n;
    public short r;
    public boolean s;

    public hd9(y7d y7dVar) {
        super("ReadingThread", y7dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = y7dVar.u;
    }

    @Override // e8d
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            z7d z7dVar = new z7d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            hl4 hl4Var = this.a.d;
            hl4Var.d(z7dVar);
            ArrayList arrayList = (ArrayList) hl4Var.s();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                f95 f95Var = (f95) obj;
                try {
                    try {
                        f95Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    f95Var.getClass();
                }
            }
        }
        y7d y7dVar = this.a;
        c8d c8dVar = this.c;
        synchronized (y7dVar.g) {
            y7dVar.q = true;
            y7dVar.s = c8dVar;
            if (y7dVar.r) {
                y7dVar.d();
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
            f95 f95Var = (f95) obj;
            try {
                try {
                    f95Var.getClass();
                } catch (Throwable unused) {
                    f95Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        y7d y7dVar = this.a;
        y7dVar.getClass();
        hl4 hl4Var = y7dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = km7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) hl4Var.s();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                f95 f95Var = (f95) obj;
                try {
                    try {
                        f95Var.b((y7d) hl4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    f95Var.getClass();
                }
            }
        } catch (Throwable th) {
            y7dVar.d.d(new z7d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) hl4Var.s();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                f95 f95Var2 = (f95) obj2;
                try {
                    try {
                        f95Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    f95Var2.getClass();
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
            iz3 iz3Var = this.n;
            if (iz3Var != null) {
                iz3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (z7d e) {
            y7d y7dVar = this.a;
            y7dVar.d.d(e);
            ArrayList arrayList = (ArrayList) y7dVar.d.s();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                f95 f95Var = (f95) obj;
                try {
                    try {
                        f95Var.getClass();
                    } catch (Throwable unused) {
                        f95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            y7dVar.g(c8d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(c8d c8dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.s();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            f95 f95Var = (f95) obj;
            try {
                try {
                    f95Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                f95Var.getClass();
            }
        }
        int i3 = c8dVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            y7d y7dVar = this.a;
            ArrayList arrayList3 = (ArrayList) y7dVar.d.s();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                f95 f95Var2 = (f95) obj2;
                try {
                    try {
                        f95Var2.getClass();
                    } catch (Throwable unused3) {
                        f95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(c8dVar);
            if (c8dVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((c8d) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    z7d z7dVar = new z7d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.d(z7dVar);
                    ArrayList arrayList4 = (ArrayList) y7dVar.d.s();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        f95 f95Var3 = (f95) obj4;
                        try {
                            try {
                                f95Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            f95Var3.getClass();
                        }
                    }
                    y7dVar.g(c8d.a(1009, z7dVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((c8d) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((c8d) arrayList2.get(0)).e == 1) {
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
                f95 f95Var4 = (f95) obj5;
                try {
                    try {
                        f95Var4.getClass();
                    } catch (Throwable unused7) {
                        f95Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (c8dVar.a) {
                byte[] bArr3 = c8dVar.g;
                if (this.e != null && c8dVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(c8dVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    t89 t89Var = this.a.b;
                    this.c = c8dVar;
                    synchronized (t89Var) {
                        int i7 = t89Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            t89Var.b = 4;
                            if (t89Var.c == 1) {
                                t89Var.c = 2;
                            }
                            this.a.g(c8dVar);
                        }
                    }
                    if (z) {
                        this.a.d.f();
                    }
                    ArrayList arrayList6 = (ArrayList) this.a.d.s();
                    int size6 = arrayList6.size();
                    int i8 = 0;
                    while (i8 < size6) {
                        Object obj6 = arrayList6.get(i8);
                        i8++;
                        f95 f95Var5 = (f95) obj6;
                        try {
                            try {
                                f95Var5.getClass();
                            } catch (Throwable unused9) {
                                f95Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    y7d y7dVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) y7dVar2.d.s();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        f95 f95Var6 = (f95) obj7;
                        try {
                            try {
                                f95Var6.getClass();
                            } catch (Throwable unused11) {
                                f95Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = c8dVar.g;
                    c8d c8dVar2 = new c8d();
                    c8dVar2.a = true;
                    c8dVar2.e = 10;
                    c8dVar2.c(bArr4);
                    y7dVar2.g(c8dVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.s();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        f95 f95Var7 = (f95) obj8;
                        try {
                            try {
                                f95Var7.getClass();
                            } catch (Throwable unused13) {
                                f95Var7.getClass();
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
                f95 f95Var8 = (f95) obj9;
                try {
                    try {
                        f95Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    f95Var8.getClass();
                }
            }
            if (c8dVar.a) {
                byte[] bArr5 = c8dVar.g;
                if (this.e != null && c8dVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(c8dVar);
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
        z7d z7dVar;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    y7d y7dVar = this.a;
                    c8d c8dVar = null;
                    try {
                        c8d c = y7dVar.h.c();
                        j(c);
                        c8dVar = c;
                    } catch (InterruptedIOException e) {
                        if (!this.b) {
                            z7dVar = new z7d(24, "Interruption occurred while a frame was being read from the web socket: " + e.getMessage(), e);
                            e = z7dVar;
                            if (e instanceof ju7) {
                                this.s = true;
                                y7dVar.getClass();
                            } else {
                                this.a.d.d(e);
                                ArrayList arrayList = (ArrayList) y7dVar.d.s();
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    f95 f95Var = (f95) obj;
                                    try {
                                        try {
                                            f95Var.getClass();
                                        } catch (Throwable unused) {
                                            f95Var.getClass();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            F = js8.F(e.a);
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
                            y7dVar.g(c8d.a(i2, e.getMessage()));
                        }
                    } catch (IOException e2) {
                        if (!this.b || !isInterrupted()) {
                            z7dVar = new z7d(25, "An I/O error occurred while a frame was being read from the web socket: " + e2.getMessage(), e2);
                            e = z7dVar;
                            if (e instanceof ju7) {
                            }
                            F = js8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            y7dVar.g(c8d.a(i22, e.getMessage()));
                        }
                    } catch (z7d e3) {
                        e = e3;
                        if (e instanceof ju7) {
                        }
                        F = js8.F(e.a);
                        int i222 = 1002;
                        if (F != 47) {
                        }
                        y7dVar.g(c8d.a(i222, e.getMessage()));
                    }
                    if (c8dVar != null && f(c8dVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    c8d c2 = this.a.h.c();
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
            iz3 iz3Var = this.n;
            if (iz3Var != null) {
                iz3Var.cancel();
                this.n = null;
            }
            this.n = new iz3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(c8d c8dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = c8dVar.e) == 1 || i == 2)) && c8dVar.b) {
            throw new z7d(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (c8dVar.c) {
            throw new z7d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (c8dVar.d) {
            throw new z7d(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = c8dVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new z7d(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(c8dVar.e));
            }
        }
        if (c8dVar.f) {
            throw new z7d(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = c8dVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new z7d(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new z7d(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!c8dVar.a) {
            throw new z7d(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = c8dVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new z7d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
