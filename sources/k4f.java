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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class k4f {
    public final c6b a;
    public final bh9 b;
    public final jqa c;
    public final lq4 d;
    public final zt8 e;
    public final zt8 f;
    public tv6 h;
    public p4f i;
    public ql9 j;
    public g9f k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public o4f s;
    public o4f t;
    public km8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public k4f(boolean z, String str, String str2, String str3, c6b c6bVar) {
        this.a = c6bVar;
        bh9 bh9Var = new bh9((byte) 6);
        bh9Var.c = 1;
        bh9Var.b = 1;
        this.b = bh9Var;
        this.c = new jqa(str, str2, str3, z);
        lq4 lq4Var = new lq4();
        lq4Var.c = new ArrayList();
        lq4Var.a = true;
        lq4Var.b = this;
        this.d = lq4Var;
        byte b = 16;
        this.e = new zt8(this, "PingSender", new nch(b));
        this.f = new zt8(this, "PongSender", new nch(b));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            ArrayList arrayList = (ArrayList) this.d.q();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                of5 of5Var = (of5) obj;
                try {
                    try {
                        an.h3(new kk7((Object) of5Var, r11.b, of5Var.a, of5Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        of5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            bh9 bh9Var = this.b;
            if (bh9Var.b != 1) {
                throw new l4f(1, "The current state of the WebSocket is not CREATED.");
            }
            bh9Var.b = 2;
        }
        this.d.e();
        try {
            c6b c6bVar = this.a;
            try {
                c6bVar.a();
                h(c6bVar.g);
                ArrayList arrayList = this.l;
                km8 km8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        m4f m4fVar = (m4f) obj;
                        if (m4fVar instanceof km8) {
                            km8Var = (km8) m4fVar;
                            break;
                        }
                    }
                }
                this.u = km8Var;
                this.b.b = 3;
                this.d.e();
                i();
            } catch (l4f e) {
                Socket socket = c6bVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (l4f e2) {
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
            int F = g09.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                bh9 bh9Var = this.b;
                bh9Var.b = 4;
                if (bh9Var.c == 1) {
                    bh9Var.c = 3;
                }
                g(o4f.a(1000, null));
                this.d.e();
                j();
                return;
            }
            gx2 gx2Var = new gx2("FinishThread", this, i, b);
            lq4 lq4Var = gx2Var.a.d;
            if (lq4Var != null) {
                ArrayList arrayList = (ArrayList) lq4Var.q();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    of5 of5Var = (of5) obj;
                    try {
                        try {
                            of5Var.getClass();
                        } catch (Throwable unused) {
                            of5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            gx2Var.start();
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
        lq4 lq4Var = this.d;
        o4f o4fVar = this.s;
        o4f o4fVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) lq4Var.q();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            of5 of5Var = (of5) obj;
            try {
                try {
                    of5Var.a((k4f) lq4Var.b, o4fVar, o4fVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                of5Var.getClass();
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
        zt8 zt8Var = this.e;
        synchronized (zt8Var) {
        }
        zt8Var.e();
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

    public final void g(o4f o4fVar) {
        if (o4fVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    g9f g9fVar = this.k;
                    if (g9fVar == null) {
                        return;
                    }
                    g9fVar.e(o4fVar);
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
        m4f m4fVar;
        m4f m4fVar2;
        String str;
        try {
            byte b = 1;
            tv6 tv6Var = new tv6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                p4f p4fVar = new p4f(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                lt7.a.nextBytes(bArr);
                String a = jf1.a(bArr);
                jqa jqaVar = this.c;
                jqaVar.e = a;
                String n = cz6.n("GET ", (String) jqaVar.d, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) jqaVar.c});
                arrayList.add(jqa.h);
                arrayList.add(jqa.n);
                arrayList.add(jqa.r);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) jqaVar.e});
                String str2 = (String) jqaVar.b;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + jf1.a(lt7.a(str2))});
                }
                StringBuilder l = w50.l(n, "\r\n");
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
                ArrayList arrayList2 = (ArrayList) this.d.q();
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    of5 of5Var = (of5) obj2;
                    try {
                        try {
                            of5Var.getClass();
                        } catch (Throwable unused) {
                            of5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    p4fVar.write(lt7.a(sb));
                    p4fVar.flush();
                    al3 al3Var = new al3((Object) this, (byte) 11);
                    try {
                        String b2 = lt7.b(tv6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new l4f(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            pu5 pu5Var = new pu5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = lt7.b(tv6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            al3.S(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new l4f(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                al3.S(sb2.toString(), treeMap);
                            }
                            if (pu5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        tv6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new g98(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + pu5Var, pu5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new g98(10, "The opening handshake response does not contain 'Upgrade' header.", pu5Var);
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
                                            throw new g98(12, "The opening handshake response does not contain 'Connection' header.", pu5Var);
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
                                                        throw new g98(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", pu5Var);
                                                    }
                                                    try {
                                                        if (!jf1.a(MessageDigest.getInstance("SHA-1").digest(lt7.a(jl4.q(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new g98(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", pu5Var);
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
                                                                        if (z7h.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                km8 km8Var = new km8(str4);
                                                                                km8Var.c = 32768;
                                                                                m4fVar2 = km8Var;
                                                                            } else {
                                                                                m4fVar2 = new m4f(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (z7h.a(str5)) {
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
                                                                                        if (str == null || z7h.a(str)) {
                                                                                            if (!z7h.a(str5)) {
                                                                                                no6.j("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !z7h.a(str)) {
                                                                                                no6.j("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            m4fVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            m4fVar = m4fVar2;
                                                                            if (m4fVar != null) {
                                                                                throw new g98(16, w50.i("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), pu5Var);
                                                                            }
                                                                            String str6 = m4fVar.a;
                                                                            jqa jqaVar2 = ((k4f) al3Var.b).c;
                                                                            if (str6 == null) {
                                                                                jqaVar2.getClass();
                                                                            }
                                                                            throw new g98(17, w50.i("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), pu5Var);
                                                                        }
                                                                    }
                                                                }
                                                                m4fVar = null;
                                                                if (m4fVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        m4f m4fVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            m4f m4fVar4 = (m4f) obj3;
                                                            if (m4fVar4 instanceof km8) {
                                                                if (m4fVar3 != null) {
                                                                    throw new g98(18, w50.j("'", m4fVar3.a, "' extension and '", m4fVar4.a, "' extension conflict with each other."), pu5Var);
                                                                }
                                                                m4fVar3 = m4fVar4;
                                                            }
                                                        }
                                                        ((k4f) al3Var.b).l = arrayList3;
                                                    }
                                                    al3Var.f0(pu5Var, treeMap);
                                                    this.h = tv6Var;
                                                    this.i = p4fVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new g98(13, "'Upgrade' was not found in 'Connection' header.", pu5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new g98(11, "'websocket' was not found in 'Upgrade' header.", pu5Var);
                        } catch (Exception unused6) {
                            throw new l4f(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new l4f(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new l4f(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new l4f(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new l4f(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        ql9 ql9Var = new ql9(this);
        g9f g9fVar = new g9f(this);
        synchronized (this.g) {
            this.j = ql9Var;
            this.k = g9fVar;
        }
        lq4 lq4Var = ql9Var.a.d;
        int i = 0;
        if (lq4Var != null) {
            ArrayList arrayList = (ArrayList) lq4Var.q();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                of5 of5Var = (of5) obj;
                try {
                    try {
                        of5Var.getClass();
                    } catch (Throwable unused) {
                        of5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        lq4 lq4Var2 = g9fVar.a.d;
        if (lq4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) lq4Var2.q();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                of5 of5Var2 = (of5) obj2;
                try {
                    try {
                        of5Var2.getClass();
                    } catch (Throwable unused3) {
                        of5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        ql9Var.start();
        g9fVar.start();
    }

    public final void j() {
        ql9 ql9Var;
        g9f g9fVar;
        synchronized (this.g) {
            ql9Var = this.j;
            g9fVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (ql9Var != null) {
            ql9Var.h();
        }
        if (g9fVar != null) {
            g9fVar.f();
        }
    }
}
