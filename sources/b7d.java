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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public abstract class b7d {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final gya e = new gya((byte) 23);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final qaf m = new qaf(29);

    public static boolean A() {
        for (x6d x6dVar : a.values()) {
            i7d i7dVar = x6dVar.v;
            wr9 wr9Var = x6dVar.y;
            if (x6dVar.z != 0 && i7dVar != null && wr9Var != null && !x6dVar.L && !i7dVar.e()) {
                String j2 = j(x6dVar.a, i7dVar, wr9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(x6d x6dVar) {
        i7d i7dVar = x6dVar.v;
        if (x6dVar.L) {
            if (x6dVar.D >= 2) {
                return;
            }
            x6dVar.L = false;
            i7dVar.n();
        }
        i7dVar.a();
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
        for (x6d x6dVar : a.values()) {
            if (x6dVar.v != null && x6dVar.z == 0 && !g.contains(x6dVar)) {
                arrayList.add(x6dVar);
            }
        }
        Collections.sort(arrayList, new xsa((byte) 18));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i7d i7dVar = ((x6d) arrayList.get(i2)).v;
            if (i2 >= 4) {
                i7dVar.n();
            }
            if (i2 >= 12 && i7dVar.e == null) {
                i7dVar.f = null;
            }
        }
    }

    public static void F() {
        i7d i7dVar;
        StringBuilder sb;
        long j2;
        HashMap hashMap = new HashMap();
        for (x6d x6dVar : a.values()) {
            long j3 = x6dVar.l;
            boolean z = x6dVar.o;
            if (j3 != 0 || z) {
                if (!x6dVar.k && x6dVar.z != 0 && !j && (i7dVar = x6dVar.v) != null && i7dVar.e != null && i7dVar.z) {
                    int i2 = x6dVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j2 = x6dVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j2 = x6dVar.l;
                    }
                    sb.append(j2);
                    hashMap.put(sb.toString(), x6dVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                a7d a7dVar = (a7d) entry.getValue();
                ol.r(a7dVar.g);
                if (a7dVar.f != 0) {
                    ConnectionsManager.getInstance(a7dVar.a).cancelRequest(a7dVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                x6d x6dVar2 = (x6d) entry2.getValue();
                a7d a7dVar2 = new a7d(x6dVar2.l, x6dVar2.b, x6dVar2.o ? x6dVar2.n : 0L);
                a7dVar2.d = x6dVar2.s;
                hashMap2.put((String) entry2.getKey(), a7dVar2);
                ol.e3(a7dVar2.g, a7dVar2.e * 1000);
            }
        }
    }

    public static boolean G(x6d x6dVar) {
        return x6dVar.i && !x6dVar.k && yg7.s1(x6dVar.b).l4.w0.f;
    }

    public static void a(x6d x6dVar, String str, String str2) {
        if (TextUtils.equals(x6dVar.q, str) && TextUtils.equals(x6dVar.r, str2)) {
            return;
        }
        x6dVar.q = str;
        x6dVar.r = str2;
        TLRPC.TL_messageMediaWidget tL_messageMediaWidget = x6dVar.t;
        if (tL_messageMediaWidget != null) {
            tL_messageMediaWidget.chat_data = str;
            tL_messageMediaWidget.public_data = str2;
            tL_messageMediaWidget.public_data_hash = x6dVar.s;
        }
        i7d i7dVar = x6dVar.v;
        if (i7dVar != null) {
            i7dVar.i(f(str, str2));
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
            ol.d3((Runnable) obj);
        }
    }

    public static int c(String str, i7d i7dVar, int i2) {
        int i3;
        x6d x6dVar = m(str) ? (x6d) a.get(str) : null;
        int i4 = 0;
        if (x6dVar == null) {
            return 0;
        }
        if (x6dVar.f > 0) {
            return ol.M(Math.max(50, Math.min(600, r1)));
        }
        int i5 = (i7dVar == null || Math.abs(i7dVar.j - i2) > 1) ? 0 : i7dVar.h;
        if (i5 > 0) {
            return Math.min(ol.M(600.0f), Math.max(ol.M(50.0f), i5));
        }
        y6d y6dVar = (y6d) b.get(x6dVar.a());
        if (y6dVar != null) {
            int e2 = e(i2);
            synchronized (y6dVar) {
                ArrayList arrayList = y6dVar.a;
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
            i4 = ds7.p2;
        }
        return ol.M(Math.max(50, Math.min(600, i4)));
    }

    public static String d(x6d x6dVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = x6dVar.h;
            boolean z2 = x6dVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", x6dVar.j);
            jSONObject.put("preview", x6dVar.k);
            jSONObject.put("wallet", G(x6dVar));
            Object obj = x6dVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (x6dVar.o) {
                jSONObject.put("surface", "profile");
            }
            TLRPC.User f2 = z2 ? xgc.h(x6dVar.b).f() : null;
            if (f2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", f2.id);
                if (!TextUtils.isEmpty(f2.first_name)) {
                    jSONObject2.put("firstName", f2.first_name);
                }
                if (!TextUtils.isEmpty(f2.last_name)) {
                    jSONObject2.put("lastName", f2.last_name);
                }
                String p = lhc.p(f2);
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
        return Math.round(i2 / ol.p);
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

    public static x6d g(i7d i7dVar) {
        if (i7dVar == null) {
            return null;
        }
        return (x6d) a.get(i7dVar.a);
    }

    public static i7d h(String str) {
        String str2;
        x6d x6dVar = m(str) ? (x6d) a.get(str) : null;
        if (x6dVar == null || z.a()) {
            return null;
        }
        synchronized (x6dVar) {
            i7d i7dVar = x6dVar.v;
            if (i7dVar == null) {
                String str3 = x6dVar.u;
                if (str3 == null) {
                    str3 = l(x6dVar.g);
                    x6dVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                i7d i7dVar2 = new i7d(a.b, x6dVar.a, x6dVar.u);
                try {
                    str2 = of6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                i7dVar2.s = str2;
                i7dVar2.t = null;
                int i2 = x6dVar.b;
                long j2 = x6dVar.n;
                i7dVar2.A = j2 != 0 ? j2 ^ ((i2 + 1) << 56) : 0L;
                String d2 = d(x6dVar);
                if (d2 != null) {
                    i7dVar2.v = d2;
                }
                i7dVar2.i(f(x6dVar.q, x6dVar.r));
                i7dVar2.d = m;
                x6dVar.v = i7dVar2;
                i7dVar = i7dVar2;
            }
            return i7dVar;
        }
    }

    public static void i() {
        ol.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (x6d x6dVar : hashMap.values()) {
            JSONObject jSONObject = (JSONObject) c.get(x6dVar.a());
            JSONObject optJSONObject = jSONObject != null ? jSONObject.optJSONObject("local") : null;
            String jSONObject2 = (optJSONObject == null || optJSONObject.length() == 0) ? "" : optJSONObject.toString();
            oj7 a0 = oj7.a0(x6dVar.b);
            a0.a.c(new tb7((Object) a0, (Object) jSONObject2, x6dVar.c, x6dVar.d, (byte) 14));
        }
        hashMap.clear();
    }

    public static String j(String str, i7d i7dVar, int i2) {
        int[] iArr = null;
        x6d x6dVar = m(str) ? (x6d) a.get(str) : null;
        if (x6dVar == null) {
            return "none";
        }
        if (x6dVar.f > 0) {
            return "anchor " + x6dVar.f;
        }
        if (i7dVar != null && Math.abs(i7dVar.j - i2) <= 1 && i7dVar.h > 0) {
            return "frame";
        }
        y6d y6dVar = (y6d) b.get(x6dVar.a());
        if (y6dVar != null) {
            int e2 = e(i2);
            synchronized (y6dVar) {
                ArrayList arrayList = y6dVar.a;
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

    public static y6d k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        y6d y6dVar = (y6d) concurrentHashMap.get(str);
        if (y6dVar != null) {
            return y6dVar;
        }
        y6d y6dVar2 = new y6d();
        y6d y6dVar3 = (y6d) concurrentHashMap.putIfAbsent(str, y6dVar2);
        return y6dVar3 == null ? y6dVar2 : y6dVar3;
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
                    if (d21.a) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("widget payload: ");
                        sb.append(z ? "gzip" : "zlib");
                        sb.append(", ");
                        sb.append(bArr.length);
                        sb.append(" -> ");
                        sb.append(byteArrayOutputStream.size());
                        sb.append(" bytes");
                        ue4.b(sb.toString());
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
            ue4.g(e2, true);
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
            x6d x6dVar = null;
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                x6d x6dVar2 = (x6d) arrayList2.get(size);
                if (x6dVar2.B) {
                    long j3 = 9223372036854775806L;
                    for (x6d x6dVar3 : a.values()) {
                        if (x6dVar3.z != 0 && x6dVar3.b == x6dVar2.b && x6dVar3.c == x6dVar2.c) {
                            j3 = Math.min(j3, Math.abs(x6dVar3.d - x6dVar2.d));
                        }
                    }
                    if (j3 < j2) {
                        x6dVar = x6dVar2;
                        j2 = j3;
                    }
                }
            }
            if (x6dVar == null) {
                return;
            }
            arrayList2.remove(x6dVar);
            i7d i7dVar = x6dVar.v;
            if (i7dVar != null && !x6dVar.L && x6dVar.z <= 0) {
                String j4 = j(x6dVar.a, i7dVar, x6dVar.M);
                if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                    i7dVar.m(x6dVar.M);
                    if (i7dVar.r == null) {
                        i7dVar.k(u7d.a(null, x6dVar.N));
                    }
                    if (!i7dVar.n) {
                        arrayList.add(x6dVar);
                        B(x6dVar);
                        ol.e3(x6dVar.O, 4000L);
                    }
                }
            }
        }
    }

    public static wr9 p(ArrayList arrayList) {
        int size = arrayList.size();
        wr9 wr9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            wr9 wr9Var2 = (wr9) obj;
            if (wr9Var == null || wr9Var2.f0 > wr9Var.f0) {
                wr9Var = wr9Var2;
            }
        }
        return wr9Var;
    }

    public static void q(boolean z) {
        if (j == z) {
            return;
        }
        j = z;
        Iterator it = a.values().iterator();
        while (it.hasNext()) {
            i7d i7dVar = ((x6d) it.next()).v;
            if (i7dVar != null && i7dVar.o != z) {
                i7dVar.o = z;
                z zVar = i7dVar.e;
                if (zVar != null) {
                    zVar.g(i7dVar.m && !z);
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

    public static void r(i7d i7dVar) {
        x6d g2 = g(i7dVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(x6d x6dVar) {
        ol.r(x6dVar.O);
        if (g.remove(x6dVar)) {
            E();
            o();
        }
    }

    public static void t(int i2, String str, long j2) {
        for (x6d x6dVar : a.values()) {
            if (x6dVar.o && x6dVar.b == i2 && x6dVar.n == j2) {
                a(x6dVar, D(str), x6dVar.r);
            }
        }
    }

    public static void u(i7d i7dVar) {
        x6d g2 = g(i7dVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z = j;
        if (i7dVar.o != z) {
            i7dVar.o = z;
            z zVar = i7dVar.e;
            if (zVar != null) {
                zVar.g(i7dVar.m && !z);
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
        ol.d3(new dx0(i2, (byte) 15));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder m2 = cn9.m(i2, "tg-widget:preview/", "/");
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
            x6d x6dVar = new x6d(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            x6dVar.B = true;
            concurrentHashMap.putIfAbsent(sb, x6dVar);
        }
        return sb;
    }

    public static void x(x6d x6dVar, i7d i7dVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        ge7 ge7Var = new ge7((Object) zArr, (Object) ConnectionsManager.getInstance(x6dVar.b), (Object) iArr, (Object) i7dVar, j2, (byte) 24);
        z(x6dVar, widgetQueryType, bArr, iArr, new xn3(zArr, ge7Var, i7dVar, j2));
        ol.e3(ge7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static void z(x6d x6dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, xn3 xn3Var) {
        byte b2 = 0;
        boolean z = (widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet;
        int i2 = x6dVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            ol.d3(new pzc(xn3Var, tL_error, (byte) 17));
            return;
        }
        if (x6dVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = yg7.s1(i2).o1(x6dVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new pc(b2), new z9b(xn3Var, (byte) 15));
            return;
        }
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer_layer233 = z2 ? new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233() : new TLRPC.TL_messages_getBotWidgetQueryAnswer();
        tL_messages_getBotWidgetQueryAnswer_layer233.peer = yg7.s1(i2).j1(x6dVar.c);
        tL_messages_getBotWidgetQueryAnswer_layer233.msg_id = x6dVar.d;
        tL_messages_getBotWidgetQueryAnswer_layer233.query_type = widgetQueryType;
        tL_messages_getBotWidgetQueryAnswer_layer233.data = bArr;
        iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer_layer233, new pc(b2), new i85(z2, x6dVar, widgetQueryType, bArr, iArr, xn3Var));
    }
}
