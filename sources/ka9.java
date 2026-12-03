// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ka9 extends n5d {
    public boolean b;
    public l5d c;
    public final ArrayList d;
    public final sb8 e;
    public final Object f;
    public Timer h;
    public yy3 n;
    public short r;
    public boolean s;

    public ka9(h5d h5dVar) {
        super("ReadingThread", h5dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = h5dVar.u;
    }

    @Override // n5d
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            i5d i5dVar = new i5d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            pk4 pk4Var = this.a.d;
            pk4Var.f(i5dVar);
            ArrayList arrayList = (ArrayList) pk4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                k75 k75Var = (k75) obj;
                try {
                    try {
                        k75Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    k75Var.getClass();
                }
            }
        }
        h5d h5dVar = this.a;
        l5d l5dVar = this.c;
        synchronized (h5dVar.g) {
            h5dVar.q = true;
            h5dVar.s = l5dVar;
            if (h5dVar.r) {
                h5dVar.d();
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
            k75 k75Var = (k75) obj;
            try {
                try {
                    k75Var.getClass();
                } catch (Throwable unused) {
                    k75Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        h5d h5dVar = this.a;
        h5dVar.getClass();
        pk4 pk4Var = h5dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = mk7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) pk4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                k75 k75Var = (k75) obj;
                try {
                    try {
                        k75Var.b((h5d) pk4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    k75Var.getClass();
                }
            }
        } catch (Throwable th) {
            h5dVar.d.f(new i5d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) pk4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                k75 k75Var2 = (k75) obj2;
                try {
                    try {
                        k75Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    k75Var2.getClass();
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
            yy3 yy3Var = this.n;
            if (yy3Var != null) {
                yy3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (i5d e) {
            h5d h5dVar = this.a;
            h5dVar.d.f(e);
            ArrayList arrayList = (ArrayList) h5dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                k75 k75Var = (k75) obj;
                try {
                    try {
                        k75Var.getClass();
                    } catch (Throwable unused) {
                        k75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            h5dVar.g(l5d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(l5d l5dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            k75 k75Var = (k75) obj;
            try {
                try {
                    k75Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                k75Var.getClass();
            }
        }
        int i3 = l5dVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            h5d h5dVar = this.a;
            ArrayList arrayList3 = (ArrayList) h5dVar.d.u();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                k75 k75Var2 = (k75) obj2;
                try {
                    try {
                        k75Var2.getClass();
                    } catch (Throwable unused3) {
                        k75Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(l5dVar);
            if (l5dVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((l5d) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    i5d i5dVar = new i5d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.f(i5dVar);
                    ArrayList arrayList4 = (ArrayList) h5dVar.d.u();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        k75 k75Var3 = (k75) obj4;
                        try {
                            try {
                                k75Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            k75Var3.getClass();
                        }
                    }
                    h5dVar.g(l5d.a(1009, i5dVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((l5d) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((l5d) arrayList2.get(0)).e == 1) {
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
                k75 k75Var4 = (k75) obj5;
                try {
                    try {
                        k75Var4.getClass();
                    } catch (Throwable unused7) {
                        k75Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (l5dVar.a) {
                byte[] bArr3 = l5dVar.g;
                if (this.e != null && l5dVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(l5dVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    v59 v59Var = this.a.b;
                    this.c = l5dVar;
                    synchronized (v59Var) {
                        int i7 = v59Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            v59Var.b = 4;
                            if (v59Var.c == 1) {
                                v59Var.c = 2;
                            }
                            this.a.g(l5dVar);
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
                        k75 k75Var5 = (k75) obj6;
                        try {
                            try {
                                k75Var5.getClass();
                            } catch (Throwable unused9) {
                                k75Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    h5d h5dVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) h5dVar2.d.u();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        k75 k75Var6 = (k75) obj7;
                        try {
                            try {
                                k75Var6.getClass();
                            } catch (Throwable unused11) {
                                k75Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = l5dVar.g;
                    l5d l5dVar2 = new l5d();
                    l5dVar2.a = true;
                    l5dVar2.e = 10;
                    l5dVar2.c(bArr4);
                    h5dVar2.g(l5dVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.u();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        k75 k75Var7 = (k75) obj8;
                        try {
                            try {
                                k75Var7.getClass();
                            } catch (Throwable unused13) {
                                k75Var7.getClass();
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
                k75 k75Var8 = (k75) obj9;
                try {
                    try {
                        k75Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    k75Var8.getClass();
                }
            }
            if (l5dVar.a) {
                byte[] bArr5 = l5dVar.g;
                if (this.e != null && l5dVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(l5dVar);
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
        i5d i5dVar;
        i5d e;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    h5d h5dVar = this.a;
                    l5d l5dVar = null;
                    try {
                        l5d c = h5dVar.h.c();
                        j(c);
                        l5dVar = c;
                    } catch (i5d e2) {
                        e = e2;
                        if (e instanceof jr7) {
                            this.s = true;
                            h5dVar.getClass();
                        } else {
                            this.a.d.f(e);
                            ArrayList arrayList = (ArrayList) h5dVar.d.u();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                k75 k75Var = (k75) obj;
                                try {
                                    try {
                                        k75Var.getClass();
                                    } catch (Throwable unused) {
                                        k75Var.getClass();
                                    }
                                } catch (Throwable unused2) {
                                }
                            }
                        }
                        F = np8.F(e.a);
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
                        h5dVar.g(l5d.a(i2, e.getMessage()));
                    } catch (InterruptedIOException e3) {
                        if (!this.b) {
                            i5dVar = new i5d(24, "Interruption occurred while a frame was being read from the web socket: " + e3.getMessage(), e3);
                            e = i5dVar;
                            if (e instanceof jr7) {
                            }
                            F = np8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            h5dVar.g(l5d.a(i22, e.getMessage()));
                        }
                    } catch (IOException e4) {
                        if (!this.b || !isInterrupted()) {
                            i5dVar = new i5d(25, "An I/O error occurred while a frame was being read from the web socket: " + e4.getMessage(), e4);
                            e = i5dVar;
                            if (e instanceof jr7) {
                            }
                            F = np8.F(e.a);
                            int i222 = 1002;
                            if (F != 47) {
                            }
                            h5dVar.g(l5d.a(i222, e.getMessage()));
                        }
                    }
                    if (l5dVar != null && f(l5dVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    l5d c2 = this.a.h.c();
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
            yy3 yy3Var = this.n;
            if (yy3Var != null) {
                yy3Var.cancel();
                this.n = null;
            }
            this.n = new yy3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(l5d l5dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = l5dVar.e) == 1 || i == 2)) && l5dVar.b) {
            throw new i5d(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (l5dVar.c) {
            throw new i5d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (l5dVar.d) {
            throw new i5d(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = l5dVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new i5d(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(l5dVar.e));
            }
        }
        if (l5dVar.f) {
            throw new i5d(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = l5dVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new i5d(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new i5d(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!l5dVar.a) {
            throw new i5d(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = l5dVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new i5d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
