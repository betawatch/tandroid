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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public abstract class j9d {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final fta e = new fta(26);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final wcf m = new wcf(29);

    public static boolean A() {
        for (g9d g9dVar : a.values()) {
            q9d q9dVar = g9dVar.v;
            au9 au9Var = g9dVar.y;
            if (g9dVar.z != 0 && q9dVar != null && au9Var != null && !g9dVar.L && !q9dVar.e()) {
                String j2 = j(g9dVar.a, q9dVar, au9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(g9d g9dVar) {
        q9d q9dVar = g9dVar.v;
        if (g9dVar.L) {
            if (g9dVar.D >= 2) {
                return;
            }
            g9dVar.L = false;
            q9dVar.n();
        }
        q9dVar.a();
    }

    public static String C(int i2, int i3, long j2) {
        return i2 + "/" + j2 + "/" + i3;
    }

    public static String D(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return str;
    }

    public static void E() {
        ArrayList arrayList = new ArrayList();
        for (g9d g9dVar : a.values()) {
            if (g9dVar.v != null && g9dVar.z == 0 && !g.contains(g9dVar)) {
                arrayList.add(g9dVar);
            }
        }
        Collections.sort(arrayList, new ama((byte) 21));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            q9d q9dVar = ((g9d) arrayList.get(i2)).v;
            if (i2 >= 4) {
                q9dVar.n();
            }
            if (i2 >= 12 && q9dVar.e == null) {
                q9dVar.f = null;
            }
        }
    }

    public static void F() {
        q9d q9dVar;
        StringBuilder sb;
        long j2;
        HashMap hashMap = new HashMap();
        for (g9d g9dVar : a.values()) {
            long j3 = g9dVar.l;
            boolean z = g9dVar.o;
            if (j3 != 0 || z) {
                if (!g9dVar.k && g9dVar.z != 0 && !j && (q9dVar = g9dVar.v) != null && q9dVar.e != null && q9dVar.z) {
                    int i2 = g9dVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j2 = g9dVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j2 = g9dVar.l;
                    }
                    sb.append(j2);
                    hashMap.put(sb.toString(), g9dVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                i9d i9dVar = (i9d) entry.getValue();
                am.r(i9dVar.g);
                if (i9dVar.f != 0) {
                    ConnectionsManager.getInstance(i9dVar.a).cancelRequest(i9dVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                g9d g9dVar2 = (g9d) entry2.getValue();
                i9d i9dVar2 = new i9d(g9dVar2.l, g9dVar2.b, g9dVar2.o ? g9dVar2.n : 0L);
                i9dVar2.d = g9dVar2.s;
                hashMap2.put((String) entry2.getKey(), i9dVar2);
                am.g3(i9dVar2.g, i9dVar2.e * 1000);
            }
        }
    }

    public static boolean G(g9d g9dVar) {
        return g9dVar.i && !g9dVar.k && li7.s1(g9dVar.b).n4.w0.f;
    }

    public static void a(g9d g9dVar, String str, String str2) {
        if (TextUtils.equals(g9dVar.q, str) && TextUtils.equals(g9dVar.r, str2)) {
            return;
        }
        g9dVar.q = str;
        g9dVar.r = str2;
        TLRPC.TL_messageMediaWidget tL_messageMediaWidget = g9dVar.t;
        if (tL_messageMediaWidget != null) {
            tL_messageMediaWidget.chat_data = str;
            tL_messageMediaWidget.public_data = str2;
            tL_messageMediaWidget.public_data_hash = g9dVar.s;
        }
        q9d q9dVar = g9dVar.v;
        if (q9dVar != null) {
            q9dVar.i(f(str, str2));
        }
    }

    public static void b() {
        ArrayList arrayList = h;
        if (arrayList.isEmpty() || !A()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            am.f3((Runnable) obj);
        }
    }

    public static int c(String str, q9d q9dVar, int i2) {
        int i3;
        g9d g9dVar = m(str) ? (g9d) a.get(str) : null;
        int i4 = 0;
        if (g9dVar == null) {
            return 0;
        }
        if (g9dVar.f > 0) {
            return am.M(Math.max(50, Math.min(600, r1)));
        }
        int i5 = (q9dVar == null || Math.abs(q9dVar.j - i2) > 1) ? 0 : q9dVar.h;
        if (i5 > 0) {
            return Math.min(am.M(600.0f), Math.max(am.M(50.0f), i5));
        }
        h9d h9dVar = (h9d) b.get(g9dVar.a());
        if (h9dVar != null) {
            int e2 = e(i2);
            synchronized (h9dVar) {
                ArrayList arrayList = h9dVar.a;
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
            i4 = ru7.p2;
        }
        return am.M(Math.max(50, Math.min(600, i4)));
    }

    public static String d(g9d g9dVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = g9dVar.h;
            boolean z2 = g9dVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", g9dVar.j);
            jSONObject.put("preview", g9dVar.k);
            jSONObject.put("wallet", G(g9dVar));
            Object obj = g9dVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (g9dVar.o) {
                jSONObject.put("surface", "profile");
            }
            TLRPC.User f2 = z2 ? djc.h(g9dVar.b).f() : null;
            if (f2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", f2.id);
                if (!TextUtils.isEmpty(f2.first_name)) {
                    jSONObject2.put("firstName", f2.first_name);
                }
                if (!TextUtils.isEmpty(f2.last_name)) {
                    jSONObject2.put("lastName", f2.last_name);
                }
                String p = rjc.p(f2);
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
        return Math.round(i2 / am.p);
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

    public static g9d g(q9d q9dVar) {
        if (q9dVar == null) {
            return null;
        }
        return (g9d) a.get(q9dVar.a);
    }

    public static q9d h(String str) {
        String str2;
        g9d g9dVar = m(str) ? (g9d) a.get(str) : null;
        if (g9dVar == null || z.a()) {
            return null;
        }
        synchronized (g9dVar) {
            q9d q9dVar = g9dVar.v;
            if (q9dVar == null) {
                String str3 = g9dVar.u;
                if (str3 == null) {
                    str3 = l(g9dVar.g);
                    g9dVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                q9d q9dVar2 = new q9d(a.b, g9dVar.a, g9dVar.u);
                try {
                    str2 = jh6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                q9dVar2.s = str2;
                q9dVar2.t = null;
                int i2 = g9dVar.b;
                long j2 = g9dVar.n;
                q9dVar2.A = j2 != 0 ? j2 ^ ((i2 + 1) << 56) : 0L;
                String d2 = d(g9dVar);
                if (d2 != null) {
                    q9dVar2.v = d2;
                }
                q9dVar2.i(f(g9dVar.q, g9dVar.r));
                q9dVar2.d = m;
                g9dVar.v = q9dVar2;
                q9dVar = q9dVar2;
            }
            return q9dVar;
        }
    }

    public static void i() {
        am.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (g9d g9dVar : hashMap.values()) {
            JSONObject jSONObject = (JSONObject) c.get(g9dVar.a());
            JSONObject optJSONObject = jSONObject != null ? jSONObject.optJSONObject("local") : null;
            String jSONObject2 = (optJSONObject == null || optJSONObject.length() == 0) ? "" : optJSONObject.toString();
            zk7 a0 = zk7.a0(g9dVar.b);
            a0.a.b(new gd7((Object) a0, (Object) jSONObject2, g9dVar.c, g9dVar.d, (byte) 14));
        }
        hashMap.clear();
    }

    public static String j(String str, q9d q9dVar, int i2) {
        int[] iArr = null;
        g9d g9dVar = m(str) ? (g9d) a.get(str) : null;
        if (g9dVar == null) {
            return "none";
        }
        if (g9dVar.f > 0) {
            return "anchor " + g9dVar.f;
        }
        if (q9dVar != null && Math.abs(q9dVar.j - i2) <= 1 && q9dVar.h > 0) {
            return "frame";
        }
        h9d h9dVar = (h9d) b.get(g9dVar.a());
        if (h9dVar != null) {
            int e2 = e(i2);
            synchronized (h9dVar) {
                ArrayList arrayList = h9dVar.a;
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

    public static h9d k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        h9d h9dVar = (h9d) concurrentHashMap.get(str);
        if (h9dVar != null) {
            return h9dVar;
        }
        h9d h9dVar2 = new h9d();
        h9d h9dVar3 = (h9d) concurrentHashMap.putIfAbsent(str, h9dVar2);
        return h9dVar3 == null ? h9dVar2 : h9dVar3;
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
                    if (o21.a) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("widget payload: ");
                        sb.append(z ? "gzip" : "zlib");
                        sb.append(", ");
                        sb.append(bArr.length);
                        sb.append(" -> ");
                        sb.append(byteArrayOutputStream.size());
                        sb.append(" bytes");
                        lf4.b(sb.toString());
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
            lf4.g(e2, true);
            return null;
        }
    }

    public static boolean m(String str) {
        return str != null && str.startsWith("tg-widget:");
    }

    public static TL_iv.RichMessage n(String str) {
        TL_iv.pageBlockEmbed pageblockembed = new TL_iv.pageBlockEmbed();
        pageblockembed.url = str;
        pageblockembed.html = "";
        TL_iv.PageCaption pageCaption = new TL_iv.PageCaption();
        pageblockembed.caption = pageCaption;
        pageCaption.text = new TL_iv.textEmpty();
        pageblockembed.caption.credit = new TL_iv.textEmpty();
        TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
        richMessage.blocks.add(pageblockembed);
        return richMessage;
    }

    public static void o() {
        while (true) {
            ArrayList arrayList = g;
            if (arrayList.size() >= 3 || j) {
                return;
            }
            ArrayList arrayList2 = f;
            long j2 = Long.MAX_VALUE;
            g9d g9dVar = null;
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                g9d g9dVar2 = (g9d) arrayList2.get(size);
                if (g9dVar2.B) {
                    long j3 = 9223372036854775806L;
                    for (g9d g9dVar3 : a.values()) {
                        if (g9dVar3.z != 0 && g9dVar3.b == g9dVar2.b && g9dVar3.c == g9dVar2.c) {
                            j3 = Math.min(j3, Math.abs(g9dVar3.d - g9dVar2.d));
                        }
                    }
                    if (j3 < j2) {
                        g9dVar = g9dVar2;
                        j2 = j3;
                    }
                }
            }
            if (g9dVar == null) {
                return;
            }
            arrayList2.remove(g9dVar);
            q9d q9dVar = g9dVar.v;
            if (q9dVar != null && !g9dVar.L && g9dVar.z <= 0) {
                String j4 = j(g9dVar.a, q9dVar, g9dVar.M);
                if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                    q9dVar.m(g9dVar.M);
                    if (q9dVar.r == null) {
                        q9dVar.k(bad.a(null, g9dVar.N));
                    }
                    if (!q9dVar.n) {
                        arrayList.add(g9dVar);
                        B(g9dVar);
                        am.g3(g9dVar.O, 4000L);
                    }
                }
            }
        }
    }

    public static au9 p(ArrayList arrayList) {
        int size = arrayList.size();
        au9 au9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            au9 au9Var2 = (au9) obj;
            if (au9Var == null || au9Var2.f0 > au9Var.f0) {
                au9Var = au9Var2;
            }
        }
        return au9Var;
    }

    public static void q(boolean z) {
        if (j == z) {
            return;
        }
        j = z;
        Iterator it = a.values().iterator();
        while (it.hasNext()) {
            q9d q9dVar = ((g9d) it.next()).v;
            if (q9dVar != null && q9dVar.o != z) {
                q9dVar.o = z;
                z zVar = q9dVar.e;
                if (zVar != null) {
                    zVar.g(q9dVar.m && !z);
                }
            }
        }
        if (z) {
            i();
        } else {
            o();
        }
        F();
    }

    public static void r(q9d q9dVar) {
        g9d g2 = g(q9dVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(g9d g9dVar) {
        am.r(g9dVar.O);
        if (g.remove(g9dVar)) {
            E();
            o();
        }
    }

    public static void t(int i2, String str, long j2) {
        for (g9d g9dVar : a.values()) {
            if (g9dVar.o && g9dVar.b == i2 && g9dVar.n == j2) {
                a(g9dVar, D(str), g9dVar.r);
            }
        }
    }

    public static void u(q9d q9dVar) {
        g9d g2 = g(q9dVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z = j;
        if (q9dVar.o != z) {
            q9dVar.o = z;
            z zVar = q9dVar.e;
            if (zVar != null) {
                zVar.g(q9dVar.m && !z);
            }
        }
        if (g2.B) {
            B(g2);
        } else {
            g2.C = true;
        }
        E();
        F();
    }

    public static void v(int i2) {
        am.f3(new ox0(i2, (byte) 16));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder m2 = gp9.m(i2, "tg-widget:preview/", "/");
        m2.append(botInlineResult.query_id);
        m2.append("/");
        m2.append(botInlineResult.id);
        m2.append("/");
        m2.append(Arrays.hashCode(tL_botInlineMessageWidget.payload));
        String sb = m2.toString();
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
            g9d g9dVar = new g9d(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            g9dVar.B = true;
            concurrentHashMap.putIfAbsent(sb, g9dVar);
        }
        return sb;
    }

    public static void x(g9d g9dVar, q9d q9dVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        tf7 tf7Var = new tf7((Object) zArr, (Object) ConnectionsManager.getInstance(g9dVar.b), (Object) iArr, (Object) q9dVar, j2, (byte) 24);
        z(g9dVar, widgetQueryType, bArr, iArr, new fo3(zArr, tf7Var, q9dVar, j2));
        am.g3(tf7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static void z(g9d g9dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, fo3 fo3Var) {
        byte b2 = 0;
        boolean z = (widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet;
        int i2 = g9dVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            am.f3(new m6d(fo3Var, tL_error, (byte) 8));
            return;
        }
        if (g9dVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = li7.s1(i2).o1(g9dVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new sc(b2), new p7b(fo3Var, (byte) 16));
            return;
        }
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer_layer233 = z2 ? new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233() : new TLRPC.TL_messages_getBotWidgetQueryAnswer();
        tL_messages_getBotWidgetQueryAnswer_layer233.peer = li7.s1(i2).j1(g9dVar.c);
        tL_messages_getBotWidgetQueryAnswer_layer233.msg_id = g9dVar.d;
        tL_messages_getBotWidgetQueryAnswer_layer233.query_type = widgetQueryType;
        tL_messages_getBotWidgetQueryAnswer_layer233.data = bArr;
        iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer_layer233, new sc(b2), new ca5(z2, g9dVar, widgetQueryType, bArr, iArr, fo3Var));
    }
}
