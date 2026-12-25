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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class gnd {
    public static boolean i;
    public static boolean j;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();
    public static final ebb e = new ebb((byte) 24);
    public static final ArrayList f = new ArrayList();
    public static final ArrayList g = new ArrayList();
    public static final ArrayList h = new ArrayList();
    public static final HashMap k = new HashMap();
    public static final cnd l = new cnd(0);

    public static void A(dnd dndVar) {
        mnd mndVar = dndVar.v;
        if (dndVar.L) {
            if (dndVar.D >= 2) {
                return;
            }
            dndVar.L = false;
            mndVar.n();
        }
        mndVar.a();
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
        for (dnd dndVar : a.values()) {
            if (dndVar.v != null && dndVar.z == 0 && !g.contains(dndVar)) {
                arrayList.add(dndVar);
            }
        }
        Collections.sort(arrayList, new zea((byte) 27));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            mnd mndVar = ((dnd) arrayList.get(i2)).v;
            if (i2 >= 4) {
                mndVar.n();
            }
            if (i2 >= 12 && mndVar.e == null) {
                mndVar.f = null;
            }
        }
    }

    public static void E() {
        mnd mndVar;
        StringBuilder sb;
        long j2;
        HashMap hashMap = new HashMap();
        for (dnd dndVar : a.values()) {
            long j3 = dndVar.l;
            boolean z = dndVar.o;
            if (j3 != 0 || z) {
                if (!dndVar.k && dndVar.z != 0 && !j && (mndVar = dndVar.v) != null && mndVar.e != null && mndVar.z) {
                    int i2 = dndVar.b;
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/bot");
                        j2 = dndVar.n;
                    } else {
                        sb = new StringBuilder();
                        sb.append(i2);
                        sb.append("/");
                        j2 = dndVar.l;
                    }
                    sb.append(j2);
                    hashMap.put(sb.toString(), dndVar);
                }
            }
        }
        HashMap hashMap2 = k;
        Iterator it = hashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!hashMap.containsKey(entry.getKey())) {
                fnd fndVar = (fnd) entry.getValue();
                cn.r(fndVar.g);
                if (fndVar.f != 0) {
                    ConnectionsManager.getInstance(fndVar.a).cancelRequest(fndVar.f, true);
                }
                it.remove();
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!hashMap2.containsKey(entry2.getKey())) {
                dnd dndVar2 = (dnd) entry2.getValue();
                fnd fndVar2 = new fnd(dndVar2.l, dndVar2.b, dndVar2.o ? dndVar2.n : 0L);
                fndVar2.d = dndVar2.s;
                hashMap2.put((String) entry2.getKey(), fndVar2);
                cn.h3(fndVar2.g, fndVar2.e * 1000);
            }
        }
    }

    public static boolean F(dnd dndVar) {
        return dndVar.i && !dndVar.k && cq7.w1(dndVar.b).r4.B0.f;
    }

    public static void a(dnd dndVar, String str, String str2) {
        if (TextUtils.equals(dndVar.q, str) && TextUtils.equals(dndVar.r, str2)) {
            return;
        }
        dndVar.q = str;
        dndVar.r = str2;
        TLRPC.TL_messageMediaWidget tL_messageMediaWidget = dndVar.t;
        if (tL_messageMediaWidget != null) {
            tL_messageMediaWidget.chat_data = str;
            tL_messageMediaWidget.public_data = str2;
            tL_messageMediaWidget.public_data_hash = dndVar.s;
        }
        mnd mndVar = dndVar.v;
        if (mndVar != null) {
            mndVar.i(f(str, str2));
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

    public static int c(String str, mnd mndVar, int i2) {
        int i3;
        dnd dndVar = m(str) ? (dnd) a.get(str) : null;
        int i4 = 0;
        if (dndVar == null) {
            return 0;
        }
        if (dndVar.f > 0) {
            return cn.M(Math.max(50, Math.min(600, r1)));
        }
        int i5 = (mndVar == null || Math.abs(mndVar.j - i2) > 1) ? 0 : mndVar.h;
        if (i5 > 0) {
            return Math.min(cn.M(600.0f), Math.max(cn.M(50.0f), i5));
        }
        end endVar = (end) b.get(dndVar.a());
        if (endVar != null) {
            int e2 = e(i2);
            synchronized (endVar) {
                ArrayList arrayList = endVar.a;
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
            i4 = v28.p2;
        }
        return cn.M(Math.max(50, Math.min(600, i4)));
    }

    public static String d(dnd dndVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = dndVar.h;
            boolean z2 = dndVar.i;
            jSONObject.put("isCopy", z);
            jSONObject.put("canQuery", z2);
            jSONObject.put("backgroundQuery", dndVar.j);
            jSONObject.put("preview", dndVar.k);
            jSONObject.put("wallet", F(dndVar));
            Object obj = dndVar.m;
            if (obj != null) {
                jSONObject.put("chatType", obj);
            }
            if (dndVar.o) {
                jSONObject.put("surface", "profile");
            }
            TLRPC.User f2 = z2 ? yuc.h(dndVar.b).f() : null;
            if (f2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", f2.id);
                if (!TextUtils.isEmpty(f2.first_name)) {
                    jSONObject2.put("firstName", f2.first_name);
                }
                if (!TextUtils.isEmpty(f2.last_name)) {
                    jSONObject2.put("lastName", f2.last_name);
                }
                String p = lvc.p(f2);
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

    public static dnd g(mnd mndVar) {
        if (mndVar == null) {
            return null;
        }
        return (dnd) a.get(mndVar.a);
    }

    public static mnd h(String str) {
        String str2;
        dnd dndVar = m(str) ? (dnd) a.get(str) : null;
        if (dndVar == null || z.a()) {
            return null;
        }
        synchronized (dndVar) {
            mnd mndVar = dndVar.v;
            if (mndVar == null) {
                String str3 = dndVar.u;
                if (str3 == null) {
                    str3 = l(dndVar.g);
                    dndVar.u = str3;
                }
                if (str3 == null) {
                    return null;
                }
                mnd mndVar2 = new mnd(a.b, dndVar.a, dndVar.u);
                try {
                    str2 = uo6.D0().y.toLanguageTag();
                } catch (Exception unused) {
                    str2 = null;
                }
                mndVar2.s = str2;
                mndVar2.t = null;
                int i2 = dndVar.b;
                long j2 = dndVar.n;
                mndVar2.A = j2 != 0 ? j2 ^ ((i2 + 1) << 56) : 0L;
                String d2 = d(dndVar);
                if (d2 != null) {
                    mndVar2.v = d2;
                }
                mndVar2.i(f(dndVar.q, dndVar.r));
                mndVar2.d = l;
                dndVar.v = mndVar2;
                mndVar = mndVar2;
            }
            return mndVar;
        }
    }

    public static void i() {
        cn.r(e);
        HashMap hashMap = d;
        if (hashMap.isEmpty()) {
            return;
        }
        for (dnd dndVar : hashMap.values()) {
            JSONObject jSONObject = (JSONObject) c.get(dndVar.a());
            JSONObject optJSONObject = jSONObject != null ? jSONObject.optJSONObject("local") : null;
            String jSONObject2 = (optJSONObject == null || optJSONObject.length() == 0) ? "" : optJSONObject.toString();
            qs7 a0 = qs7.a0(dndVar.b);
            a0.a.b(new vk7((Object) a0, (Object) jSONObject2, dndVar.c, dndVar.d, (byte) 10));
        }
        hashMap.clear();
    }

    public static String j(String str, mnd mndVar, int i2) {
        int[] iArr = null;
        dnd dndVar = m(str) ? (dnd) a.get(str) : null;
        if (dndVar == null) {
            return "none";
        }
        if (dndVar.f > 0) {
            return "anchor " + dndVar.f;
        }
        if (mndVar != null && Math.abs(mndVar.j - i2) <= 1 && mndVar.h > 0) {
            return "frame";
        }
        end endVar = (end) b.get(dndVar.a());
        if (endVar != null) {
            int e2 = e(i2);
            synchronized (endVar) {
                ArrayList arrayList = endVar.a;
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

    public static end k(String str) {
        ConcurrentHashMap concurrentHashMap = b;
        end endVar = (end) concurrentHashMap.get(str);
        if (endVar != null) {
            return endVar;
        }
        end endVar2 = new end();
        end endVar3 = (end) concurrentHashMap.putIfAbsent(str, endVar2);
        return endVar3 == null ? endVar2 : endVar3;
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
                    if (e41.a) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("widget payload: ");
                        sb.append(z ? "gzip" : "zlib");
                        sb.append(", ");
                        sb.append(bArr.length);
                        sb.append(" -> ");
                        sb.append(byteArrayOutputStream.size());
                        sb.append(" bytes");
                        rk4.b(sb.toString());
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
            rk4.g(e2, true);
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
            dnd dndVar = null;
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                dnd dndVar2 = (dnd) arrayList2.get(size);
                if (dndVar2.B) {
                    long j3 = 9223372036854775806L;
                    for (dnd dndVar3 : a.values()) {
                        if (dndVar3.z != 0 && dndVar3.b == dndVar2.b && dndVar3.c == dndVar2.c) {
                            j3 = Math.min(j3, Math.abs(dndVar3.d - dndVar2.d));
                        }
                    }
                    if (j3 < j2) {
                        dndVar = dndVar2;
                        j2 = j3;
                    }
                }
            }
            if (dndVar == null) {
                return;
            }
            arrayList2.remove(dndVar);
            mnd mndVar = dndVar.v;
            if (mndVar != null && !dndVar.L && dndVar.z <= 0) {
                String j4 = j(dndVar.a, mndVar, dndVar.M);
                if (j4.equals("placeholder") || j4.startsWith("cache of width")) {
                    mndVar.m(dndVar.M);
                    if (mndVar.r == null) {
                        mndVar.k(xnd.a(null, dndVar.N));
                    }
                    if (!mndVar.n) {
                        arrayList.add(dndVar);
                        A(dndVar);
                        cn.h3(dndVar.O, 4000L);
                    }
                }
            }
        }
    }

    public static y2a p(ArrayList arrayList) {
        int size = arrayList.size();
        y2a y2aVar = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            y2a y2aVar2 = (y2a) obj;
            if (y2aVar == null || y2aVar2.i0 > y2aVar.i0) {
                y2aVar = y2aVar2;
            }
        }
        return y2aVar;
    }

    public static void q(boolean z) {
        if (j == z) {
            return;
        }
        j = z;
        Iterator it = a.values().iterator();
        while (it.hasNext()) {
            mnd mndVar = ((dnd) it.next()).v;
            if (mndVar != null && mndVar.o != z) {
                mndVar.o = z;
                z zVar = mndVar.e;
                if (zVar != null) {
                    zVar.g(mndVar.m && !z);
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

    public static void r(mnd mndVar) {
        dnd g2 = g(mndVar);
        if (g2 == null) {
            return;
        }
        g2.z = Math.max(0, g2.z - 1);
        g2.A = System.currentTimeMillis();
        D();
        i();
        E();
    }

    public static void s(dnd dndVar) {
        cn.r(dndVar.O);
        if (g.remove(dndVar)) {
            D();
            o();
        }
    }

    public static void t(int i2, String str, long j2) {
        for (dnd dndVar : a.values()) {
            if (dndVar.o && dndVar.b == i2 && dndVar.n == j2) {
                a(dndVar, C(str), dndVar.r);
            }
        }
    }

    public static void u(mnd mndVar) {
        dnd g2 = g(mndVar);
        if (g2 == null) {
            return;
        }
        g2.z++;
        g2.A = System.currentTimeMillis();
        boolean z = j;
        if (mndVar.o != z) {
            mndVar.o = z;
            z zVar = mndVar.e;
            if (zVar != null) {
                zVar.g(mndVar.m && !z);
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
        cn.g3(new az0(i2, (byte) 17));
    }

    public static String w(int i2, TLRPC.BotInlineResult botInlineResult) {
        TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineResult.send_message;
        StringBuilder l2 = bxb.l(i2, "tg-widget:preview/", "/");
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
            dnd dndVar = new dnd(sb, i2, 0L, 0, 0L, tL_messageMediaWidget, true);
            dndVar.B = true;
            concurrentHashMap.putIfAbsent(sb, dndVar);
        }
        return sb;
    }

    public static void x(dnd dndVar, mnd mndVar, long j2, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr) {
        final byte b2 = 1;
        boolean[] zArr = new boolean[1];
        int i2 = dndVar.b;
        int[] iArr = new int[1];
        dn7 dn7Var = new dn7((Object) zArr, (Object) ConnectionsManager.getInstance(i2), (Object) iArr, (Object) mndVar, j2, (byte) 24);
        final js3 js3Var = new js3(zArr, dn7Var, mndVar, j2);
        final byte b3 = 0;
        if (dndVar.o) {
            TLMethod_bots_getProfileWidgetQueryAnswer tLMethod_bots_getProfileWidgetQueryAnswer = new TLMethod_bots_getProfileWidgetQueryAnswer();
            tLMethod_bots_getProfileWidgetQueryAnswer.bot = cq7.w1(i2).s1(dndVar.n);
            tLMethod_bots_getProfileWidgetQueryAnswer.query_type = widgetQueryType;
            tLMethod_bots_getProfileWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_bots_getProfileWidgetQueryAnswer, new oc(b3), new vwc() { // from class: and
                @Override // vwc
                public final void a(Object obj, Object obj2) {
                    byte b4 = b3;
                    js3 js3Var2 = js3Var;
                    TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    switch (b4) {
                        case 0:
                            js3Var2.a(tL_messages_botWidgetQueryAnswer, tL_error);
                            break;
                        default:
                            js3Var2.a(tL_messages_botWidgetQueryAnswer, tL_error);
                            break;
                    }
                }
            });
        } else {
            TLMethod_messages_getBotWidgetQueryAnswer tLMethod_messages_getBotWidgetQueryAnswer = new TLMethod_messages_getBotWidgetQueryAnswer();
            tLMethod_messages_getBotWidgetQueryAnswer.peer = cq7.w1(i2).n1(dndVar.c);
            tLMethod_messages_getBotWidgetQueryAnswer.msg_id = dndVar.d;
            tLMethod_messages_getBotWidgetQueryAnswer.query_type = widgetQueryType;
            tLMethod_messages_getBotWidgetQueryAnswer.data = bArr;
            iArr[0] = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_messages_getBotWidgetQueryAnswer, new oc(b3), new vwc() { // from class: and
                @Override // vwc
                public final void a(Object obj, Object obj2) {
                    byte b4 = b2;
                    js3 js3Var2 = js3Var;
                    TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    switch (b4) {
                        case 0:
                            js3Var2.a(tL_messages_botWidgetQueryAnswer, tL_error);
                            break;
                        default:
                            js3Var2.a(tL_messages_botWidgetQueryAnswer, tL_error);
                            break;
                    }
                }
            });
        }
        cn.h3(dn7Var, 30000L);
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
        for (dnd dndVar : a.values()) {
            mnd mndVar = dndVar.v;
            y2a y2aVar = dndVar.y;
            if (dndVar.z != 0 && mndVar != null && y2aVar != null && !dndVar.L && !mndVar.e()) {
                String j2 = j(dndVar.a, mndVar, y2aVar.v0());
                if (j2.equals("placeholder") || j2.startsWith("cache of width")) {
                    return false;
                }
            }
        }
        return true;
    }
}
