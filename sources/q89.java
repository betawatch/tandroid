// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class q89 extends l3d {
    public boolean b;
    public j3d c;
    public final ArrayList d;
    public final y98 e;
    public final Object f;
    public Timer h;
    public hx3 n;
    public short r;
    public boolean s;

    public q89(f3d f3dVar) {
        super("ReadingThread", f3dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = f3dVar.u;
    }

    @Override // l3d
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            g3d g3dVar = new g3d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            zi4 zi4Var = this.a.d;
            zi4Var.d(g3dVar);
            ArrayList arrayList = (ArrayList) zi4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                t55 t55Var = (t55) obj;
                try {
                    try {
                        t55Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    t55Var.getClass();
                }
            }
        }
        f3d f3dVar = this.a;
        j3d j3dVar = this.c;
        synchronized (f3dVar.g) {
            f3dVar.q = true;
            f3dVar.s = j3dVar;
            if (f3dVar.r) {
                f3dVar.d();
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
            t55 t55Var = (t55) obj;
            try {
                try {
                    t55Var.getClass();
                } catch (Throwable unused) {
                    t55Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        f3d f3dVar = this.a;
        f3dVar.getClass();
        zi4 zi4Var = f3dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = si7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) zi4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                t55 t55Var = (t55) obj;
                try {
                    try {
                        t55Var.b((f3d) zi4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    t55Var.getClass();
                }
            }
        } catch (Throwable th) {
            f3dVar.d.d(new g3d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) zi4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                t55 t55Var2 = (t55) obj2;
                try {
                    try {
                        t55Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    t55Var2.getClass();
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
            hx3 hx3Var = this.n;
            if (hx3Var != null) {
                hx3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (g3d e) {
            f3d f3dVar = this.a;
            f3dVar.d.d(e);
            ArrayList arrayList = (ArrayList) f3dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                t55 t55Var = (t55) obj;
                try {
                    try {
                        t55Var.getClass();
                    } catch (Throwable unused) {
                        t55Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            f3dVar.g(j3d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(j3d j3dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            t55 t55Var = (t55) obj;
            try {
                try {
                    t55Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                t55Var.getClass();
            }
        }
        int i3 = j3dVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            f3d f3dVar = this.a;
            ArrayList arrayList3 = (ArrayList) f3dVar.d.u();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                t55 t55Var2 = (t55) obj2;
                try {
                    try {
                        t55Var2.getClass();
                    } catch (Throwable unused3) {
                        t55Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(j3dVar);
            if (j3dVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((j3d) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    g3d g3dVar = new g3d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.d(g3dVar);
                    ArrayList arrayList4 = (ArrayList) f3dVar.d.u();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        t55 t55Var3 = (t55) obj4;
                        try {
                            try {
                                t55Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            t55Var3.getClass();
                        }
                    }
                    f3dVar.g(j3d.a(1009, g3dVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((j3d) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((j3d) arrayList2.get(0)).e == 1) {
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
                t55 t55Var4 = (t55) obj5;
                try {
                    try {
                        t55Var4.getClass();
                    } catch (Throwable unused7) {
                        t55Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (j3dVar.a) {
                byte[] bArr3 = j3dVar.g;
                if (this.e != null && j3dVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(j3dVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    a49 a49Var = this.a.b;
                    this.c = j3dVar;
                    synchronized (a49Var) {
                        int i7 = a49Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            a49Var.b = 4;
                            if (a49Var.c == 1) {
                                a49Var.c = 2;
                            }
                            this.a.g(j3dVar);
                        }
                    }
                    if (z) {
                        this.a.d.e();
                    }
                    ArrayList arrayList6 = (ArrayList) this.a.d.u();
                    int size6 = arrayList6.size();
                    int i8 = 0;
                    while (i8 < size6) {
                        Object obj6 = arrayList6.get(i8);
                        i8++;
                        t55 t55Var5 = (t55) obj6;
                        try {
                            try {
                                t55Var5.getClass();
                            } catch (Throwable unused9) {
                                t55Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    f3d f3dVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) f3dVar2.d.u();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        t55 t55Var6 = (t55) obj7;
                        try {
                            try {
                                t55Var6.getClass();
                            } catch (Throwable unused11) {
                                t55Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = j3dVar.g;
                    j3d j3dVar2 = new j3d();
                    j3dVar2.a = true;
                    j3dVar2.e = 10;
                    j3dVar2.c(bArr4);
                    f3dVar2.g(j3dVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.u();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        t55 t55Var7 = (t55) obj8;
                        try {
                            try {
                                t55Var7.getClass();
                            } catch (Throwable unused13) {
                                t55Var7.getClass();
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
                t55 t55Var8 = (t55) obj9;
                try {
                    try {
                        t55Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    t55Var8.getClass();
                }
            }
            if (j3dVar.a) {
                byte[] bArr5 = j3dVar.g;
                if (this.e != null && j3dVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(j3dVar);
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
        g3d g3dVar;
        g3d e;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    f3d f3dVar = this.a;
                    j3d j3dVar = null;
                    try {
                        j3d c = f3dVar.h.c();
                        j(c);
                        j3dVar = c;
                    } catch (g3d e2) {
                        e = e2;
                        if (e instanceof rp7) {
                            this.s = true;
                            f3dVar.getClass();
                        } else {
                            this.a.d.d(e);
                            ArrayList arrayList = (ArrayList) f3dVar.d.u();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                t55 t55Var = (t55) obj;
                                try {
                                    try {
                                        t55Var.getClass();
                                    } catch (Throwable unused) {
                                        t55Var.getClass();
                                    }
                                } catch (Throwable unused2) {
                                }
                            }
                        }
                        F = tn8.F(e.a);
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
                        f3dVar.g(j3d.a(i2, e.getMessage()));
                    } catch (InterruptedIOException e3) {
                        if (!this.b) {
                            g3dVar = new g3d(24, "Interruption occurred while a frame was being read from the web socket: " + e3.getMessage(), e3);
                            e = g3dVar;
                            if (e instanceof rp7) {
                            }
                            F = tn8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            f3dVar.g(j3d.a(i22, e.getMessage()));
                        }
                    } catch (IOException e4) {
                        if (!this.b || !isInterrupted()) {
                            g3dVar = new g3d(25, "An I/O error occurred while a frame was being read from the web socket: " + e4.getMessage(), e4);
                            e = g3dVar;
                            if (e instanceof rp7) {
                            }
                            F = tn8.F(e.a);
                            int i222 = 1002;
                            if (F != 47) {
                            }
                            f3dVar.g(j3d.a(i222, e.getMessage()));
                        }
                    }
                    if (j3dVar != null && f(j3dVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    j3d c2 = this.a.h.c();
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
            hx3 hx3Var = this.n;
            if (hx3Var != null) {
                hx3Var.cancel();
                this.n = null;
            }
            this.n = new hx3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(j3d j3dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = j3dVar.e) == 1 || i == 2)) && j3dVar.b) {
            throw new g3d(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (j3dVar.c) {
            throw new g3d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (j3dVar.d) {
            throw new g3d(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = j3dVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new g3d(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(j3dVar.e));
            }
        }
        if (j3dVar.f) {
            throw new g3d(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = j3dVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new g3d(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new g3d(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!j3dVar.a) {
            throw new g3d(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = j3dVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new g3d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
