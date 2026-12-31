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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.x;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class d5g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d5g(int[] iArr, ConnectionsManager connectionsManager) {
        this.a = (byte) 3;
        this.c = iArr;
        this.b = connectionsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        SQLiteCursor sQLiteCursor;
        ArrayList arrayList;
        wi7 wi7Var = (wi7) this.b;
        n9g n9gVar = (n9g) this.c;
        long j = n9gVar.c;
        int i = n9gVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = wi7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = wi7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            wi7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            pm.h3(new d5g(n9gVar, objArr, (byte) 16));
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
            o9g k = q9g.k(n9gVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        pm.h3(new d5g(n9gVar, objArr2, (byte) 16));
    }

    /* JADX WARN: Code restructure failed: missing block: B:294:?, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        tcd tcdVar;
        an1 an1Var;
        InputStream inputStream;
        String str;
        StringBuilder sb;
        xmb xmbVar;
        w9g w9gVar;
        bag bagVar;
        w9g w9gVar2;
        e T;
        w9g w9gVar3;
        byte b = 5;
        byte b2 = 2;
        tcd tcdVar2 = null;
        r6 = null;
        r6 = null;
        View view = null;
        switch (this.a) {
            case 0:
                e5g e5gVar = (e5g) this.b;
                int[] iArr = (int[]) this.c;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    e5gVar.a.M0(true);
                    return;
                }
                return;
            case 1:
                i5g i5gVar = (i5g) this.b;
                String str2 = (String) this.c;
                i5gVar.d.clear();
                i5gVar.e.clear();
                i5gVar.f = true;
                i5gVar.F(str2, "", true);
                i5gVar.h = str2;
                i5gVar.f();
                i5gVar.H = null;
                return;
            case 2:
                i5g i5gVar2 = (i5g) this.b;
                hid hidVar = (hid) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = i5gVar2.I;
                i = ((e) wallpapersListActivity).currentAccount;
                gg7.w1(i).o4(hidVar.users, false);
                i2 = ((e) wallpapersListActivity).currentAccount;
                gg7.w1(i2).h4(hidVar.chats, false);
                wallpapersListActivity.getMessagesStorage().s1(hidVar.users, hidVar.chats, true, true);
                String str3 = i5gVar2.y;
                i5gVar2.y = null;
                i5gVar2.F(str3, "", false);
                return;
            case 3:
                int[] iArr2 = (int[]) this.c;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.b;
                int i4 = iArr2[0];
                if (i4 != 0) {
                    connectionsManager.cancelRequest(i4, true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 4:
                ((gv) this.b).j0.a((Integer) this.c);
                return;
            case 5:
                c8 c8Var = (c8) this.b;
                c8Var.setEnabled(((v6g) this.c).b() != null);
                c8Var.animate().alpha(c8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            case 6:
                n6g n6gVar = (n6g) this.b;
                String str4 = (String) this.c;
                gg7 messagesController = n6gVar.getMessagesController();
                messagesController.getClass();
                tyd tydVar = new tyd();
                tydVar.url = str4;
                tydVar.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(tydVar, new mb7(messagesController, b2));
                n6gVar.a.j3.O(true);
                return;
            case 7:
                v6g v6gVar = (v6g) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i5 = v6gVar.a;
                v6gVar.g = true;
                if (tLObject instanceof spd) {
                    spd spdVar = (spd) tLObject;
                    gg7.w1(i5).o4(spdVar.users, false);
                    gg7.w1(i5).h4(spdVar.chats, false);
                    tcdVar = spdVar.webpage;
                    v6gVar.h = tcdVar;
                } else {
                    if (tLObject instanceof edd) {
                        tcdVar = (edd) tLObject;
                        if (tcdVar.cached_page instanceof mmc) {
                            v6gVar.h = tcdVar;
                        }
                    }
                    v6gVar.h = null;
                    tcdVar = null;
                }
                if (tcdVar == null || tcdVar.cached_page != null) {
                    tcdVar2 = tcdVar;
                } else {
                    v6gVar.h = null;
                }
                if (!oia.r0 && tcdVar2 != null && (an1Var = v6gVar.l) != null) {
                    an1Var.run();
                }
                v6gVar.c();
                return;
            case 8:
                ((v6g) this.b).m.remove((d5g) this.c);
                return;
            case 9:
                final m7g m7gVar = (m7g) this.b;
                m7gVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: l7g
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str5 = (String) obj;
                        m7g m7gVar2 = m7g.this;
                        String[] strArr = m7gVar2.c;
                        strArr[0] = strArr[0].replace(m7gVar2.d, "/signature/".concat(str5.substring(1, str5.length() - 1)));
                        m7gVar2.b.countDown();
                    }
                });
                return;
            case 10:
                v7g v7gVar = (v7g) this.b;
                u7g u7gVar = (u7g) this.c;
                v7gVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = u7gVar.b.getInputStream();
                } catch (Exception unused) {
                    v7gVar.d(u7gVar, true);
                    return;
                }
                while (true) {
                    synchronized (v7gVar.a) {
                        while (!v7gVar.u && v7gVar.m.get(Integer.valueOf(u7gVar.a)) == u7gVar && (!v7gVar.t || !u7gVar.e || u7gVar.c == 0)) {
                            v7gVar.a.wait();
                        }
                        if (!v7gVar.u && v7gVar.m.get(Integer.valueOf(u7gVar.a)) == u7gVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, u7gVar.c));
                            if (read < 0) {
                                v7gVar.d(u7gVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (v7gVar.a) {
                                    if (!v7gVar.u && v7gVar.m.get(Integer.valueOf(u7gVar.a)) == u7gVar && v7gVar.t) {
                                        u7gVar.c -= read;
                                        v7gVar.n(2, u7gVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        v7gVar.d(u7gVar, true);
                        return;
                    }
                }
                return;
            case 11:
                v7g v7gVar2 = (v7g) this.b;
                String str5 = (String) this.c;
                v7gVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str5.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        v7gVar2.h();
                    } else {
                        v7gVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    qe4.g(e, true);
                    v7gVar2.h();
                    return;
                }
            case 12:
                ((v7g) this.b).m((byte[]) this.c);
                return;
            case 13:
                n8g n8gVar = (n8g) this.b;
                String str6 = (String) this.c;
                o8g o8gVar = n8gVar.a;
                Activity parentActivity = o8gVar.getParentActivity();
                z77 z77Var = o8gVar.n;
                if (parentActivity != null) {
                    if (n21.a) {
                        qe4.b(str6);
                    }
                    str6.getClass();
                    if (str6.equals("share_game")) {
                        z77Var.k.with_my_score = false;
                    } else if (str6.equals("share_score")) {
                        z77Var.k.with_my_score = true;
                    }
                    o8gVar.showDialog(bia.B0(o8gVar.getParentActivity(), z77Var, null, false, o8gVar.h));
                    return;
                }
                return;
            case 14:
                n9g n9gVar = (n9g) this.b;
                qgc qgcVar = (qgc) this.c;
                n9gVar.t = qgcVar;
                n9gVar.s = qgcVar.public_data_hash;
                q9g.a(n9gVar, q9g.C(qgcVar.chat_data), q9g.C(qgcVar.public_data));
                return;
            case 15:
                a();
                return;
            case 16:
                n9g n9gVar2 = (n9g) this.b;
                String str7 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = q9g.c;
                n9gVar2.B = true;
                String a = n9gVar2.a();
                if (str7 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str7));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                    }
                }
                w9g w9gVar4 = n9gVar2.v;
                if (w9gVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = rf6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    w9gVar4.s = str;
                    w9gVar4.t = jSONObject3;
                }
                fq9 fq9Var = n9gVar2.w;
                if (fq9Var != null && (w9gVar4 == null || w9gVar4.h <= 0)) {
                    fq9Var.q0("cached heights read");
                }
                if (n9gVar2.C) {
                    n9gVar2.C = false;
                    if (n9gVar2.z > 0 && w9gVar4 != null) {
                        q9g.A(n9gVar2);
                    }
                }
                q9g.o();
                return;
            case 17:
                TLObject tLObject2 = (TLObject) this.b;
                p9g p9gVar = (p9g) this.c;
                ConcurrentHashMap concurrentHashMap = q9g.a;
                upd updVar = tLObject2 instanceof upd ? (upd) tLObject2 : null;
                p9gVar.f = 0;
                long j = p9gVar.b;
                int i6 = p9gVar.a;
                long j2 = p9gVar.c;
                HashMap hashMap2 = q9g.k;
                if (j2 != 0) {
                    sb = new StringBuilder();
                    sb.append(i6);
                    sb.append("/bot");
                    sb.append(j2);
                } else {
                    sb = new StringBuilder();
                    sb.append(i6);
                    sb.append("/");
                    sb.append(j);
                }
                if (hashMap2.get(sb.toString()) == p9gVar) {
                    if (updVar != null) {
                        int i7 = updVar.period;
                        p9gVar.e = i7 <= 0 ? 30 : Math.max(5, Math.min(3600, i7));
                        if (updVar instanceof vpd) {
                            vpd vpdVar = (vpd) updVar;
                            long j3 = vpdVar.hash;
                            p9gVar.d = j3;
                            String str8 = vpdVar.data;
                            if (j2 != 0) {
                                String C = q9g.C(str8);
                                for (n9g n9gVar3 : concurrentHashMap.values()) {
                                    if (n9gVar3.o && n9gVar3.b == i6 && n9gVar3.n == j2) {
                                        n9gVar3.s = j3;
                                        q9g.a(n9gVar3, n9gVar3.q, C);
                                    }
                                }
                                t8d c2 = gg7.w1(i6).c2(j2);
                                if (c2 != null && (xmbVar = c2.bot_profile_widget) != null) {
                                    xmbVar.public_data = str8;
                                    xmbVar.public_data_hash = j3;
                                }
                            } else {
                                String C2 = q9g.C(str8);
                                for (n9g n9gVar4 : concurrentHashMap.values()) {
                                    if (n9gVar4.b == i6 && n9gVar4.l == j && !n9gVar4.k && (!TextUtils.equals(n9gVar4.r, C2) || n9gVar4.s != j3)) {
                                        n9gVar4.s = j3;
                                        q9g.a(n9gVar4, n9gVar4.q, C2);
                                        qgc qgcVar2 = n9gVar4.t;
                                        if (qgcVar2 != null) {
                                            qgcVar2.public_data_hash = j3;
                                        }
                                        wi7 c0 = wi7.c0(i6);
                                        c0.a.b(new sc2(c0, n9gVar4.d, n9gVar4.c, str8 == null ? "" : str8, j3, (String) null));
                                    }
                                }
                            }
                        }
                    }
                    pm.i3(p9gVar.g, p9gVar.e * 1000);
                    return;
                }
                return;
            case 18:
                ((x) this.b).r((t9g) this.c, "did not make a session in 15000 ms");
                return;
            case 19:
                z zVar = (z) this.b;
                String str9 = (String) this.c;
                if (zVar.A || (w9gVar = zVar.R) == null || (bagVar = w9gVar.g) == null) {
                    return;
                }
                if (bagVar.F || (bagVar.w && bagVar.E)) {
                    bagVar.a.setCursor(str9);
                    return;
                }
                return;
            case 20:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (w9gVar2 = zVar2.R) == null || w9gVar2.d == null) {
                    return;
                }
                n9g g = q9g.g(w9gVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            fq9 fq9Var2 = g.y;
                            if (fq9Var2 != null) {
                                view = fq9Var2.b0;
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
                if (TextUtils.isEmpty(optString3) || q9g.i || (T = LaunchActivity.T()) == null || T.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = T.getParentActivity();
                if (equals) {
                    j4h.u(parentActivity2, optString3);
                    return;
                }
                q9g.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, T.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.V = rf6.M0(2131742181, null);
                alertDialog$Builder.a.X = rf6.a0(null, null, 2131742182, optString3);
                alertDialog$Builder.j(rf6.M0(2131747349, null), new vtf(parentActivity2, optString3, b));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.setOnDismissListener(new j5((byte) 7));
                if (T.showDialog(bfVar) == null) {
                    q9g.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (w9gVar3 = zVar3.R) == null) {
                    return;
                }
                w9gVar3.g(zVar3.U);
                return;
        }
    }

    public /* synthetic */ d5g(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
