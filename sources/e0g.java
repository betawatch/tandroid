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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class e0g {
    public final uxa a;
    public final ua9 b;
    public final zia c;
    public final tm4 d;
    public final ho8 e;
    public final ho8 f;
    public iq6 h;
    public j0g i;
    public gf9 j;
    public a5g k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public i0g s;
    public i0g t;
    public yg8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public e0g(boolean z, String str, String str2, String str3, uxa uxaVar) {
        this.a = uxaVar;
        ua9 ua9Var = new ua9((byte) 6);
        ua9Var.c = 1;
        ua9Var.b = 1;
        this.b = ua9Var;
        this.c = new zia(str, str2, str3, z);
        this.d = new tm4(this);
        byte b = 16;
        this.e = new ho8(this, "PingSender", new yji(b));
        this.f = new ho8(this, "PongSender", new yji(b));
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
                ob5 ob5Var = (ob5) obj;
                try {
                    try {
                        nm.h3(new ef7((Object) ob5Var, r11.c, ob5Var.a, ob5Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        ob5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            ua9 ua9Var = this.b;
            if (ua9Var.b != 1) {
                throw new f0g(1, "The current state of the WebSocket is not CREATED.");
            }
            ua9Var.b = 2;
        }
        this.d.f();
        try {
            uxa uxaVar = this.a;
            try {
                uxaVar.a();
                h(uxaVar.g);
                ArrayList arrayList = this.l;
                yg8 yg8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        g0g g0gVar = (g0g) obj;
                        if (g0gVar instanceof yg8) {
                            yg8Var = (yg8) g0gVar;
                            break;
                        }
                    }
                }
                this.u = yg8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (f0g e) {
                Socket socket = uxaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (f0g e2) {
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
            int F = nu8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                ua9 ua9Var = this.b;
                ua9Var.b = 4;
                if (ua9Var.c == 1) {
                    ua9Var.c = 3;
                }
                g(i0g.a(1000, null));
                this.d.f();
                j();
                return;
            }
            qu2 qu2Var = new qu2("FinishThread", this, i, b);
            tm4 tm4Var = qu2Var.a.d;
            if (tm4Var != null) {
                ArrayList arrayList = (ArrayList) tm4Var.u();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ob5 ob5Var = (ob5) obj;
                    try {
                        try {
                            ob5Var.getClass();
                        } catch (Throwable unused) {
                            ob5Var.getClass();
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
        tm4 tm4Var = this.d;
        i0g i0gVar = this.s;
        i0g i0gVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) tm4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ob5 ob5Var = (ob5) obj;
            try {
                try {
                    ob5Var.a((e0g) tm4Var.c, i0gVar, i0gVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                ob5Var.getClass();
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
        ho8 ho8Var = this.e;
        synchronized (ho8Var) {
        }
        ho8Var.e();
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

    public final void g(i0g i0gVar) {
        if (i0gVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    a5g a5gVar = this.k;
                    if (a5gVar == null) {
                        return;
                    }
                    a5gVar.e(i0gVar);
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
        g0g g0gVar;
        g0g g0gVar2;
        String str;
        try {
            byte b = 1;
            iq6 iq6Var = new iq6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                j0g j0gVar = new j0g(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                bo7.a.nextBytes(bArr);
                String a = ce1.a(bArr);
                zia ziaVar = this.c;
                ziaVar.e = a;
                String o = zt6.o("GET ", (String) ziaVar.d, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) ziaVar.c});
                arrayList.add(zia.h);
                arrayList.add(zia.n);
                arrayList.add(zia.r);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) ziaVar.e});
                String str2 = (String) ziaVar.b;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + ce1.a(bo7.a(str2))});
                }
                StringBuilder l = h50.l(o, "\r\n");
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
                    ob5 ob5Var = (ob5) obj2;
                    try {
                        try {
                            ob5Var.getClass();
                        } catch (Throwable unused) {
                            ob5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    j0gVar.write(bo7.a(sb));
                    j0gVar.flush();
                    cf3 cf3Var = new cf3((Object) this, (byte) 12);
                    try {
                        String b2 = bo7.b(iq6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new f0g(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            ep5 ep5Var = new ep5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = bo7.b(iq6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            cf3.t(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new f0g(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                cf3.t(sb2.toString(), treeMap);
                            }
                            if (ep5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        iq6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new f48(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + ep5Var, ep5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new f48(10, "The opening handshake response does not contain 'Upgrade' header.", ep5Var);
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
                                            throw new f48(12, "The opening handshake response does not contain 'Connection' header.", ep5Var);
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
                                                        throw new f48(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", ep5Var);
                                                    }
                                                    try {
                                                        if (!ce1.a(MessageDigest.getInstance("SHA-1").digest(bo7.a(sh4.q(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new f48(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", ep5Var);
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
                                                                        if (b4i.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                yg8 yg8Var = new yg8(str4);
                                                                                yg8Var.c = 32768;
                                                                                g0gVar2 = yg8Var;
                                                                            } else {
                                                                                g0gVar2 = new g0g(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (b4i.a(str5)) {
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
                                                                                        if (str == null || b4i.a(str)) {
                                                                                            if (!b4i.a(str5)) {
                                                                                                ej6.j("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !b4i.a(str)) {
                                                                                                ej6.j("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            g0gVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            g0gVar = g0gVar2;
                                                                            if (g0gVar != null) {
                                                                                throw new f48(16, h50.i("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), ep5Var);
                                                                            }
                                                                            String str6 = g0gVar.a;
                                                                            zia ziaVar2 = ((e0g) cf3Var.b).c;
                                                                            if (str6 == null) {
                                                                                ziaVar2.getClass();
                                                                            }
                                                                            throw new f48(17, h50.i("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), ep5Var);
                                                                        }
                                                                    }
                                                                }
                                                                g0gVar = null;
                                                                if (g0gVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        g0g g0gVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            g0g g0gVar4 = (g0g) obj3;
                                                            if (g0gVar4 instanceof yg8) {
                                                                if (g0gVar3 != null) {
                                                                    throw new f48(18, h50.j("'", g0gVar3.a, "' extension and '", g0gVar4.a, "' extension conflict with each other."), ep5Var);
                                                                }
                                                                g0gVar3 = g0gVar4;
                                                            }
                                                        }
                                                        ((e0g) cf3Var.b).l = arrayList3;
                                                    }
                                                    cf3Var.z(ep5Var, treeMap);
                                                    this.h = iq6Var;
                                                    this.i = j0gVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new f48(13, "'Upgrade' was not found in 'Connection' header.", ep5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new f48(11, "'websocket' was not found in 'Upgrade' header.", ep5Var);
                        } catch (Exception unused6) {
                            throw new f0g(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new f0g(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new f0g(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new f0g(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new f0g(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        gf9 gf9Var = new gf9(this);
        a5g a5gVar = new a5g(this);
        synchronized (this.g) {
            this.j = gf9Var;
            this.k = a5gVar;
        }
        tm4 tm4Var = gf9Var.a.d;
        int i = 0;
        if (tm4Var != null) {
            ArrayList arrayList = (ArrayList) tm4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ob5 ob5Var = (ob5) obj;
                try {
                    try {
                        ob5Var.getClass();
                    } catch (Throwable unused) {
                        ob5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        tm4 tm4Var2 = a5gVar.a.d;
        if (tm4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) tm4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ob5 ob5Var2 = (ob5) obj2;
                try {
                    try {
                        ob5Var2.getClass();
                    } catch (Throwable unused3) {
                        ob5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        gf9Var.start();
        a5gVar.start();
    }

    public final void j() {
        gf9 gf9Var;
        a5g a5gVar;
        synchronized (this.g) {
            gf9Var = this.j;
            a5gVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (gf9Var != null) {
            gf9Var.h();
        }
        if (a5gVar != null) {
            a5gVar.f();
        }
    }
}
