// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gf9 extends k0g {
    public boolean b;
    public i0g c;
    public final ArrayList d;
    public final yg8 e;
    public final Object f;
    public Timer h;
    public s04 n;
    public short r;
    public boolean s;

    public gf9(e0g e0gVar) {
        super("ReadingThread", e0gVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = e0gVar.u;
    }

    @Override // k0g
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            f0g f0gVar = new f0g(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            tm4 tm4Var = this.a.d;
            tm4Var.e(f0gVar);
            ArrayList arrayList = (ArrayList) tm4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ob5 ob5Var = (ob5) obj;
                try {
                    try {
                        ob5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    ob5Var.getClass();
                }
            }
        }
        e0g e0gVar = this.a;
        i0g i0gVar = this.c;
        synchronized (e0gVar.g) {
            e0gVar.q = true;
            e0gVar.s = i0gVar;
            if (e0gVar.r) {
                e0gVar.d();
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
            ob5 ob5Var = (ob5) obj;
            try {
                try {
                    ob5Var.getClass();
                } catch (Throwable unused) {
                    ob5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        e0g e0gVar = this.a;
        e0gVar.getClass();
        tm4 tm4Var = e0gVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = bo7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) tm4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ob5 ob5Var = (ob5) obj;
                try {
                    try {
                        ob5Var.b((e0g) tm4Var.c, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    ob5Var.getClass();
                }
            }
        } catch (Throwable th) {
            e0gVar.d.e(new f0g(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) tm4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ob5 ob5Var2 = (ob5) obj2;
                try {
                    try {
                        ob5Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    ob5Var2.getClass();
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
            s04 s04Var = this.n;
            if (s04Var != null) {
                s04Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (f0g e) {
            e0g e0gVar = this.a;
            e0gVar.d.e(e);
            ArrayList arrayList = (ArrayList) e0gVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ob5 ob5Var = (ob5) obj;
                try {
                    try {
                        ob5Var.getClass();
                    } catch (Throwable unused) {
                        ob5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            e0gVar.g(i0g.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(i0g i0gVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ob5 ob5Var = (ob5) obj;
            try {
                try {
                    ob5Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                ob5Var.getClass();
            }
        }
        int i3 = i0gVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            e0g e0gVar = this.a;
            ArrayList arrayList3 = (ArrayList) e0gVar.d.u();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                ob5 ob5Var2 = (ob5) obj2;
                try {
                    try {
                        ob5Var2.getClass();
                    } catch (Throwable unused3) {
                        ob5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(i0gVar);
            if (i0gVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((i0g) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    f0g f0gVar = new f0g(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.e(f0gVar);
                    ArrayList arrayList4 = (ArrayList) e0gVar.d.u();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        ob5 ob5Var3 = (ob5) obj4;
                        try {
                            try {
                                ob5Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            ob5Var3.getClass();
                        }
                    }
                    e0gVar.g(i0g.a(1009, f0gVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((i0g) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((i0g) arrayList2.get(0)).e == 1) {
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
                ob5 ob5Var4 = (ob5) obj5;
                try {
                    try {
                        ob5Var4.getClass();
                    } catch (Throwable unused7) {
                        ob5Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (i0gVar.a) {
                byte[] bArr3 = i0gVar.g;
                if (this.e != null && i0gVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(i0gVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    ua9 ua9Var = this.a.b;
                    this.c = i0gVar;
                    synchronized (ua9Var) {
                        int i7 = ua9Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            ua9Var.b = 4;
                            if (ua9Var.c == 1) {
                                ua9Var.c = 2;
                            }
                            this.a.g(i0gVar);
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
                        ob5 ob5Var5 = (ob5) obj6;
                        try {
                            try {
                                ob5Var5.getClass();
                            } catch (Throwable unused9) {
                                ob5Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    e0g e0gVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) e0gVar2.d.u();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        ob5 ob5Var6 = (ob5) obj7;
                        try {
                            try {
                                ob5Var6.getClass();
                            } catch (Throwable unused11) {
                                ob5Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = i0gVar.g;
                    i0g i0gVar2 = new i0g();
                    i0gVar2.a = true;
                    i0gVar2.e = 10;
                    i0gVar2.c(bArr4);
                    e0gVar2.g(i0gVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.u();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        ob5 ob5Var7 = (ob5) obj8;
                        try {
                            try {
                                ob5Var7.getClass();
                            } catch (Throwable unused13) {
                                ob5Var7.getClass();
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
                ob5 ob5Var8 = (ob5) obj9;
                try {
                    try {
                        ob5Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    ob5Var8.getClass();
                }
            }
            if (i0gVar.a) {
                byte[] bArr5 = i0gVar.g;
                if (this.e != null && i0gVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(i0gVar);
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
        f0g f0gVar;
        f0g e;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    e0g e0gVar = this.a;
                    i0g i0gVar = null;
                    try {
                        i0g d = e0gVar.h.d();
                        j(d);
                        i0gVar = d;
                    } catch (f0g e2) {
                        e = e2;
                        if (e instanceof jw7) {
                            this.s = true;
                            e0gVar.getClass();
                        } else {
                            this.a.d.e(e);
                            ArrayList arrayList = (ArrayList) e0gVar.d.u();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                ob5 ob5Var = (ob5) obj;
                                try {
                                    try {
                                        ob5Var.getClass();
                                    } catch (Throwable unused) {
                                        ob5Var.getClass();
                                    }
                                } catch (Throwable unused2) {
                                }
                            }
                        }
                        F = nu8.F(e.a);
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
                        e0gVar.g(i0g.a(i2, e.getMessage()));
                    } catch (InterruptedIOException e3) {
                        if (!this.b) {
                            f0gVar = new f0g(24, "Interruption occurred while a frame was being read from the web socket: " + e3.getMessage(), e3);
                            e = f0gVar;
                            if (e instanceof jw7) {
                            }
                            F = nu8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            e0gVar.g(i0g.a(i22, e.getMessage()));
                        }
                    } catch (IOException e4) {
                        if (!this.b || !isInterrupted()) {
                            f0gVar = new f0g(25, "An I/O error occurred while a frame was being read from the web socket: " + e4.getMessage(), e4);
                            e = f0gVar;
                            if (e instanceof jw7) {
                            }
                            F = nu8.F(e.a);
                            int i222 = 1002;
                            if (F != 47) {
                            }
                            e0gVar.g(i0g.a(i222, e.getMessage()));
                        }
                    }
                    if (i0gVar != null && f(i0gVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    i0g d2 = this.a.h.d();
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
            s04 s04Var = this.n;
            if (s04Var != null) {
                s04Var.cancel();
                this.n = null;
            }
            this.n = new s04(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(i0g i0gVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = i0gVar.e) == 1 || i == 2)) && i0gVar.b) {
            throw new f0g(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (i0gVar.c) {
            throw new f0g(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (i0gVar.d) {
            throw new f0g(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = i0gVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new f0g(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(i0gVar.e));
            }
        }
        if (i0gVar.f) {
            throw new f0g(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = i0gVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new f0g(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new f0g(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!i0gVar.a) {
            throw new f0g(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = i0gVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new f0g(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
