// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ee9 extends bad {
    public boolean b;
    public z9d c;
    public final ArrayList d;
    public final kf8 e;
    public final Object f;
    public Timer h;
    public xz3 n;
    public short r;
    public boolean s;

    public ee9(v9d v9dVar) {
        super("ReadingThread", v9dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = v9dVar.u;
    }

    @Override // bad
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            w9d w9dVar = new w9d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            wl4 wl4Var = this.a.d;
            wl4Var.d(w9dVar);
            ArrayList arrayList = (ArrayList) wl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y95 y95Var = (y95) obj;
                try {
                    try {
                        y95Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    y95Var.getClass();
                }
            }
        }
        v9d v9dVar = this.a;
        z9d z9dVar = this.c;
        synchronized (v9dVar.g) {
            v9dVar.q = true;
            v9dVar.s = z9dVar;
            if (v9dVar.r) {
                v9dVar.d();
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
            y95 y95Var = (y95) obj;
            try {
                try {
                    y95Var.getClass();
                } catch (Throwable unused) {
                    y95Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        v9d v9dVar = this.a;
        v9dVar.getClass();
        wl4 wl4Var = v9dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = ym7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) wl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                y95 y95Var = (y95) obj;
                try {
                    try {
                        y95Var.b((v9d) wl4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    y95Var.getClass();
                }
            }
        } catch (Throwable th) {
            v9dVar.d.d(new w9d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) wl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                y95 y95Var2 = (y95) obj2;
                try {
                    try {
                        y95Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    y95Var2.getClass();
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
        } catch (w9d e) {
            v9d v9dVar = this.a;
            v9dVar.d.d(e);
            ArrayList arrayList = (ArrayList) v9dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y95 y95Var = (y95) obj;
                try {
                    try {
                        y95Var.getClass();
                    } catch (Throwable unused) {
                        y95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            v9dVar.g(z9d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(z9d z9dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            y95 y95Var = (y95) obj;
            try {
                try {
                    y95Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                y95Var.getClass();
            }
        }
        int i3 = z9dVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            v9d v9dVar = this.a;
            ArrayList arrayList3 = (ArrayList) v9dVar.d.u();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                y95 y95Var2 = (y95) obj2;
                try {
                    try {
                        y95Var2.getClass();
                    } catch (Throwable unused3) {
                        y95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(z9dVar);
            if (z9dVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((z9d) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    w9d w9dVar = new w9d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.d(w9dVar);
                    ArrayList arrayList4 = (ArrayList) v9dVar.d.u();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        y95 y95Var3 = (y95) obj4;
                        try {
                            try {
                                y95Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            y95Var3.getClass();
                        }
                    }
                    v9dVar.g(z9d.a(1009, w9dVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((z9d) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((z9d) arrayList2.get(0)).e == 1) {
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
                y95 y95Var4 = (y95) obj5;
                try {
                    try {
                        y95Var4.getClass();
                    } catch (Throwable unused7) {
                        y95Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (z9dVar.a) {
                byte[] bArr3 = z9dVar.g;
                if (this.e != null && z9dVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(z9dVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    p99 p99Var = this.a.b;
                    this.c = z9dVar;
                    synchronized (p99Var) {
                        int i7 = p99Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            p99Var.b = 4;
                            if (p99Var.c == 1) {
                                p99Var.c = 2;
                            }
                            this.a.g(z9dVar);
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
                        y95 y95Var5 = (y95) obj6;
                        try {
                            try {
                                y95Var5.getClass();
                            } catch (Throwable unused9) {
                                y95Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    v9d v9dVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) v9dVar2.d.u();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        y95 y95Var6 = (y95) obj7;
                        try {
                            try {
                                y95Var6.getClass();
                            } catch (Throwable unused11) {
                                y95Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = z9dVar.g;
                    z9d z9dVar2 = new z9d();
                    z9dVar2.a = true;
                    z9dVar2.e = 10;
                    z9dVar2.c(bArr4);
                    v9dVar2.g(z9dVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.u();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        y95 y95Var7 = (y95) obj8;
                        try {
                            try {
                                y95Var7.getClass();
                            } catch (Throwable unused13) {
                                y95Var7.getClass();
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
                y95 y95Var8 = (y95) obj9;
                try {
                    try {
                        y95Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    y95Var8.getClass();
                }
            }
            if (z9dVar.a) {
                byte[] bArr5 = z9dVar.g;
                if (this.e != null && z9dVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(z9dVar);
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
        w9d w9dVar;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    v9d v9dVar = this.a;
                    z9d z9dVar = null;
                    try {
                        z9d c = v9dVar.h.c();
                        j(c);
                        z9dVar = c;
                    } catch (InterruptedIOException e) {
                        if (!this.b) {
                            w9dVar = new w9d(24, "Interruption occurred while a frame was being read from the web socket: " + e.getMessage(), e);
                            e = w9dVar;
                            if (e instanceof xu7) {
                                this.s = true;
                                v9dVar.getClass();
                            } else {
                                this.a.d.d(e);
                                ArrayList arrayList = (ArrayList) v9dVar.d.u();
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    y95 y95Var = (y95) obj;
                                    try {
                                        try {
                                            y95Var.getClass();
                                        } catch (Throwable unused) {
                                            y95Var.getClass();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            F = dt8.F(e.a);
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
                            v9dVar.g(z9d.a(i2, e.getMessage()));
                        }
                    } catch (IOException e2) {
                        if (!this.b || !isInterrupted()) {
                            w9dVar = new w9d(25, "An I/O error occurred while a frame was being read from the web socket: " + e2.getMessage(), e2);
                            e = w9dVar;
                            if (e instanceof xu7) {
                            }
                            F = dt8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            v9dVar.g(z9d.a(i22, e.getMessage()));
                        }
                    } catch (w9d e3) {
                        e = e3;
                        if (e instanceof xu7) {
                        }
                        F = dt8.F(e.a);
                        int i222 = 1002;
                        if (F != 47) {
                        }
                        v9dVar.g(z9d.a(i222, e.getMessage()));
                    }
                    if (z9dVar != null && f(z9dVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    z9d c2 = this.a.h.c();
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

    public final void j(z9d z9dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = z9dVar.e) == 1 || i == 2)) && z9dVar.b) {
            throw new w9d(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (z9dVar.c) {
            throw new w9d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (z9dVar.d) {
            throw new w9d(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = z9dVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new w9d(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(z9dVar.e));
            }
        }
        if (z9dVar.f) {
            throw new w9d(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = z9dVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new w9d(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new w9d(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!z9dVar.a) {
            throw new w9d(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = z9dVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new w9d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
