// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ae9 extends q9d {
    public boolean b;
    public o9d c;
    public final ArrayList d;
    public final gf8 e;
    public final Object f;
    public Timer h;
    public uz3 n;
    public short r;
    public boolean s;

    public ae9(k9d k9dVar) {
        super("ReadingThread", k9dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = k9dVar.u;
    }

    @Override // q9d
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            l9d l9dVar = new l9d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            tl4 tl4Var = this.a.d;
            tl4Var.d(l9dVar);
            ArrayList arrayList = (ArrayList) tl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                v95 v95Var = (v95) obj;
                try {
                    try {
                        v95Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    v95Var.getClass();
                }
            }
        }
        k9d k9dVar = this.a;
        o9d o9dVar = this.c;
        synchronized (k9dVar.g) {
            k9dVar.q = true;
            k9dVar.s = o9dVar;
            if (k9dVar.r) {
                k9dVar.d();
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
            v95 v95Var = (v95) obj;
            try {
                try {
                    v95Var.getClass();
                } catch (Throwable unused) {
                    v95Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        k9d k9dVar = this.a;
        k9dVar.getClass();
        tl4 tl4Var = k9dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = um7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) tl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                v95 v95Var = (v95) obj;
                try {
                    try {
                        v95Var.b((k9d) tl4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    v95Var.getClass();
                }
            }
        } catch (Throwable th) {
            k9dVar.d.d(new l9d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) tl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                v95 v95Var2 = (v95) obj2;
                try {
                    try {
                        v95Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    v95Var2.getClass();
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
            uz3 uz3Var = this.n;
            if (uz3Var != null) {
                uz3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (l9d e) {
            k9d k9dVar = this.a;
            k9dVar.d.d(e);
            ArrayList arrayList = (ArrayList) k9dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                v95 v95Var = (v95) obj;
                try {
                    try {
                        v95Var.getClass();
                    } catch (Throwable unused) {
                        v95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            k9dVar.g(o9d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(o9d o9dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            v95 v95Var = (v95) obj;
            try {
                try {
                    v95Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                v95Var.getClass();
            }
        }
        int i3 = o9dVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            k9d k9dVar = this.a;
            ArrayList arrayList3 = (ArrayList) k9dVar.d.u();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                v95 v95Var2 = (v95) obj2;
                try {
                    try {
                        v95Var2.getClass();
                    } catch (Throwable unused3) {
                        v95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(o9dVar);
            if (o9dVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((o9d) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    l9d l9dVar = new l9d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.d(l9dVar);
                    ArrayList arrayList4 = (ArrayList) k9dVar.d.u();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        v95 v95Var3 = (v95) obj4;
                        try {
                            try {
                                v95Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            v95Var3.getClass();
                        }
                    }
                    k9dVar.g(o9d.a(1009, l9dVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((o9d) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((o9d) arrayList2.get(0)).e == 1) {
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
                v95 v95Var4 = (v95) obj5;
                try {
                    try {
                        v95Var4.getClass();
                    } catch (Throwable unused7) {
                        v95Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (o9dVar.a) {
                byte[] bArr3 = o9dVar.g;
                if (this.e != null && o9dVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(o9dVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    l99 l99Var = this.a.b;
                    this.c = o9dVar;
                    synchronized (l99Var) {
                        int i7 = l99Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            l99Var.b = 4;
                            if (l99Var.c == 1) {
                                l99Var.c = 2;
                            }
                            this.a.g(o9dVar);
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
                        v95 v95Var5 = (v95) obj6;
                        try {
                            try {
                                v95Var5.getClass();
                            } catch (Throwable unused9) {
                                v95Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    k9d k9dVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) k9dVar2.d.u();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        v95 v95Var6 = (v95) obj7;
                        try {
                            try {
                                v95Var6.getClass();
                            } catch (Throwable unused11) {
                                v95Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = o9dVar.g;
                    o9d o9dVar2 = new o9d();
                    o9dVar2.a = true;
                    o9dVar2.e = 10;
                    o9dVar2.c(bArr4);
                    k9dVar2.g(o9dVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.u();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        v95 v95Var7 = (v95) obj8;
                        try {
                            try {
                                v95Var7.getClass();
                            } catch (Throwable unused13) {
                                v95Var7.getClass();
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
                v95 v95Var8 = (v95) obj9;
                try {
                    try {
                        v95Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    v95Var8.getClass();
                }
            }
            if (o9dVar.a) {
                byte[] bArr5 = o9dVar.g;
                if (this.e != null && o9dVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(o9dVar);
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
        l9d l9dVar;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    k9d k9dVar = this.a;
                    o9d o9dVar = null;
                    try {
                        o9d c = k9dVar.h.c();
                        j(c);
                        o9dVar = c;
                    } catch (InterruptedIOException e) {
                        if (!this.b) {
                            l9dVar = new l9d(24, "Interruption occurred while a frame was being read from the web socket: " + e.getMessage(), e);
                            e = l9dVar;
                            if (e instanceof tu7) {
                                this.s = true;
                                k9dVar.getClass();
                            } else {
                                this.a.d.d(e);
                                ArrayList arrayList = (ArrayList) k9dVar.d.u();
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    v95 v95Var = (v95) obj;
                                    try {
                                        try {
                                            v95Var.getClass();
                                        } catch (Throwable unused) {
                                            v95Var.getClass();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            F = zs8.F(e.a);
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
                            k9dVar.g(o9d.a(i2, e.getMessage()));
                        }
                    } catch (IOException e2) {
                        if (!this.b || !isInterrupted()) {
                            l9dVar = new l9d(25, "An I/O error occurred while a frame was being read from the web socket: " + e2.getMessage(), e2);
                            e = l9dVar;
                            if (e instanceof tu7) {
                            }
                            F = zs8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            k9dVar.g(o9d.a(i22, e.getMessage()));
                        }
                    } catch (l9d e3) {
                        e = e3;
                        if (e instanceof tu7) {
                        }
                        F = zs8.F(e.a);
                        int i222 = 1002;
                        if (F != 47) {
                        }
                        k9dVar.g(o9d.a(i222, e.getMessage()));
                    }
                    if (o9dVar != null && f(o9dVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    o9d c2 = this.a.h.c();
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
            uz3 uz3Var = this.n;
            if (uz3Var != null) {
                uz3Var.cancel();
                this.n = null;
            }
            this.n = new uz3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(o9d o9dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = o9dVar.e) == 1 || i == 2)) && o9dVar.b) {
            throw new l9d(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (o9dVar.c) {
            throw new l9d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (o9dVar.d) {
            throw new l9d(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = o9dVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new l9d(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(o9dVar.e));
            }
        }
        if (o9dVar.f) {
            throw new l9d(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = o9dVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new l9d(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new l9d(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!o9dVar.a) {
            throw new l9d(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = o9dVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new l9d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
