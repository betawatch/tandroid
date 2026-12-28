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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jwf {
    public final zva a;
    public final b99 b;
    public final fha c;
    public final sm4 d;
    public final pm8 e;
    public final pm8 f;
    public np6 h;
    public owf i;
    public od9 j;
    public f1g k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public nwf s;
    public nwf t;
    public gf8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public jwf(boolean z, String str, String str2, String str3, zva zvaVar) {
        this.a = zvaVar;
        b99 b99Var = new b99((byte) 6);
        b99Var.c = 1;
        b99Var.b = 1;
        this.b = b99Var;
        this.c = new fha(str, str2, str3, z);
        this.d = new sm4(this);
        byte b = 16;
        this.e = new pm8(this, "PingSender", new egi(b));
        this.f = new pm8(this, "PongSender", new egi(b));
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
                mb5 mb5Var = (mb5) obj;
                try {
                    try {
                        nm.h3(new xd7((Object) mb5Var, r11.c, mb5Var.a, mb5Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        mb5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            b99 b99Var = this.b;
            if (b99Var.b != 1) {
                throw new kwf(1, "The current state of the WebSocket is not CREATED.");
            }
            b99Var.b = 2;
        }
        this.d.f();
        try {
            zva zvaVar = this.a;
            try {
                zvaVar.a();
                h(zvaVar.g);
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
                        lwf lwfVar = (lwf) obj;
                        if (lwfVar instanceof gf8) {
                            gf8Var = (gf8) lwfVar;
                            break;
                        }
                    }
                }
                this.u = gf8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (kwf e) {
                Socket socket = zvaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (kwf e2) {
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
            int F = vs8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                b99 b99Var = this.b;
                b99Var.b = 4;
                if (b99Var.c == 1) {
                    b99Var.c = 3;
                }
                g(nwf.a(1000, null));
                this.d.f();
                j();
                return;
            }
            pu2 pu2Var = new pu2("FinishThread", this, i, b);
            sm4 sm4Var = pu2Var.a.d;
            if (sm4Var != null) {
                ArrayList arrayList = (ArrayList) sm4Var.u();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    mb5 mb5Var = (mb5) obj;
                    try {
                        try {
                            mb5Var.getClass();
                        } catch (Throwable unused) {
                            mb5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            pu2Var.start();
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
        sm4 sm4Var = this.d;
        nwf nwfVar = this.s;
        nwf nwfVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) sm4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mb5 mb5Var = (mb5) obj;
            try {
                try {
                    mb5Var.a((jwf) sm4Var.c, nwfVar, nwfVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                mb5Var.getClass();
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
        pm8 pm8Var = this.e;
        synchronized (pm8Var) {
        }
        pm8Var.e();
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

    public final void g(nwf nwfVar) {
        if (nwfVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    f1g f1gVar = this.k;
                    if (f1gVar == null) {
                        return;
                    }
                    f1gVar.e(nwfVar);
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
        lwf lwfVar;
        lwf lwfVar2;
        String str;
        try {
            byte b = 1;
            np6 np6Var = new np6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                owf owfVar = new owf(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                wm7.a.nextBytes(bArr);
                String a = be1.a(bArr);
                fha fhaVar = this.c;
                fhaVar.e = a;
                String o = ss6.o("GET ", (String) fhaVar.d, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) fhaVar.c});
                arrayList.add(fha.h);
                arrayList.add(fha.n);
                arrayList.add(fha.r);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) fhaVar.e});
                String str2 = (String) fhaVar.b;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + be1.a(wm7.a(str2))});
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
                    mb5 mb5Var = (mb5) obj2;
                    try {
                        try {
                            mb5Var.getClass();
                        } catch (Throwable unused) {
                            mb5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    owfVar.write(wm7.a(sb));
                    owfVar.flush();
                    bf3 bf3Var = new bf3((Object) this, (byte) 12);
                    try {
                        String b2 = wm7.b(np6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new kwf(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            cp5 cp5Var = new cp5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = wm7.b(np6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            bf3.t(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new kwf(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                bf3.t(sb2.toString(), treeMap);
                            }
                            if (cp5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        np6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new n28(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + cp5Var, cp5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new n28(10, "The opening handshake response does not contain 'Upgrade' header.", cp5Var);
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
                                            throw new n28(12, "The opening handshake response does not contain 'Connection' header.", cp5Var);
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
                                                        throw new n28(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", cp5Var);
                                                    }
                                                    try {
                                                        if (!be1.a(MessageDigest.getInstance("SHA-1").digest(wm7.a(rh4.q(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new n28(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", cp5Var);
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
                                                                        if (j0i.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                gf8 gf8Var = new gf8(str4);
                                                                                gf8Var.c = 32768;
                                                                                lwfVar2 = gf8Var;
                                                                            } else {
                                                                                lwfVar2 = new lwf(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (j0i.a(str5)) {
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
                                                                                        if (str == null || j0i.a(str)) {
                                                                                            if (!j0i.a(str5)) {
                                                                                                ji6.l("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !j0i.a(str)) {
                                                                                                ji6.l("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            lwfVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            lwfVar = lwfVar2;
                                                                            if (lwfVar != null) {
                                                                                throw new n28(16, h50.i("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), cp5Var);
                                                                            }
                                                                            String str6 = lwfVar.a;
                                                                            fha fhaVar2 = ((jwf) bf3Var.b).c;
                                                                            if (str6 == null) {
                                                                                fhaVar2.getClass();
                                                                            }
                                                                            throw new n28(17, h50.i("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), cp5Var);
                                                                        }
                                                                    }
                                                                }
                                                                lwfVar = null;
                                                                if (lwfVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        lwf lwfVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            lwf lwfVar4 = (lwf) obj3;
                                                            if (lwfVar4 instanceof gf8) {
                                                                if (lwfVar3 != null) {
                                                                    throw new n28(18, h50.j("'", lwfVar3.a, "' extension and '", lwfVar4.a, "' extension conflict with each other."), cp5Var);
                                                                }
                                                                lwfVar3 = lwfVar4;
                                                            }
                                                        }
                                                        ((jwf) bf3Var.b).l = arrayList3;
                                                    }
                                                    bf3Var.z(cp5Var, treeMap);
                                                    this.h = np6Var;
                                                    this.i = owfVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new n28(13, "'Upgrade' was not found in 'Connection' header.", cp5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new n28(11, "'websocket' was not found in 'Upgrade' header.", cp5Var);
                        } catch (Exception unused6) {
                            throw new kwf(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new kwf(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new kwf(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new kwf(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new kwf(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        od9 od9Var = new od9(this);
        f1g f1gVar = new f1g(this);
        synchronized (this.g) {
            this.j = od9Var;
            this.k = f1gVar;
        }
        sm4 sm4Var = od9Var.a.d;
        int i = 0;
        if (sm4Var != null) {
            ArrayList arrayList = (ArrayList) sm4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                mb5 mb5Var = (mb5) obj;
                try {
                    try {
                        mb5Var.getClass();
                    } catch (Throwable unused) {
                        mb5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        sm4 sm4Var2 = f1gVar.a.d;
        if (sm4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) sm4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                mb5 mb5Var2 = (mb5) obj2;
                try {
                    try {
                        mb5Var2.getClass();
                    } catch (Throwable unused3) {
                        mb5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        od9Var.start();
        f1gVar.start();
    }

    public final void j() {
        od9 od9Var;
        f1g f1gVar;
        synchronized (this.g) {
            od9Var = this.j;
            f1gVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (od9Var != null) {
            od9Var.h();
        }
        if (f1gVar != null) {
            f1gVar.f();
        }
    }
}
