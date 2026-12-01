// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class u99 extends q4d {
    public boolean b;
    public o4d c;
    public final ArrayList d;
    public final db8 e;
    public final Object f;
    public Timer h;
    public ey3 n;
    public short r;
    public boolean s;

    public u99(k4d k4dVar) {
        super("ReadingThread", k4dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = k4dVar.u;
    }

    @Override // q4d
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            l4d l4dVar = new l4d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            wj4 wj4Var = this.a.d;
            wj4Var.f(l4dVar);
            ArrayList arrayList = (ArrayList) wj4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                q65 q65Var = (q65) obj;
                try {
                    try {
                        q65Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    q65Var.getClass();
                }
            }
        }
        k4d k4dVar = this.a;
        o4d o4dVar = this.c;
        synchronized (k4dVar.g) {
            k4dVar.q = true;
            k4dVar.s = o4dVar;
            if (k4dVar.r) {
                k4dVar.d();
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
            q65 q65Var = (q65) obj;
            try {
                try {
                    q65Var.getClass();
                } catch (Throwable unused) {
                    q65Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        k4d k4dVar = this.a;
        k4dVar.getClass();
        wj4 wj4Var = k4dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = tj7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) wj4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                q65 q65Var = (q65) obj;
                try {
                    try {
                        q65Var.b((k4d) wj4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    q65Var.getClass();
                }
            }
        } catch (Throwable th) {
            k4dVar.d.f(new l4d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) wj4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                q65 q65Var2 = (q65) obj2;
                try {
                    try {
                        q65Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    q65Var2.getClass();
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
            ey3 ey3Var = this.n;
            if (ey3Var != null) {
                ey3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (l4d e) {
            k4d k4dVar = this.a;
            k4dVar.d.f(e);
            ArrayList arrayList = (ArrayList) k4dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                q65 q65Var = (q65) obj;
                try {
                    try {
                        q65Var.getClass();
                    } catch (Throwable unused) {
                        q65Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            k4dVar.g(o4d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(o4d o4dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            q65 q65Var = (q65) obj;
            try {
                try {
                    q65Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                q65Var.getClass();
            }
        }
        int i3 = o4dVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            k4d k4dVar = this.a;
            ArrayList arrayList3 = (ArrayList) k4dVar.d.u();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                q65 q65Var2 = (q65) obj2;
                try {
                    try {
                        q65Var2.getClass();
                    } catch (Throwable unused3) {
                        q65Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(o4dVar);
            if (o4dVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((o4d) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    l4d l4dVar = new l4d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.f(l4dVar);
                    ArrayList arrayList4 = (ArrayList) k4dVar.d.u();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        q65 q65Var3 = (q65) obj4;
                        try {
                            try {
                                q65Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            q65Var3.getClass();
                        }
                    }
                    k4dVar.g(o4d.a(1009, l4dVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((o4d) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((o4d) arrayList2.get(0)).e == 1) {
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
                q65 q65Var4 = (q65) obj5;
                try {
                    try {
                        q65Var4.getClass();
                    } catch (Throwable unused7) {
                        q65Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (o4dVar.a) {
                byte[] bArr3 = o4dVar.g;
                if (this.e != null && o4dVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(o4dVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    e59 e59Var = this.a.b;
                    this.c = o4dVar;
                    synchronized (e59Var) {
                        int i7 = e59Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            e59Var.b = 4;
                            if (e59Var.c == 1) {
                                e59Var.c = 2;
                            }
                            this.a.g(o4dVar);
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
                        q65 q65Var5 = (q65) obj6;
                        try {
                            try {
                                q65Var5.getClass();
                            } catch (Throwable unused9) {
                                q65Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    k4d k4dVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) k4dVar2.d.u();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        q65 q65Var6 = (q65) obj7;
                        try {
                            try {
                                q65Var6.getClass();
                            } catch (Throwable unused11) {
                                q65Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = o4dVar.g;
                    o4d o4dVar2 = new o4d();
                    o4dVar2.a = true;
                    o4dVar2.e = 10;
                    o4dVar2.c(bArr4);
                    k4dVar2.g(o4dVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.u();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        q65 q65Var7 = (q65) obj8;
                        try {
                            try {
                                q65Var7.getClass();
                            } catch (Throwable unused13) {
                                q65Var7.getClass();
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
                q65 q65Var8 = (q65) obj9;
                try {
                    try {
                        q65Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    q65Var8.getClass();
                }
            }
            if (o4dVar.a) {
                byte[] bArr5 = o4dVar.g;
                if (this.e != null && o4dVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(o4dVar);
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
        l4d l4dVar;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    k4d k4dVar = this.a;
                    o4d o4dVar = null;
                    try {
                        o4d c = k4dVar.h.c();
                        j(c);
                        o4dVar = c;
                    } catch (InterruptedIOException e) {
                        if (!this.b) {
                            l4dVar = new l4d(24, "Interruption occurred while a frame was being read from the web socket: " + e.getMessage(), e);
                            e = l4dVar;
                            if (e instanceof uq7) {
                                this.s = true;
                                k4dVar.getClass();
                            } else {
                                this.a.d.f(e);
                                ArrayList arrayList = (ArrayList) k4dVar.d.u();
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    q65 q65Var = (q65) obj;
                                    try {
                                        try {
                                            q65Var.getClass();
                                        } catch (Throwable unused) {
                                            q65Var.getClass();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            F = zo8.F(e.a);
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
                            k4dVar.g(o4d.a(i2, e.getMessage()));
                        }
                    } catch (IOException e2) {
                        if (!this.b || !isInterrupted()) {
                            l4dVar = new l4d(25, "An I/O error occurred while a frame was being read from the web socket: " + e2.getMessage(), e2);
                            e = l4dVar;
                            if (e instanceof uq7) {
                            }
                            F = zo8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            k4dVar.g(o4d.a(i22, e.getMessage()));
                        }
                    } catch (l4d e3) {
                        e = e3;
                        if (e instanceof uq7) {
                        }
                        F = zo8.F(e.a);
                        int i222 = 1002;
                        if (F != 47) {
                        }
                        k4dVar.g(o4d.a(i222, e.getMessage()));
                    }
                    if (o4dVar != null && f(o4dVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    o4d c2 = this.a.h.c();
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
            ey3 ey3Var = this.n;
            if (ey3Var != null) {
                ey3Var.cancel();
                this.n = null;
            }
            this.n = new ey3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(o4d o4dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = o4dVar.e) == 1 || i == 2)) && o4dVar.b) {
            throw new l4d(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (o4dVar.c) {
            throw new l4d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (o4dVar.d) {
            throw new l4d(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = o4dVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new l4d(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(o4dVar.e));
            }
        }
        if (o4dVar.f) {
            throw new l4d(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = o4dVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new l4d(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new l4d(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!o4dVar.a) {
            throw new l4d(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = o4dVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new l4d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
