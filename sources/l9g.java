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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class l9g {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final hja e = new hja(27);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final HashMap k = new HashMap();
    public static final qhf l = new qhf(1);

    public static void A(i9g i9gVar) {
        r9g r9gVar = i9gVar.v;
        if (i9gVar.L) {
            if (i9gVar.D >= 2) {
                return;
            }
            i9gVar.L = false;
            r9gVar.n();
        }
        r9gVar.a();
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
        for (i9g i9gVar : a.values()) {
            if (i9gVar.v != null && i9gVar.z == 0 && !g.contains(i9gVar)) {
                arrayList.add(i9gVar);
            }
        }
        Collections.sort(arrayList, new l5g((byte) 3));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            r9g r9gVar = ((i9g) arrayList.get(i2)).v;
            if (i2 >= 4) {
                r9gVar.n();
            }
            if (i2 >= 12 && r9gVar.e == null) {
                r9gVar.f = null;
            }
        }
    }

    public static void E() {
        r9g r9gVar;
        StringBuilder sb;
        long j2;
        HashMap hashMap = new HashMap();
        for (i9g i9gVar : a.values()) {
            long j3 = i9gVar.l;
            boolean z = i9gVar.o;
            if (j3 != 0 || z) {
                if (!i9gVar.k && i9gVar.z != 0 && !j && (r9gVar = i9gVar.v) != null && r9gVar.e != null && r9gVar.z) {
                    int i2 = i9gVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j2 = i9gVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j2 = i9gVar.l;
                    }
                    sb.append(j2);
                    hashMap.put(sb.toString(), i9gVar);
                }
            }
        }
        HashMap hashMap2 = k;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                k9g k9gVar = (k9g) entry.getValue();
                pm.r(k9gVar.g);
                if (k9gVar.f != 0) {
                    ConnectionsManager.getInstance(k9gVar.a).cancelRequest(k9gVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                i9g i9gVar2 = (i9g) entry2.getValue();
                k9g k9gVar2 = new k9g(i9gVar2.l, i9gVar2.b, i9gVar2.o ? i9gVar2.n : 0L);
                k9gVar2.d = i9gVar2.s;
                hashMap2.put((String) entry2.getKey(), k9gVar2);
                pm.i3(k9gVar2.g, k9gVar2.e * 1000);
            }
        }
    }

    public static boolean F(i9g i9gVar) {
        return i9gVar.i && !i9gVar.k && rd7.w1(i9gVar.b).r4.D0.f;
    }

    public static void a(i9g i9gVar, String str, String str2) {
        if (TextUtils.equals(i9gVar.q, str) && TextUtils.equals(i9gVar.r, str2)) {
            return;
        }
        i9gVar.q = str;
        i9gVar.r = str2;
        kfc kfcVar = i9gVar.t;
        if (kfcVar != null) {
            kfcVar.chat_data = str;
            kfcVar.public_data = str2;
            kfcVar.public_data_hash = i9gVar.s;
        }
        r9g r9gVar = i9gVar.v;
        if (r9gVar != null) {
            r9gVar.i(f(str, str2));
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

    public static int c(String str, r9g r9gVar, int i2) {
        int i3;
        i9g i9gVar = m(str) ? (i9g) a.get(str) : null;
        int i4 = 0;
        if (i9gVar == null) {
            return 0;
        }
        if (i9gVar.f > 0) {
            return pm.M(Math.max(50, Math.min(600, r1)));
        }
        int i5 = (r9gVar == null || Math.abs(r9gVar.j - i2) > 1) ? 0 : r9gVar.h;
        if (i5 > 0) {
            return Math.min(pm.M(600.0f), Math.max(pm.M(50.0f), i5));
        }
        j9g j9gVar = (j9g) b.get(i9gVar.a());
        if (j9gVar != null) {
            int e2 = e(i2);
            synchronized (j9gVar) {
                ArrayList arrayList = j9gVar.a;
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
            i4 = jq7.p2;
        }
        return pm.M(Math.max(50, Math.min(600, i4)));
    }

    public static String d(i9g i9gVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = i9gVar.h;
            boolean z2 = i9gVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", i9gVar.j);
            jSONObject.put("preview", i9gVar.k);
            jSONObject.put("wallet", F(i9gVar));
            Object obj = i9gVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (i9gVar.o) {
                jSONObject.put("surface", "profile");
            }
            w8d f2 = z2 ? yhf.h(i9gVar.b).f() : null;
            if (f2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", f2.id);
                if (!TextUtils.isEmpty(f2.first_name)) {
                    jSONObject2.put("firstName", f2.first_name);
                }
                if (!TextUtils.isEmpty(f2.last_name)) {
                    jSONObject2.put("lastName", f2.last_name);
                }
                String p = hif.p(f2);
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

    public static i9g g(r9g r9gVar) {
        if (r9gVar == null) {
            return null;
        }
        return (i9g) a.get(r9gVar.a);
    }

    public static r9g h(String str) {
        String str2;
        i9g i9gVar = m(str) ? (i9g) a.get(str) : null;
        if (i9gVar == null || z.a()) {
            return null;
        }
        synchronized (i9gVar) {
            r9g r9gVar = i9gVar.v;
            if (r9gVar == null) {
                String str3 = i9gVar.u;
                if (str3 == null) {
                    str3 = l(i9gVar.g);
                    i9gVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                r9g r9gVar2 = new r9g(a.b, i9gVar.a, i9gVar.u);
                try {
                    str2 = md6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                r9gVar2.s = str2;
                r9gVar2.t = null;
                int i2 = i9gVar.b;
                long j2 = i9gVar.n;
                r9gVar2.A = j2 != 0 ? j2 ^ ((i2 + 1) << 56) : 0L;
                String d2 = d(i9gVar);
                if (d2 != null) {
                    r9gVar2.v = d2;
                }
                r9gVar2.i(f(i9gVar.q, i9gVar.r));
                r9gVar2.d = l;
                i9gVar.v = r9gVar2;
                r9gVar = r9gVar2;
            }
            return r9gVar;
        }
    }

    public static void i() {
        pm.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (i9g i9gVar : hashMap.values()) {
            JSONObject jSONObject = (JSONObject) c.get(i9gVar.a());
            JSONObject optJSONObject = jSONObject != null ? jSONObject.optJSONObject("local") : null;
            String jSONObject2 = (optJSONObject == null || optJSONObject.length() == 0) ? "" : optJSONObject.toString();
            hg7 c0 = hg7.c0(i9gVar.b);
            c0.a.b(new o87((Object) c0, (Object) jSONObject2, i9gVar.c, i9gVar.d, (byte) 11));
        }
        hashMap.clear();
    }

    public static String j(String str, r9g r9gVar, int i2) {
        int[] iArr = null;
        i9g i9gVar = m(str) ? (i9g) a.get(str) : null;
        if (i9gVar == null) {
            return "none";
        }
        if (i9gVar.f > 0) {
            return "anchor " + i9gVar.f;
        }
        if (r9gVar != null && Math.abs(r9gVar.j - i2) <= 1 && r9gVar.h > 0) {
            return "frame";
        }
        j9g j9gVar = (j9g) b.get(i9gVar.a());
        if (j9gVar != null) {
            int e2 = e(i2);
            synchronized (j9gVar) {
                ArrayList arrayList = j9gVar.a;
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

    public static j9g k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        j9g j9gVar = (j9g) concurrentHashMap.get(str);
        if (j9gVar != null) {
            return j9gVar;
        }
        j9g j9gVar2 = new j9g();
        j9g j9gVar3 = (j9g) concurrentHashMap.putIfAbsent(str, j9gVar2);
        return j9gVar3 == null ? j9gVar2 : j9gVar3;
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
                    if (i21.a) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("widget payload: ");
                        sb.append(z ? "gzip" : "zlib");
                        sb.append(", ");
                        sb.append(bArr.length);
                        sb.append(" -> ");
                        sb.append(byteArrayOutputStream.size());
                        sb.append(" bytes");
                        xc4.b(sb.toString());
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
            xc4.g(e2, true);
            return null;
        }
    }

    public static boolean m(String str) {
        return str != null && str.startsWith("tg-widget:");
    }

    public static prc n(String str) {
        hjc hjcVar = new hjc();
        hjcVar.url = str;
        hjcVar.html = "";
        rkc rkcVar = new rkc();
        hjcVar.caption = rkcVar;
        rkcVar.text = new fsc();
        hjcVar.caption.credit = new fsc();
        prc prcVar = new prc();
        prcVar.blocks.add(hjcVar);
        return prcVar;
    }

    public static void o() {
        while (true) {
            ArrayList arrayList = g;
            if (arrayList.size() >= 3 || j) {
                return;
            }
            ArrayList arrayList2 = f;
            long j2 = Long.MAX_VALUE;
            i9g i9gVar = null;
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                i9g i9gVar2 = (i9g) arrayList2.get(size);
                if (i9gVar2.B) {
                    long j3 = 9223372036854775806L;
                    for (i9g i9gVar3 : a.values()) {
                        if (i9gVar3.z != 0 && i9gVar3.b == i9gVar2.b && i9gVar3.c == i9gVar2.c) {
                            j3 = Math.min(j3, Math.abs(i9gVar3.d - i9gVar2.d));
                        }
                    }
                    if (j3 < j2) {
                        i9gVar = i9gVar2;
                        j2 = j3;
                    }
                }
            }
            if (i9gVar == null) {
                return;
            }
            arrayList2.remove(i9gVar);
            r9g r9gVar = i9gVar.v;
            if (r9gVar != null && !i9gVar.L && i9gVar.z <= 0) {
                String j4 = j(i9gVar.a, r9gVar, i9gVar.M);
                if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                    r9gVar.m(i9gVar.M);
                    if (r9gVar.r == null) {
                        r9gVar.k(cag.a(null, i9gVar.N));
                    }
                    if (!r9gVar.n) {
                        arrayList.add(i9gVar);
                        A(i9gVar);
                        pm.i3(i9gVar.O, 4000L);
                    }
                }
            }
        }
    }

    public static yl9 p(ArrayList arrayList) {
        int size = arrayList.size();
        yl9 yl9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            yl9 yl9Var2 = (yl9) obj;
            if (yl9Var == null || yl9Var2.i0 > yl9Var.i0) {
                yl9Var = yl9Var2;
            }
        }
        return yl9Var;
    }

    public static void q(boolean z) {
        if (j == z) {
            return;
        }
        j = z;
        Iterator it = a.values().iterator();
        while (it.hasNext()) {
            r9g r9gVar = ((i9g) it.next()).v;
            if (r9gVar != null && r9gVar.o != z) {
                r9gVar.o = z;
                z zVar = r9gVar.e;
                if (zVar != null) {
                    zVar.g(r9gVar.m && !z);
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

    public static void r(r9g r9gVar) {
        i9g g2 = g(r9gVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        D();
        i();
        E();
    }

    public static void s(i9g i9gVar) {
        pm.r(i9gVar.O);
        if (g.remove(i9gVar)) {
            D();
            o();
        }
    }

    public static void t(int i2, String str, long j2) {
        for (i9g i9gVar : a.values()) {
            if (i9gVar.o && i9gVar.b == i2 && i9gVar.n == j2) {
                a(i9gVar, C(str), i9gVar.r);
            }
        }
    }

    public static void u(r9g r9gVar) {
        i9g g2 = g(r9gVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z = j;
        if (r9gVar.o != z) {
            r9gVar.o = z;
            z zVar = r9gVar.e;
            if (zVar != null) {
                zVar.g(r9gVar.m && !z);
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
        pm.h3(new hx0(i2, (byte) 17));
    }

    public static String w(int i2, ghb ghbVar) {
        fhb fhbVar = (fhb) ghbVar.send_message;
        StringBuilder m = dja.m(i2, "tg-widget:preview/", "/");
        m.append(ghbVar.query_id);
        m.append("/");
        m.append(ghbVar.id);
        m.append("/");
        m.append(Arrays.hashCode(fhbVar.payload));
        String sb = m.toString();
        ConcurrentHashMap concurrentHashMap = a;
        if (!concurrentHashMap.containsKey(sb)) {
            kfc kfcVar = new kfc();
            kfcVar.width = fhbVar.width;
            kfcVar.height = fhbVar.height;
            kfcVar.payload = fhbVar.payload;
            kfcVar.public_data = fhbVar.public_data;
            kfcVar.public_data_hash = fhbVar.public_data_hash;
            kfcVar.chat_data = fhbVar.chat_data;
            kfcVar.widget_id = fhbVar.widget_id;
            i9g i9gVar = new i9g(sb, i2, 0L, 0, 0L, kfcVar, true);
            i9gVar.B = true;
            concurrentHashMap.putIfAbsent(sb, i9gVar);
        }
        return sb;
    }

    public static void x(i9g i9gVar, r9g r9gVar, long j2, sdd sddVar, byte[] bArr) {
        final byte b2 = 1;
        boolean[] zArr = new boolean[1];
        int i2 = i9gVar.b;
        int[] iArr = new int[1];
        sa7 sa7Var = new sa7((Object) zArr, (Object) ConnectionsManager.getInstance(i2), (Object) iArr, (Object) r9gVar, j2, (byte) 25);
        final hm3 hm3Var = new hm3(zArr, sa7Var, r9gVar, j2);
        final byte b3 = 0;
        if (i9gVar.o) {
            s1e s1eVar = new s1e();
            s1eVar.bot = rd7.w1(i2).s1(i9gVar.n);
            s1eVar.query_type = sddVar;
            s1eVar.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(s1eVar, new mc(b3), new qjf() { // from class: f9g
                @Override // qjf
                public final void a(Object obj, Object obj2) {
                    byte b4 = b3;
                    hm3 hm3Var2 = hm3Var;
                    sld sldVar = (sld) obj;
                    bvb bvbVar = (bvb) obj2;
                    switch (b4) {
                        case 0:
                            hm3Var2.a(sldVar, bvbVar);
                            break;
                        default:
                            hm3Var2.a(sldVar, bvbVar);
                            break;
                    }
                }
            });
        } else {
            t9e t9eVar = new t9e();
            t9eVar.peer = rd7.w1(i2).n1(i9gVar.c);
            t9eVar.msg_id = i9gVar.d;
            t9eVar.query_type = sddVar;
            t9eVar.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(t9eVar, new mc(b3), new qjf() { // from class: f9g
                @Override // qjf
                public final void a(Object obj, Object obj2) {
                    byte b4 = b2;
                    hm3 hm3Var2 = hm3Var;
                    sld sldVar = (sld) obj;
                    bvb bvbVar = (bvb) obj2;
                    switch (b4) {
                        case 0:
                            hm3Var2.a(sldVar, bvbVar);
                            break;
                        default:
                            hm3Var2.a(sldVar, bvbVar);
                            break;
                    }
                }
            });
        }
        pm.i3(sa7Var, 30000L);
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
        for (i9g i9gVar : a.values()) {
            r9g r9gVar = i9gVar.v;
            yl9 yl9Var = i9gVar.y;
            if (i9gVar.z != 0 && r9gVar != null && yl9Var != null && !i9gVar.L && !r9gVar.e()) {
                String j2 = j(i9gVar.a, r9gVar, yl9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }
}
