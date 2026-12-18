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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ekd {
    public final m5b a;
    public final mg9 b;
    public final zpa c;
    public final pp4 d;
    public final rt8 e;
    public final rt8 f;
    public su6 h;
    public jkd i;
    public bl9 j;
    public bpd k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public ikd s;
    public ikd t;
    public cm8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public ekd(boolean z, String str, String str2, String str3, m5b m5bVar) {
        this.a = m5bVar;
        mg9 mg9Var = new mg9((byte) 6);
        mg9Var.c = 1;
        mg9Var.b = 1;
        this.b = mg9Var;
        this.c = new zpa(str, str2, str3, z);
        pp4 pp4Var = new pp4();
        pp4Var.c = new ArrayList();
        pp4Var.a = true;
        pp4Var.b = this;
        this.d = pp4Var;
        byte b = 16;
        this.e = new rt8(this, "PingSender", new jsf(b));
        this.f = new rt8(this, "PongSender", new jsf(b));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            ArrayList arrayList = (ArrayList) this.d.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oe5 oe5Var = (oe5) obj;
                try {
                    try {
                        cm.f3(new zj7((Object) oe5Var, r11.b, oe5Var.a, oe5Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        oe5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            mg9 mg9Var = this.b;
            if (mg9Var.b != 1) {
                throw new fkd(1, "The current state of the WebSocket is not CREATED.");
            }
            mg9Var.b = 2;
        }
        this.d.e();
        try {
            m5b m5bVar = this.a;
            try {
                m5bVar.a();
                h(m5bVar.g);
                ArrayList arrayList = this.l;
                cm8 cm8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        gkd gkdVar = (gkd) obj;
                        if (gkdVar instanceof cm8) {
                            cm8Var = (cm8) gkdVar;
                            break;
                        }
                    }
                }
                this.u = cm8Var;
                this.b.b = 3;
                this.d.e();
                i();
            } catch (fkd e) {
                Socket socket = m5bVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (fkd e2) {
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
            int F = wz8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                mg9 mg9Var = this.b;
                mg9Var.b = 4;
                if (mg9Var.c == 1) {
                    mg9Var.c = 3;
                }
                g(ikd.a(1000, null));
                this.d.e();
                j();
                return;
            }
            mw2 mw2Var = new mw2("FinishThread", this, i, b);
            pp4 pp4Var = mw2Var.a.d;
            if (pp4Var != null) {
                ArrayList arrayList = (ArrayList) pp4Var.r();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    oe5 oe5Var = (oe5) obj;
                    try {
                        try {
                            oe5Var.getClass();
                        } catch (Throwable unused) {
                            oe5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            mw2Var.start();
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
        pp4 pp4Var = this.d;
        ikd ikdVar = this.s;
        ikd ikdVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) pp4Var.r();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oe5 oe5Var = (oe5) obj;
            try {
                try {
                    oe5Var.a((ekd) pp4Var.b, ikdVar, ikdVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                oe5Var.getClass();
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
        rt8 rt8Var = this.e;
        synchronized (rt8Var) {
        }
        rt8Var.e();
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

    public final void g(ikd ikdVar) {
        if (ikdVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    bpd bpdVar = this.k;
                    if (bpdVar == null) {
                        return;
                    }
                    bpdVar.e(ikdVar);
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
        gkd gkdVar;
        gkd gkdVar2;
        String str;
        try {
            byte b = 1;
            su6 su6Var = new su6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                jkd jkdVar = new jkd(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                rs7.a.nextBytes(bArr);
                String a = e51.a(bArr);
                zpa zpaVar = this.c;
                zpaVar.e = a;
                String m = ny6.m("GET ", (String) zpaVar.d, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) zpaVar.c});
                arrayList.add(zpa.h);
                arrayList.add(zpa.n);
                arrayList.add(zpa.r);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) zpaVar.e});
                String str2 = (String) zpaVar.b;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + e51.a(rs7.a(str2))});
                }
                StringBuilder l = y40.l(m, "\r\n");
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
                ArrayList arrayList2 = (ArrayList) this.d.r();
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    oe5 oe5Var = (oe5) obj2;
                    try {
                        try {
                            oe5Var.getClass();
                        } catch (Throwable unused) {
                            oe5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    jkdVar.write(rs7.a(sb));
                    jkdVar.flush();
                    ah3 ah3Var = new ah3(this);
                    try {
                        String b2 = rs7.b(su6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new fkd(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            tt5 tt5Var = new tt5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = rs7.b(su6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            ah3.I0(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new fkd(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                ah3.I0(sb2.toString(), treeMap);
                            }
                            if (tt5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        su6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new u88(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + tt5Var, tt5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new u88(10, "The opening handshake response does not contain 'Upgrade' header.", tt5Var);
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
                                            throw new u88(12, "The opening handshake response does not contain 'Connection' header.", tt5Var);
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
                                                        throw new u88(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", tt5Var);
                                                    }
                                                    try {
                                                        if (!e51.a(MessageDigest.getInstance("SHA-1").digest(rs7.a(nk4.q(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new u88(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", tt5Var);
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
                                                                        if (mnf.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                cm8 cm8Var = new cm8(str4);
                                                                                cm8Var.c = 32768;
                                                                                gkdVar2 = cm8Var;
                                                                            } else {
                                                                                gkdVar2 = new gkd(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (mnf.a(str5)) {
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
                                                                                        if (str == null || mnf.a(str)) {
                                                                                            if (!mnf.a(str5)) {
                                                                                                nn6.k("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !mnf.a(str)) {
                                                                                                nn6.k("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            gkdVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            gkdVar = gkdVar2;
                                                                            if (gkdVar != null) {
                                                                                throw new u88(16, y40.i("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), tt5Var);
                                                                            }
                                                                            String str6 = gkdVar.a;
                                                                            zpa zpaVar2 = ((ekd) ah3Var.a).c;
                                                                            if (str6 == null) {
                                                                                zpaVar2.getClass();
                                                                            }
                                                                            throw new u88(17, y40.i("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), tt5Var);
                                                                        }
                                                                    }
                                                                }
                                                                gkdVar = null;
                                                                if (gkdVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        gkd gkdVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            gkd gkdVar4 = (gkd) obj3;
                                                            if (gkdVar4 instanceof cm8) {
                                                                if (gkdVar3 != null) {
                                                                    throw new u88(18, y40.j("'", gkdVar3.a, "' extension and '", gkdVar4.a, "' extension conflict with each other."), tt5Var);
                                                                }
                                                                gkdVar3 = gkdVar4;
                                                            }
                                                        }
                                                        ((ekd) ah3Var.a).l = arrayList3;
                                                    }
                                                    ah3Var.V0(tt5Var, treeMap);
                                                    this.h = su6Var;
                                                    this.i = jkdVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new u88(13, "'Upgrade' was not found in 'Connection' header.", tt5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new u88(11, "'websocket' was not found in 'Upgrade' header.", tt5Var);
                        } catch (Exception unused6) {
                            throw new fkd(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new fkd(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new fkd(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new fkd(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new fkd(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        bl9 bl9Var = new bl9(this);
        bpd bpdVar = new bpd(this);
        synchronized (this.g) {
            this.j = bl9Var;
            this.k = bpdVar;
        }
        pp4 pp4Var = bl9Var.a.d;
        int i = 0;
        if (pp4Var != null) {
            ArrayList arrayList = (ArrayList) pp4Var.r();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                oe5 oe5Var = (oe5) obj;
                try {
                    try {
                        oe5Var.getClass();
                    } catch (Throwable unused) {
                        oe5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        pp4 pp4Var2 = bpdVar.a.d;
        if (pp4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) pp4Var2.r();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                oe5 oe5Var2 = (oe5) obj2;
                try {
                    try {
                        oe5Var2.getClass();
                    } catch (Throwable unused3) {
                        oe5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        bl9Var.start();
        bpdVar.start();
    }

    public final void j() {
        bl9 bl9Var;
        bpd bpdVar;
        synchronized (this.g) {
            bl9Var = this.j;
            bpdVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (bl9Var != null) {
            bl9Var.h();
        }
        if (bpdVar != null) {
            bpdVar.f();
        }
    }
}
