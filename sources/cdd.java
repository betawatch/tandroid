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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class cdd {
    public final oza a;
    public final mb9 b;
    public final yja c;
    public final sl4 d;
    public final ro8 e;
    public final ro8 f;
    public aq6 h;
    public hdd i;
    public bg9 j;
    public aid k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public gdd s;
    public gdd t;
    public ah8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public cdd(boolean z, String str, String str2, String str3, oza ozaVar) {
        this.a = ozaVar;
        mb9 mb9Var = new mb9((byte) 6);
        mb9Var.c = 1;
        mb9Var.b = 1;
        this.b = mb9Var;
        this.c = new yja(str, str2, str3, z);
        sl4 sl4Var = new sl4();
        sl4Var.c = new ArrayList();
        sl4Var.a = true;
        sl4Var.b = this;
        this.d = sl4Var;
        byte b = 16;
        this.e = new ro8(this, "PingSender", new nm5(b));
        this.f = new ro8(this, "PongSender", new nm5(b));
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
                ha5 ha5Var = (ha5) obj;
                try {
                    try {
                        bm.g3(new kf7((Object) ha5Var, r11.b, ha5Var.a, ha5Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        ha5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            mb9 mb9Var = this.b;
            if (mb9Var.b != 1) {
                throw new ddd(1, "The current state of the WebSocket is not CREATED.");
            }
            mb9Var.b = 2;
        }
        this.d.f();
        try {
            oza ozaVar = this.a;
            try {
                ozaVar.a();
                h(ozaVar.g);
                ArrayList arrayList = this.l;
                ah8 ah8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        edd eddVar = (edd) obj;
                        if (eddVar instanceof ah8) {
                            ah8Var = (ah8) eddVar;
                            break;
                        }
                    }
                }
                this.u = ah8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (ddd e) {
                Socket socket = ozaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (ddd e2) {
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
            int F = vu8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                mb9 mb9Var = this.b;
                mb9Var.b = 4;
                if (mb9Var.c == 1) {
                    mb9Var.c = 3;
                }
                g(gdd.a(1000, null));
                this.d.f();
                j();
                return;
            }
            ev2 ev2Var = new ev2("FinishThread", this, i, b);
            sl4 sl4Var = ev2Var.a.d;
            if (sl4Var != null) {
                ArrayList arrayList = (ArrayList) sl4Var.u();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ha5 ha5Var = (ha5) obj;
                    try {
                        try {
                            ha5Var.getClass();
                        } catch (Throwable unused) {
                            ha5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            ev2Var.start();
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
        sl4 sl4Var = this.d;
        gdd gddVar = this.s;
        gdd gddVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) sl4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ha5 ha5Var = (ha5) obj;
            try {
                try {
                    ha5Var.a((cdd) sl4Var.b, gddVar, gddVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                ha5Var.getClass();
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
        ro8 ro8Var = this.e;
        synchronized (ro8Var) {
        }
        ro8Var.e();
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

    public final void g(gdd gddVar) {
        if (gddVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    aid aidVar = this.k;
                    if (aidVar == null) {
                        return;
                    }
                    aidVar.e(gddVar);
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
        edd eddVar;
        edd eddVar2;
        String str;
        try {
            byte b = 1;
            aq6 aq6Var = new aq6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                hdd hddVar = new hdd(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                co7.a.nextBytes(bArr);
                String a = k41.a(bArr);
                yja yjaVar = this.c;
                yjaVar.e = a;
                String x = ho4.x("GET ", (String) yjaVar.d, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) yjaVar.c});
                arrayList.add(yja.h);
                arrayList.add(yja.n);
                arrayList.add(yja.r);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) yjaVar.e});
                String str2 = (String) yjaVar.b;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + k41.a(co7.a(str2))});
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
                    ha5 ha5Var = (ha5) obj2;
                    try {
                        try {
                            ha5Var.getClass();
                        } catch (Throwable unused) {
                            ha5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    hddVar.write(co7.a(sb));
                    hddVar.flush();
                    zd3 zd3Var = new zd3(this);
                    try {
                        String b2 = co7.b(aq6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new ddd(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            mp5 mp5Var = new mp5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = co7.b(aq6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            zd3.F0(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new ddd(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                zd3.F0(sb2.toString(), treeMap);
                            }
                            if (mp5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        aq6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new v38(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + mp5Var, mp5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new v38(10, "The opening handshake response does not contain 'Upgrade' header.", mp5Var);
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
                                            throw new v38(12, "The opening handshake response does not contain 'Connection' header.", mp5Var);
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
                                                        throw new v38(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", mp5Var);
                                                    }
                                                    try {
                                                        if (!k41.a(MessageDigest.getInstance("SHA-1").digest(co7.a(ho4.o(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new v38(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", mp5Var);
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
                                                                        if (cff.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                ah8 ah8Var = new ah8(str4);
                                                                                ah8Var.c = 32768;
                                                                                eddVar2 = ah8Var;
                                                                            } else {
                                                                                eddVar2 = new edd(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (cff.a(str5)) {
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
                                                                                        if (str == null || cff.a(str)) {
                                                                                            if (!cff.a(str5)) {
                                                                                                vi6.i("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !cff.a(str)) {
                                                                                                vi6.i("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            eddVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            eddVar = eddVar2;
                                                                            if (eddVar != null) {
                                                                                throw new v38(16, o40.j("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), mp5Var);
                                                                            }
                                                                            String str6 = eddVar.a;
                                                                            yja yjaVar2 = ((cdd) zd3Var.a).c;
                                                                            if (str6 == null) {
                                                                                yjaVar2.getClass();
                                                                            }
                                                                            throw new v38(17, o40.j("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), mp5Var);
                                                                        }
                                                                    }
                                                                }
                                                                eddVar = null;
                                                                if (eddVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        edd eddVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            edd eddVar4 = (edd) obj3;
                                                            if (eddVar4 instanceof ah8) {
                                                                if (eddVar3 != null) {
                                                                    throw new v38(18, o40.k("'", eddVar3.a, "' extension and '", eddVar4.a, "' extension conflict with each other."), mp5Var);
                                                                }
                                                                eddVar3 = eddVar4;
                                                            }
                                                        }
                                                        ((cdd) zd3Var.a).l = arrayList3;
                                                    }
                                                    zd3Var.S0(mp5Var, treeMap);
                                                    this.h = aq6Var;
                                                    this.i = hddVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new v38(13, "'Upgrade' was not found in 'Connection' header.", mp5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new v38(11, "'websocket' was not found in 'Upgrade' header.", mp5Var);
                        } catch (Exception unused6) {
                            throw new ddd(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new ddd(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new ddd(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new ddd(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new ddd(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        bg9 bg9Var = new bg9(this);
        aid aidVar = new aid(this);
        synchronized (this.g) {
            this.j = bg9Var;
            this.k = aidVar;
        }
        sl4 sl4Var = bg9Var.a.d;
        int i = 0;
        if (sl4Var != null) {
            ArrayList arrayList = (ArrayList) sl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ha5 ha5Var = (ha5) obj;
                try {
                    try {
                        ha5Var.getClass();
                    } catch (Throwable unused) {
                        ha5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        sl4 sl4Var2 = aidVar.a.d;
        if (sl4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) sl4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ha5 ha5Var2 = (ha5) obj2;
                try {
                    try {
                        ha5Var2.getClass();
                    } catch (Throwable unused3) {
                        ha5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        bg9Var.start();
        aidVar.start();
    }

    public final void j() {
        bg9 bg9Var;
        aid aidVar;
        synchronized (this.g) {
            bg9Var = this.j;
            aidVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (bg9Var != null) {
            bg9Var.h();
        }
        if (aidVar != null) {
            aidVar.f();
        }
    }
}
