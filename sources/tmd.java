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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tmd {
    public final i7b a;
    public final gi9 b;
    public final qra c;
    public final vq4 d;
    public final dv8 e;
    public final dv8 f;
    public cw6 h;
    public ymd i;
    public vm9 j;
    public qrd k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public xmd s;
    public xmd t;
    public on8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public tmd(boolean z, String str, String str2, String str3, i7b i7bVar) {
        this.a = i7bVar;
        gi9 gi9Var = new gi9((byte) 6);
        gi9Var.c = 1;
        gi9Var.b = 1;
        this.b = gi9Var;
        this.c = new qra(str, str2, str3, z);
        vq4 vq4Var = new vq4();
        vq4Var.c = new ArrayList();
        vq4Var.a = true;
        vq4Var.b = this;
        this.d = vq4Var;
        byte b = 16;
        this.e = new dv8(this, "PingSender", new wuf(b));
        this.f = new dv8(this, "PongSender", new wuf(b));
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
                yf5 yf5Var = (yf5) obj;
                try {
                    try {
                        cn.g3(new ll7((Object) yf5Var, r11.b, yf5Var.a, yf5Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        yf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            gi9 gi9Var = this.b;
            if (gi9Var.b != 1) {
                throw new umd(1, "The current state of the WebSocket is not CREATED.");
            }
            gi9Var.b = 2;
        }
        this.d.e();
        try {
            i7b i7bVar = this.a;
            try {
                i7bVar.a();
                h(i7bVar.g);
                ArrayList arrayList = this.l;
                on8 on8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        vmd vmdVar = (vmd) obj;
                        if (vmdVar instanceof on8) {
                            on8Var = (on8) vmdVar;
                            break;
                        }
                    }
                }
                this.u = on8Var;
                this.b.b = 3;
                this.d.e();
                i();
            } catch (umd e) {
                Socket socket = i7bVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (umd e2) {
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
            int F = j19.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                gi9 gi9Var = this.b;
                gi9Var.b = 4;
                if (gi9Var.c == 1) {
                    gi9Var.c = 3;
                }
                g(xmd.a(1000, null));
                this.d.e();
                j();
                return;
            }
            px2 px2Var = new px2("FinishThread", this, i, b);
            vq4 vq4Var = px2Var.a.d;
            if (vq4Var != null) {
                ArrayList arrayList = (ArrayList) vq4Var.r();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    yf5 yf5Var = (yf5) obj;
                    try {
                        try {
                            yf5Var.getClass();
                        } catch (Throwable unused) {
                            yf5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            px2Var.start();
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
        vq4 vq4Var = this.d;
        xmd xmdVar = this.s;
        xmd xmdVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) vq4Var.r();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yf5 yf5Var = (yf5) obj;
            try {
                try {
                    yf5Var.a((tmd) vq4Var.b, xmdVar, xmdVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                yf5Var.getClass();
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
        dv8 dv8Var = this.e;
        synchronized (dv8Var) {
        }
        dv8Var.e();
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

    public final void g(xmd xmdVar) {
        if (xmdVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    qrd qrdVar = this.k;
                    if (qrdVar == null) {
                        return;
                    }
                    qrdVar.e(xmdVar);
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
        vmd vmdVar;
        vmd vmdVar2;
        String str;
        try {
            byte b = 1;
            cw6 cw6Var = new cw6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                ymd ymdVar = new ymd(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                du7.a.nextBytes(bArr);
                String a = e61.a(bArr);
                qra qraVar = this.c;
                qraVar.e = a;
                String m = yz6.m("GET ", (String) qraVar.d, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) qraVar.c});
                arrayList.add(qra.h);
                arrayList.add(qra.n);
                arrayList.add(qra.r);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) qraVar.e});
                String str2 = (String) qraVar.b;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + e61.a(du7.a(str2))});
                }
                StringBuilder l = y50.l(m, "\r\n");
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
                    yf5 yf5Var = (yf5) obj2;
                    try {
                        try {
                            yf5Var.getClass();
                        } catch (Throwable unused) {
                            yf5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    ymdVar.write(du7.a(sb));
                    ymdVar.flush();
                    ei3 ei3Var = new ei3(this);
                    try {
                        String b2 = du7.b(cw6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new umd(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            av5 av5Var = new av5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = du7.b(cw6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            ei3.O0(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new umd(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                ei3.O0(sb2.toString(), treeMap);
                            }
                            if (av5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        cw6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new ja8(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + av5Var, av5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new ja8(10, "The opening handshake response does not contain 'Upgrade' header.", av5Var);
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
                                            throw new ja8(12, "The opening handshake response does not contain 'Connection' header.", av5Var);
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
                                                        throw new ja8(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", av5Var);
                                                    }
                                                    try {
                                                        if (!e61.a(MessageDigest.getInstance("SHA-1").digest(du7.a(rl4.q(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new ja8(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", av5Var);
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
                                                                        if (zpf.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                on8 on8Var = new on8(str4);
                                                                                on8Var.c = 32768;
                                                                                vmdVar2 = on8Var;
                                                                            } else {
                                                                                vmdVar2 = new vmd(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (zpf.a(str5)) {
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
                                                                                        if (str == null || zpf.a(str)) {
                                                                                            if (!zpf.a(str5)) {
                                                                                                wo6.j("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !zpf.a(str)) {
                                                                                                wo6.j("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            vmdVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            vmdVar = vmdVar2;
                                                                            if (vmdVar != null) {
                                                                                throw new ja8(16, y50.i("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), av5Var);
                                                                            }
                                                                            String str6 = vmdVar.a;
                                                                            qra qraVar2 = ((tmd) ei3Var.a).c;
                                                                            if (str6 == null) {
                                                                                qraVar2.getClass();
                                                                            }
                                                                            throw new ja8(17, y50.i("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), av5Var);
                                                                        }
                                                                    }
                                                                }
                                                                vmdVar = null;
                                                                if (vmdVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        vmd vmdVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            vmd vmdVar4 = (vmd) obj3;
                                                            if (vmdVar4 instanceof on8) {
                                                                if (vmdVar3 != null) {
                                                                    throw new ja8(18, y50.j("'", vmdVar3.a, "' extension and '", vmdVar4.a, "' extension conflict with each other."), av5Var);
                                                                }
                                                                vmdVar3 = vmdVar4;
                                                            }
                                                        }
                                                        ((tmd) ei3Var.a).l = arrayList3;
                                                    }
                                                    ei3Var.b1(av5Var, treeMap);
                                                    this.h = cw6Var;
                                                    this.i = ymdVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new ja8(13, "'Upgrade' was not found in 'Connection' header.", av5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new ja8(11, "'websocket' was not found in 'Upgrade' header.", av5Var);
                        } catch (Exception unused6) {
                            throw new umd(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new umd(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new umd(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new umd(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new umd(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        vm9 vm9Var = new vm9(this);
        qrd qrdVar = new qrd(this);
        synchronized (this.g) {
            this.j = vm9Var;
            this.k = qrdVar;
        }
        vq4 vq4Var = vm9Var.a.d;
        int i = 0;
        if (vq4Var != null) {
            ArrayList arrayList = (ArrayList) vq4Var.r();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                yf5 yf5Var = (yf5) obj;
                try {
                    try {
                        yf5Var.getClass();
                    } catch (Throwable unused) {
                        yf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        vq4 vq4Var2 = qrdVar.a.d;
        if (vq4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) vq4Var2.r();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                yf5 yf5Var2 = (yf5) obj2;
                try {
                    try {
                        yf5Var2.getClass();
                    } catch (Throwable unused3) {
                        yf5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        vm9Var.start();
        qrdVar.start();
    }

    public final void j() {
        vm9 vm9Var;
        qrd qrdVar;
        synchronized (this.g) {
            vm9Var = this.j;
            qrdVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (vm9Var != null) {
            vm9Var.h();
        }
        if (qrdVar != null) {
            qrdVar.f();
        }
    }
}
