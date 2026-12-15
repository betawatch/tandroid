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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class k9d {
    public final kxa a;
    public final l99 b;
    public final wha c;
    public final tl4 d;
    public final vm8 e;
    public final vm8 f;
    public hp6 h;
    public p9d i;
    public ae9 j;
    public ded k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public o9d s;
    public o9d t;
    public gf8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public k9d(boolean z, String str, String str2, String str3, kxa kxaVar) {
        this.a = kxaVar;
        l99 l99Var = new l99((byte) 6);
        l99Var.c = 1;
        l99Var.b = 1;
        this.b = l99Var;
        this.c = new wha(str, str2, str3, z);
        tl4 tl4Var = new tl4();
        tl4Var.c = new ArrayList();
        tl4Var.a = true;
        tl4Var.b = this;
        this.d = tl4Var;
        byte b = 16;
        this.e = new vm8(this, "PingSender", new xl5(b));
        this.f = new vm8(this, "PongSender", new xl5(b));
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
                v95 v95Var = (v95) obj;
                try {
                    try {
                        bm.f3(new de7((Object) v95Var, r11.b, v95Var.a, v95Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        v95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            l99 l99Var = this.b;
            if (l99Var.b != 1) {
                throw new l9d(1, "The current state of the WebSocket is not CREATED.");
            }
            l99Var.b = 2;
        }
        this.d.f();
        try {
            kxa kxaVar = this.a;
            try {
                kxaVar.a();
                h(kxaVar.g);
                ArrayList arrayList = this.l;
                gf8 gf8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        m9d m9dVar = (m9d) obj;
                        if (m9dVar instanceof gf8) {
                            gf8Var = (gf8) m9dVar;
                            break;
                        }
                    }
                }
                this.u = gf8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (l9d e) {
                Socket socket = kxaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (l9d e2) {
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
            int F = zs8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                l99 l99Var = this.b;
                l99Var.b = 4;
                if (l99Var.c == 1) {
                    l99Var.c = 3;
                }
                g(o9d.a(1000, null));
                this.d.f();
                j();
                return;
            }
            gv2 gv2Var = new gv2("FinishThread", this, i, b);
            tl4 tl4Var = gv2Var.a.d;
            if (tl4Var != null) {
                ArrayList arrayList = (ArrayList) tl4Var.u();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    v95 v95Var = (v95) obj;
                    try {
                        try {
                            v95Var.getClass();
                        } catch (Throwable unused) {
                            v95Var.getClass();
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
        tl4 tl4Var = this.d;
        o9d o9dVar = this.s;
        o9d o9dVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) tl4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            v95 v95Var = (v95) obj;
            try {
                try {
                    v95Var.a((k9d) tl4Var.b, o9dVar, o9dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                v95Var.getClass();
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
        vm8 vm8Var = this.e;
        synchronized (vm8Var) {
        }
        vm8Var.e();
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

    public final void g(o9d o9dVar) {
        if (o9dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    ded dedVar = this.k;
                    if (dedVar == null) {
                        return;
                    }
                    dedVar.e(o9dVar);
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
        m9d m9dVar;
        m9d m9dVar2;
        String str;
        try {
            byte b = 1;
            hp6 hp6Var = new hp6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                p9d p9dVar = new p9d(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                um7.a.nextBytes(bArr);
                String a = n41.a(bArr);
                wha whaVar = this.c;
                whaVar.e = a;
                String x = go4.x("GET ", (String) whaVar.d, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) whaVar.c});
                arrayList.add(wha.h);
                arrayList.add(wha.n);
                arrayList.add(wha.r);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) whaVar.e});
                String str2 = (String) whaVar.b;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + n41.a(um7.a(str2))});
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
                    v95 v95Var = (v95) obj2;
                    try {
                        try {
                            v95Var.getClass();
                        } catch (Throwable unused) {
                            v95Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    p9dVar.write(um7.a(sb));
                    p9dVar.flush();
                    t64 t64Var = new t64(this);
                    try {
                        String b2 = um7.b(hp6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new l9d(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            wo5 wo5Var = new wo5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = um7.b(hp6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            t64.o0(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new l9d(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                t64.o0(sb2.toString(), treeMap);
                            }
                            if (wo5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        hp6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new c28(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + wo5Var, wo5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new c28(10, "The opening handshake response does not contain 'Upgrade' header.", wo5Var);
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
                                            throw new c28(12, "The opening handshake response does not contain 'Connection' header.", wo5Var);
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
                                                        throw new c28(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", wo5Var);
                                                    }
                                                    try {
                                                        if (!n41.a(MessageDigest.getInstance("SHA-1").digest(um7.a(go4.o(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new c28(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", wo5Var);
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
                                                                        if (hbf.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                gf8 gf8Var = new gf8(str4);
                                                                                gf8Var.c = 32768;
                                                                                m9dVar2 = gf8Var;
                                                                            } else {
                                                                                m9dVar2 = new m9d(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (hbf.a(str5)) {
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
                                                                                        if (str == null || hbf.a(str)) {
                                                                                            if (!hbf.a(str5)) {
                                                                                                ei6.j("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !hbf.a(str)) {
                                                                                                ei6.j("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            m9dVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            m9dVar = m9dVar2;
                                                                            if (m9dVar != null) {
                                                                                throw new c28(16, o40.j("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), wo5Var);
                                                                            }
                                                                            String str6 = m9dVar.a;
                                                                            wha whaVar2 = ((k9d) t64Var.a).c;
                                                                            if (str6 == null) {
                                                                                whaVar2.getClass();
                                                                            }
                                                                            throw new c28(17, o40.j("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), wo5Var);
                                                                        }
                                                                    }
                                                                }
                                                                m9dVar = null;
                                                                if (m9dVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        m9d m9dVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            m9d m9dVar4 = (m9d) obj3;
                                                            if (m9dVar4 instanceof gf8) {
                                                                if (m9dVar3 != null) {
                                                                    throw new c28(18, o40.k("'", m9dVar3.a, "' extension and '", m9dVar4.a, "' extension conflict with each other."), wo5Var);
                                                                }
                                                                m9dVar3 = m9dVar4;
                                                            }
                                                        }
                                                        ((k9d) t64Var.a).l = arrayList3;
                                                    }
                                                    t64Var.z0(wo5Var, treeMap);
                                                    this.h = hp6Var;
                                                    this.i = p9dVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new c28(13, "'Upgrade' was not found in 'Connection' header.", wo5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new c28(11, "'websocket' was not found in 'Upgrade' header.", wo5Var);
                        } catch (Exception unused6) {
                            throw new l9d(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new l9d(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new l9d(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new l9d(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new l9d(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        ae9 ae9Var = new ae9(this);
        ded dedVar = new ded(this);
        synchronized (this.g) {
            this.j = ae9Var;
            this.k = dedVar;
        }
        tl4 tl4Var = ae9Var.a.d;
        int i = 0;
        if (tl4Var != null) {
            ArrayList arrayList = (ArrayList) tl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                v95 v95Var = (v95) obj;
                try {
                    try {
                        v95Var.getClass();
                    } catch (Throwable unused) {
                        v95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        tl4 tl4Var2 = dedVar.a.d;
        if (tl4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) tl4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                v95 v95Var2 = (v95) obj2;
                try {
                    try {
                        v95Var2.getClass();
                    } catch (Throwable unused3) {
                        v95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        ae9Var.start();
        dedVar.start();
    }

    public final void j() {
        ae9 ae9Var;
        ded dedVar;
        synchronized (this.g) {
            ae9Var = this.j;
            dedVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (ae9Var != null) {
            ae9Var.h();
        }
        if (dedVar != null) {
            dedVar.f();
        }
    }
}
