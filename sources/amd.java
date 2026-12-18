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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class amd {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final f5b e = new f5b(25);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final wld m = new wld(0);

    public static boolean A() {
        for (xld xldVar : a.values()) {
            hmd hmdVar = xldVar.v;
            j2a j2aVar = xldVar.y;
            if (xldVar.z != 0 && hmdVar != null && j2aVar != null && !xldVar.L && !hmdVar.e()) {
                String j2 = j(xldVar.a, hmdVar, j2aVar.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(xld xldVar) {
        hmd hmdVar = xldVar.v;
        if (xldVar.L) {
            if (xldVar.D >= 2) {
                return;
            }
            xldVar.L = false;
            hmdVar.n();
        }
        hmdVar.a();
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
        for (xld xldVar : a.values()) {
            if (xldVar.v != null && xldVar.z == 0 && !g.contains(xldVar)) {
                arrayList.add(xldVar);
            }
        }
        Collections.sort(arrayList, new lfa((byte) 27));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            hmd hmdVar = ((xld) arrayList.get(i2)).v;
            if (i2 >= 4) {
                hmdVar.n();
            }
            if (i2 >= 12 && hmdVar.e == null) {
                hmdVar.f = null;
            }
        }
    }

    public static void F() {
        hmd hmdVar;
        StringBuilder sb;
        long j2;
        HashMap hashMap = new HashMap();
        for (xld xldVar : a.values()) {
            long j3 = xldVar.l;
            boolean z = xldVar.o;
            if (j3 != 0 || z) {
                if (!xldVar.k && xldVar.z != 0 && !j && (hmdVar = xldVar.v) != null && hmdVar.e != null && hmdVar.z) {
                    int i2 = xldVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j2 = xldVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j2 = xldVar.l;
                    }
                    sb.append(j2);
                    hashMap.put(sb.toString(), xldVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                zld zldVar = (zld) entry.getValue();
                cm.r(zldVar.g);
                if (zldVar.f != 0) {
                    ConnectionsManager.getInstance(zldVar.a).cancelRequest(zldVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                xld xldVar2 = (xld) entry2.getValue();
                zld zldVar2 = new zld(xldVar2.l, xldVar2.b, xldVar2.o ? xldVar2.n : 0L);
                zldVar2.d = xldVar2.s;
                hashMap2.put((String) entry2.getKey(), zldVar2);
                cm.g3(zldVar2.g, zldVar2.e * 1000);
            }
        }
    }

    public static boolean G(xld xldVar) {
        return xldVar.i && !xldVar.k && ep7.s1(xldVar.b).q4.x0.f;
    }

    public static void a(xld xldVar, String str, String str2) {
        if (TextUtils.equals(xldVar.q, str) && TextUtils.equals(xldVar.r, str2)) {
            return;
        }
        xldVar.q = str;
        xldVar.r = str2;
        TLRPC.TL_messageMediaWidget tL_messageMediaWidget = xldVar.t;
        if (tL_messageMediaWidget != null) {
            tL_messageMediaWidget.chat_data = str;
            tL_messageMediaWidget.public_data = str2;
            tL_messageMediaWidget.public_data_hash = xldVar.s;
        }
        hmd hmdVar = xldVar.v;
        if (hmdVar != null) {
            hmdVar.i(f(str, str2));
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
            cm.f3((Runnable) obj);
        }
    }

    public static int c(String str, hmd hmdVar, int i2) {
        int i3;
        xld xldVar = m(str) ? (xld) a.get(str) : null;
        int i4 = 0;
        if (xldVar == null) {
            return 0;
        }
        if (xldVar.f > 0) {
            return cm.M(Math.max(50, Math.min(600, r1)));
        }
        int i5 = (hmdVar == null || Math.abs(hmdVar.j - i2) > 1) ? 0 : hmdVar.h;
        if (i5 > 0) {
            return Math.min(cm.M(600.0f), Math.max(cm.M(50.0f), i5));
        }
        yld yldVar = (yld) b.get(xldVar.a());
        if (yldVar != null) {
            int e2 = e(i2);
            synchronized (yldVar) {
                ArrayList arrayList = yldVar.a;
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
            i4 = v18.p2;
        }
        return cm.M(Math.max(50, Math.min(600, i4)));
    }

    public static String d(xld xldVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = xldVar.h;
            boolean z2 = xldVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", xldVar.j);
            jSONObject.put("preview", xldVar.k);
            jSONObject.put("wallet", G(xldVar));
            Object obj = xldVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (xldVar.o) {
                jSONObject.put("surface", "profile");
            }
            TLRPC.User f2 = z2 ? ztc.h(xldVar.b).f() : null;
            if (f2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", f2.id);
                if (!TextUtils.isEmpty(f2.first_name)) {
                    jSONObject2.put("firstName", f2.first_name);
                }
                if (!TextUtils.isEmpty(f2.last_name)) {
                    jSONObject2.put("lastName", f2.last_name);
                }
                String p = muc.p(f2);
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
        return Math.round(i2 / cm.p);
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

    public static xld g(hmd hmdVar) {
        if (hmdVar == null) {
            return null;
        }
        return (xld) a.get(hmdVar.a);
    }

    public static hmd h(String str) {
        String str2;
        xld xldVar = m(str) ? (xld) a.get(str) : null;
        if (xldVar == null || z.a()) {
            return null;
        }
        synchronized (xldVar) {
            hmd hmdVar = xldVar.v;
            if (hmdVar == null) {
                String str3 = xldVar.u;
                if (str3 == null) {
                    str3 = l(xldVar.g);
                    xldVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                hmd hmdVar2 = new hmd(a.b, xldVar.a, xldVar.u);
                try {
                    str2 = on6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                hmdVar2.s = str2;
                hmdVar2.t = null;
                int i2 = xldVar.b;
                long j2 = xldVar.n;
                hmdVar2.A = j2 != 0 ? j2 ^ ((i2 + 1) << 56) : 0L;
                String d2 = d(xldVar);
                if (d2 != null) {
                    hmdVar2.v = d2;
                }
                hmdVar2.i(f(xldVar.q, xldVar.r));
                hmdVar2.d = m;
                xldVar.v = hmdVar2;
                hmdVar = hmdVar2;
            }
            return hmdVar;
        }
    }

    public static void i() {
        cm.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (xld xldVar : hashMap.values()) {
            JSONObject jSONObject = (JSONObject) c.get(xldVar.a());
            JSONObject optJSONObject = jSONObject != null ? jSONObject.optJSONObject("local") : null;
            String jSONObject2 = (optJSONObject == null || optJSONObject.length() == 0) ? "" : optJSONObject.toString();
            sr7 a0 = sr7.a0(xldVar.b);
            a0.a.b(new zj7((Object) a0, (Object) jSONObject2, xldVar.c, xldVar.d, (byte) 10));
        }
        hashMap.clear();
    }

    public static String j(String str, hmd hmdVar, int i2) {
        int[] iArr = null;
        xld xldVar = m(str) ? (xld) a.get(str) : null;
        if (xldVar == null) {
            return "none";
        }
        if (xldVar.f > 0) {
            return "anchor " + xldVar.f;
        }
        if (hmdVar != null && Math.abs(hmdVar.j - i2) <= 1 && hmdVar.h > 0) {
            return "frame";
        }
        yld yldVar = (yld) b.get(xldVar.a());
        if (yldVar != null) {
            int e2 = e(i2);
            synchronized (yldVar) {
                ArrayList arrayList = yldVar.a;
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

    public static yld k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        yld yldVar = (yld) concurrentHashMap.get(str);
        if (yldVar != null) {
            return yldVar;
        }
        yld yldVar2 = new yld();
        yld yldVar3 = (yld) concurrentHashMap.putIfAbsent(str, yldVar2);
        return yldVar3 == null ? yldVar2 : yldVar3;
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
                    if (g31.a) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("widget payload: ");
                        sb.append(z ? "gzip" : "zlib");
                        sb.append(", ");
                        sb.append(bArr.length);
                        sb.append(" -> ");
                        sb.append(byteArrayOutputStream.size());
                        sb.append(" bytes");
                        pj4.b(sb.toString());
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
            pj4.g(e2, true);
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
            xld xldVar = null;
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                xld xldVar2 = (xld) arrayList2.get(size);
                if (xldVar2.B) {
                    long j3 = 9223372036854775806L;
                    for (xld xldVar3 : a.values()) {
                        if (xldVar3.z != 0 && xldVar3.b == xldVar2.b && xldVar3.c == xldVar2.c) {
                            j3 = Math.min(j3, Math.abs(xldVar3.d - xldVar2.d));
                        }
                    }
                    if (j3 < j2) {
                        xldVar = xldVar2;
                        j2 = j3;
                    }
                }
            }
            if (xldVar == null) {
                return;
            }
            arrayList2.remove(xldVar);
            hmd hmdVar = xldVar.v;
            if (hmdVar != null && !xldVar.L && xldVar.z <= 0) {
                String j4 = j(xldVar.a, hmdVar, xldVar.M);
                if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                    hmdVar.m(xldVar.M);
                    if (hmdVar.r == null) {
                        hmdVar.k(smd.a(null, xldVar.N));
                    }
                    if (!hmdVar.n) {
                        arrayList.add(xldVar);
                        B(xldVar);
                        cm.g3(xldVar.O, 4000L);
                    }
                }
            }
        }
    }

    public static j2a p(ArrayList arrayList) {
        int size = arrayList.size();
        j2a j2aVar = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            j2a j2aVar2 = (j2a) obj;
            if (j2aVar == null || j2aVar2.i0 > j2aVar.i0) {
                j2aVar = j2aVar2;
            }
        }
        return j2aVar;
    }

    public static void q(boolean z) {
        if (j == z) {
            return;
        }
        j = z;
        Iterator it = a.values().iterator();
        while (it.hasNext()) {
            hmd hmdVar = ((xld) it.next()).v;
            if (hmdVar != null && hmdVar.o != z) {
                hmdVar.o = z;
                z zVar = hmdVar.e;
                if (zVar != null) {
                    zVar.g(hmdVar.m && !z);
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

    public static void r(hmd hmdVar) {
        xld g2 = g(hmdVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(xld xldVar) {
        cm.r(xldVar.O);
        if (g.remove(xldVar)) {
            E();
            o();
        }
    }

    public static void t(int i2, String str, long j2) {
        for (xld xldVar : a.values()) {
            if (xldVar.o && xldVar.b == i2 && xldVar.n == j2) {
                a(xldVar, D(str), xldVar.r);
            }
        }
    }

    public static void u(hmd hmdVar) {
        xld g2 = g(hmdVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z = j;
        if (hmdVar.o != z) {
            hmdVar.o = z;
            z zVar = hmdVar.e;
            if (zVar != null) {
                zVar.g(hmdVar.m && !z);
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
        cm.f3(new cy0(i2, (byte) 17));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder m2 = le9.m(i2, "tg-widget:preview/", "/");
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
            xld xldVar = new xld(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            xldVar.B = true;
            concurrentHashMap.putIfAbsent(sb, xldVar);
        }
        return sb;
    }

    public static void x(xld xldVar, hmd hmdVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        lm7 lm7Var = new lm7((Object) zArr, (Object) ConnectionsManager.getInstance(xldVar.b), (Object) iArr, (Object) hmdVar, j2, (byte) 24);
        z(xldVar, widgetQueryType, bArr, iArr, new hr3(zArr, lm7Var, hmdVar, j2));
        cm.g3(lm7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static void z(xld xldVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, hr3 hr3Var) {
        byte b2 = 0;
        boolean z = (widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet;
        int i2 = xldVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            cm.f3(new uld(hr3Var, tL_error, b2));
            return;
        }
        if (xldVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = ep7.s1(i2).o1(xldVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new tc(b2), new bhb(hr3Var, (byte) 18));
            return;
        }
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer_layer233 = z2 ? new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233() : new TLRPC.TL_messages_getBotWidgetQueryAnswer();
        tL_messages_getBotWidgetQueryAnswer_layer233.peer = ep7.s1(i2).j1(xldVar.c);
        tL_messages_getBotWidgetQueryAnswer_layer233.msg_id = xldVar.d;
        tL_messages_getBotWidgetQueryAnswer_layer233.query_type = widgetQueryType;
        tL_messages_getBotWidgetQueryAnswer_layer233.data = bArr;
        iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer_layer233, new tc(b2), new nf5(z2, xldVar, widgetQueryType, bArr, iArr, hr3Var));
    }
}
