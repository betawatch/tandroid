// default package

import android.app.Activity;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.webkit.ValueCallback;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.x;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class m6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m6d(TLObject tLObject, i9d i9dVar) {
        this.a = (byte) 11;
        this.c = tLObject;
        this.b = i9dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        SQLiteCursor sQLiteCursor;
        ArrayList arrayList;
        zk7 zk7Var = (zk7) this.b;
        g9d g9dVar = (g9d) this.c;
        long j = g9dVar.c;
        int i = g9dVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = zk7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = zk7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            zk7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            am.f3(new m6d(g9dVar, objArr, (byte) 10));
                        } catch (Throwable th) {
                            th = th;
                            sQLiteCursor2 = queryFinalized2;
                            if (sQLiteCursor2 != null) {
                                sQLiteCursor2.dispose();
                            }
                            throw th;
                        }
                    }
                    queryFinalized2.dispose();
                    sQLiteCursor2 = sQLiteCursor3;
                } catch (Exception e2) {
                    e = e2;
                    sQLiteCursor = sQLiteCursor3;
                    sQLiteCursor4 = queryFinalized;
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteCursor2 = queryFinalized;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e3) {
            e = e3;
            sQLiteCursor = null;
        }
        Object[] objArr2 = {sQLiteCursor2, arrayList2};
        arrayList = (ArrayList) objArr2[1];
        if (!arrayList.isEmpty()) {
            h9d k = j9d.k(g9dVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        am.f3(new m6d(g9dVar, objArr2, (byte) 10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:296:?, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.WebPage webPage;
        xn1 xn1Var;
        InputStream inputStream;
        String str;
        StringBuilder sb;
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        q9d q9dVar;
        v9d v9dVar;
        q9d q9dVar2;
        e S;
        q9d q9dVar3;
        TLRPC.WebPage webPage2 = null;
        r5 = null;
        r5 = null;
        View view = null;
        switch (this.a) {
            case 0:
                n6d n6dVar = (n6d) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i = n6dVar.a;
                n6dVar.g = true;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    li7.s1(i).k4(tL_messages_webPage.users, false);
                    li7.s1(i).d4(tL_messages_webPage.chats, false);
                    webPage = tL_messages_webPage.webpage;
                    n6dVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            n6dVar.h = webPage;
                        }
                    }
                    n6dVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    n6dVar.h = null;
                }
                if (!uma.s0 && webPage2 != null && (xn1Var = n6dVar.l) != null) {
                    xn1Var.run();
                }
                n6dVar.c();
                return;
            case 1:
                ((n6d) this.b).m.remove((xvc) this.c);
                return;
            case 2:
                final f7d f7dVar = (f7d) this.b;
                f7dVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: e7d
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str2 = (String) obj;
                        f7d f7dVar2 = f7d.this;
                        String[] strArr = f7dVar2.c;
                        strArr[0] = strArr[0].replace(f7dVar2.d, "/signature/".concat(str2.substring(1, str2.length() - 1)));
                        f7dVar2.b.countDown();
                    }
                });
                return;
            case 3:
                o7d o7dVar = (o7d) this.b;
                n7d n7dVar = (n7d) this.c;
                o7dVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = n7dVar.b.getInputStream();
                } catch (Exception unused) {
                    o7dVar.d(n7dVar, true);
                    return;
                }
                while (true) {
                    synchronized (o7dVar.a) {
                        while (!o7dVar.u && o7dVar.m.get(Integer.valueOf(n7dVar.a)) == n7dVar && (!o7dVar.t || !n7dVar.e || n7dVar.c == 0)) {
                            o7dVar.a.wait();
                        }
                        if (!o7dVar.u && o7dVar.m.get(Integer.valueOf(n7dVar.a)) == n7dVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, n7dVar.c));
                            if (read < 0) {
                                o7dVar.d(n7dVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (o7dVar.a) {
                                    if (!o7dVar.u && o7dVar.m.get(Integer.valueOf(n7dVar.a)) == n7dVar && o7dVar.t) {
                                        n7dVar.c -= read;
                                        o7dVar.n(2, n7dVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        o7dVar.d(n7dVar, true);
                        return;
                    }
                }
                return;
            case 4:
                o7d o7dVar2 = (o7d) this.b;
                String str2 = (String) this.c;
                o7dVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str2.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        o7dVar2.h();
                    } else {
                        o7dVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    lf4.g(e, true);
                    o7dVar2.h();
                    return;
                }
            case 5:
                ((o7d) this.b).m((byte[]) this.c);
                return;
            case 6:
                g8d g8dVar = (g8d) this.b;
                String str3 = (String) this.c;
                h8d h8dVar = g8dVar.a;
                Activity parentActivity = h8dVar.getParentActivity();
                ca7 ca7Var = h8dVar.n;
                if (parentActivity != null) {
                    if (o21.a) {
                        lf4.b(str3);
                    }
                    str3.getClass();
                    if (str3.equals("share_game")) {
                        ca7Var.k.with_my_score = false;
                    } else if (str3.equals("share_score")) {
                        ca7Var.k.with_my_score = true;
                    }
                    h8dVar.showDialog(gma.B0(h8dVar.getParentActivity(), ca7Var, null, false, h8dVar.h));
                    return;
                }
                return;
            case 7:
                g9d g9dVar = (g9d) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                g9dVar.t = tL_messageMediaWidget;
                g9dVar.s = tL_messageMediaWidget.public_data_hash;
                j9d.a(g9dVar, j9d.D(tL_messageMediaWidget.chat_data), j9d.D(tL_messageMediaWidget.public_data));
                return;
            case 8:
                ((fo3) this.b).a(null, (TLRPC.TL_error) this.c);
                return;
            case 9:
                a();
                return;
            case 10:
                g9d g9dVar2 = (g9d) this.b;
                String str4 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = j9d.c;
                g9dVar2.B = true;
                String a = g9dVar2.a();
                if (str4 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str4));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        lf4.g(e2, true);
                    }
                }
                q9d q9dVar4 = g9dVar2.v;
                if (q9dVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = jh6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    q9dVar4.s = str;
                    q9dVar4.t = jSONObject3;
                }
                au9 au9Var = g9dVar2.w;
                if (au9Var != null && (q9dVar4 == null || q9dVar4.h <= 0)) {
                    au9Var.q0("cached heights read");
                }
                if (g9dVar2.C) {
                    g9dVar2.C = false;
                    if (g9dVar2.z > 0 && q9dVar4 != null) {
                        j9d.B(g9dVar2);
                    }
                }
                j9d.o();
                return;
            case 11:
                TLObject tLObject2 = (TLObject) this.c;
                i9d i9dVar = (i9d) this.b;
                ConcurrentHashMap concurrentHashMap = j9d.a;
                TLRPC.messages_WidgetPublicData messages_widgetpublicdata = tLObject2 instanceof TLRPC.messages_WidgetPublicData ? (TLRPC.messages_WidgetPublicData) tLObject2 : null;
                i9dVar.f = 0;
                long j = i9dVar.b;
                int i2 = i9dVar.a;
                long j2 = i9dVar.c;
                HashMap hashMap2 = j9d.l;
                if (j2 != 0) {
                    sb = new StringBuilder();
                    sb.append(i2);
                    sb.append("/bot");
                    sb.append(j2);
                } else {
                    sb = new StringBuilder();
                    sb.append(i2);
                    sb.append("/");
                    sb.append(j);
                }
                if (hashMap2.get(sb.toString()) == i9dVar) {
                    if (messages_widgetpublicdata != null) {
                        int i3 = messages_widgetpublicdata.period;
                        i9dVar.e = i3 <= 0 ? 30 : Math.max(5, Math.min(3600, i3));
                        if (messages_widgetpublicdata instanceof TLRPC.TL_messages_widgetPublicData) {
                            TLRPC.TL_messages_widgetPublicData tL_messages_widgetPublicData = (TLRPC.TL_messages_widgetPublicData) messages_widgetpublicdata;
                            long j3 = tL_messages_widgetPublicData.hash;
                            i9dVar.d = j3;
                            String str5 = tL_messages_widgetPublicData.data;
                            if (j2 != 0) {
                                String D = j9d.D(str5);
                                for (g9d g9dVar3 : concurrentHashMap.values()) {
                                    if (g9dVar3.o && g9dVar3.b == i2 && g9dVar3.n == j2) {
                                        g9dVar3.s = j3;
                                        j9d.a(g9dVar3, g9dVar3.q, D);
                                    }
                                }
                                TLRPC.UserFull Y1 = li7.s1(i2).Y1(j2);
                                if (Y1 != null && (tL_botProfileWidget = Y1.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str5;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String D2 = j9d.D(str5);
                                for (g9d g9dVar4 : concurrentHashMap.values()) {
                                    if (g9dVar4.b == i2 && g9dVar4.l == j && !g9dVar4.k && (!TextUtils.equals(g9dVar4.r, D2) || g9dVar4.s != j3)) {
                                        g9dVar4.s = j3;
                                        j9d.a(g9dVar4, g9dVar4.q, D2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = g9dVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        long j4 = j3;
                                        zk7 a0 = zk7.a0(i2);
                                        a0.a.b(new fe2(a0, g9dVar4.d, g9dVar4.c, str5 == null ? "" : str5, j4, (String) null));
                                        j3 = j4;
                                    }
                                }
                            }
                        }
                    }
                    am.g3(i9dVar.g, i9dVar.e * 1000);
                    return;
                }
                return;
            case 12:
                ((x) this.b).r((n9d) this.c, "did not make a session in 15000 ms");
                return;
            case 13:
                z zVar = (z) this.b;
                String str6 = (String) this.c;
                if (zVar.A || (q9dVar = zVar.R) == null || (v9dVar = q9dVar.g) == null) {
                    return;
                }
                if (v9dVar.F || (v9dVar.w && v9dVar.E)) {
                    v9dVar.a.setCursor(str6);
                    return;
                }
                return;
            case 14:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (q9dVar2 = zVar2.R) == null || q9dVar2.d == null) {
                    return;
                }
                g9d g = j9d.g(q9dVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            au9 au9Var2 = g.y;
                            if (au9Var2 != null) {
                                view = au9Var2.Y;
                            } else {
                                at0 at0Var = g.p;
                                if (at0Var != null) {
                                    view = at0Var.h;
                                }
                            }
                        }
                        if (view != null) {
                            String optString2 = jSONObject4.optString("haptic");
                            view.performHapticFeedback("selection".equals(optString2) ? 4 : "notification".equals(optString2) ? 16 : 3);
                            return;
                        }
                        return;
                    }
                    return;
                }
                String optString3 = jSONObject4.optString("url");
                boolean equals = "openTelegramLink".equals(optString);
                if (TextUtils.isEmpty(optString3) || j9d.i || (S = LaunchActivity.S()) == null || S.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = S.getParentActivity();
                if (equals) {
                    v11.u(parentActivity2, optString3);
                    return;
                }
                j9d.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.S = jh6.M0(2131742349, null);
                alertDialog$Builder.a.U = jh6.a0(null, null, 2131742350, optString3);
                alertDialog$Builder.j(jh6.M0(2131747475, null), new n4a(parentActivity2, optString3, (byte) 29));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.setOnDismissListener(new h5((byte) 7));
                if (S.showDialog(ceVar) == null) {
                    j9d.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (q9dVar3 = zVar3.R) == null) {
                    return;
                }
                q9dVar3.g(zVar3.U);
                return;
        }
    }

    public /* synthetic */ m6d(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
