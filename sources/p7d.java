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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class p7d {
    public final bwa a;
    public final k89 b;
    public final mga c;
    public final hl4 d;
    public final vl8 e;
    public final vl8 f;
    public lo6 h;
    public u7d i;
    public yc9 j;
    public kcd k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public t7d s;
    public t7d t;
    public ee8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public p7d(boolean z, String str, String str2, String str3, bwa bwaVar) {
        this.a = bwaVar;
        k89 k89Var = new k89((byte) 6);
        k89Var.c = 1;
        k89Var.b = 1;
        this.b = k89Var;
        this.c = new mga(str, str2, str3, z);
        hl4 hl4Var = new hl4();
        hl4Var.c = new ArrayList();
        hl4Var.a = true;
        hl4Var.b = this;
        this.d = hl4Var;
        byte b = 16;
        this.e = new vl8(this, "PingSender", new cl5(b));
        this.f = new vl8(this, "PongSender", new cl5(b));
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
                e95 e95Var = (e95) obj;
                try {
                    try {
                        am.f3(new gd7((Object) e95Var, r11.b, e95Var.a, e95Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        e95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            k89 k89Var = this.b;
            if (k89Var.b != 1) {
                throw new q7d(1, "The current state of the WebSocket is not CREATED.");
            }
            k89Var.b = 2;
        }
        this.d.f();
        try {
            bwa bwaVar = this.a;
            try {
                bwaVar.a();
                h(bwaVar.g);
                ArrayList arrayList = this.l;
                ee8 ee8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        r7d r7dVar = (r7d) obj;
                        if (r7dVar instanceof ee8) {
                            ee8Var = (ee8) r7dVar;
                            break;
                        }
                    }
                }
                this.u = ee8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (q7d e) {
                Socket socket = bwaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (q7d e2) {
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
            int F = zr8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                k89 k89Var = this.b;
                k89Var.b = 4;
                if (k89Var.c == 1) {
                    k89Var.c = 3;
                }
                g(t7d.a(1000, null));
                this.d.f();
                j();
                return;
            }
            uu2 uu2Var = new uu2("FinishThread", this, i, b);
            hl4 hl4Var = uu2Var.a.d;
            if (hl4Var != null) {
                ArrayList arrayList = (ArrayList) hl4Var.u();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    e95 e95Var = (e95) obj;
                    try {
                        try {
                            e95Var.getClass();
                        } catch (Throwable unused) {
                            e95Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            uu2Var.start();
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
        hl4 hl4Var = this.d;
        t7d t7dVar = this.s;
        t7d t7dVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) hl4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e95 e95Var = (e95) obj;
            try {
                try {
                    e95Var.a((p7d) hl4Var.b, t7dVar, t7dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                e95Var.getClass();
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
        vl8 vl8Var = this.e;
        synchronized (vl8Var) {
        }
        vl8Var.e();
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

    public final void g(t7d t7dVar) {
        if (t7dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    kcd kcdVar = this.k;
                    if (kcdVar == null) {
                        return;
                    }
                    kcdVar.e(t7dVar);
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
        r7d r7dVar;
        r7d r7dVar2;
        String str;
        try {
            byte b = 1;
            lo6 lo6Var = new lo6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                u7d u7dVar = new u7d(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                xl7.a.nextBytes(bArr);
                String a = n41.a(bArr);
                mga mgaVar = this.c;
                mgaVar.e = a;
                String y = ah4.y("GET ", (String) mgaVar.d, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) mgaVar.c});
                arrayList.add(mga.h);
                arrayList.add(mga.n);
                arrayList.add(mga.r);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) mgaVar.e});
                String str2 = (String) mgaVar.b;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + n41.a(xl7.a(str2))});
                }
                StringBuilder l = j10.l(y, "\r\n");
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
                    e95 e95Var = (e95) obj2;
                    try {
                        try {
                            e95Var.getClass();
                        } catch (Throwable unused) {
                            e95Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    u7dVar.write(xl7.a(sb));
                    u7dVar.flush();
                    av4 av4Var = new av4(this);
                    try {
                        String b2 = xl7.b(lo6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new q7d(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            bo5 bo5Var = new bo5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = xl7.b(lo6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            av4.X(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new q7d(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                av4.X(sb2.toString(), treeMap);
                            }
                            if (bo5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        lo6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new a18(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + bo5Var, bo5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new a18(10, "The opening handshake response does not contain 'Upgrade' header.", bo5Var);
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
                                            throw new a18(12, "The opening handshake response does not contain 'Connection' header.", bo5Var);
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
                                                        throw new a18(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", bo5Var);
                                                    }
                                                    try {
                                                        if (!n41.a(MessageDigest.getInstance("SHA-1").digest(xl7.a(ah4.o(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new a18(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", bo5Var);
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
                                                                        if (n9f.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                ee8 ee8Var = new ee8(str4);
                                                                                ee8Var.c = 32768;
                                                                                r7dVar2 = ee8Var;
                                                                            } else {
                                                                                r7dVar2 = new r7d(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (n9f.a(str5)) {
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
                                                                                        if (str == null || n9f.a(str)) {
                                                                                            if (!n9f.a(str5)) {
                                                                                                ih6.i("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !n9f.a(str)) {
                                                                                                ih6.i("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            r7dVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            r7dVar = r7dVar2;
                                                                            if (r7dVar != null) {
                                                                                throw new a18(16, j10.i("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), bo5Var);
                                                                            }
                                                                            String str6 = r7dVar.a;
                                                                            mga mgaVar2 = ((p7d) av4Var.a).c;
                                                                            if (str6 == null) {
                                                                                mgaVar2.getClass();
                                                                            }
                                                                            throw new a18(17, j10.i("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), bo5Var);
                                                                        }
                                                                    }
                                                                }
                                                                r7dVar = null;
                                                                if (r7dVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        r7d r7dVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            r7d r7dVar4 = (r7d) obj3;
                                                            if (r7dVar4 instanceof ee8) {
                                                                if (r7dVar3 != null) {
                                                                    throw new a18(18, j10.j("'", r7dVar3.a, "' extension and '", r7dVar4.a, "' extension conflict with each other."), bo5Var);
                                                                }
                                                                r7dVar3 = r7dVar4;
                                                            }
                                                        }
                                                        ((p7d) av4Var.a).l = arrayList3;
                                                    }
                                                    av4Var.k0(bo5Var, treeMap);
                                                    this.h = lo6Var;
                                                    this.i = u7dVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new a18(13, "'Upgrade' was not found in 'Connection' header.", bo5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new a18(11, "'websocket' was not found in 'Upgrade' header.", bo5Var);
                        } catch (Exception unused6) {
                            throw new q7d(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new q7d(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new q7d(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new q7d(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new q7d(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        yc9 yc9Var = new yc9(this);
        kcd kcdVar = new kcd(this);
        synchronized (this.g) {
            this.j = yc9Var;
            this.k = kcdVar;
        }
        hl4 hl4Var = yc9Var.a.d;
        int i = 0;
        if (hl4Var != null) {
            ArrayList arrayList = (ArrayList) hl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e95 e95Var = (e95) obj;
                try {
                    try {
                        e95Var.getClass();
                    } catch (Throwable unused) {
                        e95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        hl4 hl4Var2 = kcdVar.a.d;
        if (hl4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) hl4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                e95 e95Var2 = (e95) obj2;
                try {
                    try {
                        e95Var2.getClass();
                    } catch (Throwable unused3) {
                        e95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        yc9Var.start();
        kcdVar.start();
    }

    public final void j() {
        yc9 yc9Var;
        kcd kcdVar;
        synchronized (this.g) {
            yc9Var = this.j;
            kcdVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (yc9Var != null) {
            yc9Var.h();
        }
        if (kcdVar != null) {
            kcdVar.f();
        }
    }
}
