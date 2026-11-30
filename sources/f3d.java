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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class f3d {
    public final sra a;
    public final a49 b;
    public final nca c;
    public final zi4 d;
    public final oh8 e;
    public final oh8 f;
    public yk6 h;
    public k3d i;
    public q89 j;
    public c8d k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public j3d s;
    public j3d t;
    public y98 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public f3d(boolean z, String str, String str2, String str3, sra sraVar) {
        this.a = sraVar;
        a49 a49Var = new a49((byte) 6);
        a49Var.c = 1;
        a49Var.b = 1;
        this.b = a49Var;
        nca ncaVar = new nca();
        ncaVar.a = str;
        ncaVar.b = str2;
        ncaVar.c = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
        this.c = ncaVar;
        zi4 zi4Var = new zi4();
        zi4Var.c = new ArrayList();
        zi4Var.a = true;
        zi4Var.b = this;
        this.d = zi4Var;
        byte b = 16;
        this.e = new oh8(this, "PingSender", new sh5(b));
        this.f = new oh8(this, "PongSender", new sh5(b));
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
                t55 t55Var = (t55) obj;
                try {
                    try {
                        hl.d3(new aa7((Object) t55Var, r11.b, t55Var.a, t55Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        t55Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            a49 a49Var = this.b;
            if (a49Var.b != 1) {
                throw new g3d(1, "The current state of the WebSocket is not CREATED.");
            }
            a49Var.b = 2;
        }
        this.d.e();
        try {
            sra sraVar = this.a;
            try {
                sraVar.a();
                h(sraVar.g);
                ArrayList arrayList = this.l;
                y98 y98Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        h3d h3dVar = (h3d) obj;
                        if (h3dVar instanceof y98) {
                            y98Var = (y98) h3dVar;
                            break;
                        }
                    }
                }
                this.u = y98Var;
                this.b.b = 3;
                this.d.e();
                i();
            } catch (g3d e) {
                Socket socket = sraVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (g3d e2) {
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
            int F = tn8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                a49 a49Var = this.b;
                a49Var.b = 4;
                if (a49Var.c == 1) {
                    a49Var.c = 3;
                }
                g(j3d.a(1000, null));
                this.d.e();
                j();
                return;
            }
            at2 at2Var = new at2("FinishThread", this, i, b);
            zi4 zi4Var = at2Var.a.d;
            if (zi4Var != null) {
                ArrayList arrayList = (ArrayList) zi4Var.u();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    t55 t55Var = (t55) obj;
                    try {
                        try {
                            t55Var.getClass();
                        } catch (Throwable unused) {
                            t55Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            at2Var.start();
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
        zi4 zi4Var = this.d;
        j3d j3dVar = this.s;
        j3d j3dVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) zi4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            t55 t55Var = (t55) obj;
            try {
                try {
                    t55Var.a((f3d) zi4Var.b, j3dVar, j3dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                t55Var.getClass();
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
        oh8 oh8Var = this.e;
        synchronized (oh8Var) {
        }
        oh8Var.e();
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

    public final void g(j3d j3dVar) {
        if (j3dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    c8d c8dVar = this.k;
                    if (c8dVar == null) {
                        return;
                    }
                    c8dVar.e(j3dVar);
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
        h3d h3dVar;
        h3d h3dVar2;
        String str;
        try {
            byte b = 1;
            yk6 yk6Var = new yk6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                k3d k3dVar = new k3d(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                si7.a.nextBytes(bArr);
                String a = f31.a(bArr);
                nca ncaVar = this.c;
                ncaVar.d = a;
                String o = uv6.o("GET ", (String) ncaVar.c, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) ncaVar.b});
                arrayList.add(nca.f);
                arrayList.add(nca.h);
                arrayList.add(nca.n);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) ncaVar.d});
                String str2 = (String) ncaVar.a;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + f31.a(si7.a(str2))});
                }
                StringBuilder l = b00.l(o, "\r\n");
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
                    t55 t55Var = (t55) obj2;
                    try {
                        try {
                            t55Var.getClass();
                        } catch (Throwable unused) {
                            t55Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    k3dVar.write(si7.a(sb));
                    k3dVar.flush();
                    h44 h44Var = new h44((Object) this, (byte) 9);
                    try {
                        String b2 = si7.b(yk6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new g3d(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            sk5 sk5Var = new sk5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = si7.b(yk6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            h44.T(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new g3d(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                h44.T(sb2.toString(), treeMap);
                            }
                            if (sk5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        yk6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new ww7(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + sk5Var, sk5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new ww7(10, "The opening handshake response does not contain 'Upgrade' header.", sk5Var);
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
                                            throw new ww7(12, "The opening handshake response does not contain 'Connection' header.", sk5Var);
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
                                                        throw new ww7(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", sk5Var);
                                                    }
                                                    try {
                                                        if (!f31.a(MessageDigest.getInstance("SHA-1").digest(si7.a(se4.p(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new ww7(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", sk5Var);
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
                                                                        if (a5f.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                y98 y98Var = new y98(str4);
                                                                                y98Var.c = 32768;
                                                                                h3dVar2 = y98Var;
                                                                            } else {
                                                                                h3dVar2 = new h3d(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (a5f.a(str5)) {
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
                                                                                        if (str == null || a5f.a(str)) {
                                                                                            if (!a5f.a(str5)) {
                                                                                                wd6.i("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !a5f.a(str)) {
                                                                                                wd6.i("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            h3dVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            h3dVar = h3dVar2;
                                                                            if (h3dVar != null) {
                                                                                throw new ww7(16, b00.i("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), sk5Var);
                                                                            }
                                                                            String str6 = h3dVar.a;
                                                                            nca ncaVar2 = ((f3d) h44Var.b).c;
                                                                            if (str6 == null) {
                                                                                ncaVar2.getClass();
                                                                            }
                                                                            throw new ww7(17, b00.i("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), sk5Var);
                                                                        }
                                                                    }
                                                                }
                                                                h3dVar = null;
                                                                if (h3dVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        h3d h3dVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            h3d h3dVar4 = (h3d) obj3;
                                                            if (h3dVar4 instanceof y98) {
                                                                if (h3dVar3 != null) {
                                                                    throw new ww7(18, b00.j("'", h3dVar3.a, "' extension and '", h3dVar4.a, "' extension conflict with each other."), sk5Var);
                                                                }
                                                                h3dVar3 = h3dVar4;
                                                            }
                                                        }
                                                        ((f3d) h44Var.b).l = arrayList3;
                                                    }
                                                    h44Var.b0(sk5Var, treeMap);
                                                    this.h = yk6Var;
                                                    this.i = k3dVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new ww7(13, "'Upgrade' was not found in 'Connection' header.", sk5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new ww7(11, "'websocket' was not found in 'Upgrade' header.", sk5Var);
                        } catch (Exception unused6) {
                            throw new g3d(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new g3d(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new g3d(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new g3d(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new g3d(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        q89 q89Var = new q89(this);
        c8d c8dVar = new c8d(this);
        synchronized (this.g) {
            this.j = q89Var;
            this.k = c8dVar;
        }
        zi4 zi4Var = q89Var.a.d;
        int i = 0;
        if (zi4Var != null) {
            ArrayList arrayList = (ArrayList) zi4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                t55 t55Var = (t55) obj;
                try {
                    try {
                        t55Var.getClass();
                    } catch (Throwable unused) {
                        t55Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        zi4 zi4Var2 = c8dVar.a.d;
        if (zi4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) zi4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                t55 t55Var2 = (t55) obj2;
                try {
                    try {
                        t55Var2.getClass();
                    } catch (Throwable unused3) {
                        t55Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        q89Var.start();
        c8dVar.start();
    }

    public final void j() {
        q89 q89Var;
        c8d c8dVar;
        synchronized (this.g) {
            q89Var = this.j;
            c8dVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (q89Var != null) {
            q89Var.h();
        }
        if (c8dVar != null) {
            c8dVar.f();
        }
    }
}
