// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class q9g {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final doa e = new doa(27);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final HashMap k = new HashMap();
    public static final rhf l = new rhf(1);

    public static void A(n9g n9gVar) {
        w9g w9gVar = n9gVar.v;
        if (n9gVar.L) {
            if (n9gVar.D >= 2) {
                return;
            }
            n9gVar.L = false;
            w9gVar.n();
        }
        w9gVar.a();
    }

    public static String B(int i2, int i3, long j2) {
        return i2 + "/" + j2 + "/" + i3;
    }

    public static String C(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return str;
    }

    public static void D() {
        ArrayList arrayList = new ArrayList();
        for (n9g n9gVar : a.values()) {
            if (n9gVar.v != null && n9gVar.z == 0 && !g.contains(n9gVar)) {
                arrayList.add(n9gVar);
            }
        }
        Collections.sort(arrayList, new p5g((byte) 3));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            w9g w9gVar = ((n9g) arrayList.get(i2)).v;
            if (i2 >= 4) {
                w9gVar.n();
            }
            if (i2 >= 12 && w9gVar.e == null) {
                w9gVar.f = null;
            }
        }
    }

    public static void E() {
        w9g w9gVar;
        StringBuilder sb;
        long j2;
        HashMap hashMap = new HashMap();
        for (n9g n9gVar : a.values()) {
            long j3 = n9gVar.l;
            boolean z = n9gVar.o;
            if (j3 != 0 || z) {
                if (!n9gVar.k && n9gVar.z != 0 && !j && (w9gVar = n9gVar.v) != null && w9gVar.e != null && w9gVar.z) {
                    int i2 = n9gVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j2 = n9gVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j2 = n9gVar.l;
                    }
                    sb.append(j2);
                    hashMap.put(sb.toString(), n9gVar);
                }
            }
        }
        HashMap hashMap2 = k;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                p9g p9gVar = (p9g) entry.getValue();
                pm.r(p9gVar.g);
                if (p9gVar.f != 0) {
                    ConnectionsManager.getInstance(p9gVar.a).cancelRequest(p9gVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                n9g n9gVar2 = (n9g) entry2.getValue();
                p9g p9gVar2 = new p9g(n9gVar2.l, n9gVar2.b, n9gVar2.o ? n9gVar2.n : 0L);
                p9gVar2.d = n9gVar2.s;
                hashMap2.put((String) entry2.getKey(), p9gVar2);
                pm.i3(p9gVar2.g, p9gVar2.e * 1000);
            }
        }
    }

    public static boolean F(n9g n9gVar) {
        return n9gVar.i && !n9gVar.k && gg7.w1(n9gVar.b).r4.D0.f;
    }

    public static void a(n9g n9gVar, String str, String str2) {
        if (TextUtils.equals(n9gVar.q, str) && TextUtils.equals(n9gVar.r, str2)) {
            return;
        }
        n9gVar.q = str;
        n9gVar.r = str2;
        qgc qgcVar = n9gVar.t;
        if (qgcVar != null) {
            qgcVar.chat_data = str;
            qgcVar.public_data = str2;
            qgcVar.public_data_hash = n9gVar.s;
        }
        w9g w9gVar = n9gVar.v;
        if (w9gVar != null) {
            w9gVar.i(f(str, str2));
        }
    }

    public static void b() {
        ArrayList arrayList = h;
        if (arrayList.isEmpty() || !z()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            pm.h3((Runnable) obj);
        }
    }

    public static int c(String str, w9g w9gVar, int i2) {
        int i3;
        n9g n9gVar = m(str) ? (n9g) a.get(str) : null;
        int i4 = 0;
        if (n9gVar == null) {
            return 0;
        }
        if (n9gVar.f > 0) {
            return pm.M(Math.max(50, Math.min(600, r1)));
        }
        int i5 = (w9gVar == null || Math.abs(w9gVar.j - i2) > 1) ? 0 : w9gVar.h;
        if (i5 > 0) {
            return Math.min(pm.M(600.0f), Math.max(pm.M(50.0f), i5));
        }
        o9g o9gVar = (o9g) b.get(n9gVar.a());
        if (o9gVar != null) {
            int e2 = e(i2);
            synchronized (o9gVar) {
                ArrayList arrayList = o9gVar.a;
                int size = arrayList.size();
                int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                i3 = 0;
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    int[] iArr = (int[]) obj;
                    int abs = Math.abs(iArr[0] - e2);
                    if (abs < i6) {
                        i3 = iArr[1];
                        i6 = abs;
                    }
                }
            }
            i4 = i3;
        }
        if (i4 <= 0) {
            i4 = ws7.p2;
        }
        return pm.M(Math.max(50, Math.min(600, i4)));
    }

    public static String d(n9g n9gVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = n9gVar.h;
            boolean z2 = n9gVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", n9gVar.j);
            jSONObject.put("preview", n9gVar.k);
            jSONObject.put("wallet", F(n9gVar));
            Object obj = n9gVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (n9gVar.o) {
                jSONObject.put("surface", "profile");
            }
            s8d f2 = z2 ? zhf.h(n9gVar.b).f() : null;
            if (f2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", f2.id);
                if (!TextUtils.isEmpty(f2.first_name)) {
                    jSONObject2.put("firstName", f2.first_name);
                }
                if (!TextUtils.isEmpty(f2.last_name)) {
                    jSONObject2.put("lastName", f2.last_name);
                }
                String p = iif.p(f2);
                if (!TextUtils.isEmpty(p)) {
                    jSONObject2.put("username", p);
                }
                jSONObject2.put("isPremium", f2.premium);
                jSONObject.put("viewer", jSONObject2);
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return "{}";
        }
    }

    public static int e(int i2) {
        return Math.round(i2 / pm.p);
    }

    public static String f(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            Object obj = str;
            if (str == null) {
                obj = JSONObject.NULL;
            }
            jSONObject.put("chatData", obj);
            Object obj2 = str2;
            if (str2 == null) {
                obj2 = JSONObject.NULL;
            }
            jSONObject.put("publicData", obj2);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "{}";
        }
    }

    public static n9g g(w9g w9gVar) {
        if (w9gVar == null) {
            return null;
        }
        return (n9g) a.get(w9gVar.a);
    }

    public static w9g h(String str) {
        String str2;
        n9g n9gVar = m(str) ? (n9g) a.get(str) : null;
        if (n9gVar == null || z.a()) {
            return null;
        }
        synchronized (n9gVar) {
            w9g w9gVar = n9gVar.v;
            if (w9gVar == null) {
                String str3 = n9gVar.u;
                if (str3 == null) {
                    str3 = l(n9gVar.g);
                    n9gVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                w9g w9gVar2 = new w9g(a.b, n9gVar.a, n9gVar.u);
                try {
                    str2 = rf6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                w9gVar2.s = str2;
                w9gVar2.t = null;
                int i2 = n9gVar.b;
                long j2 = n9gVar.n;
                w9gVar2.A = j2 != 0 ? j2 ^ ((i2 + 1) << 56) : 0L;
                String d2 = d(n9gVar);
                if (d2 != null) {
                    w9gVar2.v = d2;
                }
                w9gVar2.i(f(n9gVar.q, n9gVar.r));
                w9gVar2.d = l;
                n9gVar.v = w9gVar2;
                w9gVar = w9gVar2;
            }
            return w9gVar;
        }
    }

    public static void i() {
        pm.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (n9g n9gVar : hashMap.values()) {
            JSONObject jSONObject = (JSONObject) c.get(n9gVar.a());
            JSONObject optJSONObject = jSONObject != null ? jSONObject.optJSONObject("local") : null;
            String jSONObject2 = (optJSONObject == null || optJSONObject.length() == 0) ? "" : optJSONObject.toString();
            wi7 c0 = wi7.c0(n9gVar.b);
            c0.a.b(new bb7((Object) c0, (Object) jSONObject2, n9gVar.c, n9gVar.d, (byte) 11));
        }
        hashMap.clear();
    }

    public static String j(String str, w9g w9gVar, int i2) {
        int[] iArr = null;
        n9g n9gVar = m(str) ? (n9g) a.get(str) : null;
        if (n9gVar == null) {
            return "none";
        }
        if (n9gVar.f > 0) {
            return "anchor " + n9gVar.f;
        }
        if (w9gVar != null && Math.abs(w9gVar.j - i2) <= 1 && w9gVar.h > 0) {
            return "frame";
        }
        o9g o9gVar = (o9g) b.get(n9gVar.a());
        if (o9gVar != null) {
            int e2 = e(i2);
            synchronized (o9gVar) {
                ArrayList arrayList = o9gVar.a;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    int[] iArr2 = (int[]) obj;
                    if (iArr == null || Math.abs(iArr2[0] - e2) < Math.abs(iArr[0] - e2)) {
                        iArr = iArr2;
                    }
                }
            }
        }
        if (iArr == null || iArr[1] <= 0) {
            return "placeholder";
        }
        if (iArr[0] == e(i2)) {
            return "cache";
        }
        return "cache of width " + iArr[0];
    }

    public static o9g k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        o9g o9gVar = (o9g) concurrentHashMap.get(str);
        if (o9gVar != null) {
            return o9gVar;
        }
        o9g o9gVar2 = new o9g();
        o9g o9gVar3 = (o9g) concurrentHashMap.putIfAbsent(str, o9gVar2);
        return o9gVar3 == null ? o9gVar2 : o9gVar3;
    }

    public static String l(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        boolean z = bArr.length >= 2 && (bArr[0] & 255) == 31 && (bArr[1] & 255) == 139;
        try {
            InputStream gZIPInputStream = z ? new GZIPInputStream(new ByteArrayInputStream(bArr)) : new InflaterInputStream(new ByteArrayInputStream(bArr));
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length << 2);
                try {
                    byte[] bArr2 = new byte[TLObject.FLAG_13];
                    while (true) {
                        int read = gZIPInputStream.read(bArr2);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr2, 0, read);
                    }
                    if (n21.a) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("widget payload: ");
                        sb.append(z ? "gzip" : "zlib");
                        sb.append(", ");
                        sb.append(bArr.length);
                        sb.append(" -> ");
                        sb.append(byteArrayOutputStream.size());
                        sb.append(" bytes");
                        qe4.b(sb.toString());
                    }
                    String str = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                    byteArrayOutputStream.close();
                    gZIPInputStream.close();
                    return str;
                } finally {
                }
            } finally {
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
            return null;
        }
    }

    public static boolean m(String str) {
        return str != null && str.startsWith("tg-widget:");
    }

    public static trc n(String str) {
        pkc pkcVar = new pkc();
        pkcVar.url = str;
        pkcVar.html = "";
        ylc ylcVar = new ylc();
        pkcVar.caption = ylcVar;
        ylcVar.text = new isc();
        pkcVar.caption.credit = new isc();
        trc trcVar = new trc();
        trcVar.blocks.add(pkcVar);
        return trcVar;
    }

    public static void o() {
        while (true) {
            ArrayList arrayList = g;
            if (arrayList.size() >= 3 || j) {
                return;
            }
            ArrayList arrayList2 = f;
            long j2 = Long.MAX_VALUE;
            n9g n9gVar = null;
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                n9g n9gVar2 = (n9g) arrayList2.get(size);
                if (n9gVar2.B) {
                    long j3 = 9223372036854775806L;
                    for (n9g n9gVar3 : a.values()) {
                        if (n9gVar3.z != 0 && n9gVar3.b == n9gVar2.b && n9gVar3.c == n9gVar2.c) {
                            j3 = Math.min(j3, Math.abs(n9gVar3.d - n9gVar2.d));
                        }
                    }
                    if (j3 < j2) {
                        n9gVar = n9gVar2;
                        j2 = j3;
                    }
                }
            }
            if (n9gVar == null) {
                return;
            }
            arrayList2.remove(n9gVar);
            w9g w9gVar = n9gVar.v;
            if (w9gVar != null && !n9gVar.L && n9gVar.z <= 0) {
                String j4 = j(n9gVar.a, w9gVar, n9gVar.M);
                if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                    w9gVar.m(n9gVar.M);
                    if (w9gVar.r == null) {
                        w9gVar.k(hag.a(null, n9gVar.N));
                    }
                    if (!w9gVar.n) {
                        arrayList.add(n9gVar);
                        A(n9gVar);
                        pm.i3(n9gVar.O, 4000L);
                    }
                }
            }
        }
    }

    public static fq9 p(ArrayList arrayList) {
        int size = arrayList.size();
        fq9 fq9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            fq9 fq9Var2 = (fq9) obj;
            if (fq9Var == null || fq9Var2.i0 > fq9Var.i0) {
                fq9Var = fq9Var2;
            }
        }
        return fq9Var;
    }

    public static void q(boolean z) {
        if (j == z) {
            return;
        }
        j = z;
        Iterator it = a.values().iterator();
        while (it.hasNext()) {
            w9g w9gVar = ((n9g) it.next()).v;
            if (w9gVar != null && w9gVar.o != z) {
                w9gVar.o = z;
                z zVar = w9gVar.e;
                if (zVar != null) {
                    zVar.g(w9gVar.m && !z);
                }
            }
        }
        if (z) {
            i();
        } else {
            o();
        }
        E();
    }

    public static void r(w9g w9gVar) {
        n9g g2 = g(w9gVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        D();
        i();
        E();
    }

    public static void s(n9g n9gVar) {
        pm.r(n9gVar.O);
        if (g.remove(n9gVar)) {
            D();
            o();
        }
    }

    public static void t(int i2, String str, long j2) {
        for (n9g n9gVar : a.values()) {
            if (n9gVar.o && n9gVar.b == i2 && n9gVar.n == j2) {
                a(n9gVar, C(str), n9gVar.r);
            }
        }
    }

    public static void u(w9g w9gVar) {
        n9g g2 = g(w9gVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z = j;
        if (w9gVar.o != z) {
            w9gVar.o = z;
            z zVar = w9gVar.e;
            if (zVar != null) {
                zVar.g(w9gVar.m && !z);
            }
        }
        if (g2.B) {
            A(g2);
        } else {
            g2.C = true;
        }
        D();
        E();
    }

    public static void v(int i2) {
        pm.h3(new lx0(i2, (byte) 17));
    }

    public static String w(int i2, pmb pmbVar) {
        omb ombVar = (omb) pmbVar.send_message;
        StringBuilder n = loa.n(i2, "tg-widget:preview/", "/");
        n.append(pmbVar.query_id);
        n.append("/");
        n.append(pmbVar.id);
        n.append("/");
        n.append(Arrays.hashCode(ombVar.payload));
        String sb = n.toString();
        ConcurrentHashMap concurrentHashMap = a;
        if (!concurrentHashMap.containsKey(sb)) {
            qgc qgcVar = new qgc();
            qgcVar.width = ombVar.width;
            qgcVar.height = ombVar.height;
            qgcVar.payload = ombVar.payload;
            qgcVar.public_data = ombVar.public_data;
            qgcVar.public_data_hash = ombVar.public_data_hash;
            qgcVar.chat_data = ombVar.chat_data;
            qgcVar.widget_id = ombVar.widget_id;
            n9g n9gVar = new n9g(sb, i2, 0L, 0, 0L, qgcVar, true);
            n9gVar.B = true;
            concurrentHashMap.putIfAbsent(sb, n9gVar);
        }
        return sb;
    }

    public static void x(n9g n9gVar, w9g w9gVar, long j2, pdd pddVar, byte[] bArr) {
        final byte b2 = 1;
        boolean[] zArr = new boolean[1];
        int i2 = n9gVar.b;
        int[] iArr = new int[1];
        fd7 fd7Var = new fd7((Object) zArr, (Object) ConnectionsManager.getInstance(i2), (Object) iArr, (Object) w9gVar, j2, (byte) 25);
        final pn3 pn3Var = new pn3(zArr, fd7Var, w9gVar, j2);
        final byte b3 = 0;
        if (n9gVar.o) {
            n1e n1eVar = new n1e();
            n1eVar.bot = gg7.w1(i2).s1(n9gVar.n);
            n1eVar.query_type = pddVar;
            n1eVar.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(n1eVar, new mc(b3), new rjf() { // from class: l9g
                @Override // rjf
                public final void a(Object obj, Object obj2) {
                    byte b4 = b3;
                    pn3 pn3Var2 = pn3Var;
                    old oldVar = (old) obj;
                    jxb jxbVar = (jxb) obj2;
                    switch (b4) {
                        case 0:
                            pn3Var2.a(oldVar, jxbVar);
                            break;
                        default:
                            pn3Var2.a(oldVar, jxbVar);
                            break;
                    }
                }
            });
        } else {
            o9e o9eVar = new o9e();
            o9eVar.peer = gg7.w1(i2).n1(n9gVar.c);
            o9eVar.msg_id = n9gVar.d;
            o9eVar.query_type = pddVar;
            o9eVar.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(o9eVar, new mc(b3), new rjf() { // from class: l9g
                @Override // rjf
                public final void a(Object obj, Object obj2) {
                    byte b4 = b2;
                    pn3 pn3Var2 = pn3Var;
                    old oldVar = (old) obj;
                    jxb jxbVar = (jxb) obj2;
                    switch (b4) {
                        case 0:
                            pn3Var2.a(oldVar, jxbVar);
                            break;
                        default:
                            pn3Var2.a(oldVar, jxbVar);
                            break;
                    }
                }
            });
        }
        pm.i3(fd7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static boolean z() {
        for (n9g n9gVar : a.values()) {
            w9g w9gVar = n9gVar.v;
            fq9 fq9Var = n9gVar.y;
            if (n9gVar.z != 0 && w9gVar != null && fq9Var != null && !n9gVar.L && !w9gVar.e()) {
                String j2 = j(n9gVar.a, w9gVar, fq9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }
}
