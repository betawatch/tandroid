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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class h5d {
    public final pta a;
    public final v59 b;
    public final gea c;
    public final pk4 d;
    public final ij8 e;
    public final ij8 f;
    public pm6 h;
    public m5d i;
    public ka9 j;
    public ead k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public l5d s;
    public l5d t;
    public sb8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public h5d(boolean z, String str, String str2, String str3, pta ptaVar) {
        this.a = ptaVar;
        v59 v59Var = new v59((byte) 6);
        v59Var.c = 1;
        v59Var.b = 1;
        this.b = v59Var;
        gea geaVar = new gea();
        geaVar.a = str;
        geaVar.b = str2;
        geaVar.c = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
        this.c = geaVar;
        pk4 pk4Var = new pk4();
        pk4Var.c = new ArrayList();
        pk4Var.a = true;
        pk4Var.b = this;
        this.d = pk4Var;
        byte b = 16;
        this.e = new ij8(this, "PingSender", new jj5(b));
        this.f = new ij8(this, "PongSender", new jj5(b));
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
                k75 k75Var = (k75) obj;
                try {
                    try {
                        ol.d3(new tb7((Object) k75Var, r11.b, k75Var.a, k75Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        k75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            v59 v59Var = this.b;
            if (v59Var.b != 1) {
                throw new i5d(1, "The current state of the WebSocket is not CREATED.");
            }
            v59Var.b = 2;
        }
        this.d.g();
        try {
            pta ptaVar = this.a;
            try {
                ptaVar.a();
                h(ptaVar.g);
                ArrayList arrayList = this.l;
                sb8 sb8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        j5d j5dVar = (j5d) obj;
                        if (j5dVar instanceof sb8) {
                            sb8Var = (sb8) j5dVar;
                            break;
                        }
                    }
                }
                this.u = sb8Var;
                this.b.b = 3;
                this.d.g();
                i();
            } catch (i5d e) {
                Socket socket = ptaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (i5d e2) {
            Socket socket2 = this.a.g;
            if (socket2 != null) {
                try {
                    socket2.close();
                } catch (Throwable unused2) {
                }
            }
            this.b.b = 5;
            this.d.g();
            throw e2;
        }
    }

    public final void c() {
        synchronized (this.b) {
            int F = np8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                v59 v59Var = this.b;
                v59Var.b = 4;
                if (v59Var.c == 1) {
                    v59Var.c = 3;
                }
                g(l5d.a(1000, null));
                this.d.g();
                j();
                return;
            }
            lu2 lu2Var = new lu2("FinishThread", this, i, b);
            pk4 pk4Var = lu2Var.a.d;
            if (pk4Var != null) {
                ArrayList arrayList = (ArrayList) pk4Var.u();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    k75 k75Var = (k75) obj;
                    try {
                        try {
                            k75Var.getClass();
                        } catch (Throwable unused) {
                            k75Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            lu2Var.start();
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
        this.d.g();
        pk4 pk4Var = this.d;
        l5d l5dVar = this.s;
        l5d l5dVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) pk4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k75 k75Var = (k75) obj;
            try {
                try {
                    k75Var.a((h5d) pk4Var.b, l5dVar, l5dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                k75Var.getClass();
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
        ij8 ij8Var = this.e;
        synchronized (ij8Var) {
        }
        ij8Var.e();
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

    public final void g(l5d l5dVar) {
        if (l5dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    ead eadVar = this.k;
                    if (eadVar == null) {
                        return;
                    }
                    eadVar.e(l5dVar);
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
        j5d j5dVar;
        j5d j5dVar2;
        String str;
        try {
            byte b = 1;
            pm6 pm6Var = new pm6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                m5d m5dVar = new m5d(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                mk7.a.nextBytes(bArr);
                String a = c41.a(bArr);
                gea geaVar = this.c;
                geaVar.d = a;
                String y = ig4.y("GET ", (String) geaVar.c, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) geaVar.b});
                arrayList.add(gea.f);
                arrayList.add(gea.h);
                arrayList.add(gea.n);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) geaVar.d});
                String str2 = (String) geaVar.a;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + c41.a(mk7.a(str2))});
                }
                StringBuilder l = z00.l(y, "\r\n");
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
                    k75 k75Var = (k75) obj2;
                    try {
                        try {
                            k75Var.getClass();
                        } catch (Throwable unused) {
                            k75Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    m5dVar.write(mk7.a(sb));
                    m5dVar.flush();
                    zo3 zo3Var = new zo3((Object) this, (byte) 9);
                    try {
                        String b2 = mk7.b(pm6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new i5d(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            jm5 jm5Var = new jm5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = mk7.b(pm6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            zo3.d0(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new i5d(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                zo3.d0(sb2.toString(), treeMap);
                            }
                            if (jm5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        pm6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new qy7(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + jm5Var, jm5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new qy7(10, "The opening handshake response does not contain 'Upgrade' header.", jm5Var);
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
                                            throw new qy7(12, "The opening handshake response does not contain 'Connection' header.", jm5Var);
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
                                                        throw new qy7(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", jm5Var);
                                                    }
                                                    try {
                                                        if (!c41.a(MessageDigest.getInstance("SHA-1").digest(mk7.a(ig4.o(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new qy7(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", jm5Var);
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
                                                                        if (c7f.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                sb8 sb8Var = new sb8(str4);
                                                                                sb8Var.c = 32768;
                                                                                j5dVar2 = sb8Var;
                                                                            } else {
                                                                                j5dVar2 = new j5d(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (c7f.a(str5)) {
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
                                                                                        if (str == null || c7f.a(str)) {
                                                                                            if (!c7f.a(str5)) {
                                                                                                nf6.i("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !c7f.a(str)) {
                                                                                                nf6.i("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            j5dVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            j5dVar = j5dVar2;
                                                                            if (j5dVar != null) {
                                                                                throw new qy7(16, z00.i("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), jm5Var);
                                                                            }
                                                                            String str6 = j5dVar.a;
                                                                            gea geaVar2 = ((h5d) zo3Var.b).c;
                                                                            if (str6 == null) {
                                                                                geaVar2.getClass();
                                                                            }
                                                                            throw new qy7(17, z00.i("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), jm5Var);
                                                                        }
                                                                    }
                                                                }
                                                                j5dVar = null;
                                                                if (j5dVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        j5d j5dVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            j5d j5dVar4 = (j5d) obj3;
                                                            if (j5dVar4 instanceof sb8) {
                                                                if (j5dVar3 != null) {
                                                                    throw new qy7(18, z00.j("'", j5dVar3.a, "' extension and '", j5dVar4.a, "' extension conflict with each other."), jm5Var);
                                                                }
                                                                j5dVar3 = j5dVar4;
                                                            }
                                                        }
                                                        ((h5d) zo3Var.b).l = arrayList3;
                                                    }
                                                    zo3Var.j0(jm5Var, treeMap);
                                                    this.h = pm6Var;
                                                    this.i = m5dVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new qy7(13, "'Upgrade' was not found in 'Connection' header.", jm5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new qy7(11, "'websocket' was not found in 'Upgrade' header.", jm5Var);
                        } catch (Exception unused6) {
                            throw new i5d(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new i5d(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new i5d(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new i5d(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new i5d(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        ka9 ka9Var = new ka9(this);
        ead eadVar = new ead(this);
        synchronized (this.g) {
            this.j = ka9Var;
            this.k = eadVar;
        }
        pk4 pk4Var = ka9Var.a.d;
        int i = 0;
        if (pk4Var != null) {
            ArrayList arrayList = (ArrayList) pk4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                k75 k75Var = (k75) obj;
                try {
                    try {
                        k75Var.getClass();
                    } catch (Throwable unused) {
                        k75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        pk4 pk4Var2 = eadVar.a.d;
        if (pk4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) pk4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                k75 k75Var2 = (k75) obj2;
                try {
                    try {
                        k75Var2.getClass();
                    } catch (Throwable unused3) {
                        k75Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        ka9Var.start();
        eadVar.start();
    }

    public final void j() {
        ka9 ka9Var;
        ead eadVar;
        synchronized (this.g) {
            ka9Var = this.j;
            eadVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (ka9Var != null) {
            ka9Var.h();
        }
        if (eadVar != null) {
            eadVar.f();
        }
    }
}
