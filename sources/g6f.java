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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class g6f {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final xab e = new xab((byte) 23);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final HashMap k = new HashMap();
    public static final b6f l = new b6f(0);

    public static void A(c6f c6fVar) {
        m6f m6fVar = c6fVar.v;
        if (c6fVar.L) {
            if (c6fVar.D >= 2) {
                return;
            }
            c6fVar.L = false;
            m6fVar.n();
        }
        m6fVar.a();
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
        for (c6f c6fVar : a.values()) {
            if (c6fVar.v != null && c6fVar.z == 0 && !g.contains(c6fVar)) {
                arrayList.add(c6fVar);
            }
        }
        Collections.sort(arrayList, new sea((byte) 27));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            m6f m6fVar = ((c6f) arrayList.get(i2)).v;
            if (i2 >= 4) {
                m6fVar.n();
            }
            if (i2 >= 12 && m6fVar.e == null) {
                m6fVar.f = null;
            }
        }
    }

    public static void E() {
        m6f m6fVar;
        StringBuilder sb;
        long j2;
        HashMap hashMap = new HashMap();
        for (c6f c6fVar : a.values()) {
            long j3 = c6fVar.l;
            boolean z = c6fVar.o;
            if (j3 != 0 || z) {
                if (!c6fVar.k && c6fVar.z != 0 && !j && (m6fVar = c6fVar.v) != null && m6fVar.e != null && m6fVar.z) {
                    int i2 = c6fVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j2 = c6fVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j2 = c6fVar.l;
                    }
                    sb.append(j2);
                    hashMap.put(sb.toString(), c6fVar);
                }
            }
        }
        HashMap hashMap2 = k;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                f6f f6fVar = (f6f) entry.getValue();
                an.r(f6fVar.g);
                if (f6fVar.f != 0) {
                    ConnectionsManager.getInstance(f6fVar.a).cancelRequest(f6fVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                c6f c6fVar2 = (c6f) entry2.getValue();
                f6f f6fVar2 = new f6f(c6fVar2.l, c6fVar2.b, c6fVar2.o ? c6fVar2.n : 0L);
                f6fVar2.d = c6fVar2.s;
                hashMap2.put((String) entry2.getKey(), f6fVar2);
                an.i3(f6fVar2.g, f6fVar2.e * 1000);
            }
        }
    }

    public static boolean F(c6f c6fVar) {
        return c6fVar.i && !c6fVar.k && wp7.w1(c6fVar.b).r4.C0.f;
    }

    public static void a(c6f c6fVar, String str, String str2) {
        if (TextUtils.equals(c6fVar.q, str) && TextUtils.equals(c6fVar.r, str2)) {
            return;
        }
        c6fVar.q = str;
        c6fVar.r = str2;
        TLRPC.TL_messageMediaWidget tL_messageMediaWidget = c6fVar.t;
        if (tL_messageMediaWidget != null) {
            tL_messageMediaWidget.chat_data = str;
            tL_messageMediaWidget.public_data = str2;
            tL_messageMediaWidget.public_data_hash = c6fVar.s;
        }
        m6f m6fVar = c6fVar.v;
        if (m6fVar != null) {
            m6fVar.i(f(str, str2));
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
            an.h3((Runnable) obj);
        }
    }

    public static int c(String str, m6f m6fVar, int i2) {
        int i3;
        c6f c6fVar = m(str) ? (c6f) a.get(str) : null;
        int i4 = 0;
        if (c6fVar == null) {
            return 0;
        }
        if (c6fVar.f > 0) {
            return an.M(Math.max(50, Math.min(600, r1)));
        }
        int i5 = (m6fVar == null || Math.abs(m6fVar.j - i2) > 1) ? 0 : m6fVar.h;
        if (i5 > 0) {
            return Math.min(an.M(600.0f), Math.max(an.M(50.0f), i5));
        }
        d6f d6fVar = (d6f) b.get(c6fVar.a());
        if (d6fVar != null) {
            int e2 = e(i2);
            synchronized (d6fVar) {
                ArrayList arrayList = d6fVar.a;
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
            i4 = q28.p2;
        }
        return an.M(Math.max(50, Math.min(600, i4)));
    }

    public static String d(c6f c6fVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = c6fVar.h;
            boolean z2 = c6fVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", c6fVar.j);
            jSONObject.put("preview", c6fVar.k);
            jSONObject.put("wallet", F(c6fVar));
            Object obj = c6fVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (c6fVar.o) {
                jSONObject.put("surface", "profile");
            }
            TLRPC.User f2 = z2 ? aee.h(c6fVar.b).f() : null;
            if (f2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", f2.id);
                if (!TextUtils.isEmpty(f2.first_name)) {
                    jSONObject2.put("firstName", f2.first_name);
                }
                if (!TextUtils.isEmpty(f2.last_name)) {
                    jSONObject2.put("lastName", f2.last_name);
                }
                String p = nee.p(f2);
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
        return Math.round(i2 / an.p);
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

    public static c6f g(m6f m6fVar) {
        if (m6fVar == null) {
            return null;
        }
        return (c6f) a.get(m6fVar.a);
    }

    public static m6f h(String str) {
        String str2;
        c6f c6fVar = m(str) ? (c6f) a.get(str) : null;
        if (c6fVar == null || z.a()) {
            return null;
        }
        synchronized (c6fVar) {
            m6f m6fVar = c6fVar.v;
            if (m6fVar == null) {
                String str3 = c6fVar.u;
                if (str3 == null) {
                    str3 = l(c6fVar.g);
                    c6fVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                m6f m6fVar2 = new m6f(a.b, c6fVar.a, c6fVar.u);
                try {
                    str2 = oo6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                m6fVar2.s = str2;
                m6fVar2.t = null;
                int i2 = c6fVar.b;
                long j2 = c6fVar.n;
                m6fVar2.A = j2 != 0 ? j2 ^ ((i2 + 1) << 56) : 0L;
                String d2 = d(c6fVar);
                if (d2 != null) {
                    m6fVar2.v = d2;
                }
                m6fVar2.i(f(c6fVar.q, c6fVar.r));
                m6fVar2.d = l;
                c6fVar.v = m6fVar2;
                m6fVar = m6fVar2;
            }
            return m6fVar;
        }
    }

    public static void i() {
        an.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (c6f c6fVar : hashMap.values()) {
            JSONObject jSONObject = (JSONObject) c.get(c6fVar.a());
            JSONObject optJSONObject = jSONObject != null ? jSONObject.optJSONObject("local") : null;
            String jSONObject2 = (optJSONObject == null || optJSONObject.length() == 0) ? "" : optJSONObject.toString();
            ms7 b0 = ms7.b0(c6fVar.b);
            b0.a.b(new kk7((Object) b0, (Object) jSONObject2, c6fVar.c, c6fVar.d, (byte) 10));
        }
        hashMap.clear();
    }

    public static String j(String str, m6f m6fVar, int i2) {
        int[] iArr = null;
        c6f c6fVar = m(str) ? (c6f) a.get(str) : null;
        if (c6fVar == null) {
            return "none";
        }
        if (c6fVar.f > 0) {
            return "anchor " + c6fVar.f;
        }
        if (m6fVar != null && Math.abs(m6fVar.j - i2) <= 1 && m6fVar.h > 0) {
            return "frame";
        }
        d6f d6fVar = (d6f) b.get(c6fVar.a());
        if (d6fVar != null) {
            int e2 = e(i2);
            synchronized (d6fVar) {
                ArrayList arrayList = d6fVar.a;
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

    public static d6f k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        d6f d6fVar = (d6f) concurrentHashMap.get(str);
        if (d6fVar != null) {
            return d6fVar;
        }
        d6f d6fVar2 = new d6f();
        d6f d6fVar3 = (d6f) concurrentHashMap.putIfAbsent(str, d6fVar2);
        return d6fVar3 == null ? d6fVar2 : d6fVar3;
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
                    if (z31.a) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("widget payload: ");
                        sb.append(z ? "gzip" : "zlib");
                        sb.append(", ");
                        sb.append(bArr.length);
                        sb.append(" -> ");
                        sb.append(byteArrayOutputStream.size());
                        sb.append(" bytes");
                        lk4.b(sb.toString());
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
            lk4.g(e2, true);
            return null;
        }
    }

    public static boolean m(String str) {
        return str != null && str.startsWith("tg-widget:");
    }

    public static j6c n(String str) {
        TL_iv.pageBlockEmbed pageblockembed = new TL_iv.pageBlockEmbed();
        pageblockembed.url = str;
        pageblockembed.html = "";
        c5c c5cVar = new c5c();
        pageblockembed.caption = c5cVar;
        c5cVar.text = new TL_iv.textEmpty();
        pageblockembed.caption.credit = new TL_iv.textEmpty();
        j6c j6cVar = new j6c();
        j6cVar.blocks.add(pageblockembed);
        return j6cVar;
    }

    public static void o() {
        while (true) {
            ArrayList arrayList = g;
            if (arrayList.size() >= 3 || j) {
                return;
            }
            ArrayList arrayList2 = f;
            long j2 = Long.MAX_VALUE;
            c6f c6fVar = null;
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                c6f c6fVar2 = (c6f) arrayList2.get(size);
                if (c6fVar2.B) {
                    long j3 = 9223372036854775806L;
                    for (c6f c6fVar3 : a.values()) {
                        if (c6fVar3.z != 0 && c6fVar3.b == c6fVar2.b && c6fVar3.c == c6fVar2.c) {
                            j3 = Math.min(j3, Math.abs(c6fVar3.d - c6fVar2.d));
                        }
                    }
                    if (j3 < j2) {
                        c6fVar = c6fVar2;
                        j2 = j3;
                    }
                }
            }
            if (c6fVar == null) {
                return;
            }
            arrayList2.remove(c6fVar);
            m6f m6fVar = c6fVar.v;
            if (m6fVar != null && !c6fVar.L && c6fVar.z <= 0) {
                String j4 = j(c6fVar.a, m6fVar, c6fVar.M);
                if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                    m6fVar.m(c6fVar.M);
                    if (m6fVar.r == null) {
                        m6fVar.k(x6f.a(null, c6fVar.N));
                    }
                    if (!m6fVar.n) {
                        arrayList.add(c6fVar);
                        A(c6fVar);
                        an.i3(c6fVar.O, 4000L);
                    }
                }
            }
        }
    }

    public static t2a p(ArrayList arrayList) {
        int size = arrayList.size();
        t2a t2aVar = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            t2a t2aVar2 = (t2a) obj;
            if (t2aVar == null || t2aVar2.i0 > t2aVar.i0) {
                t2aVar = t2aVar2;
            }
        }
        return t2aVar;
    }

    public static void q(boolean z) {
        if (j == z) {
            return;
        }
        j = z;
        Iterator it = a.values().iterator();
        while (it.hasNext()) {
            m6f m6fVar = ((c6f) it.next()).v;
            if (m6fVar != null && m6fVar.o != z) {
                m6fVar.o = z;
                z zVar = m6fVar.e;
                if (zVar != null) {
                    zVar.g(m6fVar.m && !z);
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

    public static void r(m6f m6fVar) {
        c6f g2 = g(m6fVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        D();
        i();
        E();
    }

    public static void s(c6f c6fVar) {
        an.r(c6fVar.O);
        if (g.remove(c6fVar)) {
            D();
            o();
        }
    }

    public static void t(int i2, String str, long j2) {
        for (c6f c6fVar : a.values()) {
            if (c6fVar.o && c6fVar.b == i2 && c6fVar.n == j2) {
                a(c6fVar, C(str), c6fVar.r);
            }
        }
    }

    public static void u(m6f m6fVar) {
        c6f g2 = g(m6fVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z = j;
        if (m6fVar.o != z) {
            m6fVar.o = z;
            z zVar = m6fVar.e;
            if (zVar != null) {
                zVar.g(m6fVar.m && !z);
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
        an.h3(new wy0(i2, (byte) 17));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder l2 = uwb.l(i2, "tg-widget:preview/", "/");
        l2.append(botInlineResult.query_id);
        l2.append("/");
        l2.append(botInlineResult.id);
        l2.append("/");
        l2.append(Arrays.hashCode(tL_botInlineMessageWidget.payload));
        String sb = l2.toString();
        ConcurrentHashMap concurrentHashMap = a;
        if (!concurrentHashMap.containsKey(sb)) {
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = new TLRPC.TL_messageMediaWidget();
            tL_messageMediaWidget.width = tL_botInlineMessageWidget.width;
            tL_messageMediaWidget.height = tL_botInlineMessageWidget.height;
            tL_messageMediaWidget.payload = tL_botInlineMessageWidget.payload;
            tL_messageMediaWidget.public_data = tL_botInlineMessageWidget.public_data;
            tL_messageMediaWidget.public_data_hash = tL_botInlineMessageWidget.public_data_hash;
            tL_messageMediaWidget.chat_data = tL_botInlineMessageWidget.chat_data;
            tL_messageMediaWidget.widget_id = tL_botInlineMessageWidget.widget_id;
            c6f c6fVar = new c6f(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            c6fVar.B = true;
            concurrentHashMap.putIfAbsent(sb, c6fVar);
        }
        return sb;
    }

    public static void x(c6f c6fVar, m6f m6fVar, long j2, ifc ifcVar, byte[] bArr) {
        final byte b2 = 1;
        boolean[] zArr = new boolean[1];
        int i2 = c6fVar.b;
        int[] iArr = new int[1];
        fn7 fn7Var = new fn7((Object) zArr, (Object) ConnectionsManager.getInstance(i2), (Object) iArr, (Object) m6fVar, j2, (byte) 24);
        final es3 es3Var = new es3(zArr, fn7Var, m6fVar, j2);
        final byte b3 = 0;
        if (c6fVar.o) {
            fwc fwcVar = new fwc();
            fwcVar.bot = wp7.w1(i2).s1(c6fVar.n);
            fwcVar.query_type = ifcVar;
            fwcVar.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(fwcVar, new oc(b3), new xfe() { // from class: z5f
                @Override // xfe
                public final void a(Object obj, Object obj2) {
                    byte b4 = b3;
                    es3 es3Var2 = es3Var;
                    rjc rjcVar = (rjc) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    switch (b4) {
                        case 0:
                            es3Var2.a(rjcVar, tL_error);
                            break;
                        default:
                            es3Var2.a(rjcVar, tL_error);
                            break;
                    }
                }
            });
        } else {
            i4d i4dVar = new i4d();
            i4dVar.peer = wp7.w1(i2).n1(c6fVar.c);
            i4dVar.msg_id = c6fVar.d;
            i4dVar.query_type = ifcVar;
            i4dVar.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(i4dVar, new oc(b3), new xfe() { // from class: z5f
                @Override // xfe
                public final void a(Object obj, Object obj2) {
                    byte b4 = b2;
                    es3 es3Var2 = es3Var;
                    rjc rjcVar = (rjc) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    switch (b4) {
                        case 0:
                            es3Var2.a(rjcVar, tL_error);
                            break;
                        default:
                            es3Var2.a(rjcVar, tL_error);
                            break;
                    }
                }
            });
        }
        an.i3(fn7Var, 30000L);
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
        for (c6f c6fVar : a.values()) {
            m6f m6fVar = c6fVar.v;
            t2a t2aVar = c6fVar.y;
            if (c6fVar.z != 0 && m6fVar != null && t2aVar != null && !c6fVar.L && !m6fVar.e()) {
                String j2 = j(c6fVar.a, m6fVar, t2aVar.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }
}
