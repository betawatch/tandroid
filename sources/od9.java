// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class od9 extends pwf {
    public boolean b;
    public nwf c;
    public final ArrayList d;
    public final gf8 e;
    public final Object f;
    public Timer h;
    public r04 n;
    public short r;
    public boolean s;

    public od9(jwf jwfVar) {
        super("ReadingThread", jwfVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = jwfVar.u;
    }

    @Override // pwf
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            kwf kwfVar = new kwf(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            sm4 sm4Var = this.a.d;
            sm4Var.e(kwfVar);
            ArrayList arrayList = (ArrayList) sm4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                mb5 mb5Var = (mb5) obj;
                try {
                    try {
                        mb5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    mb5Var.getClass();
                }
            }
        }
        jwf jwfVar = this.a;
        nwf nwfVar = this.c;
        synchronized (jwfVar.g) {
            jwfVar.q = true;
            jwfVar.s = nwfVar;
            if (jwfVar.r) {
                jwfVar.d();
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
            mb5 mb5Var = (mb5) obj;
            try {
                try {
                    mb5Var.getClass();
                } catch (Throwable unused) {
                    mb5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        jwf jwfVar = this.a;
        jwfVar.getClass();
        sm4 sm4Var = jwfVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = wm7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) sm4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                mb5 mb5Var = (mb5) obj;
                try {
                    try {
                        mb5Var.b((jwf) sm4Var.c, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    mb5Var.getClass();
                }
            }
        } catch (Throwable th) {
            jwfVar.d.e(new kwf(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) sm4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                mb5 mb5Var2 = (mb5) obj2;
                try {
                    try {
                        mb5Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    mb5Var2.getClass();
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
            r04 r04Var = this.n;
            if (r04Var != null) {
                r04Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (kwf e) {
            jwf jwfVar = this.a;
            jwfVar.d.e(e);
            ArrayList arrayList = (ArrayList) jwfVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                mb5 mb5Var = (mb5) obj;
                try {
                    try {
                        mb5Var.getClass();
                    } catch (Throwable unused) {
                        mb5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            jwfVar.g(nwf.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(nwf nwfVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            mb5 mb5Var = (mb5) obj;
            try {
                try {
                    mb5Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                mb5Var.getClass();
            }
        }
        int i3 = nwfVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            jwf jwfVar = this.a;
            ArrayList arrayList3 = (ArrayList) jwfVar.d.u();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                mb5 mb5Var2 = (mb5) obj2;
                try {
                    try {
                        mb5Var2.getClass();
                    } catch (Throwable unused3) {
                        mb5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(nwfVar);
            if (nwfVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((nwf) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    kwf kwfVar = new kwf(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.e(kwfVar);
                    ArrayList arrayList4 = (ArrayList) jwfVar.d.u();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        mb5 mb5Var3 = (mb5) obj4;
                        try {
                            try {
                                mb5Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            mb5Var3.getClass();
                        }
                    }
                    jwfVar.g(nwf.a(1009, kwfVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((nwf) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((nwf) arrayList2.get(0)).e == 1) {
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
                mb5 mb5Var4 = (mb5) obj5;
                try {
                    try {
                        mb5Var4.getClass();
                    } catch (Throwable unused7) {
                        mb5Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (nwfVar.a) {
                byte[] bArr3 = nwfVar.g;
                if (this.e != null && nwfVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(nwfVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    b99 b99Var = this.a.b;
                    this.c = nwfVar;
                    synchronized (b99Var) {
                        int i7 = b99Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            b99Var.b = 4;
                            if (b99Var.c == 1) {
                                b99Var.c = 2;
                            }
                            this.a.g(nwfVar);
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
                        mb5 mb5Var5 = (mb5) obj6;
                        try {
                            try {
                                mb5Var5.getClass();
                            } catch (Throwable unused9) {
                                mb5Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    jwf jwfVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) jwfVar2.d.u();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        mb5 mb5Var6 = (mb5) obj7;
                        try {
                            try {
                                mb5Var6.getClass();
                            } catch (Throwable unused11) {
                                mb5Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = nwfVar.g;
                    nwf nwfVar2 = new nwf();
                    nwfVar2.a = true;
                    nwfVar2.e = 10;
                    nwfVar2.c(bArr4);
                    jwfVar2.g(nwfVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.u();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        mb5 mb5Var7 = (mb5) obj8;
                        try {
                            try {
                                mb5Var7.getClass();
                            } catch (Throwable unused13) {
                                mb5Var7.getClass();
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
                mb5 mb5Var8 = (mb5) obj9;
                try {
                    try {
                        mb5Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    mb5Var8.getClass();
                }
            }
            if (nwfVar.a) {
                byte[] bArr5 = nwfVar.g;
                if (this.e != null && nwfVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(nwfVar);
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
        kwf kwfVar;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    jwf jwfVar = this.a;
                    nwf nwfVar = null;
                    try {
                        nwf d = jwfVar.h.d();
                        j(d);
                        nwfVar = d;
                    } catch (InterruptedIOException e) {
                        if (!this.b) {
                            kwfVar = new kwf(24, "Interruption occurred while a frame was being read from the web socket: " + e.getMessage(), e);
                            e = kwfVar;
                            if (e instanceof dv7) {
                                this.s = true;
                                jwfVar.getClass();
                            } else {
                                this.a.d.e(e);
                                ArrayList arrayList = (ArrayList) jwfVar.d.u();
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    mb5 mb5Var = (mb5) obj;
                                    try {
                                        try {
                                            mb5Var.getClass();
                                        } catch (Throwable unused) {
                                            mb5Var.getClass();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            F = vs8.F(e.a);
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
                            jwfVar.g(nwf.a(i2, e.getMessage()));
                        }
                    } catch (IOException e2) {
                        if (!this.b || !isInterrupted()) {
                            kwfVar = new kwf(25, "An I/O error occurred while a frame was being read from the web socket: " + e2.getMessage(), e2);
                            e = kwfVar;
                            if (e instanceof dv7) {
                            }
                            F = vs8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            jwfVar.g(nwf.a(i22, e.getMessage()));
                        }
                    } catch (kwf e3) {
                        e = e3;
                        if (e instanceof dv7) {
                        }
                        F = vs8.F(e.a);
                        int i222 = 1002;
                        if (F != 47) {
                        }
                        jwfVar.g(nwf.a(i222, e.getMessage()));
                    }
                    if (nwfVar != null && f(nwfVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    nwf d2 = this.a.h.d();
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
            r04 r04Var = this.n;
            if (r04Var != null) {
                r04Var.cancel();
                this.n = null;
            }
            this.n = new r04(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(nwf nwfVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = nwfVar.e) == 1 || i == 2)) && nwfVar.b) {
            throw new kwf(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (nwfVar.c) {
            throw new kwf(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (nwfVar.d) {
            throw new kwf(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = nwfVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new kwf(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(nwfVar.e));
            }
        }
        if (nwfVar.f) {
            throw new kwf(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = nwfVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new kwf(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new kwf(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!nwfVar.a) {
            throw new kwf(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = nwfVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new kwf(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
