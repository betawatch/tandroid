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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class e7d {
    public final lva a;
    public final n79 b;
    public final zfa c;
    public final dl4 d;
    public final yk8 e;
    public final yk8 f;
    public gn6 h;
    public j7d i;
    public cc9 j;
    public zbd k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public i7d s;
    public i7d t;
    public id8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public e7d(boolean z, String str, String str2, String str3, lva lvaVar) {
        this.a = lvaVar;
        n79 n79Var = new n79((byte) 6);
        n79Var.c = 1;
        n79Var.b = 1;
        this.b = n79Var;
        zfa zfaVar = new zfa();
        zfaVar.a = str;
        zfaVar.b = str2;
        zfaVar.c = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
        this.c = zfaVar;
        dl4 dl4Var = new dl4();
        dl4Var.c = new ArrayList();
        dl4Var.a = true;
        dl4Var.b = this;
        this.d = dl4Var;
        byte b = 16;
        this.e = new yk8(this, "PingSender", new zj5(b));
        this.f = new yk8(this, "PongSender", new zj5(b));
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
                a85 a85Var = (a85) obj;
                try {
                    try {
                        ul.e3(new nc7((Object) a85Var, r11.b, a85Var.a, a85Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        a85Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            n79 n79Var = this.b;
            if (n79Var.b != 1) {
                throw new f7d(1, "The current state of the WebSocket is not CREATED.");
            }
            n79Var.b = 2;
        }
        this.d.f();
        try {
            lva lvaVar = this.a;
            try {
                lvaVar.a();
                h(lvaVar.g);
                ArrayList arrayList = this.l;
                id8 id8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        g7d g7dVar = (g7d) obj;
                        if (g7dVar instanceof id8) {
                            id8Var = (id8) g7dVar;
                            break;
                        }
                    }
                }
                this.u = id8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (f7d e) {
                Socket socket = lvaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (f7d e2) {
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
            int F = er8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                n79 n79Var = this.b;
                n79Var.b = 4;
                if (n79Var.c == 1) {
                    n79Var.c = 3;
                }
                g(i7d.a(1000, null));
                this.d.f();
                j();
                return;
            }
            qu2 qu2Var = new qu2("FinishThread", this, i, b);
            dl4 dl4Var = qu2Var.a.d;
            if (dl4Var != null) {
                ArrayList arrayList = (ArrayList) dl4Var.u();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    a85 a85Var = (a85) obj;
                    try {
                        try {
                            a85Var.getClass();
                        } catch (Throwable unused) {
                            a85Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            qu2Var.start();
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
        dl4 dl4Var = this.d;
        i7d i7dVar = this.s;
        i7d i7dVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) dl4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a85 a85Var = (a85) obj;
            try {
                try {
                    a85Var.a((e7d) dl4Var.b, i7dVar, i7dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                a85Var.getClass();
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
        yk8 yk8Var = this.e;
        synchronized (yk8Var) {
        }
        yk8Var.e();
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

    public final void g(i7d i7dVar) {
        if (i7dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    zbd zbdVar = this.k;
                    if (zbdVar == null) {
                        return;
                    }
                    zbdVar.e(i7dVar);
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
        g7d g7dVar;
        g7d g7dVar2;
        String str;
        try {
            byte b = 1;
            gn6 gn6Var = new gn6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                j7d j7dVar = new j7d(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                el7.a.nextBytes(bArr);
                String a = i41.a(bArr);
                zfa zfaVar = this.c;
                zfaVar.d = a;
                String y = xg4.y("GET ", (String) zfaVar.c, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) zfaVar.b});
                arrayList.add(zfa.f);
                arrayList.add(zfa.h);
                arrayList.add(zfa.n);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) zfaVar.d});
                String str2 = (String) zfaVar.a;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + i41.a(el7.a(str2))});
                }
                StringBuilder l = f10.l(y, "\r\n");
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
                    a85 a85Var = (a85) obj2;
                    try {
                        try {
                            a85Var.getClass();
                        } catch (Throwable unused) {
                            a85Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    j7dVar.write(el7.a(sb));
                    j7dVar.flush();
                    pm4 pm4Var = new pm4(this);
                    try {
                        String b2 = el7.b(gn6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new f7d(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            ym5 ym5Var = new ym5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = el7.b(gn6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            pm4.Y(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new f7d(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                pm4.Y(sb2.toString(), treeMap);
                            }
                            if (ym5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        gn6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new g08(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + ym5Var, ym5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new g08(10, "The opening handshake response does not contain 'Upgrade' header.", ym5Var);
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
                                            throw new g08(12, "The opening handshake response does not contain 'Connection' header.", ym5Var);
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
                                                        throw new g08(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", ym5Var);
                                                    }
                                                    try {
                                                        if (!i41.a(MessageDigest.getInstance("SHA-1").digest(el7.a(xg4.o(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new g08(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", ym5Var);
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
                                                                        if (b9f.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                id8 id8Var = new id8(str4);
                                                                                id8Var.c = 32768;
                                                                                g7dVar2 = id8Var;
                                                                            } else {
                                                                                g7dVar2 = new g7d(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (b9f.a(str5)) {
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
                                                                                        if (str == null || b9f.a(str)) {
                                                                                            if (!b9f.a(str5)) {
                                                                                                eg6.i("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !b9f.a(str)) {
                                                                                                eg6.i("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            g7dVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            g7dVar = g7dVar2;
                                                                            if (g7dVar != null) {
                                                                                throw new g08(16, f10.i("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), ym5Var);
                                                                            }
                                                                            String str6 = g7dVar.a;
                                                                            zfa zfaVar2 = ((e7d) pm4Var.a).c;
                                                                            if (str6 == null) {
                                                                                zfaVar2.getClass();
                                                                            }
                                                                            throw new g08(17, f10.i("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), ym5Var);
                                                                        }
                                                                    }
                                                                }
                                                                g7dVar = null;
                                                                if (g7dVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        g7d g7dVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            g7d g7dVar4 = (g7d) obj3;
                                                            if (g7dVar4 instanceof id8) {
                                                                if (g7dVar3 != null) {
                                                                    throw new g08(18, f10.j("'", g7dVar3.a, "' extension and '", g7dVar4.a, "' extension conflict with each other."), ym5Var);
                                                                }
                                                                g7dVar3 = g7dVar4;
                                                            }
                                                        }
                                                        ((e7d) pm4Var.a).l = arrayList3;
                                                    }
                                                    pm4Var.k0(ym5Var, treeMap);
                                                    this.h = gn6Var;
                                                    this.i = j7dVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new g08(13, "'Upgrade' was not found in 'Connection' header.", ym5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new g08(11, "'websocket' was not found in 'Upgrade' header.", ym5Var);
                        } catch (Exception unused6) {
                            throw new f7d(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new f7d(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new f7d(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new f7d(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new f7d(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        cc9 cc9Var = new cc9(this);
        zbd zbdVar = new zbd(this);
        synchronized (this.g) {
            this.j = cc9Var;
            this.k = zbdVar;
        }
        dl4 dl4Var = cc9Var.a.d;
        int i = 0;
        if (dl4Var != null) {
            ArrayList arrayList = (ArrayList) dl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                a85 a85Var = (a85) obj;
                try {
                    try {
                        a85Var.getClass();
                    } catch (Throwable unused) {
                        a85Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        dl4 dl4Var2 = zbdVar.a.d;
        if (dl4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) dl4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                a85 a85Var2 = (a85) obj2;
                try {
                    try {
                        a85Var2.getClass();
                    } catch (Throwable unused3) {
                        a85Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        cc9Var.start();
        zbdVar.start();
    }

    public final void j() {
        cc9 cc9Var;
        zbd zbdVar;
        synchronized (this.g) {
            cc9Var = this.j;
            zbdVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (cc9Var != null) {
            cc9Var.h();
        }
        if (zbdVar != null) {
            zbdVar.f();
        }
    }
}
