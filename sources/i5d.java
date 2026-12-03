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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class i5d {
    public final qta a;
    public final w59 b;
    public final hea c;
    public final qk4 d;
    public final jj8 e;
    public final jj8 f;
    public rm6 h;
    public n5d i;
    public ma9 j;
    public ead k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public m5d s;
    public m5d t;
    public tb8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public i5d(boolean z, String str, String str2, String str3, qta qtaVar) {
        this.a = qtaVar;
        w59 w59Var = new w59((byte) 6);
        w59Var.c = 1;
        w59Var.b = 1;
        this.b = w59Var;
        hea heaVar = new hea();
        heaVar.a = str;
        heaVar.b = str2;
        heaVar.c = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
        this.c = heaVar;
        qk4 qk4Var = new qk4();
        qk4Var.c = new ArrayList();
        qk4Var.a = true;
        qk4Var.b = this;
        this.d = qk4Var;
        byte b = 16;
        this.e = new jj8(this, "PingSender", new lj5(b));
        this.f = new jj8(this, "PongSender", new lj5(b));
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
                m75 m75Var = (m75) obj;
                try {
                    try {
                        pl.e3(new ub7((Object) m75Var, r11.b, m75Var.a, m75Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        m75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            w59 w59Var = this.b;
            if (w59Var.b != 1) {
                throw new j5d(1, "The current state of the WebSocket is not CREATED.");
            }
            w59Var.b = 2;
        }
        this.d.g();
        try {
            qta qtaVar = this.a;
            try {
                qtaVar.a();
                h(qtaVar.g);
                ArrayList arrayList = this.l;
                tb8 tb8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        k5d k5dVar = (k5d) obj;
                        if (k5dVar instanceof tb8) {
                            tb8Var = (tb8) k5dVar;
                            break;
                        }
                    }
                }
                this.u = tb8Var;
                this.b.b = 3;
                this.d.g();
                i();
            } catch (j5d e) {
                Socket socket = qtaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (j5d e2) {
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
            int F = op8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                w59 w59Var = this.b;
                w59Var.b = 4;
                if (w59Var.c == 1) {
                    w59Var.c = 3;
                }
                g(m5d.a(1000, null));
                this.d.g();
                j();
                return;
            }
            mu2 mu2Var = new mu2("FinishThread", this, i, b);
            qk4 qk4Var = mu2Var.a.d;
            if (qk4Var != null) {
                ArrayList arrayList = (ArrayList) qk4Var.u();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    m75 m75Var = (m75) obj;
                    try {
                        try {
                            m75Var.getClass();
                        } catch (Throwable unused) {
                            m75Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            mu2Var.start();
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
        qk4 qk4Var = this.d;
        m5d m5dVar = this.s;
        m5d m5dVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) qk4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m75 m75Var = (m75) obj;
            try {
                try {
                    m75Var.a((i5d) qk4Var.b, m5dVar, m5dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                m75Var.getClass();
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
        jj8 jj8Var = this.e;
        synchronized (jj8Var) {
        }
        jj8Var.e();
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

    public final void g(m5d m5dVar) {
        if (m5dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    ead eadVar = this.k;
                    if (eadVar == null) {
                        return;
                    }
                    eadVar.e(m5dVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0315  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TreeMap h(Socket socket) {
        int i;
        k5d k5dVar;
        k5d k5dVar2;
        String str;
        try {
            byte b = 1;
            rm6 rm6Var = new rm6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                n5d n5dVar = new n5d(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                nk7.a.nextBytes(bArr);
                String a = d41.a(bArr);
                hea heaVar = this.c;
                heaVar.d = a;
                String x = en4.x("GET ", (String) heaVar.c, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) heaVar.b});
                arrayList.add(hea.f);
                arrayList.add(hea.h);
                arrayList.add(hea.n);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) heaVar.d});
                String str2 = (String) heaVar.a;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + d41.a(nk7.a(str2))});
                }
                StringBuilder l = a10.l(x, "\r\n");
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
                    m75 m75Var = (m75) obj2;
                    try {
                        try {
                            m75Var.getClass();
                        } catch (Throwable unused) {
                            m75Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    n5dVar.write(nk7.a(sb));
                    n5dVar.flush();
                    ap3 ap3Var = new ap3((Object) this, (byte) 9);
                    try {
                        String b2 = nk7.b(rm6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new j5d(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            lm5 lm5Var = new lm5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = nk7.b(rm6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            ap3.d0(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new j5d(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                ap3.d0(sb2.toString(), treeMap);
                            }
                            if (lm5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        rm6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new ry7(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + lm5Var, lm5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new ry7(10, "The opening handshake response does not contain 'Upgrade' header.", lm5Var);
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
                                            throw new ry7(12, "The opening handshake response does not contain 'Connection' header.", lm5Var);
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
                                                        throw new ry7(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", lm5Var);
                                                    }
                                                    try {
                                                        if (!d41.a(MessageDigest.getInstance("SHA-1").digest(nk7.a(en4.o(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new ry7(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", lm5Var);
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
                                                                        if (c7f.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                tb8 tb8Var = new tb8(str4);
                                                                                tb8Var.c = 32768;
                                                                                k5dVar2 = tb8Var;
                                                                            } else {
                                                                                k5dVar2 = new k5d(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (c7f.a(str5)) {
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
                                                                                        if (str == null || c7f.a(str)) {
                                                                                            if (!c7f.a(str5)) {
                                                                                                pf6.i("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !c7f.a(str)) {
                                                                                                pf6.i("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            k5dVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            k5dVar = k5dVar2;
                                                                            if (k5dVar != null) {
                                                                                throw new ry7(16, a10.i("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), lm5Var);
                                                                            }
                                                                            String str6 = k5dVar.a;
                                                                            hea heaVar2 = ((i5d) ap3Var.b).c;
                                                                            if (str6 == null) {
                                                                                heaVar2.getClass();
                                                                            }
                                                                            throw new ry7(17, a10.i("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), lm5Var);
                                                                        }
                                                                    }
                                                                }
                                                                k5dVar = null;
                                                                if (k5dVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        k5d k5dVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            k5d k5dVar4 = (k5d) obj3;
                                                            if (k5dVar4 instanceof tb8) {
                                                                if (k5dVar3 != null) {
                                                                    throw new ry7(18, a10.j("'", k5dVar3.a, "' extension and '", k5dVar4.a, "' extension conflict with each other."), lm5Var);
                                                                }
                                                                k5dVar3 = k5dVar4;
                                                            }
                                                        }
                                                        ((i5d) ap3Var.b).l = arrayList3;
                                                    }
                                                    ap3Var.j0(lm5Var, treeMap);
                                                    this.h = rm6Var;
                                                    this.i = n5dVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new ry7(13, "'Upgrade' was not found in 'Connection' header.", lm5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new ry7(11, "'websocket' was not found in 'Upgrade' header.", lm5Var);
                        } catch (Exception unused6) {
                            throw new j5d(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new j5d(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new j5d(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new j5d(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new j5d(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        ma9 ma9Var = new ma9(this);
        ead eadVar = new ead(this);
        synchronized (this.g) {
            this.j = ma9Var;
            this.k = eadVar;
        }
        qk4 qk4Var = ma9Var.a.d;
        int i = 0;
        if (qk4Var != null) {
            ArrayList arrayList = (ArrayList) qk4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                m75 m75Var = (m75) obj;
                try {
                    try {
                        m75Var.getClass();
                    } catch (Throwable unused) {
                        m75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        qk4 qk4Var2 = eadVar.a.d;
        if (qk4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) qk4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                m75 m75Var2 = (m75) obj2;
                try {
                    try {
                        m75Var2.getClass();
                    } catch (Throwable unused3) {
                        m75Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        ma9Var.start();
        eadVar.start();
    }

    public final void j() {
        ma9 ma9Var;
        ead eadVar;
        synchronized (this.g) {
            ma9Var = this.j;
            eadVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (ma9Var != null) {
            ma9Var.h();
        }
        if (eadVar != null) {
            eadVar.f();
        }
    }
}
