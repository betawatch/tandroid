// default package

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class t9d {
    public final nxa a;
    public final o99 b;
    public final zha c;
    public final vl4 d;
    public final ym8 e;
    public final ym8 f;
    public jp6 h;
    public y9d i;
    public de9 j;
    public med k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public x9d s;
    public x9d t;
    public jf8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public t9d(boolean z, String str, String str2, String str3, nxa nxaVar) {
        this.a = nxaVar;
        o99 o99Var = new o99((byte) 6);
        o99Var.c = 1;
        o99Var.b = 1;
        this.b = o99Var;
        this.c = new zha(str, str2, str3, z);
        vl4 vl4Var = new vl4();
        vl4Var.c = new ArrayList();
        vl4Var.a = true;
        vl4Var.b = this;
        this.d = vl4Var;
        byte b = 16;
        this.e = new ym8(this, "PingSender", new zl5(b));
        this.f = new ym8(this, "PongSender", new zl5(b));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            ArrayList arrayList = (ArrayList) this.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                x95 x95Var = (x95) obj;
                try {
                    try {
                        bm.f3(new ge7((Object) x95Var, r11.b, x95Var.a, x95Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        x95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            o99 o99Var = this.b;
            if (o99Var.b != 1) {
                throw new u9d(1, "The current state of the WebSocket is not CREATED.");
            }
            o99Var.b = 2;
        }
        this.d.f();
        try {
            nxa nxaVar = this.a;
            try {
                nxaVar.a();
                h(nxaVar.g);
                ArrayList arrayList = this.l;
                jf8 jf8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        v9d v9dVar = (v9d) obj;
                        if (v9dVar instanceof jf8) {
                            jf8Var = (jf8) v9dVar;
                            break;
                        }
                    }
                }
                this.u = jf8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (u9d e) {
                Socket socket = nxaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (u9d e2) {
            Socket socket2 = this.a.g;
            if (socket2 != null) {
                try {
                    socket2.close();
                } catch (Throwable unused2) {
                }
            }
            this.b.b = 5;
            this.d.f();
            throw e2;
        }
    }

    public final void c() {
        synchronized (this.b) {
            int F = ct8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                o99 o99Var = this.b;
                o99Var.b = 4;
                if (o99Var.c == 1) {
                    o99Var.c = 3;
                }
                g(x9d.a(1000, null));
                this.d.f();
                j();
                return;
            }
            gv2 gv2Var = new gv2("FinishThread", this, i, b);
            vl4 vl4Var = gv2Var.a.d;
            if (vl4Var != null) {
                ArrayList arrayList = (ArrayList) vl4Var.u();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    x95 x95Var = (x95) obj;
                    try {
                        try {
                            x95Var.getClass();
                        } catch (Throwable unused) {
                            x95Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            gv2Var.start();
        }
    }

    public final void d() {
        this.e.g();
        this.f.g();
        Socket socket = this.a.g;
        if (socket != null) {
            try {
                socket.close();
            } catch (Throwable unused) {
            }
        }
        synchronized (this.b) {
            this.b.b = 5;
        }
        this.d.f();
        vl4 vl4Var = this.d;
        x9d x9dVar = this.s;
        x9d x9dVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) vl4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            x95 x95Var = (x95) obj;
            try {
                try {
                    x95Var.a((t9d) vl4Var.b, x9dVar, x9dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                x95Var.getClass();
            }
        }
    }

    public final void e() {
        boolean z;
        synchronized (this.g) {
            this.o = true;
            z = this.p;
        }
        a();
        if (z) {
            f();
        }
    }

    public final void f() {
        ym8 ym8Var = this.e;
        synchronized (ym8Var) {
        }
        ym8Var.e();
        this.f.f();
    }

    public final void finalize() {
        boolean z;
        synchronized (this.b) {
            z = this.b.b == 1;
        }
        if (z) {
            d();
        }
        super.finalize();
    }

    public final void g(x9d x9dVar) {
        if (x9dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    med medVar = this.k;
                    if (medVar == null) {
                        return;
                    }
                    medVar.e(x9dVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0315  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TreeMap h(Socket socket) {
        int i;
        v9d v9dVar;
        v9d v9dVar2;
        String str;
        try {
            byte b = 1;
            jp6 jp6Var = new jp6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                y9d y9dVar = new y9d(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                xm7.a.nextBytes(bArr);
                String a = n41.a(bArr);
                zha zhaVar = this.c;
                zhaVar.e = a;
                String x = io4.x("GET ", (String) zhaVar.d, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) zhaVar.c});
                arrayList.add(zha.h);
                arrayList.add(zha.n);
                arrayList.add(zha.r);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) zhaVar.e});
                String str2 = (String) zhaVar.b;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + n41.a(xm7.a(str2))});
                }
                StringBuilder m = o40.m(x, "\r\n");
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    String[] strArr = (String[]) obj;
                    m.append(strArr[0]);
                    m.append(": ");
                    m.append(strArr[1]);
                    m.append("\r\n");
                }
                m.append("\r\n");
                String sb = m.toString();
                ArrayList arrayList2 = (ArrayList) this.d.u();
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    x95 x95Var = (x95) obj2;
                    try {
                        try {
                            x95Var.getClass();
                        } catch (Throwable unused) {
                            x95Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    y9dVar.write(xm7.a(sb));
                    y9dVar.flush();
                    v64 v64Var = new v64(this);
                    try {
                        String b2 = xm7.b(jp6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new u9d(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            yo5 yo5Var = new yo5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = xm7.b(jp6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            v64.o0(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new u9d(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                v64.o0(sb2.toString(), treeMap);
                            }
                            if (yo5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        jp6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new f28(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + yo5Var, yo5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new f28(10, "The opening handshake response does not contain 'Upgrade' header.", yo5Var);
                            }
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                String[] split = ((String) it.next()).split("\\s*,\\s*");
                                int length = split.length;
                                int i5 = 0;
                                while (i5 < length) {
                                    if ("websocket".equalsIgnoreCase(split[i5])) {
                                        List list2 = (List) treeMap.get("Connection");
                                        if (list2 == null || list2.size() == 0) {
                                            throw new f28(12, "The opening handshake response does not contain 'Connection' header.", yo5Var);
                                        }
                                        Iterator it2 = list2.iterator();
                                        while (it2.hasNext()) {
                                            String[] split2 = ((String) it2.next()).split("\\s*,\\s*");
                                            int length2 = split2.length;
                                            int i6 = 0;
                                            while (i6 < length2) {
                                                if ("Upgrade".equalsIgnoreCase(split2[i6])) {
                                                    List list3 = (List) treeMap.get("Sec-WebSocket-Accept");
                                                    if (list3 == null) {
                                                        throw new f28(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", yo5Var);
                                                    }
                                                    try {
                                                        if (!n41.a(MessageDigest.getInstance("SHA-1").digest(xm7.a(io4.o(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new f28(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", yo5Var);
                                                        }
                                                    } catch (Exception unused5) {
                                                    }
                                                    List list4 = (List) treeMap.get("Sec-WebSocket-Extensions");
                                                    if (list4 != null && list4.size() != 0) {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        Iterator it3 = list4.iterator();
                                                        while (it3.hasNext()) {
                                                            String[] split3 = ((String) it3.next()).split("\\s*,\\s*");
                                                            if (split3.length > 0) {
                                                                String str3 = split3[0];
                                                                if (str3 != null) {
                                                                    String[] split4 = str3.trim().split("\\s*;\\s*");
                                                                    if (split4.length != 0) {
                                                                        String str4 = split4[0];
                                                                        if (rbf.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                jf8 jf8Var = new jf8(str4);
                                                                                jf8Var.c = 32768;
                                                                                v9dVar2 = jf8Var;
                                                                            } else {
                                                                                v9dVar2 = new v9d(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (rbf.a(str5)) {
                                                                                        if (split5.length != 2 || (str = split5[b]) == null) {
                                                                                            str = null;
                                                                                        } else {
                                                                                            int length3 = str.length();
                                                                                            if (length3 >= 2 && str.charAt(0) == '\"') {
                                                                                                int i8 = length3 - 1;
                                                                                                if (str.charAt(i8) == '\"') {
                                                                                                    str = str.substring(b, i8);
                                                                                                    if (str.indexOf(92) >= 0) {
                                                                                                        int length4 = str.length();
                                                                                                        StringBuilder sb3 = new StringBuilder();
                                                                                                        boolean z = false;
                                                                                                        for (int i9 = 0; i9 < length4; i9++) {
                                                                                                            char charAt2 = str.charAt(i9);
                                                                                                            if (charAt2 != '\\' || z) {
                                                                                                                sb3.append(charAt2);
                                                                                                                z = false;
                                                                                                            } else {
                                                                                                                z = true;
                                                                                                            }
                                                                                                        }
                                                                                                        str = sb3.toString();
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (str == null || rbf.a(str)) {
                                                                                            if (!rbf.a(str5)) {
                                                                                                gi6.j("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !rbf.a(str)) {
                                                                                                gi6.j("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            v9dVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            v9dVar = v9dVar2;
                                                                            if (v9dVar != null) {
                                                                                throw new f28(16, o40.j("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), yo5Var);
                                                                            }
                                                                            String str6 = v9dVar.a;
                                                                            zha zhaVar2 = ((t9d) v64Var.a).c;
                                                                            if (str6 == null) {
                                                                                zhaVar2.getClass();
                                                                            }
                                                                            throw new f28(17, o40.j("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), yo5Var);
                                                                        }
                                                                    }
                                                                }
                                                                v9dVar = null;
                                                                if (v9dVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        v9d v9dVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            v9d v9dVar4 = (v9d) obj3;
                                                            if (v9dVar4 instanceof jf8) {
                                                                if (v9dVar3 != null) {
                                                                    throw new f28(18, o40.k("'", v9dVar3.a, "' extension and '", v9dVar4.a, "' extension conflict with each other."), yo5Var);
                                                                }
                                                                v9dVar3 = v9dVar4;
                                                            }
                                                        }
                                                        ((t9d) v64Var.a).l = arrayList3;
                                                    }
                                                    v64Var.z0(yo5Var, treeMap);
                                                    this.h = jp6Var;
                                                    this.i = y9dVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new f28(13, "'Upgrade' was not found in 'Connection' header.", yo5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new f28(11, "'websocket' was not found in 'Upgrade' header.", yo5Var);
                        } catch (Exception unused6) {
                            throw new u9d(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new u9d(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new u9d(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new u9d(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new u9d(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        de9 de9Var = new de9(this);
        med medVar = new med(this);
        synchronized (this.g) {
            this.j = de9Var;
            this.k = medVar;
        }
        vl4 vl4Var = de9Var.a.d;
        int i = 0;
        if (vl4Var != null) {
            ArrayList arrayList = (ArrayList) vl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                x95 x95Var = (x95) obj;
                try {
                    try {
                        x95Var.getClass();
                    } catch (Throwable unused) {
                        x95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        vl4 vl4Var2 = medVar.a.d;
        if (vl4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) vl4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                x95 x95Var2 = (x95) obj2;
                try {
                    try {
                        x95Var2.getClass();
                    } catch (Throwable unused3) {
                        x95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        de9Var.start();
        medVar.start();
    }

    public final void j() {
        de9 de9Var;
        med medVar;
        synchronized (this.g) {
            de9Var = this.j;
            medVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (de9Var != null) {
            de9Var.h();
        }
        if (medVar != null) {
            medVar.f();
        }
    }
}
