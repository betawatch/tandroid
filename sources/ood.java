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
import org.telegram.tlgen.TLMethod_bots_getProfileWidgetQueryAnswer;
import org.telegram.tlgen.TLMethod_messages_getBotWidgetQueryAnswer;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class ood {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final ccb e = new ccb((byte) 24);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final HashMap k = new HashMap();
    public static final kod l = new kod(0);

    public static void A(lod lodVar) {
        wod wodVar = lodVar.v;
        if (lodVar.L) {
            if (lodVar.D >= 2) {
                return;
            }
            lodVar.L = false;
            wodVar.n();
        }
        wodVar.a();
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
        for (lod lodVar : a.values()) {
            if (lodVar.v != null && lodVar.z == 0 && !g.contains(lodVar)) {
                arrayList.add(lodVar);
            }
        }
        Collections.sort(arrayList, new zfa((byte) 29));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            wod wodVar = ((lod) arrayList.get(i2)).v;
            if (i2 >= 4) {
                wodVar.n();
            }
            if (i2 >= 12 && wodVar.e == null) {
                wodVar.f = null;
            }
        }
    }

    public static void E() {
        wod wodVar;
        StringBuilder sb;
        long j2;
        HashMap hashMap = new HashMap();
        for (lod lodVar : a.values()) {
            long j3 = lodVar.l;
            boolean z = lodVar.o;
            if (j3 != 0 || z) {
                if (!lodVar.k && lodVar.z != 0 && !j && (wodVar = lodVar.v) != null && wodVar.e != null && wodVar.z) {
                    int i2 = lodVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j2 = lodVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j2 = lodVar.l;
                    }
                    sb.append(j2);
                    hashMap.put(sb.toString(), lodVar);
                }
            }
        }
        HashMap hashMap2 = k;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                nod nodVar = (nod) entry.getValue();
                cn.r(nodVar.g);
                if (nodVar.f != 0) {
                    ConnectionsManager.getInstance(nodVar.a).cancelRequest(nodVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                lod lodVar2 = (lod) entry2.getValue();
                nod nodVar2 = new nod(lodVar2.l, lodVar2.b, lodVar2.o ? lodVar2.n : 0L);
                nodVar2.d = lodVar2.s;
                hashMap2.put((String) entry2.getKey(), nodVar2);
                cn.h3(nodVar2.g, nodVar2.e * 1000);
            }
        }
    }

    public static boolean F(lod lodVar) {
        return lodVar.i && !lodVar.k && pq7.v1(lodVar.b).r4.B0.f;
    }

    public static void a(lod lodVar, String str, String str2) {
        if (TextUtils.equals(lodVar.q, str) && TextUtils.equals(lodVar.r, str2)) {
            return;
        }
        lodVar.q = str;
        lodVar.r = str2;
        TLRPC.TL_messageMediaWidget tL_messageMediaWidget = lodVar.t;
        if (tL_messageMediaWidget != null) {
            tL_messageMediaWidget.chat_data = str;
            tL_messageMediaWidget.public_data = str2;
            tL_messageMediaWidget.public_data_hash = lodVar.s;
        }
        wod wodVar = lodVar.v;
        if (wodVar != null) {
            wodVar.i(f(str, str2));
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
            cn.g3((Runnable) obj);
        }
    }

    public static int c(String str, wod wodVar, int i2) {
        int i3;
        lod lodVar = m(str) ? (lod) a.get(str) : null;
        int i4 = 0;
        if (lodVar == null) {
            return 0;
        }
        if (lodVar.f > 0) {
            return cn.M(Math.max(50, Math.min(600, r1)));
        }
        int i5 = (wodVar == null || Math.abs(wodVar.j - i2) > 1) ? 0 : wodVar.h;
        if (i5 > 0) {
            return Math.min(cn.M(600.0f), Math.max(cn.M(50.0f), i5));
        }
        mod modVar = (mod) b.get(lodVar.a());
        if (modVar != null) {
            int e2 = e(i2);
            synchronized (modVar) {
                ArrayList arrayList = modVar.a;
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
            i4 = j38.p2;
        }
        return cn.M(Math.max(50, Math.min(600, i4)));
    }

    public static String d(lod lodVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = lodVar.h;
            boolean z2 = lodVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", lodVar.j);
            jSONObject.put("preview", lodVar.k);
            jSONObject.put("wallet", F(lodVar));
            Object obj = lodVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (lodVar.o) {
                jSONObject.put("surface", "profile");
            }
            TLRPC.User f2 = z2 ? hwc.h(lodVar.b).f() : null;
            if (f2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", f2.id);
                if (!TextUtils.isEmpty(f2.first_name)) {
                    jSONObject2.put("firstName", f2.first_name);
                }
                if (!TextUtils.isEmpty(f2.last_name)) {
                    jSONObject2.put("lastName", f2.last_name);
                }
                String p = uwc.p(f2);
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
        return Math.round(i2 / cn.p);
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

    public static lod g(wod wodVar) {
        if (wodVar == null) {
            return null;
        }
        return (lod) a.get(wodVar.a);
    }

    public static wod h(String str) {
        String str2;
        lod lodVar = m(str) ? (lod) a.get(str) : null;
        if (lodVar == null || z.a()) {
            return null;
        }
        synchronized (lodVar) {
            wod wodVar = lodVar.v;
            if (wodVar == null) {
                String str3 = lodVar.u;
                if (str3 == null) {
                    str3 = l(lodVar.g);
                    lodVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                wod wodVar2 = new wod(a.b, lodVar.a, lodVar.u);
                try {
                    str2 = xo6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                wodVar2.s = str2;
                wodVar2.t = null;
                int i2 = lodVar.b;
                long j2 = lodVar.n;
                wodVar2.A = j2 != 0 ? j2 ^ ((i2 + 1) << 56) : 0L;
                String d2 = d(lodVar);
                if (d2 != null) {
                    wodVar2.v = d2;
                }
                wodVar2.i(f(lodVar.q, lodVar.r));
                wodVar2.d = l;
                lodVar.v = wodVar2;
                wodVar = wodVar2;
            }
            return wodVar;
        }
    }

    public static void i() {
        cn.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (lod lodVar : hashMap.values()) {
            JSONObject jSONObject = (JSONObject) c.get(lodVar.a());
            JSONObject optJSONObject = jSONObject != null ? jSONObject.optJSONObject("local") : null;
            String jSONObject2 = (optJSONObject == null || optJSONObject.length() == 0) ? "" : optJSONObject.toString();
            et7 a0 = et7.a0(lodVar.b);
            a0.a.b(new ll7((Object) a0, (Object) jSONObject2, lodVar.c, lodVar.d, (byte) 10));
        }
        hashMap.clear();
    }

    public static String j(String str, wod wodVar, int i2) {
        int[] iArr = null;
        lod lodVar = m(str) ? (lod) a.get(str) : null;
        if (lodVar == null) {
            return "none";
        }
        if (lodVar.f > 0) {
            return "anchor " + lodVar.f;
        }
        if (wodVar != null && Math.abs(wodVar.j - i2) <= 1 && wodVar.h > 0) {
            return "frame";
        }
        mod modVar = (mod) b.get(lodVar.a());
        if (modVar != null) {
            int e2 = e(i2);
            synchronized (modVar) {
                ArrayList arrayList = modVar.a;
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

    public static mod k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        mod modVar = (mod) concurrentHashMap.get(str);
        if (modVar != null) {
            return modVar;
        }
        mod modVar2 = new mod();
        mod modVar3 = (mod) concurrentHashMap.putIfAbsent(str, modVar2);
        return modVar3 == null ? modVar2 : modVar3;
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
                    if (g41.a) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("widget payload: ");
                        sb.append(z ? "gzip" : "zlib");
                        sb.append(", ");
                        sb.append(bArr.length);
                        sb.append(" -> ");
                        sb.append(byteArrayOutputStream.size());
                        sb.append(" bytes");
                        tk4.b(sb.toString());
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
            tk4.g(e2, true);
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
            lod lodVar = null;
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                lod lodVar2 = (lod) arrayList2.get(size);
                if (lodVar2.B) {
                    long j3 = 9223372036854775806L;
                    for (lod lodVar3 : a.values()) {
                        if (lodVar3.z != 0 && lodVar3.b == lodVar2.b && lodVar3.c == lodVar2.c) {
                            j3 = Math.min(j3, Math.abs(lodVar3.d - lodVar2.d));
                        }
                    }
                    if (j3 < j2) {
                        lodVar = lodVar2;
                        j2 = j3;
                    }
                }
            }
            if (lodVar == null) {
                return;
            }
            arrayList2.remove(lodVar);
            wod wodVar = lodVar.v;
            if (wodVar != null && !lodVar.L && lodVar.z <= 0) {
                String j4 = j(lodVar.a, wodVar, lodVar.M);
                if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                    wodVar.m(lodVar.M);
                    if (wodVar.r == null) {
                        wodVar.k(hpd.a(null, lodVar.N));
                    }
                    if (!wodVar.n) {
                        arrayList.add(lodVar);
                        A(lodVar);
                        cn.h3(lodVar.O, 4000L);
                    }
                }
            }
        }
    }

    public static z3a p(ArrayList arrayList) {
        int size = arrayList.size();
        z3a z3aVar = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            z3a z3aVar2 = (z3a) obj;
            if (z3aVar == null || z3aVar2.i0 > z3aVar.i0) {
                z3aVar = z3aVar2;
            }
        }
        return z3aVar;
    }

    public static void q(boolean z) {
        if (j == z) {
            return;
        }
        j = z;
        Iterator it = a.values().iterator();
        while (it.hasNext()) {
            wod wodVar = ((lod) it.next()).v;
            if (wodVar != null && wodVar.o != z) {
                wodVar.o = z;
                z zVar = wodVar.e;
                if (zVar != null) {
                    zVar.g(wodVar.m && !z);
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

    public static void r(wod wodVar) {
        lod g2 = g(wodVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        D();
        i();
        E();
    }

    public static void s(lod lodVar) {
        cn.r(lodVar.O);
        if (g.remove(lodVar)) {
            D();
            o();
        }
    }

    public static void t(int i2, String str, long j2) {
        for (lod lodVar : a.values()) {
            if (lodVar.o && lodVar.b == i2 && lodVar.n == j2) {
                a(lodVar, C(str), lodVar.r);
            }
        }
    }

    public static void u(wod wodVar) {
        lod g2 = g(wodVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z = j;
        if (wodVar.o != z) {
            wodVar.o = z;
            z zVar = wodVar.e;
            if (zVar != null) {
                zVar.g(wodVar.m && !z);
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
        cn.g3(new bz0(i2, (byte) 17));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder k2 = xyb.k(i2, "tg-widget:preview/", "/");
        k2.append(botInlineResult.query_id);
        k2.append("/");
        k2.append(botInlineResult.id);
        k2.append("/");
        k2.append(Arrays.hashCode(tL_botInlineMessageWidget.payload));
        String sb = k2.toString();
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
            lod lodVar = new lod(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            lodVar.B = true;
            concurrentHashMap.putIfAbsent(sb, lodVar);
        }
        return sb;
    }

    public static void x(lod lodVar, wod wodVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        final byte b2 = 1;
        boolean[] zArr = new boolean[1];
        int i2 = lodVar.b;
        int[] iArr = new int[1];
        sn7 sn7Var = new sn7((Object) zArr, (Object) ConnectionsManager.getInstance(i2), (Object) iArr, (Object) wodVar, j2, (byte) 24);
        final ls3 ls3Var = new ls3(zArr, sn7Var, wodVar, j2);
        final byte b3 = 0;
        if (lodVar.o) {
            TLMethod_bots_getProfileWidgetQueryAnswer tLMethod_bots_getProfileWidgetQueryAnswer = new TLMethod_bots_getProfileWidgetQueryAnswer();
            tLMethod_bots_getProfileWidgetQueryAnswer.bot = pq7.v1(i2).r1(lodVar.n);
            tLMethod_bots_getProfileWidgetQueryAnswer.query_type = widgetQueryType;
            tLMethod_bots_getProfileWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_bots_getProfileWidgetQueryAnswer, new oc(b3), new dyc() { // from class: iod
                @Override // dyc
                public final void a(Object obj, Object obj2) {
                    byte b4 = b3;
                    ls3 ls3Var2 = ls3Var;
                    TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    switch (b4) {
                        case 0:
                            ls3Var2.a(tL_messages_botWidgetQueryAnswer, tL_error);
                            break;
                        default:
                            ls3Var2.a(tL_messages_botWidgetQueryAnswer, tL_error);
                            break;
                    }
                }
            });
        } else {
            TLMethod_messages_getBotWidgetQueryAnswer tLMethod_messages_getBotWidgetQueryAnswer = new TLMethod_messages_getBotWidgetQueryAnswer();
            tLMethod_messages_getBotWidgetQueryAnswer.peer = pq7.v1(i2).m1(lodVar.c);
            tLMethod_messages_getBotWidgetQueryAnswer.msg_id = lodVar.d;
            tLMethod_messages_getBotWidgetQueryAnswer.query_type = widgetQueryType;
            tLMethod_messages_getBotWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_messages_getBotWidgetQueryAnswer, new oc(b3), new dyc() { // from class: iod
                @Override // dyc
                public final void a(Object obj, Object obj2) {
                    byte b4 = b2;
                    ls3 ls3Var2 = ls3Var;
                    TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    switch (b4) {
                        case 0:
                            ls3Var2.a(tL_messages_botWidgetQueryAnswer, tL_error);
                            break;
                        default:
                            ls3Var2.a(tL_messages_botWidgetQueryAnswer, tL_error);
                            break;
                    }
                }
            });
        }
        cn.h3(sn7Var, 30000L);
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
        for (lod lodVar : a.values()) {
            wod wodVar = lodVar.v;
            z3a z3aVar = lodVar.y;
            if (lodVar.z != 0 && wodVar != null && z3aVar != null && !lodVar.L && !wodVar.e()) {
                String j2 = j(lodVar.a, wodVar, z3aVar.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }
}
