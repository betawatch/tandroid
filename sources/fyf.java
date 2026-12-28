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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class fyf {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final u0b e = new u0b((byte) 23);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final HashMap k = new HashMap();
    public static final byf l = new byf(0);

    public static void A(cyf cyfVar) {
        lyf lyfVar = cyfVar.v;
        if (cyfVar.L) {
            if (cyfVar.D >= 2) {
                return;
            }
            cyfVar.L = false;
            lyfVar.n();
        }
        lyfVar.a();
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
        for (cyf cyfVar : a.values()) {
            if (cyfVar.v != null && cyfVar.z == 0 && !g.contains(cyfVar)) {
                arrayList.add(cyfVar);
            }
        }
        Collections.sort(arrayList, new v5a((byte) 28));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            lyf lyfVar = ((cyf) arrayList.get(i2)).v;
            if (i2 >= 4) {
                lyfVar.n();
            }
            if (i2 >= 12 && lyfVar.e == null) {
                lyfVar.f = null;
            }
        }
    }

    public static void E() {
        lyf lyfVar;
        StringBuilder sb;
        long j2;
        HashMap hashMap = new HashMap();
        for (cyf cyfVar : a.values()) {
            long j3 = cyfVar.l;
            boolean z = cyfVar.o;
            if (j3 != 0 || z) {
                if (!cyfVar.k && cyfVar.z != 0 && !j && (lyfVar = cyfVar.v) != null && lyfVar.e != null && lyfVar.z) {
                    int i2 = cyfVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j2 = cyfVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j2 = cyfVar.l;
                    }
                    sb.append(j2);
                    hashMap.put(sb.toString(), cyfVar);
                }
            }
        }
        HashMap hashMap2 = k;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                eyf eyfVar = (eyf) entry.getValue();
                nm.r(eyfVar.g);
                if (eyfVar.f != 0) {
                    ConnectionsManager.getInstance(eyfVar.a).cancelRequest(eyfVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                cyf cyfVar2 = (cyf) entry2.getValue();
                eyf eyfVar2 = new eyf(cyfVar2.l, cyfVar2.b, cyfVar2.o ? cyfVar2.n : 0L);
                eyfVar2.d = cyfVar2.s;
                hashMap2.put((String) entry2.getKey(), eyfVar2);
                nm.i3(eyfVar2.g, eyfVar2.e * 1000);
            }
        }
    }

    public static boolean F(cyf cyfVar) {
        return cyfVar.i && !cyfVar.k && gj7.w1(cyfVar.b).r4.C0.f;
    }

    public static void a(cyf cyfVar, String str, String str2) {
        if (TextUtils.equals(cyfVar.q, str) && TextUtils.equals(cyfVar.r, str2)) {
            return;
        }
        cyfVar.q = str;
        cyfVar.r = str2;
        TLRPC.TL_messageMediaWidget tL_messageMediaWidget = cyfVar.t;
        if (tL_messageMediaWidget != null) {
            tL_messageMediaWidget.chat_data = str;
            tL_messageMediaWidget.public_data = str2;
            tL_messageMediaWidget.public_data_hash = cyfVar.s;
        }
        lyf lyfVar = cyfVar.v;
        if (lyfVar != null) {
            lyfVar.i(f(str, str2));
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
            nm.h3((Runnable) obj);
        }
    }

    public static int c(String str, lyf lyfVar, int i2) {
        int i3;
        cyf cyfVar = m(str) ? (cyf) a.get(str) : null;
        int i4 = 0;
        if (cyfVar == null) {
            return 0;
        }
        if (cyfVar.f > 0) {
            return nm.M(Math.max(50, Math.min(600, r1)));
        }
        int i5 = (lyfVar == null || Math.abs(lyfVar.j - i2) > 1) ? 0 : lyfVar.h;
        if (i5 > 0) {
            return Math.min(nm.M(600.0f), Math.max(nm.M(50.0f), i5));
        }
        dyf dyfVar = (dyf) b.get(cyfVar.a());
        if (dyfVar != null) {
            int e2 = e(i2);
            synchronized (dyfVar) {
                ArrayList arrayList = dyfVar.a;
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
            i4 = yv7.p2;
        }
        return nm.M(Math.max(50, Math.min(600, i4)));
    }

    public static String d(cyf cyfVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = cyfVar.h;
            boolean z2 = cyfVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", cyfVar.j);
            jSONObject.put("preview", cyfVar.k);
            jSONObject.put("wallet", F(cyfVar));
            Object obj = cyfVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (cyfVar.o) {
                jSONObject.put("surface", "profile");
            }
            qzc f2 = z2 ? b6f.h(cyfVar.b).f() : null;
            if (f2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", f2.id);
                if (!TextUtils.isEmpty(f2.first_name)) {
                    jSONObject2.put("firstName", f2.first_name);
                }
                if (!TextUtils.isEmpty(f2.last_name)) {
                    jSONObject2.put("lastName", f2.last_name);
                }
                String p = n6f.p(f2);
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
        return Math.round(i2 / nm.p);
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

    public static cyf g(lyf lyfVar) {
        if (lyfVar == null) {
            return null;
        }
        return (cyf) a.get(lyfVar.a);
    }

    public static lyf h(String str) {
        String str2;
        cyf cyfVar = m(str) ? (cyf) a.get(str) : null;
        if (cyfVar == null || z.a()) {
            return null;
        }
        synchronized (cyfVar) {
            lyf lyfVar = cyfVar.v;
            if (lyfVar == null) {
                String str3 = cyfVar.u;
                if (str3 == null) {
                    str3 = l(cyfVar.g);
                    cyfVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                lyf lyfVar2 = new lyf(a.b, cyfVar.a, cyfVar.u);
                try {
                    str2 = ki6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                lyfVar2.s = str2;
                lyfVar2.t = null;
                int i2 = cyfVar.b;
                long j2 = cyfVar.n;
                lyfVar2.A = j2 != 0 ? j2 ^ ((i2 + 1) << 56) : 0L;
                String d2 = d(cyfVar);
                if (d2 != null) {
                    lyfVar2.v = d2;
                }
                lyfVar2.i(f(cyfVar.q, cyfVar.r));
                lyfVar2.d = l;
                cyfVar.v = lyfVar2;
                lyfVar = lyfVar2;
            }
            return lyfVar;
        }
    }

    public static void i() {
        nm.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (cyf cyfVar : hashMap.values()) {
            JSONObject jSONObject = (JSONObject) c.get(cyfVar.a());
            JSONObject optJSONObject = jSONObject != null ? jSONObject.optJSONObject("local") : null;
            String jSONObject2 = (optJSONObject == null || optJSONObject.length() == 0) ? "" : optJSONObject.toString();
            xl7 b0 = xl7.b0(cyfVar.b);
            b0.a.b(new xd7((Object) b0, (Object) jSONObject2, cyfVar.c, cyfVar.d, (byte) 10));
        }
        hashMap.clear();
    }

    public static String j(String str, lyf lyfVar, int i2) {
        int[] iArr = null;
        cyf cyfVar = m(str) ? (cyf) a.get(str) : null;
        if (cyfVar == null) {
            return "none";
        }
        if (cyfVar.f > 0) {
            return "anchor " + cyfVar.f;
        }
        if (lyfVar != null && Math.abs(lyfVar.j - i2) <= 1 && lyfVar.h > 0) {
            return "frame";
        }
        dyf dyfVar = (dyf) b.get(cyfVar.a());
        if (dyfVar != null) {
            int e2 = e(i2);
            synchronized (dyfVar) {
                ArrayList arrayList = dyfVar.a;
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

    public static dyf k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        dyf dyfVar = (dyf) concurrentHashMap.get(str);
        if (dyfVar != null) {
            return dyfVar;
        }
        dyf dyfVar2 = new dyf();
        dyf dyfVar3 = (dyf) concurrentHashMap.putIfAbsent(str, dyfVar2);
        return dyfVar3 == null ? dyfVar2 : dyfVar3;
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
                    if (y21.a) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("widget payload: ");
                        sb.append(z ? "gzip" : "zlib");
                        sb.append(", ");
                        sb.append(bArr.length);
                        sb.append(" -> ");
                        sb.append(byteArrayOutputStream.size());
                        sb.append(" bytes");
                        tg4.b(sb.toString());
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
            tg4.g(e2, true);
            return null;
        }
    }

    public static boolean m(String str) {
        return str != null && str.startsWith("tg-widget:");
    }

    public static ylc n(String str) {
        TL_iv.pageBlockEmbed pageblockembed = new TL_iv.pageBlockEmbed();
        pageblockembed.url = str;
        pageblockembed.html = "";
        ghc ghcVar = new ghc();
        pageblockembed.caption = ghcVar;
        ghcVar.text = new TL_iv.textEmpty();
        pageblockembed.caption.credit = new TL_iv.textEmpty();
        ylc ylcVar = new ylc();
        ylcVar.blocks.add(pageblockembed);
        return ylcVar;
    }

    public static void o() {
        while (true) {
            ArrayList arrayList = g;
            if (arrayList.size() >= 3 || j) {
                return;
            }
            ArrayList arrayList2 = f;
            long j2 = Long.MAX_VALUE;
            cyf cyfVar = null;
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                cyf cyfVar2 = (cyf) arrayList2.get(size);
                if (cyfVar2.B) {
                    long j3 = 9223372036854775806L;
                    for (cyf cyfVar3 : a.values()) {
                        if (cyfVar3.z != 0 && cyfVar3.b == cyfVar2.b && cyfVar3.c == cyfVar2.c) {
                            j3 = Math.min(j3, Math.abs(cyfVar3.d - cyfVar2.d));
                        }
                    }
                    if (j3 < j2) {
                        cyfVar = cyfVar2;
                        j2 = j3;
                    }
                }
            }
            if (cyfVar == null) {
                return;
            }
            arrayList2.remove(cyfVar);
            lyf lyfVar = cyfVar.v;
            if (lyfVar != null && !cyfVar.L && cyfVar.z <= 0) {
                String j4 = j(cyfVar.a, lyfVar, cyfVar.M);
                if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                    lyfVar.m(cyfVar.M);
                    if (lyfVar.r == null) {
                        lyfVar.k(wyf.a(null, cyfVar.N));
                    }
                    if (!lyfVar.n) {
                        arrayList.add(cyfVar);
                        A(cyfVar);
                        nm.i3(cyfVar.O, 4000L);
                    }
                }
            }
        }
    }

    public static ku9 p(ArrayList arrayList) {
        int size = arrayList.size();
        ku9 ku9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ku9 ku9Var2 = (ku9) obj;
            if (ku9Var == null || ku9Var2.i0 > ku9Var.i0) {
                ku9Var = ku9Var2;
            }
        }
        return ku9Var;
    }

    public static void q(boolean z) {
        if (j == z) {
            return;
        }
        j = z;
        Iterator it = a.values().iterator();
        while (it.hasNext()) {
            lyf lyfVar = ((cyf) it.next()).v;
            if (lyfVar != null && lyfVar.o != z) {
                lyfVar.o = z;
                z zVar = lyfVar.e;
                if (zVar != null) {
                    zVar.g(lyfVar.m && !z);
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

    public static void r(lyf lyfVar) {
        cyf g2 = g(lyfVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        D();
        i();
        E();
    }

    public static void s(cyf cyfVar) {
        nm.r(cyfVar.O);
        if (g.remove(cyfVar)) {
            D();
            o();
        }
    }

    public static void t(int i2, String str, long j2) {
        for (cyf cyfVar : a.values()) {
            if (cyfVar.o && cyfVar.b == i2 && cyfVar.n == j2) {
                a(cyfVar, C(str), cyfVar.r);
            }
        }
    }

    public static void u(lyf lyfVar) {
        cyf g2 = g(lyfVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z = j;
        if (lyfVar.o != z) {
            lyfVar.o = z;
            z zVar = lyfVar.e;
            if (zVar != null) {
                zVar.g(lyfVar.m && !z);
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
        nm.h3(new wx0(i2, (byte) 17));
    }

    public static String w(int i2, frb frbVar) {
        erb erbVar = (erb) frbVar.send_message;
        StringBuilder m = emb.m(i2, "tg-widget:preview/", "/");
        m.append(frbVar.query_id);
        m.append("/");
        m.append(frbVar.id);
        m.append("/");
        m.append(Arrays.hashCode(erbVar.payload));
        String sb = m.toString();
        ConcurrentHashMap concurrentHashMap = a;
        if (!concurrentHashMap.containsKey(sb)) {
            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = new TLRPC.TL_messageMediaWidget();
            tL_messageMediaWidget.width = erbVar.width;
            tL_messageMediaWidget.height = erbVar.height;
            tL_messageMediaWidget.payload = erbVar.payload;
            tL_messageMediaWidget.public_data = erbVar.public_data;
            tL_messageMediaWidget.public_data_hash = erbVar.public_data_hash;
            tL_messageMediaWidget.chat_data = erbVar.chat_data;
            tL_messageMediaWidget.widget_id = erbVar.widget_id;
            cyf cyfVar = new cyf(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            cyfVar.B = true;
            concurrentHashMap.putIfAbsent(sb, cyfVar);
        }
        return sb;
    }

    public static void x(cyf cyfVar, lyf lyfVar, long j2, t2d t2dVar, byte[] bArr) {
        final byte b2 = 1;
        boolean[] zArr = new boolean[1];
        int i2 = cyfVar.b;
        int[] iArr = new int[1];
        mg7 mg7Var = new mg7((Object) zArr, (Object) ConnectionsManager.getInstance(i2), (Object) iArr, (Object) lyfVar, j2, (byte) 24);
        final ep3 ep3Var = new ep3(zArr, mg7Var, lyfVar, j2);
        final byte b3 = 0;
        if (cyfVar.o) {
            qpd qpdVar = new qpd();
            qpdVar.bot = gj7.w1(i2).s1(cyfVar.n);
            qpdVar.query_type = t2dVar;
            qpdVar.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(qpdVar, new lc(b3), new w7f() { // from class: zxf
                @Override // w7f
                public final void a(Object obj, Object obj2) {
                    byte b4 = b3;
                    ep3 ep3Var2 = ep3Var;
                    nad nadVar = (nad) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    switch (b4) {
                        case 0:
                            ep3Var2.a(nadVar, tL_error);
                            break;
                        default:
                            ep3Var2.a(nadVar, tL_error);
                            break;
                    }
                }
            });
        } else {
            rxd rxdVar = new rxd();
            rxdVar.peer = gj7.w1(i2).n1(cyfVar.c);
            rxdVar.msg_id = cyfVar.d;
            rxdVar.query_type = t2dVar;
            rxdVar.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(rxdVar, new lc(b3), new w7f() { // from class: zxf
                @Override // w7f
                public final void a(Object obj, Object obj2) {
                    byte b4 = b2;
                    ep3 ep3Var2 = ep3Var;
                    nad nadVar = (nad) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    switch (b4) {
                        case 0:
                            ep3Var2.a(nadVar, tL_error);
                            break;
                        default:
                            ep3Var2.a(nadVar, tL_error);
                            break;
                    }
                }
            });
        }
        nm.i3(mg7Var, 30000L);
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
        for (cyf cyfVar : a.values()) {
            lyf lyfVar = cyfVar.v;
            ku9 ku9Var = cyfVar.y;
            if (cyfVar.z != 0 && lyfVar != null && ku9Var != null && !cyfVar.L && !lyfVar.e()) {
                String j2 = j(cyfVar.a, lyfVar, ku9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }
}
