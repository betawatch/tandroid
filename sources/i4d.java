// default package

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.URI;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class i4d {
    public final wsa a;
    public final c59 b;
    public final rda c;
    public final wj4 d;
    public final si8 e;
    public final si8 f;
    public wl6 h;
    public n4d i;
    public s99 j;
    public f9d k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public m4d s;
    public m4d t;
    public cb8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public i4d(boolean z, String str, String str2, String str3, wsa wsaVar) {
        this.a = wsaVar;
        c59 c59Var = new c59((byte) 6);
        c59Var.c = 1;
        c59Var.b = 1;
        this.b = c59Var;
        rda rdaVar = new rda();
        rdaVar.a = str;
        rdaVar.b = str2;
        rdaVar.c = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
        this.c = rdaVar;
        wj4 wj4Var = new wj4();
        wj4Var.c = new ArrayList();
        wj4Var.a = true;
        wj4Var.b = this;
        this.d = wj4Var;
        byte b = 16;
        this.e = new si8(this, "PingSender", new qi5(b));
        this.f = new si8(this, "PongSender", new qi5(b));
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
                r65 r65Var = (r65) obj;
                try {
                    try {
                        gl.d3(new bb7((Object) r65Var, r11.b, r65Var.a, r65Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        r65Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            c59 c59Var = this.b;
            if (c59Var.b != 1) {
                throw new j4d(1, "The current state of the WebSocket is not CREATED.");
            }
            c59Var.b = 2;
        }
        this.d.g();
        try {
            wsa wsaVar = this.a;
            try {
                wsaVar.a();
                h(wsaVar.g);
                ArrayList arrayList = this.l;
                cb8 cb8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        k4d k4dVar = (k4d) obj;
                        if (k4dVar instanceof cb8) {
                            cb8Var = (cb8) k4dVar;
                            break;
                        }
                    }
                }
                this.u = cb8Var;
                this.b.b = 3;
                this.d.g();
                i();
            } catch (j4d e) {
                Socket socket = wsaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (j4d e2) {
            Socket socket2 = this.a.g;
            if (socket2 != null) {
                try {
                    socket2.close();
                } catch (Throwable unused2) {
                }
            }
            this.b.b = 5;
            this.d.g();
            throw e2;
        }
    }

    public final void c() {
        synchronized (this.b) {
            int F = yo8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                c59 c59Var = this.b;
                c59Var.b = 4;
                if (c59Var.c == 1) {
                    c59Var.c = 3;
                }
                g(m4d.a(1000, null));
                this.d.g();
                j();
                return;
            }
            tt2 tt2Var = new tt2("FinishThread", this, i, b);
            wj4 wj4Var = tt2Var.a.d;
            if (wj4Var != null) {
                ArrayList arrayList = (ArrayList) wj4Var.u();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    r65 r65Var = (r65) obj;
                    try {
                        try {
                            r65Var.getClass();
                        } catch (Throwable unused) {
                            r65Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            tt2Var.start();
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
        this.d.g();
        wj4 wj4Var = this.d;
        m4d m4dVar = this.s;
        m4d m4dVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) wj4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            r65 r65Var = (r65) obj;
            try {
                try {
                    r65Var.a((i4d) wj4Var.b, m4dVar, m4dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                r65Var.getClass();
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
        si8 si8Var = this.e;
        synchronized (si8Var) {
        }
        si8Var.e();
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

    public final void g(m4d m4dVar) {
        if (m4dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    f9d f9dVar = this.k;
                    if (f9dVar == null) {
                        return;
                    }
                    f9dVar.e(m4dVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0317  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TreeMap h(Socket socket) {
        int i;
        k4d k4dVar;
        k4d k4dVar2;
        String str;
        try {
            byte b = 1;
            wl6 wl6Var = new wl6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                n4d n4dVar = new n4d(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                tj7.a.nextBytes(bArr);
                String a = q31.a(bArr);
                rda rdaVar = this.c;
                rdaVar.d = a;
                String o = sw6.o("GET ", (String) rdaVar.c, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) rdaVar.b});
                arrayList.add(rda.f);
                arrayList.add(rda.h);
                arrayList.add(rda.n);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) rdaVar.d});
                String str2 = (String) rdaVar.a;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + q31.a(tj7.a(str2))});
                }
                StringBuilder l = m00.l(o, "\r\n");
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    String[] strArr = (String[]) obj;
                    l.append(strArr[0]);
                    l.append(": ");
                    l.append(strArr[1]);
                    l.append("\r\n");
                }
                l.append("\r\n");
                String sb = l.toString();
                ArrayList arrayList2 = (ArrayList) this.d.u();
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    r65 r65Var = (r65) obj2;
                    try {
                        try {
                            r65Var.getClass();
                        } catch (Throwable unused) {
                            r65Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    n4dVar.write(tj7.a(sb));
                    n4dVar.flush();
                    fo3 fo3Var = new fo3((Object) this, (byte) 10);
                    try {
                        String b2 = tj7.b(wl6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new j4d(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            ql5 ql5Var = new ql5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = tj7.b(wl6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            fo3.O(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new j4d(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                fo3.O(sb2.toString(), treeMap);
                            }
                            if (ql5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        wl6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new ay7(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + ql5Var, ql5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new ay7(10, "The opening handshake response does not contain 'Upgrade' header.", ql5Var);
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
                                            throw new ay7(12, "The opening handshake response does not contain 'Connection' header.", ql5Var);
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
                                                        throw new ay7(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", ql5Var);
                                                    }
                                                    try {
                                                        if (!q31.a(MessageDigest.getInstance("SHA-1").digest(tj7.a(of4.p(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new ay7(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", ql5Var);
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
                                                                        if (d6f.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                cb8 cb8Var = new cb8(str4);
                                                                                cb8Var.c = 32768;
                                                                                k4dVar2 = cb8Var;
                                                                            } else {
                                                                                k4dVar2 = new k4d(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (d6f.a(str5)) {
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
                                                                                        if (str == null || d6f.a(str)) {
                                                                                            if (!d6f.a(str5)) {
                                                                                                ue6.j("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !d6f.a(str)) {
                                                                                                ue6.j("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            k4dVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            k4dVar = k4dVar2;
                                                                            if (k4dVar != null) {
                                                                                throw new ay7(16, m00.i("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), ql5Var);
                                                                            }
                                                                            String str6 = k4dVar.a;
                                                                            rda rdaVar2 = ((i4d) fo3Var.b).c;
                                                                            if (str6 == null) {
                                                                                rdaVar2.getClass();
                                                                            }
                                                                            throw new ay7(17, m00.i("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), ql5Var);
                                                                        }
                                                                    }
                                                                }
                                                                k4dVar = null;
                                                                if (k4dVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        k4d k4dVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            k4d k4dVar4 = (k4d) obj3;
                                                            if (k4dVar4 instanceof cb8) {
                                                                if (k4dVar3 != null) {
                                                                    throw new ay7(18, m00.j("'", k4dVar3.a, "' extension and '", k4dVar4.a, "' extension conflict with each other."), ql5Var);
                                                                }
                                                                k4dVar3 = k4dVar4;
                                                            }
                                                        }
                                                        ((i4d) fo3Var.b).l = arrayList3;
                                                    }
                                                    fo3Var.V(ql5Var, treeMap);
                                                    this.h = wl6Var;
                                                    this.i = n4dVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new ay7(13, "'Upgrade' was not found in 'Connection' header.", ql5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new ay7(11, "'websocket' was not found in 'Upgrade' header.", ql5Var);
                        } catch (Exception unused6) {
                            throw new j4d(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new j4d(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new j4d(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new j4d(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new j4d(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        s99 s99Var = new s99(this);
        f9d f9dVar = new f9d(this);
        synchronized (this.g) {
            this.j = s99Var;
            this.k = f9dVar;
        }
        wj4 wj4Var = s99Var.a.d;
        int i = 0;
        if (wj4Var != null) {
            ArrayList arrayList = (ArrayList) wj4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                r65 r65Var = (r65) obj;
                try {
                    try {
                        r65Var.getClass();
                    } catch (Throwable unused) {
                        r65Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        wj4 wj4Var2 = f9dVar.a.d;
        if (wj4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) wj4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                r65 r65Var2 = (r65) obj2;
                try {
                    try {
                        r65Var2.getClass();
                    } catch (Throwable unused3) {
                        r65Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        s99Var.start();
        f9dVar.start();
    }

    public final void j() {
        s99 s99Var;
        f9d f9dVar;
        synchronized (this.g) {
            s99Var = this.j;
            f9dVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (s99Var != null) {
            s99Var.h();
        }
        if (f9dVar != null) {
            f9dVar.f();
        }
    }
}
