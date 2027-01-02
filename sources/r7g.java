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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class r7g {
    public final gma a;
    public final a29 b;
    public final f8a c;
    public final mi4 d;
    public final tg8 e;
    public final tg8 f;
    public nk6 h;
    public w7g i;
    public f69 j;
    public mcg k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public v7g s;
    public v7g t;
    public k98 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public r7g(boolean z, String str, String str2, String str3, gma gmaVar) {
        this.a = gmaVar;
        a29 a29Var = new a29((byte) 7);
        a29Var.c = 1;
        a29Var.b = 1;
        this.b = a29Var;
        f8a f8aVar = new f8a();
        f8aVar.a = str;
        f8aVar.b = str2;
        f8aVar.c = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
        this.c = f8aVar;
        this.d = new mi4(this);
        byte b = 16;
        this.e = new tg8(this, "PingSender", new cri(b));
        this.f = new tg8(this, "PongSender", new cri(b));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            ArrayList arrayList = (ArrayList) this.d.I();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y65 y65Var = (y65) obj;
                try {
                    try {
                        pm.h3(new o87((Object) y65Var, r11.c, y65Var.a, y65Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        y65Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            a29 a29Var = this.b;
            if (a29Var.b != 1) {
                throw new s7g(1, "The current state of the WebSocket is not CREATED.");
            }
            a29Var.b = 2;
        }
        this.d.j();
        try {
            gma gmaVar = this.a;
            try {
                gmaVar.a();
                h(gmaVar.g);
                ArrayList arrayList = this.l;
                k98 k98Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        t7g t7gVar = (t7g) obj;
                        if (t7gVar instanceof k98) {
                            k98Var = (k98) t7gVar;
                            break;
                        }
                    }
                }
                this.u = k98Var;
                this.b.b = 3;
                this.d.j();
                i();
            } catch (s7g e) {
                Socket socket = gmaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (s7g e2) {
            Socket socket2 = this.a.g;
            if (socket2 != null) {
                try {
                    socket2.close();
                } catch (Throwable unused2) {
                }
            }
            this.b.b = 5;
            this.d.j();
            throw e2;
        }
    }

    public final void c() {
        synchronized (this.b) {
            int F = qm8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                a29 a29Var = this.b;
                a29Var.b = 4;
                if (a29Var.c == 1) {
                    a29Var.c = 3;
                }
                g(v7g.a(1000, null));
                this.d.j();
                j();
                return;
            }
            es2 es2Var = new es2("FinishThread", this, i, b);
            mi4 mi4Var = es2Var.a.d;
            if (mi4Var != null) {
                ArrayList arrayList = (ArrayList) mi4Var.I();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    y65 y65Var = (y65) obj;
                    try {
                        try {
                            y65Var.getClass();
                        } catch (Throwable unused) {
                            y65Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            es2Var.start();
        }
    }

    public final void d() {
        this.e.p();
        this.f.p();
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
        this.d.j();
        mi4 mi4Var = this.d;
        v7g v7gVar = this.s;
        v7g v7gVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) mi4Var.I();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y65 y65Var = (y65) obj;
            try {
                try {
                    y65Var.a((r7g) mi4Var.c, v7gVar, v7gVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                y65Var.getClass();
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
        tg8 tg8Var = this.e;
        synchronized (tg8Var) {
        }
        tg8Var.m();
        this.f.o();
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

    public final void g(v7g v7gVar) {
        if (v7gVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    mcg mcgVar = this.k;
                    if (mcgVar == null) {
                        return;
                    }
                    mcgVar.e(v7gVar);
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
        t7g t7gVar;
        t7g t7gVar2;
        String str;
        try {
            byte b = 1;
            nk6 nk6Var = new nk6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                w7g w7gVar = new w7g(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                gh7.a.nextBytes(bArr);
                String a = hd1.a(bArr);
                f8a f8aVar = this.c;
                f8aVar.d = a;
                String p = tm6.p("GET ", (String) f8aVar.c, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) f8aVar.b});
                arrayList.add(f8a.f);
                arrayList.add(f8a.h);
                arrayList.add(f8a.n);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) f8aVar.d});
                String str2 = (String) f8aVar.a;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + hd1.a(gh7.a(str2))});
                }
                StringBuilder l = b50.l(p, "\r\n");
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
                ArrayList arrayList2 = (ArrayList) this.d.I();
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    y65 y65Var = (y65) obj2;
                    try {
                        try {
                            y65Var.getClass();
                        } catch (Throwable unused) {
                            y65Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    w7gVar.write(gh7.a(sb));
                    w7gVar.flush();
                    ya3 ya3Var = new ya3((Object) this, (byte) 14);
                    try {
                        String b2 = gh7.b(nk6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new s7g(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            ck5 ck5Var = new ck5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = gh7.b(nk6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            ya3.S(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new s7g(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                ya3.S(sb2.toString(), treeMap);
                            }
                            if (ck5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        nk6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new fx7(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + ck5Var, ck5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new fx7(10, "The opening handshake response does not contain 'Upgrade' header.", ck5Var);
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
                                            throw new fx7(12, "The opening handshake response does not contain 'Connection' header.", ck5Var);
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
                                                        throw new fx7(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", ck5Var);
                                                    }
                                                    try {
                                                        if (!hd1.a(MessageDigest.getInstance("SHA-1").digest(gh7.a(vd4.r(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new fx7(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", ck5Var);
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
                                                                        if (eei.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                k98 k98Var = new k98(str4);
                                                                                k98Var.c = 32768;
                                                                                t7gVar2 = k98Var;
                                                                            } else {
                                                                                t7gVar2 = new t7g(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (eei.a(str5)) {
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
                                                                                        if (str == null || eei.a(str)) {
                                                                                            if (!eei.a(str5)) {
                                                                                                ld6.l("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !eei.a(str)) {
                                                                                                ld6.l("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            t7gVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            t7gVar = t7gVar2;
                                                                            if (t7gVar != null) {
                                                                                throw new fx7(16, b50.i("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), ck5Var);
                                                                            }
                                                                            String str6 = t7gVar.a;
                                                                            f8a f8aVar2 = ((r7g) ya3Var.b).c;
                                                                            if (str6 == null) {
                                                                                f8aVar2.getClass();
                                                                            }
                                                                            throw new fx7(17, b50.i("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), ck5Var);
                                                                        }
                                                                    }
                                                                }
                                                                t7gVar = null;
                                                                if (t7gVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        t7g t7gVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            t7g t7gVar4 = (t7g) obj3;
                                                            if (t7gVar4 instanceof k98) {
                                                                if (t7gVar3 != null) {
                                                                    throw new fx7(18, b50.j("'", t7gVar3.a, "' extension and '", t7gVar4.a, "' extension conflict with each other."), ck5Var);
                                                                }
                                                                t7gVar3 = t7gVar4;
                                                            }
                                                        }
                                                        ((r7g) ya3Var.b).l = arrayList3;
                                                    }
                                                    ya3Var.f0(ck5Var, treeMap);
                                                    this.h = nk6Var;
                                                    this.i = w7gVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new fx7(13, "'Upgrade' was not found in 'Connection' header.", ck5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new fx7(11, "'websocket' was not found in 'Upgrade' header.", ck5Var);
                        } catch (Exception unused6) {
                            throw new s7g(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new s7g(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new s7g(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new s7g(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new s7g(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        f69 f69Var = new f69(this);
        mcg mcgVar = new mcg(this);
        synchronized (this.g) {
            this.j = f69Var;
            this.k = mcgVar;
        }
        mi4 mi4Var = f69Var.a.d;
        int i = 0;
        if (mi4Var != null) {
            ArrayList arrayList = (ArrayList) mi4Var.I();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                y65 y65Var = (y65) obj;
                try {
                    try {
                        y65Var.getClass();
                    } catch (Throwable unused) {
                        y65Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        mi4 mi4Var2 = mcgVar.a.d;
        if (mi4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) mi4Var2.I();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                y65 y65Var2 = (y65) obj2;
                try {
                    try {
                        y65Var2.getClass();
                    } catch (Throwable unused3) {
                        y65Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        f69Var.start();
        mcgVar.start();
    }

    public final void j() {
        f69 f69Var;
        mcg mcgVar;
        synchronized (this.g) {
            f69Var = this.j;
            mcgVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (f69Var != null) {
            f69Var.h();
        }
        if (mcgVar != null) {
            mcgVar.f();
        }
    }
}
