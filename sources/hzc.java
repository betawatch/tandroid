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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hzc(TLObject tLObject, q3d q3dVar) {
        this.a = (byte) 16;
        this.c = tLObject;
        this.b = q3dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        SQLiteCursor sQLiteCursor;
        ArrayList arrayList;
        nh7 nh7Var = (nh7) this.b;
        o3d o3dVar = (o3d) this.c;
        long j = o3dVar.c;
        int i = o3dVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = nh7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = nh7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            nh7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            hm.c3(new hzc(o3dVar, objArr, (byte) 15));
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
            p3d k = r3d.k(o3dVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        hm.c3(new hzc(o3dVar, objArr2, (byte) 15));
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
        on1 on1Var;
        InputStream inputStream;
        String str;
        StringBuilder sb;
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        y3d y3dVar;
        d4d d4dVar;
        y3d y3dVar2;
        e S;
        y3d y3dVar3;
        byte b = 2;
        TLRPC.WebPage webPage2 = null;
        r5 = null;
        r5 = null;
        View view = null;
        switch (this.a) {
            case 0:
                izc izcVar = (izc) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = izcVar.F;
                i = ((e) wallpapersListActivity).currentAccount;
                ye7.t1(i).k4(tL_contacts_resolvedPeer.users, false);
                i2 = ((e) wallpapersListActivity).currentAccount;
                ye7.t1(i2).d4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str2 = izcVar.y;
                izcVar.y = null;
                izcVar.F(str2, "", false);
                return;
            case 1:
                int[] iArr = (int[]) this.b;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.c;
                int i3 = iArr[0];
                if (i3 != 0) {
                    connectionsManager.cancelRequest(i3, true);
                    iArr[0] = 0;
                    return;
                }
                return;
            case 2:
                ((wu) this.b).g0.a((Integer) this.c);
                return;
            case 3:
                a8 a8Var = (a8) this.b;
                a8Var.setEnabled(((x0d) this.c).b() != null);
                a8Var.animate().alpha(a8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            case 4:
                q0d q0dVar = (q0d) this.b;
                String str3 = (String) this.c;
                ye7 messagesController = q0dVar.getMessagesController();
                messagesController.getClass();
                TL_account.toggleWebBrowserSettingsException togglewebbrowsersettingsexception = new TL_account.toggleWebBrowserSettingsException();
                togglewebbrowsersettingsexception.url = str3;
                togglewebbrowsersettingsexception.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(togglewebbrowsersettingsexception, new ia7(messagesController, b));
                q0dVar.a.g3.O(true);
                return;
            case 5:
                x0d x0dVar = (x0d) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i4 = x0dVar.a;
                x0dVar.g = true;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    ye7.t1(i4).k4(tL_messages_webPage.users, false);
                    ye7.t1(i4).d4(tL_messages_webPage.chats, false);
                    webPage = tL_messages_webPage.webpage;
                    x0dVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            x0dVar.h = webPage;
                        }
                    }
                    x0dVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    x0dVar.h = null;
                }
                if (!rha.t0 && webPage2 != null && (on1Var = x0dVar.l) != null) {
                    on1Var.run();
                }
                x0dVar.c();
                return;
            case 6:
                ((x0d) this.b).m.remove((hzc) this.c);
                return;
            case 7:
                final o1d o1dVar = (o1d) this.b;
                o1dVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: n1d
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str4 = (String) obj;
                        o1d o1dVar2 = o1d.this;
                        String[] strArr = o1dVar2.c;
                        strArr[0] = strArr[0].replace(o1dVar2.d, "/signature/".concat(str4.substring(1, str4.length() - 1)));
                        o1dVar2.b.countDown();
                    }
                });
                return;
            case 8:
                x1d x1dVar = (x1d) this.b;
                w1d w1dVar = (w1d) this.c;
                x1dVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = w1dVar.b.getInputStream();
                } catch (Exception unused) {
                    x1dVar.d(w1dVar, true);
                    return;
                }
                while (true) {
                    synchronized (x1dVar.a) {
                        while (!x1dVar.u && x1dVar.m.get(Integer.valueOf(w1dVar.a)) == w1dVar && (!x1dVar.t || !w1dVar.e || w1dVar.c == 0)) {
                            x1dVar.a.wait();
                        }
                        if (!x1dVar.u && x1dVar.m.get(Integer.valueOf(w1dVar.a)) == w1dVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, w1dVar.c));
                            if (read < 0) {
                                x1dVar.d(w1dVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (x1dVar.a) {
                                    if (!x1dVar.u && x1dVar.m.get(Integer.valueOf(w1dVar.a)) == w1dVar && x1dVar.t) {
                                        w1dVar.c -= read;
                                        x1dVar.n(2, w1dVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        x1dVar.d(w1dVar, true);
                        return;
                    }
                }
                return;
            case 9:
                x1d x1dVar2 = (x1d) this.b;
                String str4 = (String) this.c;
                x1dVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str4.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        x1dVar2.h();
                    } else {
                        x1dVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    fd4.g(e, true);
                    x1dVar2.h();
                    return;
                }
            case 10:
                ((x1d) this.b).m((byte[]) this.c);
                return;
            case 11:
                p2d p2dVar = (p2d) this.b;
                String str5 = (String) this.c;
                q2d q2dVar = p2dVar.a;
                Activity parentActivity = q2dVar.getParentActivity();
                s67 s67Var = q2dVar.n;
                if (parentActivity != null) {
                    if (f21.a) {
                        fd4.b(str5);
                    }
                    str5.getClass();
                    if (str5.equals("share_game")) {
                        s67Var.k.with_my_score = false;
                    } else if (str5.equals("share_score")) {
                        s67Var.k.with_my_score = true;
                    }
                    q2dVar.showDialog(dha.H0(q2dVar.getParentActivity(), s67Var, null, false, q2dVar.h));
                    return;
                }
                return;
            case 12:
                o3d o3dVar = (o3d) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                o3dVar.t = tL_messageMediaWidget;
                o3dVar.s = tL_messageMediaWidget.public_data_hash;
                r3d.a(o3dVar, r3d.D(tL_messageMediaWidget.chat_data), r3d.D(tL_messageMediaWidget.public_data));
                return;
            case 13:
                ((hn3) this.b).a(null, (TLRPC.TL_error) this.c);
                return;
            case 14:
                a();
                return;
            case 15:
                o3d o3dVar2 = (o3d) this.b;
                String str6 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = r3d.c;
                o3dVar2.B = true;
                String a = o3dVar2.a();
                if (str6 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str6));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                    }
                }
                y3d y3dVar4 = o3dVar2.v;
                if (y3dVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = nd6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    y3dVar4.s = str;
                    y3dVar4.t = jSONObject3;
                }
                fp9 fp9Var = o3dVar2.w;
                if (fp9Var != null && (y3dVar4 == null || y3dVar4.h <= 0)) {
                    fp9Var.o0("cached heights read");
                }
                if (o3dVar2.C) {
                    o3dVar2.C = false;
                    if (o3dVar2.z > 0 && y3dVar4 != null) {
                        r3d.B(o3dVar2);
                    }
                }
                r3d.o();
                return;
            case 16:
                TLObject tLObject2 = (TLObject) this.c;
                q3d q3dVar = (q3d) this.b;
                ConcurrentHashMap concurrentHashMap = r3d.a;
                TLRPC.messages_WidgetPublicData messages_widgetpublicdata = tLObject2 instanceof TLRPC.messages_WidgetPublicData ? (TLRPC.messages_WidgetPublicData) tLObject2 : null;
                q3dVar.f = 0;
                long j = q3dVar.b;
                int i5 = q3dVar.a;
                long j2 = q3dVar.c;
                HashMap hashMap2 = r3d.l;
                if (j2 != 0) {
                    sb = new StringBuilder();
                    sb.append(i5);
                    sb.append("/bot");
                    sb.append(j2);
                } else {
                    sb = new StringBuilder();
                    sb.append(i5);
                    sb.append("/");
                    sb.append(j);
                }
                if (hashMap2.get(sb.toString()) == q3dVar) {
                    if (messages_widgetpublicdata != null) {
                        int i6 = messages_widgetpublicdata.period;
                        q3dVar.e = i6 <= 0 ? 30 : Math.max(5, Math.min(3600, i6));
                        if (messages_widgetpublicdata instanceof TLRPC.TL_messages_widgetPublicData) {
                            TLRPC.TL_messages_widgetPublicData tL_messages_widgetPublicData = (TLRPC.TL_messages_widgetPublicData) messages_widgetpublicdata;
                            long j3 = tL_messages_widgetPublicData.hash;
                            q3dVar.d = j3;
                            String str7 = tL_messages_widgetPublicData.data;
                            if (j2 != 0) {
                                String D = r3d.D(str7);
                                for (o3d o3dVar3 : concurrentHashMap.values()) {
                                    if (o3dVar3.o && o3dVar3.b == i5 && o3dVar3.n == j2) {
                                        o3dVar3.s = j3;
                                        r3d.a(o3dVar3, o3dVar3.q, D);
                                    }
                                }
                                TLRPC.UserFull Z1 = ye7.t1(i5).Z1(j2);
                                if (Z1 != null && (tL_botProfileWidget = Z1.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str7;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String D2 = r3d.D(str7);
                                for (o3d o3dVar4 : concurrentHashMap.values()) {
                                    if (o3dVar4.b == i5 && o3dVar4.l == j && !o3dVar4.k && (!TextUtils.equals(o3dVar4.r, D2) || o3dVar4.s != j3)) {
                                        o3dVar4.s = j3;
                                        r3d.a(o3dVar4, o3dVar4.q, D2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = o3dVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        long j4 = j3;
                                        nh7 a0 = nh7.a0(i5);
                                        a0.a.c(new nd2(a0, o3dVar4.d, o3dVar4.c, str7 == null ? "" : str7, j4, (String) null));
                                        j3 = j4;
                                    }
                                }
                            }
                        }
                    }
                    hm.d3(q3dVar.g, q3dVar.e * 1000);
                    return;
                }
                return;
            case 17:
                ((x) this.b).q((u3d) this.c, "did not make a session in 15000 ms");
                return;
            case 18:
                z zVar = (z) this.b;
                String str8 = (String) this.c;
                if (zVar.A || (y3dVar = zVar.R) == null || (d4dVar = y3dVar.g) == null) {
                    return;
                }
                if (d4dVar.F || (d4dVar.w && d4dVar.E)) {
                    d4dVar.a.setCursor(str8);
                    return;
                }
                return;
            case 19:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (y3dVar2 = zVar2.R) == null || y3dVar2.d == null) {
                    return;
                }
                o3d g = r3d.g(y3dVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            fp9 fp9Var2 = g.y;
                            if (fp9Var2 != null) {
                                view = fp9Var2.W;
                            } else {
                                ss0 ss0Var = g.p;
                                if (ss0Var != null) {
                                    view = ss0Var.h;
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
                if (TextUtils.isEmpty(optString3) || r3d.i || (S = LaunchActivity.S()) == null || S.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = S.getParentActivity();
                if (equals) {
                    m11.u(parentActivity2, optString3);
                    return;
                }
                r3d.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.S = nd6.M0(2131742471, null);
                alertDialog$Builder.a.U = nd6.a0(null, null, 2131742472, optString3);
                alertDialog$Builder.j(nd6.M0(2131747512, null), new sz9(parentActivity2, optString3, (byte) 28));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.setOnDismissListener(new h5((byte) 7));
                if (S.showDialog(ieVar) == null) {
                    r3d.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (y3dVar3 = zVar3.R) == null) {
                    return;
                }
                y3dVar3.g(zVar3.U);
                return;
        }
    }

    public /* synthetic */ hzc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
