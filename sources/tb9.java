// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tb9 extends d7d {
    public boolean b;
    public b7d c;
    public final ArrayList d;
    public final bd8 e;
    public final Object f;
    public Timer h;
    public az3 n;
    public short r;
    public boolean s;

    public tb9(x6d x6dVar) {
        super("ReadingThread", x6dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = x6dVar.u;
    }

    @Override // d7d
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            y6d y6dVar = new y6d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            bl4 bl4Var = this.a.d;
            bl4Var.e(y6dVar);
            ArrayList arrayList = (ArrayList) bl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u75 u75Var = (u75) obj;
                try {
                    try {
                        u75Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    u75Var.getClass();
                }
            }
        }
        x6d x6dVar = this.a;
        b7d b7dVar = this.c;
        synchronized (x6dVar.g) {
            x6dVar.q = true;
            x6dVar.s = b7dVar;
            if (x6dVar.r) {
                x6dVar.d();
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
            u75 u75Var = (u75) obj;
            try {
                try {
                    u75Var.getClass();
                } catch (Throwable unused) {
                    u75Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        x6d x6dVar = this.a;
        x6dVar.getClass();
        bl4 bl4Var = x6dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = yk7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) bl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                u75 u75Var = (u75) obj;
                try {
                    try {
                        u75Var.b((x6d) bl4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    u75Var.getClass();
                }
            }
        } catch (Throwable th) {
            x6dVar.d.e(new y6d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) bl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                u75 u75Var2 = (u75) obj2;
                try {
                    try {
                        u75Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    u75Var2.getClass();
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
            az3 az3Var = this.n;
            if (az3Var != null) {
                az3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (y6d e) {
            x6d x6dVar = this.a;
            x6dVar.d.e(e);
            ArrayList arrayList = (ArrayList) x6dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u75 u75Var = (u75) obj;
                try {
                    try {
                        u75Var.getClass();
                    } catch (Throwable unused) {
                        u75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            x6dVar.g(b7d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(b7d b7dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            u75 u75Var = (u75) obj;
            try {
                try {
                    u75Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                u75Var.getClass();
            }
        }
        int i3 = b7dVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            x6d x6dVar = this.a;
            ArrayList arrayList3 = (ArrayList) x6dVar.d.u();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                u75 u75Var2 = (u75) obj2;
                try {
                    try {
                        u75Var2.getClass();
                    } catch (Throwable unused3) {
                        u75Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(b7dVar);
            if (b7dVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((b7d) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    y6d y6dVar = new y6d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.e(y6dVar);
                    ArrayList arrayList4 = (ArrayList) x6dVar.d.u();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        u75 u75Var3 = (u75) obj4;
                        try {
                            try {
                                u75Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            u75Var3.getClass();
                        }
                    }
                    x6dVar.g(b7d.a(1009, y6dVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((b7d) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((b7d) arrayList2.get(0)).e == 1) {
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
                u75 u75Var4 = (u75) obj5;
                try {
                    try {
                        u75Var4.getClass();
                    } catch (Throwable unused7) {
                        u75Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (b7dVar.a) {
                byte[] bArr3 = b7dVar.g;
                if (this.e != null && b7dVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(b7dVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    e79 e79Var = this.a.b;
                    this.c = b7dVar;
                    synchronized (e79Var) {
                        int i7 = e79Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            e79Var.b = 4;
                            if (e79Var.c == 1) {
                                e79Var.c = 2;
                            }
                            this.a.g(b7dVar);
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
                        u75 u75Var5 = (u75) obj6;
                        try {
                            try {
                                u75Var5.getClass();
                            } catch (Throwable unused9) {
                                u75Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    x6d x6dVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) x6dVar2.d.u();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        u75 u75Var6 = (u75) obj7;
                        try {
                            try {
                                u75Var6.getClass();
                            } catch (Throwable unused11) {
                                u75Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = b7dVar.g;
                    b7d b7dVar2 = new b7d();
                    b7dVar2.a = true;
                    b7dVar2.e = 10;
                    b7dVar2.c(bArr4);
                    x6dVar2.g(b7dVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.u();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        u75 u75Var7 = (u75) obj8;
                        try {
                            try {
                                u75Var7.getClass();
                            } catch (Throwable unused13) {
                                u75Var7.getClass();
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
                u75 u75Var8 = (u75) obj9;
                try {
                    try {
                        u75Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    u75Var8.getClass();
                }
            }
            if (b7dVar.a) {
                byte[] bArr5 = b7dVar.g;
                if (this.e != null && b7dVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(b7dVar);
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
        y6d y6dVar;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    x6d x6dVar = this.a;
                    b7d b7dVar = null;
                    try {
                        b7d c = x6dVar.h.c();
                        j(c);
                        b7dVar = c;
                    } catch (InterruptedIOException e) {
                        if (!this.b) {
                            y6dVar = new y6d(24, "Interruption occurred while a frame was being read from the web socket: " + e.getMessage(), e);
                            e = y6dVar;
                            if (e instanceof xs7) {
                                this.s = true;
                                x6dVar.getClass();
                            } else {
                                this.a.d.e(e);
                                ArrayList arrayList = (ArrayList) x6dVar.d.u();
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    u75 u75Var = (u75) obj;
                                    try {
                                        try {
                                            u75Var.getClass();
                                        } catch (Throwable unused) {
                                            u75Var.getClass();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            F = xq8.F(e.a);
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
                            x6dVar.g(b7d.a(i2, e.getMessage()));
                        }
                    } catch (IOException e2) {
                        if (!this.b || !isInterrupted()) {
                            y6dVar = new y6d(25, "An I/O error occurred while a frame was being read from the web socket: " + e2.getMessage(), e2);
                            e = y6dVar;
                            if (e instanceof xs7) {
                            }
                            F = xq8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            x6dVar.g(b7d.a(i22, e.getMessage()));
                        }
                    } catch (y6d e3) {
                        e = e3;
                        if (e instanceof xs7) {
                        }
                        F = xq8.F(e.a);
                        int i222 = 1002;
                        if (F != 47) {
                        }
                        x6dVar.g(b7d.a(i222, e.getMessage()));
                    }
                    if (b7dVar != null && f(b7dVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    b7d c2 = this.a.h.c();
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
            az3 az3Var = this.n;
            if (az3Var != null) {
                az3Var.cancel();
                this.n = null;
            }
            this.n = new az3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(b7d b7dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = b7dVar.e) == 1 || i == 2)) && b7dVar.b) {
            throw new y6d(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (b7dVar.c) {
            throw new y6d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (b7dVar.d) {
            throw new y6d(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = b7dVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new y6d(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(b7dVar.e));
            }
        }
        if (b7dVar.f) {
            throw new y6d(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = b7dVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new y6d(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new y6d(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!b7dVar.a) {
            throw new y6d(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = b7dVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new y6d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
