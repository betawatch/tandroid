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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public abstract class t8d {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final wua e = new wua(25);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final fcf m = new fcf(29);

    public static boolean A() {
        for (q8d q8dVar : a.values()) {
            z8d z8dVar = q8dVar.v;
            ct9 ct9Var = q8dVar.y;
            if (q8dVar.z != 0 && z8dVar != null && ct9Var != null && !q8dVar.L && !z8dVar.e()) {
                String j2 = j(q8dVar.a, z8dVar, ct9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(q8d q8dVar) {
        z8d z8dVar = q8dVar.v;
        if (q8dVar.L) {
            if (q8dVar.D >= 2) {
                return;
            }
            q8dVar.L = false;
            z8dVar.n();
        }
        z8dVar.a();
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
        for (q8d q8dVar : a.values()) {
            if (q8dVar.v != null && q8dVar.z == 0 && !g.contains(q8dVar)) {
                arrayList.add(q8dVar);
            }
        }
        Collections.sort(arrayList, new kua((byte) 18));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            z8d z8dVar = ((q8d) arrayList.get(i2)).v;
            if (i2 >= 4) {
                z8dVar.n();
            }
            if (i2 >= 12 && z8dVar.e == null) {
                z8dVar.f = null;
            }
        }
    }

    public static void F() {
        z8d z8dVar;
        StringBuilder sb;
        long j2;
        HashMap hashMap = new HashMap();
        for (q8d q8dVar : a.values()) {
            long j3 = q8dVar.l;
            boolean z = q8dVar.o;
            if (j3 != 0 || z) {
                if (!q8dVar.k && q8dVar.z != 0 && !j && (z8dVar = q8dVar.v) != null && z8dVar.e != null && z8dVar.z) {
                    int i2 = q8dVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j2 = q8dVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j2 = q8dVar.l;
                    }
                    sb.append(j2);
                    hashMap.put(sb.toString(), q8dVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                s8d s8dVar = (s8d) entry.getValue();
                pl.r(s8dVar.g);
                if (s8dVar.f != 0) {
                    ConnectionsManager.getInstance(s8dVar.a).cancelRequest(s8dVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                q8d q8dVar2 = (q8d) entry2.getValue();
                s8d s8dVar2 = new s8d(q8dVar2.l, q8dVar2.b, q8dVar2.o ? q8dVar2.n : 0L);
                s8dVar2.d = q8dVar2.s;
                hashMap2.put((String) entry2.getKey(), s8dVar2);
                pl.f3(s8dVar2.g, s8dVar2.e * 1000);
            }
        }
    }

    public static boolean G(q8d q8dVar) {
        return q8dVar.i && !q8dVar.k && kh7.s1(q8dVar.b).n4.x0.f;
    }

    public static void a(q8d q8dVar, String str, String str2) {
        if (TextUtils.equals(q8dVar.q, str) && TextUtils.equals(q8dVar.r, str2)) {
            return;
        }
        q8dVar.q = str;
        q8dVar.r = str2;
        TLRPC.TL_messageMediaWidget tL_messageMediaWidget = q8dVar.t;
        if (tL_messageMediaWidget != null) {
            tL_messageMediaWidget.chat_data = str;
            tL_messageMediaWidget.public_data = str2;
            tL_messageMediaWidget.public_data_hash = q8dVar.s;
        }
        z8d z8dVar = q8dVar.v;
        if (z8dVar != null) {
            z8dVar.i(f(str, str2));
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
            pl.e3((Runnable) obj);
        }
    }

    public static int c(String str, z8d z8dVar, int i2) {
        int i3;
        q8d q8dVar = m(str) ? (q8d) a.get(str) : null;
        int i4 = 0;
        if (q8dVar == null) {
            return 0;
        }
        if (q8dVar.f > 0) {
            return pl.M(Math.max(50, Math.min(600, r1)));
        }
        int i5 = (z8dVar == null || Math.abs(z8dVar.j - i2) > 1) ? 0 : z8dVar.h;
        if (i5 > 0) {
            return Math.min(pl.M(600.0f), Math.max(pl.M(50.0f), i5));
        }
        r8d r8dVar = (r8d) b.get(q8dVar.a());
        if (r8dVar != null) {
            int e2 = e(i2);
            synchronized (r8dVar) {
                ArrayList arrayList = r8dVar.a;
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
            i4 = rt7.p2;
        }
        return pl.M(Math.max(50, Math.min(600, i4)));
    }

    public static String d(q8d q8dVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = q8dVar.h;
            boolean z2 = q8dVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", q8dVar.j);
            jSONObject.put("preview", q8dVar.k);
            jSONObject.put("wallet", G(q8dVar));
            Object obj = q8dVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (q8dVar.o) {
                jSONObject.put("surface", "profile");
            }
            TLRPC.User f2 = z2 ? nic.h(q8dVar.b).f() : null;
            if (f2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", f2.id);
                if (!TextUtils.isEmpty(f2.first_name)) {
                    jSONObject2.put("firstName", f2.first_name);
                }
                if (!TextUtils.isEmpty(f2.last_name)) {
                    jSONObject2.put("lastName", f2.last_name);
                }
                String p = bjc.p(f2);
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
        return Math.round(i2 / pl.p);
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

    public static q8d g(z8d z8dVar) {
        if (z8dVar == null) {
            return null;
        }
        return (q8d) a.get(z8dVar.a);
    }

    public static z8d h(String str) {
        String str2;
        q8d q8dVar = m(str) ? (q8d) a.get(str) : null;
        if (q8dVar == null || z.a()) {
            return null;
        }
        synchronized (q8dVar) {
            z8d z8dVar = q8dVar.v;
            if (z8dVar == null) {
                String str3 = q8dVar.u;
                if (str3 == null) {
                    str3 = l(q8dVar.g);
                    q8dVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                z8d z8dVar2 = new z8d(a.b, q8dVar.a, q8dVar.u);
                try {
                    str2 = ag6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                z8dVar2.s = str2;
                z8dVar2.t = null;
                int i2 = q8dVar.b;
                long j2 = q8dVar.n;
                z8dVar2.A = j2 != 0 ? j2 ^ ((i2 + 1) << 56) : 0L;
                String d2 = d(q8dVar);
                if (d2 != null) {
                    z8dVar2.v = d2;
                }
                z8dVar2.i(f(q8dVar.q, q8dVar.r));
                z8dVar2.d = m;
                q8dVar.v = z8dVar2;
                z8dVar = z8dVar2;
            }
            return z8dVar;
        }
    }

    public static void i() {
        pl.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (q8d q8dVar : hashMap.values()) {
            JSONObject jSONObject = (JSONObject) c.get(q8dVar.a());
            JSONObject optJSONObject = jSONObject != null ? jSONObject.optJSONObject("local") : null;
            String jSONObject2 = (optJSONObject == null || optJSONObject.length() == 0) ? "" : optJSONObject.toString();
            ak7 a0 = ak7.a0(q8dVar.b);
            a0.a.b(new fc7((Object) a0, (Object) jSONObject2, q8dVar.c, q8dVar.d, (byte) 14));
        }
        hashMap.clear();
    }

    public static String j(String str, z8d z8dVar, int i2) {
        int[] iArr = null;
        q8d q8dVar = m(str) ? (q8d) a.get(str) : null;
        if (q8dVar == null) {
            return "none";
        }
        if (q8dVar.f > 0) {
            return "anchor " + q8dVar.f;
        }
        if (z8dVar != null && Math.abs(z8dVar.j - i2) <= 1 && z8dVar.h > 0) {
            return "frame";
        }
        r8d r8dVar = (r8d) b.get(q8dVar.a());
        if (r8dVar != null) {
            int e2 = e(i2);
            synchronized (r8dVar) {
                ArrayList arrayList = r8dVar.a;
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

    public static r8d k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        r8d r8dVar = (r8d) concurrentHashMap.get(str);
        if (r8dVar != null) {
            return r8dVar;
        }
        r8d r8dVar2 = new r8d();
        r8d r8dVar3 = (r8d) concurrentHashMap.putIfAbsent(str, r8dVar2);
        return r8dVar3 == null ? r8dVar2 : r8dVar3;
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
                    if (e21.a) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("widget payload: ");
                        sb.append(z ? "gzip" : "zlib");
                        sb.append(", ");
                        sb.append(bArr.length);
                        sb.append(" -> ");
                        sb.append(byteArrayOutputStream.size());
                        sb.append(" bytes");
                        ef4.b(sb.toString());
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
            ef4.g(e2, true);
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
            q8d q8dVar = null;
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                q8d q8dVar2 = (q8d) arrayList2.get(size);
                if (q8dVar2.B) {
                    long j3 = 9223372036854775806L;
                    for (q8d q8dVar3 : a.values()) {
                        if (q8dVar3.z != 0 && q8dVar3.b == q8dVar2.b && q8dVar3.c == q8dVar2.c) {
                            j3 = Math.min(j3, Math.abs(q8dVar3.d - q8dVar2.d));
                        }
                    }
                    if (j3 < j2) {
                        q8dVar = q8dVar2;
                        j2 = j3;
                    }
                }
            }
            if (q8dVar == null) {
                return;
            }
            arrayList2.remove(q8dVar);
            z8d z8dVar = q8dVar.v;
            if (z8dVar != null && !q8dVar.L && q8dVar.z <= 0) {
                String j4 = j(q8dVar.a, z8dVar, q8dVar.M);
                if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                    z8dVar.m(q8dVar.M);
                    if (z8dVar.r == null) {
                        z8dVar.k(k9d.a(null, q8dVar.N));
                    }
                    if (!z8dVar.n) {
                        arrayList.add(q8dVar);
                        B(q8dVar);
                        pl.f3(q8dVar.O, 4000L);
                    }
                }
            }
        }
    }

    public static ct9 p(ArrayList arrayList) {
        int size = arrayList.size();
        ct9 ct9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ct9 ct9Var2 = (ct9) obj;
            if (ct9Var == null || ct9Var2.f0 > ct9Var.f0) {
                ct9Var = ct9Var2;
            }
        }
        return ct9Var;
    }

    public static void q(boolean z) {
        if (j == z) {
            return;
        }
        j = z;
        Iterator it = a.values().iterator();
        while (it.hasNext()) {
            z8d z8dVar = ((q8d) it.next()).v;
            if (z8dVar != null && z8dVar.o != z) {
                z8dVar.o = z;
                z zVar = z8dVar.e;
                if (zVar != null) {
                    zVar.g(z8dVar.m && !z);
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

    public static void r(z8d z8dVar) {
        q8d g2 = g(z8dVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(q8d q8dVar) {
        pl.r(q8dVar.O);
        if (g.remove(q8dVar)) {
            E();
            o();
        }
    }

    public static void t(int i2, String str, long j2) {
        for (q8d q8dVar : a.values()) {
            if (q8dVar.o && q8dVar.b == i2 && q8dVar.n == j2) {
                a(q8dVar, D(str), q8dVar.r);
            }
        }
    }

    public static void u(z8d z8dVar) {
        q8d g2 = g(z8dVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z = j;
        if (z8dVar.o != z) {
            z8dVar.o = z;
            z zVar = z8dVar.e;
            if (zVar != null) {
                zVar.g(z8dVar.m && !z);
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
        pl.e3(new ex0(i2, (byte) 16));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder l2 = io9.l(i2, "tg-widget:preview/", "/");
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
            q8d q8dVar = new q8d(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            q8dVar.B = true;
            concurrentHashMap.putIfAbsent(sb, q8dVar);
        }
        return sb;
    }

    public static void x(q8d q8dVar, z8d z8dVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        me7 me7Var = new me7((Object) zArr, (Object) ConnectionsManager.getInstance(q8dVar.b), (Object) iArr, (Object) z8dVar, j2, (byte) 24);
        z(q8dVar, widgetQueryType, bArr, iArr, new xn3(zArr, me7Var, z8dVar, j2));
        pl.f3(me7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static void z(q8d q8dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, xn3 xn3Var) {
        byte b2 = 0;
        boolean z = (widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet;
        int i2 = q8dVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            pl.e3(new ixc(xn3Var, tL_error, (byte) 28));
            return;
        }
        if (q8dVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = kh7.s1(i2).o1(q8dVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new qc(b2), new o6b(xn3Var, (byte) 16));
            return;
        }
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer_layer233 = z2 ? new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233() : new TLRPC.TL_messages_getBotWidgetQueryAnswer();
        tL_messages_getBotWidgetQueryAnswer_layer233.peer = kh7.s1(i2).j1(q8dVar.c);
        tL_messages_getBotWidgetQueryAnswer_layer233.msg_id = q8dVar.d;
        tL_messages_getBotWidgetQueryAnswer_layer233.query_type = widgetQueryType;
        tL_messages_getBotWidgetQueryAnswer_layer233.data = bArr;
        iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer_layer233, new qc(b2), new s85(z2, q8dVar, widgetQueryType, bArr, iArr, xn3Var));
    }
}
