// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ql9 extends q4f {
    public boolean b;
    public o4f c;
    public final ArrayList d;
    public final km8 e;
    public final Object f;
    public Timer h;
    public t34 n;
    public short r;
    public boolean s;

    public ql9(k4f k4fVar) {
        super("ReadingThread", k4fVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = k4fVar.u;
    }

    @Override // q4f
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            l4f l4fVar = new l4f(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            lq4 lq4Var = this.a.d;
            lq4Var.d(l4fVar);
            ArrayList arrayList = (ArrayList) lq4Var.q();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                of5 of5Var = (of5) obj;
                try {
                    try {
                        of5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    of5Var.getClass();
                }
            }
        }
        k4f k4fVar = this.a;
        o4f o4fVar = this.c;
        synchronized (k4fVar.g) {
            k4fVar.q = true;
            k4fVar.s = o4fVar;
            if (k4fVar.r) {
                k4fVar.d();
            }
        }
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.a.d.q();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            of5 of5Var = (of5) obj;
            try {
                try {
                    of5Var.getClass();
                } catch (Throwable unused) {
                    of5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        k4f k4fVar = this.a;
        k4fVar.getClass();
        lq4 lq4Var = k4fVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = lt7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) lq4Var.q();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                of5 of5Var = (of5) obj;
                try {
                    try {
                        of5Var.b((k4f) lq4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    of5Var.getClass();
                }
            }
        } catch (Throwable th) {
            k4fVar.d.d(new l4f(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) lq4Var.q();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                of5 of5Var2 = (of5) obj2;
                try {
                    try {
                        of5Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    of5Var2.getClass();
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
            t34 t34Var = this.n;
            if (t34Var != null) {
                t34Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (l4f e) {
            k4f k4fVar = this.a;
            k4fVar.d.d(e);
            ArrayList arrayList = (ArrayList) k4fVar.d.q();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                of5 of5Var = (of5) obj;
                try {
                    try {
                        of5Var.getClass();
                    } catch (Throwable unused) {
                        of5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            k4fVar.g(o4f.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(o4f o4fVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.q();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            of5 of5Var = (of5) obj;
            try {
                try {
                    of5Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                of5Var.getClass();
            }
        }
        int i3 = o4fVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            k4f k4fVar = this.a;
            ArrayList arrayList3 = (ArrayList) k4fVar.d.q();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                of5 of5Var2 = (of5) obj2;
                try {
                    try {
                        of5Var2.getClass();
                    } catch (Throwable unused3) {
                        of5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(o4fVar);
            if (o4fVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((o4f) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    l4f l4fVar = new l4f(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.d(l4fVar);
                    ArrayList arrayList4 = (ArrayList) k4fVar.d.q();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        of5 of5Var3 = (of5) obj4;
                        try {
                            try {
                                of5Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            of5Var3.getClass();
                        }
                    }
                    k4fVar.g(o4f.a(1009, l4fVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((o4f) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((o4f) arrayList2.get(0)).e == 1) {
                    c(e2);
                } else {
                    b();
                }
                arrayList2.clear();
            }
            return true;
        }
        if (i3 == 1) {
            ArrayList arrayList5 = (ArrayList) this.a.d.q();
            int size5 = arrayList5.size();
            while (i < size5) {
                Object obj5 = arrayList5.get(i);
                i++;
                of5 of5Var4 = (of5) obj5;
                try {
                    try {
                        of5Var4.getClass();
                    } catch (Throwable unused7) {
                        of5Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (o4fVar.a) {
                byte[] bArr3 = o4fVar.g;
                if (this.e != null && o4fVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(o4fVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    bh9 bh9Var = this.a.b;
                    this.c = o4fVar;
                    synchronized (bh9Var) {
                        int i7 = bh9Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            bh9Var.b = 4;
                            if (bh9Var.c == 1) {
                                bh9Var.c = 2;
                            }
                            this.a.g(o4fVar);
                        }
                    }
                    if (z) {
                        this.a.d.e();
                    }
                    ArrayList arrayList6 = (ArrayList) this.a.d.q();
                    int size6 = arrayList6.size();
                    int i8 = 0;
                    while (i8 < size6) {
                        Object obj6 = arrayList6.get(i8);
                        i8++;
                        of5 of5Var5 = (of5) obj6;
                        try {
                            try {
                                of5Var5.getClass();
                            } catch (Throwable unused9) {
                                of5Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    k4f k4fVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) k4fVar2.d.q();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        of5 of5Var6 = (of5) obj7;
                        try {
                            try {
                                of5Var6.getClass();
                            } catch (Throwable unused11) {
                                of5Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = o4fVar.g;
                    o4f o4fVar2 = new o4f();
                    o4fVar2.a = true;
                    o4fVar2.e = 10;
                    o4fVar2.c(bArr4);
                    k4fVar2.g(o4fVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.q();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        of5 of5Var7 = (of5) obj8;
                        try {
                            try {
                                of5Var7.getClass();
                            } catch (Throwable unused13) {
                                of5Var7.getClass();
                            }
                        } catch (Throwable unused14) {
                        }
                    }
                default:
                    return true;
            }
        } else {
            ArrayList arrayList9 = (ArrayList) this.a.d.q();
            int size9 = arrayList9.size();
            while (i < size9) {
                Object obj9 = arrayList9.get(i);
                i++;
                of5 of5Var8 = (of5) obj9;
                try {
                    try {
                        of5Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    of5Var8.getClass();
                }
            }
            if (o4fVar.a) {
                byte[] bArr5 = o4fVar.g;
                if (this.e != null && o4fVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(o4fVar);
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
        l4f l4fVar;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    k4f k4fVar = this.a;
                    o4f o4fVar = null;
                    try {
                        o4f d = k4fVar.h.d();
                        j(d);
                        o4fVar = d;
                    } catch (InterruptedIOException e) {
                        if (!this.b) {
                            l4fVar = new l4f(24, "Interruption occurred while a frame was being read from the web socket: " + e.getMessage(), e);
                            e = l4fVar;
                            if (e instanceof u18) {
                                this.s = true;
                                k4fVar.getClass();
                            } else {
                                this.a.d.d(e);
                                ArrayList arrayList = (ArrayList) k4fVar.d.q();
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    of5 of5Var = (of5) obj;
                                    try {
                                        try {
                                            of5Var.getClass();
                                        } catch (Throwable unused) {
                                            of5Var.getClass();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            F = g09.F(e.a);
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
                            k4fVar.g(o4f.a(i2, e.getMessage()));
                        }
                    } catch (IOException e2) {
                        if (!this.b || !isInterrupted()) {
                            l4fVar = new l4f(25, "An I/O error occurred while a frame was being read from the web socket: " + e2.getMessage(), e2);
                            e = l4fVar;
                            if (e instanceof u18) {
                            }
                            F = g09.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            k4fVar.g(o4f.a(i22, e.getMessage()));
                        }
                    } catch (l4f e3) {
                        e = e3;
                        if (e instanceof u18) {
                        }
                        F = g09.F(e.a);
                        int i222 = 1002;
                        if (F != 47) {
                        }
                        k4fVar.g(o4f.a(i222, e.getMessage()));
                    }
                    if (o4fVar != null && f(o4fVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    o4f d2 = this.a.h.d();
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
            t34 t34Var = this.n;
            if (t34Var != null) {
                t34Var.cancel();
                this.n = null;
            }
            this.n = new t34(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(o4f o4fVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = o4fVar.e) == 1 || i == 2)) && o4fVar.b) {
            throw new l4f(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (o4fVar.c) {
            throw new l4f(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (o4fVar.d) {
            throw new l4f(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = o4fVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new l4f(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(o4fVar.e));
            }
        }
        if (o4fVar.f) {
            throw new l4f(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = o4fVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new l4f(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new l4f(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!o4fVar.a) {
            throw new l4f(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = o4fVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new l4f(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
