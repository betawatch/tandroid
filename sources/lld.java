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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class lld {
    public final j6b a;
    public final gh9 b;
    public final qqa c;
    public final tq4 d;
    public final du8 e;
    public final du8 f;
    public zv6 h;
    public qld i;
    public vl9 j;
    public hqd k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public pld s;
    public pld t;
    public om8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public lld(boolean z, String str, String str2, String str3, j6b j6bVar) {
        this.a = j6bVar;
        gh9 gh9Var = new gh9((byte) 6);
        gh9Var.c = 1;
        gh9Var.b = 1;
        this.b = gh9Var;
        this.c = new qqa(str, str2, str3, z);
        tq4 tq4Var = new tq4();
        tq4Var.c = new ArrayList();
        tq4Var.a = true;
        tq4Var.b = this;
        this.d = tq4Var;
        byte b = 16;
        this.e = new du8(this, "PingSender", new ntf(b));
        this.f = new du8(this, "PongSender", new ntf(b));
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
                uf5 uf5Var = (uf5) obj;
                try {
                    try {
                        cn.g3(new vk7((Object) uf5Var, r11.b, uf5Var.a, uf5Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        uf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            gh9 gh9Var = this.b;
            if (gh9Var.b != 1) {
                throw new mld(1, "The current state of the WebSocket is not CREATED.");
            }
            gh9Var.b = 2;
        }
        this.d.e();
        try {
            j6b j6bVar = this.a;
            try {
                j6bVar.a();
                h(j6bVar.g);
                ArrayList arrayList = this.l;
                om8 om8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        nld nldVar = (nld) obj;
                        if (nldVar instanceof om8) {
                            om8Var = (om8) nldVar;
                            break;
                        }
                    }
                }
                this.u = om8Var;
                this.b.b = 3;
                this.d.e();
                i();
            } catch (mld e) {
                Socket socket = j6bVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (mld e2) {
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
            int F = k09.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                gh9 gh9Var = this.b;
                gh9Var.b = 4;
                if (gh9Var.c == 1) {
                    gh9Var.c = 3;
                }
                g(pld.a(1000, null));
                this.d.e();
                j();
                return;
            }
            nx2 nx2Var = new nx2("FinishThread", this, i, b);
            tq4 tq4Var = nx2Var.a.d;
            if (tq4Var != null) {
                ArrayList arrayList = (ArrayList) tq4Var.r();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    uf5 uf5Var = (uf5) obj;
                    try {
                        try {
                            uf5Var.getClass();
                        } catch (Throwable unused) {
                            uf5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            nx2Var.start();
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
        tq4 tq4Var = this.d;
        pld pldVar = this.s;
        pld pldVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) tq4Var.r();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            uf5 uf5Var = (uf5) obj;
            try {
                try {
                    uf5Var.a((lld) tq4Var.b, pldVar, pldVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                uf5Var.getClass();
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
        du8 du8Var = this.e;
        synchronized (du8Var) {
        }
        du8Var.e();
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

    public final void g(pld pldVar) {
        if (pldVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    hqd hqdVar = this.k;
                    if (hqdVar == null) {
                        return;
                    }
                    hqdVar.e(pldVar);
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
        nld nldVar;
        nld nldVar2;
        String str;
        try {
            byte b = 1;
            zv6 zv6Var = new zv6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                qld qldVar = new qld(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                pt7.a.nextBytes(bArr);
                String a = c61.a(bArr);
                qqa qqaVar = this.c;
                qqaVar.e = a;
                String n = jz6.n("GET ", (String) qqaVar.d, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) qqaVar.c});
                arrayList.add(qqa.h);
                arrayList.add(qqa.n);
                arrayList.add(qqa.r);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) qqaVar.e});
                String str2 = (String) qqaVar.b;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + c61.a(pt7.a(str2))});
                }
                StringBuilder l = y50.l(n, "\r\n");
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
                    uf5 uf5Var = (uf5) obj2;
                    try {
                        try {
                            uf5Var.getClass();
                        } catch (Throwable unused) {
                            uf5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    qldVar.write(pt7.a(sb));
                    qldVar.flush();
                    ci3 ci3Var = new ci3(this);
                    try {
                        String b2 = pt7.b(zv6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new mld(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            wu5 wu5Var = new wu5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = pt7.b(zv6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            ci3.O0(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new mld(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                ci3.O0(sb2.toString(), treeMap);
                            }
                            if (wu5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        zv6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new l98(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + wu5Var, wu5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new l98(10, "The opening handshake response does not contain 'Upgrade' header.", wu5Var);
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
                                            throw new l98(12, "The opening handshake response does not contain 'Connection' header.", wu5Var);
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
                                                        throw new l98(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", wu5Var);
                                                    }
                                                    try {
                                                        if (!c61.a(MessageDigest.getInstance("SHA-1").digest(pt7.a(pl4.q(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new l98(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", wu5Var);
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
                                                                        if (rof.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                om8 om8Var = new om8(str4);
                                                                                om8Var.c = 32768;
                                                                                nldVar2 = om8Var;
                                                                            } else {
                                                                                nldVar2 = new nld(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (rof.a(str5)) {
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
                                                                                        if (str == null || rof.a(str)) {
                                                                                            if (!rof.a(str5)) {
                                                                                                to6.k("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !rof.a(str)) {
                                                                                                to6.k("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            nldVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            nldVar = nldVar2;
                                                                            if (nldVar != null) {
                                                                                throw new l98(16, y50.i("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), wu5Var);
                                                                            }
                                                                            String str6 = nldVar.a;
                                                                            qqa qqaVar2 = ((lld) ci3Var.a).c;
                                                                            if (str6 == null) {
                                                                                qqaVar2.getClass();
                                                                            }
                                                                            throw new l98(17, y50.i("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), wu5Var);
                                                                        }
                                                                    }
                                                                }
                                                                nldVar = null;
                                                                if (nldVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        nld nldVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            nld nldVar4 = (nld) obj3;
                                                            if (nldVar4 instanceof om8) {
                                                                if (nldVar3 != null) {
                                                                    throw new l98(18, y50.j("'", nldVar3.a, "' extension and '", nldVar4.a, "' extension conflict with each other."), wu5Var);
                                                                }
                                                                nldVar3 = nldVar4;
                                                            }
                                                        }
                                                        ((lld) ci3Var.a).l = arrayList3;
                                                    }
                                                    ci3Var.b1(wu5Var, treeMap);
                                                    this.h = zv6Var;
                                                    this.i = qldVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new l98(13, "'Upgrade' was not found in 'Connection' header.", wu5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new l98(11, "'websocket' was not found in 'Upgrade' header.", wu5Var);
                        } catch (Exception unused6) {
                            throw new mld(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new mld(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new mld(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new mld(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new mld(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        vl9 vl9Var = new vl9(this);
        hqd hqdVar = new hqd(this);
        synchronized (this.g) {
            this.j = vl9Var;
            this.k = hqdVar;
        }
        tq4 tq4Var = vl9Var.a.d;
        int i = 0;
        if (tq4Var != null) {
            ArrayList arrayList = (ArrayList) tq4Var.r();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                uf5 uf5Var = (uf5) obj;
                try {
                    try {
                        uf5Var.getClass();
                    } catch (Throwable unused) {
                        uf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        tq4 tq4Var2 = hqdVar.a.d;
        if (tq4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) tq4Var2.r();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                uf5 uf5Var2 = (uf5) obj2;
                try {
                    try {
                        uf5Var2.getClass();
                    } catch (Throwable unused3) {
                        uf5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        vl9Var.start();
        hqdVar.start();
    }

    public final void j() {
        vl9 vl9Var;
        hqd hqdVar;
        synchronized (this.g) {
            vl9Var = this.j;
            hqdVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (vl9Var != null) {
            vl9Var.h();
        }
        if (hqdVar != null) {
            hqdVar.f();
        }
    }
}
