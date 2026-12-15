// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ge9 extends dad {
    public boolean b;
    public bad c;
    public final ArrayList d;
    public final mf8 e;
    public final Object f;
    public Timer h;
    public xz3 n;
    public short r;
    public boolean s;

    public ge9(x9d x9dVar) {
        super("ReadingThread", x9dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = x9dVar.u;
    }

    @Override // dad
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            y9d y9dVar = new y9d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            wl4 wl4Var = this.a.d;
            wl4Var.d(y9dVar);
            ArrayList arrayList = (ArrayList) wl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                aa5 aa5Var = (aa5) obj;
                try {
                    try {
                        aa5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    aa5Var.getClass();
                }
            }
        }
        x9d x9dVar = this.a;
        bad badVar = this.c;
        synchronized (x9dVar.g) {
            x9dVar.q = true;
            x9dVar.s = badVar;
            if (x9dVar.r) {
                x9dVar.d();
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
            aa5 aa5Var = (aa5) obj;
            try {
                try {
                    aa5Var.getClass();
                } catch (Throwable unused) {
                    aa5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        x9d x9dVar = this.a;
        x9dVar.getClass();
        wl4 wl4Var = x9dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = an7.a;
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
                aa5 aa5Var = (aa5) obj;
                try {
                    try {
                        aa5Var.b((x9d) wl4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    aa5Var.getClass();
                }
            }
        } catch (Throwable th) {
            x9dVar.d.d(new y9d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) wl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                aa5 aa5Var2 = (aa5) obj2;
                try {
                    try {
                        aa5Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    aa5Var2.getClass();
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
        } catch (y9d e) {
            x9d x9dVar = this.a;
            x9dVar.d.d(e);
            ArrayList arrayList = (ArrayList) x9dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                aa5 aa5Var = (aa5) obj;
                try {
                    try {
                        aa5Var.getClass();
                    } catch (Throwable unused) {
                        aa5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            x9dVar.g(bad.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(bad badVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            aa5 aa5Var = (aa5) obj;
            try {
                try {
                    aa5Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                aa5Var.getClass();
            }
        }
        int i3 = badVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            x9d x9dVar = this.a;
            ArrayList arrayList3 = (ArrayList) x9dVar.d.u();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                aa5 aa5Var2 = (aa5) obj2;
                try {
                    try {
                        aa5Var2.getClass();
                    } catch (Throwable unused3) {
                        aa5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(badVar);
            if (badVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((bad) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    y9d y9dVar = new y9d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.d(y9dVar);
                    ArrayList arrayList4 = (ArrayList) x9dVar.d.u();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        aa5 aa5Var3 = (aa5) obj4;
                        try {
                            try {
                                aa5Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            aa5Var3.getClass();
                        }
                    }
                    x9dVar.g(bad.a(1009, y9dVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((bad) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((bad) arrayList2.get(0)).e == 1) {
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
                aa5 aa5Var4 = (aa5) obj5;
                try {
                    try {
                        aa5Var4.getClass();
                    } catch (Throwable unused7) {
                        aa5Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (badVar.a) {
                byte[] bArr3 = badVar.g;
                if (this.e != null && badVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(badVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    r99 r99Var = this.a.b;
                    this.c = badVar;
                    synchronized (r99Var) {
                        int i7 = r99Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            r99Var.b = 4;
                            if (r99Var.c == 1) {
                                r99Var.c = 2;
                            }
                            this.a.g(badVar);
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
                        aa5 aa5Var5 = (aa5) obj6;
                        try {
                            try {
                                aa5Var5.getClass();
                            } catch (Throwable unused9) {
                                aa5Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    x9d x9dVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) x9dVar2.d.u();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        aa5 aa5Var6 = (aa5) obj7;
                        try {
                            try {
                                aa5Var6.getClass();
                            } catch (Throwable unused11) {
                                aa5Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = badVar.g;
                    bad badVar2 = new bad();
                    badVar2.a = true;
                    badVar2.e = 10;
                    badVar2.c(bArr4);
                    x9dVar2.g(badVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.u();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        aa5 aa5Var7 = (aa5) obj8;
                        try {
                            try {
                                aa5Var7.getClass();
                            } catch (Throwable unused13) {
                                aa5Var7.getClass();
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
                aa5 aa5Var8 = (aa5) obj9;
                try {
                    try {
                        aa5Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    aa5Var8.getClass();
                }
            }
            if (badVar.a) {
                byte[] bArr5 = badVar.g;
                if (this.e != null && badVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(badVar);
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
        y9d y9dVar;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    x9d x9dVar = this.a;
                    bad badVar = null;
                    try {
                        bad c = x9dVar.h.c();
                        j(c);
                        badVar = c;
                    } catch (InterruptedIOException e) {
                        if (!this.b) {
                            y9dVar = new y9d(24, "Interruption occurred while a frame was being read from the web socket: " + e.getMessage(), e);
                            e = y9dVar;
                            if (e instanceof zu7) {
                                this.s = true;
                                x9dVar.getClass();
                            } else {
                                this.a.d.d(e);
                                ArrayList arrayList = (ArrayList) x9dVar.d.u();
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    aa5 aa5Var = (aa5) obj;
                                    try {
                                        try {
                                            aa5Var.getClass();
                                        } catch (Throwable unused) {
                                            aa5Var.getClass();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            F = ft8.F(e.a);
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
                            x9dVar.g(bad.a(i2, e.getMessage()));
                        }
                    } catch (IOException e2) {
                        if (!this.b || !isInterrupted()) {
                            y9dVar = new y9d(25, "An I/O error occurred while a frame was being read from the web socket: " + e2.getMessage(), e2);
                            e = y9dVar;
                            if (e instanceof zu7) {
                            }
                            F = ft8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            x9dVar.g(bad.a(i22, e.getMessage()));
                        }
                    } catch (y9d e3) {
                        e = e3;
                        if (e instanceof zu7) {
                        }
                        F = ft8.F(e.a);
                        int i222 = 1002;
                        if (F != 47) {
                        }
                        x9dVar.g(bad.a(i222, e.getMessage()));
                    }
                    if (badVar != null && f(badVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    bad c2 = this.a.h.c();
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

    public final void j(bad badVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = badVar.e) == 1 || i == 2)) && badVar.b) {
            throw new y9d(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (badVar.c) {
            throw new y9d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (badVar.d) {
            throw new y9d(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = badVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new y9d(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(badVar.e));
            }
        }
        if (badVar.f) {
            throw new y9d(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = badVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new y9d(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new y9d(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!badVar.a) {
            throw new y9d(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = badVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new y9d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
