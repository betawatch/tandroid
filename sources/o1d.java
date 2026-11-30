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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class o1d {
    public final kqa a;
    public final u29 b;
    public final hba c;
    public final si4 d;
    public final gg8 e;
    public final gg8 f;
    public uj6 h;
    public t1d i;
    public k79 j;
    public j6d k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public s1d s;
    public s1d t;
    public r88 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public o1d(boolean z, String str, String str2, String str3, kqa kqaVar) {
        this.a = kqaVar;
        u29 u29Var = new u29((byte) 6);
        u29Var.c = 1;
        u29Var.b = 1;
        this.b = u29Var;
        hba hbaVar = new hba();
        hbaVar.a = str;
        hbaVar.b = str2;
        hbaVar.c = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
        this.c = hbaVar;
        si4 si4Var = new si4();
        si4Var.c = new ArrayList();
        si4Var.a = true;
        si4Var.b = this;
        this.d = si4Var;
        byte b = 16;
        this.e = new gg8(this, "PingSender", new og5(b));
        this.f = new gg8(this, "PongSender", new og5(b));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            ArrayList arrayList = (ArrayList) this.d.s();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p45 p45Var = (p45) obj;
                try {
                    try {
                        gl.d3(new y87((Object) p45Var, r11.b, p45Var.a, p45Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        p45Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            u29 u29Var = this.b;
            if (u29Var.b != 1) {
                throw new p1d(1, "The current state of the WebSocket is not CREATED.");
            }
            u29Var.b = 2;
        }
        this.d.e();
        try {
            kqa kqaVar = this.a;
            try {
                kqaVar.a();
                h(kqaVar.g);
                ArrayList arrayList = this.l;
                r88 r88Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        q1d q1dVar = (q1d) obj;
                        if (q1dVar instanceof r88) {
                            r88Var = (r88) q1dVar;
                            break;
                        }
                    }
                }
                this.u = r88Var;
                this.b.b = 3;
                this.d.e();
                i();
            } catch (p1d e) {
                Socket socket = kqaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (p1d e2) {
            Socket socket2 = this.a.g;
            if (socket2 != null) {
                try {
                    socket2.close();
                } catch (Throwable unused2) {
                }
            }
            this.b.b = 5;
            this.d.e();
            throw e2;
        }
    }

    public final void c() {
        synchronized (this.b) {
            int F = km8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                u29 u29Var = this.b;
                u29Var.b = 4;
                if (u29Var.c == 1) {
                    u29Var.c = 3;
                }
                g(s1d.a(1000, null));
                this.d.e();
                j();
                return;
            }
            zs2 zs2Var = new zs2("FinishThread", this, i, b);
            si4 si4Var = zs2Var.a.d;
            if (si4Var != null) {
                ArrayList arrayList = (ArrayList) si4Var.s();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    p45 p45Var = (p45) obj;
                    try {
                        try {
                            p45Var.getClass();
                        } catch (Throwable unused) {
                            p45Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            zs2Var.start();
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
        this.d.e();
        si4 si4Var = this.d;
        s1d s1dVar = this.s;
        s1d s1dVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) si4Var.s();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p45 p45Var = (p45) obj;
            try {
                try {
                    p45Var.a((o1d) si4Var.b, s1dVar, s1dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                p45Var.getClass();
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
        gg8 gg8Var = this.e;
        synchronized (gg8Var) {
        }
        gg8Var.e();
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

    public final void g(s1d s1dVar) {
        if (s1dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    j6d j6dVar = this.k;
                    if (j6dVar == null) {
                        return;
                    }
                    j6dVar.e(s1dVar);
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
        q1d q1dVar;
        q1d q1dVar2;
        String str;
        try {
            byte b = 1;
            uj6 uj6Var = new uj6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                t1d t1dVar = new t1d(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                ph7.a.nextBytes(bArr);
                String a = f31.a(bArr);
                hba hbaVar = this.c;
                hbaVar.d = a;
                String y = me4.y("GET ", (String) hbaVar.c, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) hbaVar.b});
                arrayList.add(hba.f);
                arrayList.add(hba.h);
                arrayList.add(hba.n);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) hbaVar.d});
                String str2 = (String) hbaVar.a;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + f31.a(ph7.a(str2))});
                }
                StringBuilder l = b00.l(y, "\r\n");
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
                ArrayList arrayList2 = (ArrayList) this.d.s();
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    p45 p45Var = (p45) obj2;
                    try {
                        try {
                            p45Var.getClass();
                        } catch (Throwable unused) {
                            p45Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    t1dVar.write(ph7.a(sb));
                    t1dVar.flush();
                    jj3 jj3Var = new jj3((Object) this, (byte) 11);
                    try {
                        String b2 = ph7.b(uj6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new p1d(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            oj5 oj5Var = new oj5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = ph7.b(uj6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            jj3.b0(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new p1d(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                jj3.b0(sb2.toString(), treeMap);
                            }
                            if (oj5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        uj6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new pv7(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + oj5Var, oj5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new pv7(10, "The opening handshake response does not contain 'Upgrade' header.", oj5Var);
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
                                            throw new pv7(12, "The opening handshake response does not contain 'Connection' header.", oj5Var);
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
                                                        throw new pv7(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", oj5Var);
                                                    }
                                                    try {
                                                        if (!f31.a(MessageDigest.getInstance("SHA-1").digest(ph7.a(me4.o(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new pv7(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", oj5Var);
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
                                                                        if (f3f.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                r88 r88Var = new r88(str4);
                                                                                r88Var.c = 32768;
                                                                                q1dVar2 = r88Var;
                                                                            } else {
                                                                                q1dVar2 = new q1d(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (f3f.a(str5)) {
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
                                                                                        if (str == null || f3f.a(str)) {
                                                                                            if (!f3f.a(str5)) {
                                                                                                kr5.i("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !f3f.a(str)) {
                                                                                                kr5.i("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            q1dVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            q1dVar = q1dVar2;
                                                                            if (q1dVar != null) {
                                                                                throw new pv7(16, b00.i("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), oj5Var);
                                                                            }
                                                                            String str6 = q1dVar.a;
                                                                            hba hbaVar2 = ((o1d) jj3Var.b).c;
                                                                            if (str6 == null) {
                                                                                hbaVar2.getClass();
                                                                            }
                                                                            throw new pv7(17, b00.i("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), oj5Var);
                                                                        }
                                                                    }
                                                                }
                                                                q1dVar = null;
                                                                if (q1dVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        q1d q1dVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            q1d q1dVar4 = (q1d) obj3;
                                                            if (q1dVar4 instanceof r88) {
                                                                if (q1dVar3 != null) {
                                                                    throw new pv7(18, b00.j("'", q1dVar3.a, "' extension and '", q1dVar4.a, "' extension conflict with each other."), oj5Var);
                                                                }
                                                                q1dVar3 = q1dVar4;
                                                            }
                                                        }
                                                        ((o1d) jj3Var.b).l = arrayList3;
                                                    }
                                                    jj3Var.j0(oj5Var, treeMap);
                                                    this.h = uj6Var;
                                                    this.i = t1dVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new pv7(13, "'Upgrade' was not found in 'Connection' header.", oj5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new pv7(11, "'websocket' was not found in 'Upgrade' header.", oj5Var);
                        } catch (Exception unused6) {
                            throw new p1d(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new p1d(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new p1d(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new p1d(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new p1d(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        k79 k79Var = new k79(this);
        j6d j6dVar = new j6d(this);
        synchronized (this.g) {
            this.j = k79Var;
            this.k = j6dVar;
        }
        si4 si4Var = k79Var.a.d;
        int i = 0;
        if (si4Var != null) {
            ArrayList arrayList = (ArrayList) si4Var.s();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                p45 p45Var = (p45) obj;
                try {
                    try {
                        p45Var.getClass();
                    } catch (Throwable unused) {
                        p45Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        si4 si4Var2 = j6dVar.a.d;
        if (si4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) si4Var2.s();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                p45 p45Var2 = (p45) obj2;
                try {
                    try {
                        p45Var2.getClass();
                    } catch (Throwable unused3) {
                        p45Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        k79Var.start();
        j6dVar.start();
    }

    public final void j() {
        k79 k79Var;
        j6d j6dVar;
        synchronized (this.g) {
            k79Var = this.j;
            j6dVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (k79Var != null) {
            k79Var.h();
        }
        if (j6dVar != null) {
            j6dVar.f();
        }
    }
}
