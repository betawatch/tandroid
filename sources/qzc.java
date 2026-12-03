// default package

import android.app.Activity;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.x;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qzc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        SQLiteCursor sQLiteCursor;
        ArrayList arrayList;
        pj7 pj7Var = (pj7) this.b;
        z6d z6dVar = (z6d) this.c;
        long j = z6dVar.c;
        int i = z6dVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = pj7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = pj7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            pj7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            pl.e3(new qzc(z6dVar, objArr, (byte) 19));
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
            a7d k = c7d.k(z6dVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        pl.e3(new qzc(z6dVar, objArr2, (byte) 19));
    }

    /* JADX WARN: Code restructure failed: missing block: B:296:?, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        TLRPC.WebPage webPage;
        qn1 qn1Var;
        InputStream inputStream;
        String str;
        StringBuilder sb;
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        j7d j7dVar;
        o7d o7dVar;
        j7d j7dVar2;
        e S;
        j7d j7dVar3;
        byte b = 2;
        TLRPC.WebPage webPage2 = null;
        r5 = null;
        r5 = null;
        View view = null;
        switch (this.a) {
            case 0:
                qd[] qdVarArr = (qd[]) this.b;
                Runnable runnable = (Runnable) this.c;
                qdVarArr[0].dismiss();
                runnable.run();
                return;
            case 1:
                ((ViewGroup) this.c).removeView(((w0d) this.b).h);
                return;
            case 2:
                m2d m2dVar = (m2d) this.b;
                int[] iArr = (int[]) this.c;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    m2dVar.a.E0(true);
                    return;
                }
                return;
            case 3:
                s2d s2dVar = (s2d) this.b;
                String str2 = (String) this.c;
                s2dVar.d.clear();
                s2dVar.e.clear();
                s2dVar.f = true;
                s2dVar.F(str2, "", true);
                s2dVar.h = str2;
                s2dVar.f();
                s2dVar.E = null;
                return;
            case 4:
                s2d s2dVar2 = (s2d) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = s2dVar2.F;
                i = ((e) wallpapersListActivity).currentAccount;
                ah7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                i2 = ((e) wallpapersListActivity).currentAccount;
                ah7.s1(i2).d4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str3 = s2dVar2.y;
                s2dVar2.y = null;
                s2dVar2.F(str3, "", false);
                return;
            case 5:
                int[] iArr2 = (int[]) this.b;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.c;
                int i4 = iArr2[0];
                if (i4 != 0) {
                    connectionsManager.cancelRequest(i4, true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 6:
                ((ju) this.b).g0.a((Integer) this.c);
                return;
            case 7:
                a8 a8Var = (a8) this.b;
                a8Var.setEnabled(((h4d) this.c).b() != null);
                a8Var.animate().alpha(a8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            case 8:
                a4d a4dVar = (a4d) this.b;
                String str4 = (String) this.c;
                ah7 messagesController = a4dVar.getMessagesController();
                messagesController.getClass();
                TL_account.toggleWebBrowserSettingsException togglewebbrowsersettingsexception = new TL_account.toggleWebBrowserSettingsException();
                togglewebbrowsersettingsexception.url = str4;
                togglewebbrowsersettingsexception.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(togglewebbrowsersettingsexception, new ic7(messagesController, b));
                a4dVar.a.g3.O(true);
                return;
            case 9:
                h4d h4dVar = (h4d) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i5 = h4dVar.a;
                h4dVar.g = true;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    ah7.s1(i5).k4(tL_messages_webPage.users, false);
                    ah7.s1(i5).d4(tL_messages_webPage.chats, false);
                    webPage = tL_messages_webPage.webpage;
                    h4dVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            h4dVar.h = webPage;
                        }
                    }
                    h4dVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    h4dVar.h = null;
                }
                if (!mka.s0 && webPage2 != null && (qn1Var = h4dVar.l) != null) {
                    qn1Var.run();
                }
                h4dVar.c();
                return;
            case 10:
                ((h4d) this.b).m.remove((qzc) this.c);
                return;
            case 11:
                final y4d y4dVar = (y4d) this.b;
                y4dVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: x4d
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str5 = (String) obj;
                        y4d y4dVar2 = y4d.this;
                        String[] strArr = y4dVar2.c;
                        strArr[0] = strArr[0].replace(y4dVar2.d, "/signature/".concat(str5.substring(1, str5.length() - 1)));
                        y4dVar2.b.countDown();
                    }
                });
                return;
            case 12:
                h5d h5dVar = (h5d) this.b;
                g5d g5dVar = (g5d) this.c;
                h5dVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = g5dVar.b.getInputStream();
                } catch (Exception unused) {
                    h5dVar.d(g5dVar, true);
                    return;
                }
                while (true) {
                    synchronized (h5dVar.a) {
                        while (!h5dVar.u && h5dVar.m.get(Integer.valueOf(g5dVar.a)) == g5dVar && (!h5dVar.t || !g5dVar.e || g5dVar.c == 0)) {
                            h5dVar.a.wait();
                        }
                        if (!h5dVar.u && h5dVar.m.get(Integer.valueOf(g5dVar.a)) == g5dVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, g5dVar.c));
                            if (read < 0) {
                                h5dVar.d(g5dVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (h5dVar.a) {
                                    if (!h5dVar.u && h5dVar.m.get(Integer.valueOf(g5dVar.a)) == g5dVar && h5dVar.t) {
                                        g5dVar.c -= read;
                                        h5dVar.n(2, g5dVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        h5dVar.d(g5dVar, true);
                        return;
                    }
                }
                return;
            case 13:
                h5d h5dVar2 = (h5d) this.b;
                String str5 = (String) this.c;
                h5dVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str5.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        h5dVar2.h();
                    } else {
                        h5dVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    ve4.g(e, true);
                    h5dVar2.h();
                    return;
                }
            case 14:
                ((h5d) this.b).m((byte[]) this.c);
                return;
            case 15:
                z5d z5dVar = (z5d) this.b;
                String str6 = (String) this.c;
                a6d a6dVar = z5dVar.a;
                Activity parentActivity = a6dVar.getParentActivity();
                u87 u87Var = a6dVar.n;
                if (parentActivity != null) {
                    if (e21.a) {
                        ve4.b(str6);
                    }
                    str6.getClass();
                    if (str6.equals("share_game")) {
                        u87Var.k.with_my_score = false;
                    } else if (str6.equals("share_score")) {
                        u87Var.k.with_my_score = true;
                    }
                    a6dVar.showDialog(zja.B0(a6dVar.getParentActivity(), u87Var, null, false, a6dVar.h));
                    return;
                }
                return;
            case 16:
                z6d z6dVar = (z6d) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                z6dVar.t = tL_messageMediaWidget;
                z6dVar.s = tL_messageMediaWidget.public_data_hash;
                c7d.a(z6dVar, c7d.D(tL_messageMediaWidget.chat_data), c7d.D(tL_messageMediaWidget.public_data));
                return;
            case 17:
                ((yn3) this.b).a(null, (TLRPC.TL_error) this.c);
                return;
            case 18:
                a();
                return;
            case 19:
                z6d z6dVar2 = (z6d) this.b;
                String str7 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = c7d.c;
                z6dVar2.B = true;
                String a = z6dVar2.a();
                if (str7 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str7));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                    }
                }
                j7d j7dVar4 = z6dVar2.v;
                if (j7dVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = qf6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    j7dVar4.s = str;
                    j7dVar4.t = jSONObject3;
                }
                xr9 xr9Var = z6dVar2.w;
                if (xr9Var != null && (j7dVar4 == null || j7dVar4.h <= 0)) {
                    xr9Var.q0("cached heights read");
                }
                if (z6dVar2.C) {
                    z6dVar2.C = false;
                    if (z6dVar2.z > 0 && j7dVar4 != null) {
                        c7d.B(z6dVar2);
                    }
                }
                c7d.o();
                return;
            case 20:
                TLObject tLObject2 = (TLObject) this.b;
                b7d b7dVar = (b7d) this.c;
                ConcurrentHashMap concurrentHashMap = c7d.a;
                TLRPC.messages_WidgetPublicData messages_widgetpublicdata = tLObject2 instanceof TLRPC.messages_WidgetPublicData ? (TLRPC.messages_WidgetPublicData) tLObject2 : null;
                b7dVar.f = 0;
                long j = b7dVar.b;
                int i6 = b7dVar.a;
                long j2 = b7dVar.c;
                HashMap hashMap2 = c7d.l;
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
                if (hashMap2.get(sb.toString()) == b7dVar) {
                    if (messages_widgetpublicdata != null) {
                        int i7 = messages_widgetpublicdata.period;
                        b7dVar.e = i7 <= 0 ? 30 : Math.max(5, Math.min(3600, i7));
                        if (messages_widgetpublicdata instanceof TLRPC.TL_messages_widgetPublicData) {
                            TLRPC.TL_messages_widgetPublicData tL_messages_widgetPublicData = (TLRPC.TL_messages_widgetPublicData) messages_widgetpublicdata;
                            long j3 = tL_messages_widgetPublicData.hash;
                            b7dVar.d = j3;
                            String str8 = tL_messages_widgetPublicData.data;
                            if (j2 != 0) {
                                String D = c7d.D(str8);
                                for (z6d z6dVar3 : concurrentHashMap.values()) {
                                    if (z6dVar3.o && z6dVar3.b == i6 && z6dVar3.n == j2) {
                                        z6dVar3.s = j3;
                                        c7d.a(z6dVar3, z6dVar3.q, D);
                                    }
                                }
                                TLRPC.UserFull Y1 = ah7.s1(i6).Y1(j2);
                                if (Y1 != null && (tL_botProfileWidget = Y1.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str8;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String D2 = c7d.D(str8);
                                for (z6d z6dVar4 : concurrentHashMap.values()) {
                                    if (z6dVar4.b == i6 && z6dVar4.l == j && !z6dVar4.k && (!TextUtils.equals(z6dVar4.r, D2) || z6dVar4.s != j3)) {
                                        z6dVar4.s = j3;
                                        c7d.a(z6dVar4, z6dVar4.q, D2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = z6dVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        long j4 = j3;
                                        pj7 a0 = pj7.a0(i6);
                                        a0.a.b(new yd2(a0, z6dVar4.d, z6dVar4.c, str8 == null ? "" : str8, j4, (String) null));
                                        j3 = j4;
                                    }
                                }
                            }
                        }
                    }
                    pl.f3(b7dVar.g, b7dVar.e * 1000);
                    return;
                }
                return;
            case 21:
                ((x) this.b).r((f7d) this.c, "did not make a session in 15000 ms");
                return;
            case 22:
                z zVar = (z) this.b;
                String str9 = (String) this.c;
                if (zVar.A || (j7dVar = zVar.R) == null || (o7dVar = j7dVar.g) == null) {
                    return;
                }
                if (o7dVar.F || (o7dVar.w && o7dVar.E)) {
                    o7dVar.a.setCursor(str9);
                    return;
                }
                return;
            case 23:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (j7dVar2 = zVar2.R) == null || j7dVar2.d == null) {
                    return;
                }
                z6d g = c7d.g(j7dVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            xr9 xr9Var2 = g.y;
                            if (xr9Var2 != null) {
                                view = xr9Var2.Y;
                            } else {
                                qs0 qs0Var = g.p;
                                if (qs0Var != null) {
                                    view = qs0Var.h;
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
                if (TextUtils.isEmpty(optString3) || c7d.i || (S = LaunchActivity.S()) == null || S.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = S.getParentActivity();
                if (equals) {
                    l11.u(parentActivity2, optString3);
                    return;
                }
                c7d.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.S = qf6.M0(2131742414, null);
                alertDialog$Builder.a.U = qf6.a0(null, null, 2131742415, optString3);
                alertDialog$Builder.j(qf6.M0(2131747531, null), new k2a(parentActivity2, optString3, (byte) 28));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.setOnDismissListener(new h5((byte) 7));
                if (S.showDialog(qdVar) == null) {
                    c7d.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (j7dVar3 = zVar3.R) == null) {
                    return;
                }
                j7dVar3.g(zVar3.U);
                return;
        }
    }
}
