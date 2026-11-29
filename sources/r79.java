// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class r79 extends e2d {
    public boolean b;
    public c2d c;
    public final ArrayList d;
    public final c98 e;
    public final Object f;
    public Timer h;
    public by3 n;
    public short r;
    public boolean s;

    public r79(y1d y1dVar) {
        super("ReadingThread", y1dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = y1dVar.u;
    }

    @Override // e2d
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            z1d z1dVar = new z1d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            bj4 bj4Var = this.a.d;
            bj4Var.d(z1dVar);
            ArrayList arrayList = (ArrayList) bj4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l55 l55Var = (l55) obj;
                try {
                    try {
                        l55Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    l55Var.getClass();
                }
            }
        }
        y1d y1dVar = this.a;
        c2d c2dVar = this.c;
        synchronized (y1dVar.g) {
            y1dVar.q = true;
            y1dVar.s = c2dVar;
            if (y1dVar.r) {
                y1dVar.d();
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
            l55 l55Var = (l55) obj;
            try {
                try {
                    l55Var.getClass();
                } catch (Throwable unused) {
                    l55Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        y1d y1dVar = this.a;
        y1dVar.getClass();
        bj4 bj4Var = y1dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = li7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) bj4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                l55 l55Var = (l55) obj;
                try {
                    try {
                        l55Var.b((y1d) bj4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    l55Var.getClass();
                }
            }
        } catch (Throwable th) {
            y1dVar.d.d(new z1d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) bj4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                l55 l55Var2 = (l55) obj2;
                try {
                    try {
                        l55Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    l55Var2.getClass();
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
            by3 by3Var = this.n;
            if (by3Var != null) {
                by3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (z1d e) {
            y1d y1dVar = this.a;
            y1dVar.d.d(e);
            ArrayList arrayList = (ArrayList) y1dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l55 l55Var = (l55) obj;
                try {
                    try {
                        l55Var.getClass();
                    } catch (Throwable unused) {
                        l55Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            y1dVar.g(c2d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(c2d c2dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            l55 l55Var = (l55) obj;
            try {
                try {
                    l55Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                l55Var.getClass();
            }
        }
        int i3 = c2dVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            y1d y1dVar = this.a;
            ArrayList arrayList3 = (ArrayList) y1dVar.d.u();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                l55 l55Var2 = (l55) obj2;
                try {
                    try {
                        l55Var2.getClass();
                    } catch (Throwable unused3) {
                        l55Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(c2dVar);
            if (c2dVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((c2d) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    z1d z1dVar = new z1d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.d(z1dVar);
                    ArrayList arrayList4 = (ArrayList) y1dVar.d.u();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        l55 l55Var3 = (l55) obj4;
                        try {
                            try {
                                l55Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            l55Var3.getClass();
                        }
                    }
                    y1dVar.g(c2d.a(1009, z1dVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((c2d) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((c2d) arrayList2.get(0)).e == 1) {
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
                l55 l55Var4 = (l55) obj5;
                try {
                    try {
                        l55Var4.getClass();
                    } catch (Throwable unused7) {
                        l55Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (c2dVar.a) {
                byte[] bArr3 = c2dVar.g;
                if (this.e != null && c2dVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(c2dVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    b39 b39Var = this.a.b;
                    this.c = c2dVar;
                    synchronized (b39Var) {
                        int i7 = b39Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            b39Var.b = 4;
                            if (b39Var.c == 1) {
                                b39Var.c = 2;
                            }
                            this.a.g(c2dVar);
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
                        l55 l55Var5 = (l55) obj6;
                        try {
                            try {
                                l55Var5.getClass();
                            } catch (Throwable unused9) {
                                l55Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    y1d y1dVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) y1dVar2.d.u();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        l55 l55Var6 = (l55) obj7;
                        try {
                            try {
                                l55Var6.getClass();
                            } catch (Throwable unused11) {
                                l55Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = c2dVar.g;
                    c2d c2dVar2 = new c2d();
                    c2dVar2.a = true;
                    c2dVar2.e = 10;
                    c2dVar2.c(bArr4);
                    y1dVar2.g(c2dVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.u();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        l55 l55Var7 = (l55) obj8;
                        try {
                            try {
                                l55Var7.getClass();
                            } catch (Throwable unused13) {
                                l55Var7.getClass();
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
                l55 l55Var8 = (l55) obj9;
                try {
                    try {
                        l55Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    l55Var8.getClass();
                }
            }
            if (c2dVar.a) {
                byte[] bArr5 = c2dVar.g;
                if (this.e != null && c2dVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(c2dVar);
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
        z1d z1dVar;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    y1d y1dVar = this.a;
                    c2d c2dVar = null;
                    try {
                        c2d c = y1dVar.h.c();
                        j(c);
                        c2dVar = c;
                    } catch (InterruptedIOException e) {
                        if (!this.b) {
                            z1dVar = new z1d(24, "Interruption occurred while a frame was being read from the web socket: " + e.getMessage(), e);
                            e = z1dVar;
                            if (e instanceof uo7) {
                                this.s = true;
                                y1dVar.getClass();
                            } else {
                                this.a.d.d(e);
                                ArrayList arrayList = (ArrayList) y1dVar.d.u();
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    l55 l55Var = (l55) obj;
                                    try {
                                        try {
                                            l55Var.getClass();
                                        } catch (Throwable unused) {
                                            l55Var.getClass();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            F = um8.F(e.a);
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
                            y1dVar.g(c2d.a(i2, e.getMessage()));
                        }
                    } catch (IOException e2) {
                        if (!this.b || !isInterrupted()) {
                            z1dVar = new z1d(25, "An I/O error occurred while a frame was being read from the web socket: " + e2.getMessage(), e2);
                            e = z1dVar;
                            if (e instanceof uo7) {
                            }
                            F = um8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            y1dVar.g(c2d.a(i22, e.getMessage()));
                        }
                    } catch (z1d e3) {
                        e = e3;
                        if (e instanceof uo7) {
                        }
                        F = um8.F(e.a);
                        int i222 = 1002;
                        if (F != 47) {
                        }
                        y1dVar.g(c2d.a(i222, e.getMessage()));
                    }
                    if (c2dVar != null && f(c2dVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    c2d c2 = this.a.h.c();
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
            by3 by3Var = this.n;
            if (by3Var != null) {
                by3Var.cancel();
                this.n = null;
            }
            this.n = new by3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(c2d c2dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = c2dVar.e) == 1 || i == 2)) && c2dVar.b) {
            throw new z1d(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (c2dVar.c) {
            throw new z1d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (c2dVar.d) {
            throw new z1d(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = c2dVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new z1d(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(c2dVar.e));
            }
        }
        if (c2dVar.f) {
            throw new z1d(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = c2dVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new z1d(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new z1d(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!c2dVar.a) {
            throw new z1d(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = c2dVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new z1d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
