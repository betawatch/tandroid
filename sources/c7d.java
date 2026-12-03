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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public abstract class c7d {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final hya e = new hya((byte) 23);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final boolean[] k = new boolean[4];
    public static final HashMap l = new HashMap();
    public static final qaf m = new qaf(29);

    public static boolean A() {
        for (z6d z6dVar : a.values()) {
            j7d j7dVar = z6dVar.v;
            xr9 xr9Var = z6dVar.y;
            if (z6dVar.z != 0 && j7dVar != null && xr9Var != null && !z6dVar.L && !j7dVar.e()) {
                String j2 = j(z6dVar.a, j7dVar, xr9Var.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void B(z6d z6dVar) {
        j7d j7dVar = z6dVar.v;
        if (z6dVar.L) {
            if (z6dVar.D >= 2) {
                return;
            }
            z6dVar.L = false;
            j7dVar.n();
        }
        j7dVar.a();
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
        for (z6d z6dVar : a.values()) {
            if (z6dVar.v != null && z6dVar.z == 0 && !g.contains(z6dVar)) {
                arrayList.add(z6dVar);
            }
        }
        Collections.sort(arrayList, new ysa((byte) 18));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            j7d j7dVar = ((z6d) arrayList.get(i2)).v;
            if (i2 >= 4) {
                j7dVar.n();
            }
            if (i2 >= 12 && j7dVar.e == null) {
                j7dVar.f = null;
            }
        }
    }

    public static void F() {
        j7d j7dVar;
        StringBuilder sb;
        long j2;
        HashMap hashMap = new HashMap();
        for (z6d z6dVar : a.values()) {
            long j3 = z6dVar.l;
            boolean z = z6dVar.o;
            if (j3 != 0 || z) {
                if (!z6dVar.k && z6dVar.z != 0 && !j && (j7dVar = z6dVar.v) != null && j7dVar.e != null && j7dVar.z) {
                    int i2 = z6dVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j2 = z6dVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j2 = z6dVar.l;
                    }
                    sb.append(j2);
                    hashMap.put(sb.toString(), z6dVar);
                }
            }
        }
        HashMap hashMap2 = l;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                b7d b7dVar = (b7d) entry.getValue();
                pl.r(b7dVar.g);
                if (b7dVar.f != 0) {
                    ConnectionsManager.getInstance(b7dVar.a).cancelRequest(b7dVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                z6d z6dVar2 = (z6d) entry2.getValue();
                b7d b7dVar2 = new b7d(z6dVar2.l, z6dVar2.b, z6dVar2.o ? z6dVar2.n : 0L);
                b7dVar2.d = z6dVar2.s;
                hashMap2.put((String) entry2.getKey(), b7dVar2);
                pl.f3(b7dVar2.g, b7dVar2.e * 1000);
            }
        }
    }

    public static boolean G(z6d z6dVar) {
        return z6dVar.i && !z6dVar.k && ah7.s1(z6dVar.b).n4.w0.f;
    }

    public static void a(z6d z6dVar, String str, String str2) {
        if (TextUtils.equals(z6dVar.q, str) && TextUtils.equals(z6dVar.r, str2)) {
            return;
        }
        z6dVar.q = str;
        z6dVar.r = str2;
        TLRPC.TL_messageMediaWidget tL_messageMediaWidget = z6dVar.t;
        if (tL_messageMediaWidget != null) {
            tL_messageMediaWidget.chat_data = str;
            tL_messageMediaWidget.public_data = str2;
            tL_messageMediaWidget.public_data_hash = z6dVar.s;
        }
        j7d j7dVar = z6dVar.v;
        if (j7dVar != null) {
            j7dVar.i(f(str, str2));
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

    public static int c(String str, j7d j7dVar, int i2) {
        int i3;
        z6d z6dVar = m(str) ? (z6d) a.get(str) : null;
        int i4 = 0;
        if (z6dVar == null) {
            return 0;
        }
        if (z6dVar.f > 0) {
            return pl.M(Math.max(50, Math.min(600, r1)));
        }
        int i5 = (j7dVar == null || Math.abs(j7dVar.j - i2) > 1) ? 0 : j7dVar.h;
        if (i5 > 0) {
            return Math.min(pl.M(600.0f), Math.max(pl.M(50.0f), i5));
        }
        a7d a7dVar = (a7d) b.get(z6dVar.a());
        if (a7dVar != null) {
            int e2 = e(i2);
            synchronized (a7dVar) {
                ArrayList arrayList = a7dVar.a;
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
            i4 = es7.p2;
        }
        return pl.M(Math.max(50, Math.min(600, i4)));
    }

    public static String d(z6d z6dVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = z6dVar.h;
            boolean z2 = z6dVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", z6dVar.j);
            jSONObject.put("preview", z6dVar.k);
            jSONObject.put("wallet", G(z6dVar));
            Object obj = z6dVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (z6dVar.o) {
                jSONObject.put("surface", "profile");
            }
            TLRPC.User f2 = z2 ? ygc.h(z6dVar.b).f() : null;
            if (f2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", f2.id);
                if (!TextUtils.isEmpty(f2.first_name)) {
                    jSONObject2.put("firstName", f2.first_name);
                }
                if (!TextUtils.isEmpty(f2.last_name)) {
                    jSONObject2.put("lastName", f2.last_name);
                }
                String p = mhc.p(f2);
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

    public static z6d g(j7d j7dVar) {
        if (j7dVar == null) {
            return null;
        }
        return (z6d) a.get(j7dVar.a);
    }

    public static j7d h(String str) {
        String str2;
        z6d z6dVar = m(str) ? (z6d) a.get(str) : null;
        if (z6dVar == null || z.a()) {
            return null;
        }
        synchronized (z6dVar) {
            j7d j7dVar = z6dVar.v;
            if (j7dVar == null) {
                String str3 = z6dVar.u;
                if (str3 == null) {
                    str3 = l(z6dVar.g);
                    z6dVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                j7d j7dVar2 = new j7d(a.b, z6dVar.a, z6dVar.u);
                try {
                    str2 = qf6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                j7dVar2.s = str2;
                j7dVar2.t = null;
                int i2 = z6dVar.b;
                long j2 = z6dVar.n;
                j7dVar2.A = j2 != 0 ? j2 ^ ((i2 + 1) << 56) : 0L;
                String d2 = d(z6dVar);
                if (d2 != null) {
                    j7dVar2.v = d2;
                }
                j7dVar2.i(f(z6dVar.q, z6dVar.r));
                j7dVar2.d = m;
                z6dVar.v = j7dVar2;
                j7dVar = j7dVar2;
            }
            return j7dVar;
        }
    }

    public static void i() {
        pl.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (z6d z6dVar : hashMap.values()) {
            JSONObject jSONObject = (JSONObject) c.get(z6dVar.a());
            JSONObject optJSONObject = jSONObject != null ? jSONObject.optJSONObject("local") : null;
            String jSONObject2 = (optJSONObject == null || optJSONObject.length() == 0) ? "" : optJSONObject.toString();
            pj7 a0 = pj7.a0(z6dVar.b);
            a0.a.b(new ub7((Object) a0, (Object) jSONObject2, z6dVar.c, z6dVar.d, (byte) 14));
        }
        hashMap.clear();
    }

    public static String j(String str, j7d j7dVar, int i2) {
        int[] iArr = null;
        z6d z6dVar = m(str) ? (z6d) a.get(str) : null;
        if (z6dVar == null) {
            return "none";
        }
        if (z6dVar.f > 0) {
            return "anchor " + z6dVar.f;
        }
        if (j7dVar != null && Math.abs(j7dVar.j - i2) <= 1 && j7dVar.h > 0) {
            return "frame";
        }
        a7d a7dVar = (a7d) b.get(z6dVar.a());
        if (a7dVar != null) {
            int e2 = e(i2);
            synchronized (a7dVar) {
                ArrayList arrayList = a7dVar.a;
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

    public static a7d k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        a7d a7dVar = (a7d) concurrentHashMap.get(str);
        if (a7dVar != null) {
            return a7dVar;
        }
        a7d a7dVar2 = new a7d();
        a7d a7dVar3 = (a7d) concurrentHashMap.putIfAbsent(str, a7dVar2);
        return a7dVar3 == null ? a7dVar2 : a7dVar3;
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
                        ve4.b(sb.toString());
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
            ve4.g(e2, true);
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
            z6d z6dVar = null;
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                z6d z6dVar2 = (z6d) arrayList2.get(size);
                if (z6dVar2.B) {
                    long j3 = 9223372036854775806L;
                    for (z6d z6dVar3 : a.values()) {
                        if (z6dVar3.z != 0 && z6dVar3.b == z6dVar2.b && z6dVar3.c == z6dVar2.c) {
                            j3 = Math.min(j3, Math.abs(z6dVar3.d - z6dVar2.d));
                        }
                    }
                    if (j3 < j2) {
                        z6dVar = z6dVar2;
                        j2 = j3;
                    }
                }
            }
            if (z6dVar == null) {
                return;
            }
            arrayList2.remove(z6dVar);
            j7d j7dVar = z6dVar.v;
            if (j7dVar != null && !z6dVar.L && z6dVar.z <= 0) {
                String j4 = j(z6dVar.a, j7dVar, z6dVar.M);
                if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                    j7dVar.m(z6dVar.M);
                    if (j7dVar.r == null) {
                        j7dVar.k(u7d.a(null, z6dVar.N));
                    }
                    if (!j7dVar.n) {
                        arrayList.add(z6dVar);
                        B(z6dVar);
                        pl.f3(z6dVar.O, 4000L);
                    }
                }
            }
        }
    }

    public static xr9 p(ArrayList arrayList) {
        int size = arrayList.size();
        xr9 xr9Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            xr9 xr9Var2 = (xr9) obj;
            if (xr9Var == null || xr9Var2.f0 > xr9Var.f0) {
                xr9Var = xr9Var2;
            }
        }
        return xr9Var;
    }

    public static void q(boolean z) {
        if (j == z) {
            return;
        }
        j = z;
        Iterator it = a.values().iterator();
        while (it.hasNext()) {
            j7d j7dVar = ((z6d) it.next()).v;
            if (j7dVar != null && j7dVar.o != z) {
                j7dVar.o = z;
                z zVar = j7dVar.e;
                if (zVar != null) {
                    zVar.g(j7dVar.m && !z);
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

    public static void r(j7d j7dVar) {
        z6d g2 = g(j7dVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        E();
        i();
        F();
    }

    public static void s(z6d z6dVar) {
        pl.r(z6dVar.O);
        if (g.remove(z6dVar)) {
            E();
            o();
        }
    }

    public static void t(int i2, String str, long j2) {
        for (z6d z6dVar : a.values()) {
            if (z6dVar.o && z6dVar.b == i2 && z6dVar.n == j2) {
                a(z6dVar, D(str), z6dVar.r);
            }
        }
    }

    public static void u(j7d j7dVar) {
        z6d g2 = g(j7dVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z = j;
        if (j7dVar.o != z) {
            j7dVar.o = z;
            z zVar = j7dVar.e;
            if (zVar != null) {
                zVar.g(j7dVar.m && !z);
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
        pl.e3(new ex0(i2, (byte) 15));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder l2 = ep9.l(i2, "tg-widget:preview/", "/");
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
            z6d z6dVar = new z6d(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            z6dVar.B = true;
            concurrentHashMap.putIfAbsent(sb, z6dVar);
        }
        return sb;
    }

    public static void x(z6d z6dVar, j7d j7dVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        ce7 ce7Var = new ce7((Object) zArr, (Object) ConnectionsManager.getInstance(z6dVar.b), (Object) iArr, (Object) j7dVar, j2, (byte) 24);
        z(z6dVar, widgetQueryType, bArr, iArr, new yn3(zArr, ce7Var, j7dVar, j2));
        pl.f3(ce7Var, 30000L);
    }

    public static void y(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    public static void z(z6d z6dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, yn3 yn3Var) {
        byte b2 = 0;
        boolean z = (widgetQueryType instanceof TLRPC.TL_widgetQueryTypeData) && !((TLRPC.TL_widgetQueryTypeData) widgetQueryType).with_wallet;
        int i2 = z6dVar.b;
        boolean z2 = k[i2];
        if (z2 && !z) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.code = 400;
            tL_error.text = "WIDGET_QUERY_TYPE_UNSUPPORTED";
            pl.e3(new qzc(yn3Var, tL_error, (byte) 17));
            return;
        }
        if (z6dVar.o) {
            TL_bots.getProfileWidgetQueryAnswer getprofilewidgetqueryanswer = new TL_bots.getProfileWidgetQueryAnswer();
            getprofilewidgetqueryanswer.bot = ah7.s1(i2).o1(z6dVar.n);
            getprofilewidgetqueryanswer.query_type = widgetQueryType;
            getprofilewidgetqueryanswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(getprofilewidgetqueryanswer, new qc(b2), new aab(yn3Var, (byte) 15));
            return;
        }
        TLRPC.TL_messages_getBotWidgetQueryAnswer tL_messages_getBotWidgetQueryAnswer_layer233 = z2 ? new TLRPC.TL_messages_getBotWidgetQueryAnswer_layer233() : new TLRPC.TL_messages_getBotWidgetQueryAnswer();
        tL_messages_getBotWidgetQueryAnswer_layer233.peer = ah7.s1(i2).j1(z6dVar.c);
        tL_messages_getBotWidgetQueryAnswer_layer233.msg_id = z6dVar.d;
        tL_messages_getBotWidgetQueryAnswer_layer233.query_type = widgetQueryType;
        tL_messages_getBotWidgetQueryAnswer_layer233.data = bArr;
        iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tL_messages_getBotWidgetQueryAnswer_layer233, new qc(b2), new k85(z2, z6dVar, widgetQueryType, bArr, iArr, yn3Var));
    }
}
