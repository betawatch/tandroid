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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ryc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ryc(int[] iArr, ConnectionsManager connectionsManager) {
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
        rg7 rg7Var = (rg7) this.b;
        e3d e3dVar = (e3d) this.c;
        long j = e3dVar.c;
        int i = e3dVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = rg7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = rg7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            rg7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            gl.d3(new ryc(e3dVar, objArr, (byte) 17));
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
            f3d k = h3d.k(e3dVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        gl.d3(new ryc(e3dVar, objArr2, (byte) 17));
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
        qm1 qm1Var;
        InputStream inputStream;
        String str;
        StringBuilder sb;
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        n3d n3dVar;
        s3d s3dVar;
        n3d n3dVar2;
        e S;
        n3d n3dVar3;
        byte b = 2;
        TLRPC.WebPage webPage2 = null;
        r5 = null;
        r5 = null;
        View view = null;
        switch (this.a) {
            case 0:
                syc sycVar = (syc) this.b;
                int[] iArr = (int[]) this.c;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    sycVar.a.D0(true);
                    return;
                }
                return;
            case 1:
                yyc yycVar = (yyc) this.b;
                String str2 = (String) this.c;
                yycVar.d.clear();
                yycVar.e.clear();
                yycVar.f = true;
                yycVar.F(str2, "", true);
                yycVar.h = str2;
                yycVar.f();
                yycVar.E = null;
                return;
            case 2:
                yyc yycVar2 = (yyc) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = yycVar2.F;
                i = ((e) wallpapersListActivity).currentAccount;
                ce7.s1(i).j4(tL_contacts_resolvedPeer.users, false);
                i2 = ((e) wallpapersListActivity).currentAccount;
                ce7.s1(i2).c4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str3 = yycVar2.y;
                yycVar2.y = null;
                yycVar2.F(str3, "", false);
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
                ((wt) this.b).g0.a((Integer) this.c);
                return;
            case 5:
                a8 a8Var = (a8) this.b;
                a8Var.setEnabled(((m0d) this.c).b() != null);
                a8Var.animate().alpha(a8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            case 6:
                f0d f0dVar = (f0d) this.b;
                String str4 = (String) this.c;
                ce7 messagesController = f0dVar.getMessagesController();
                messagesController.getClass();
                TL_account.toggleWebBrowserSettingsException togglewebbrowsersettingsexception = new TL_account.toggleWebBrowserSettingsException();
                togglewebbrowsersettingsexception.url = str4;
                togglewebbrowsersettingsexception.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(togglewebbrowsersettingsexception, new m97(messagesController, b));
                f0dVar.a.g3.O(true);
                return;
            case 7:
                m0d m0dVar = (m0d) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i5 = m0dVar.a;
                m0dVar.g = true;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    ce7.s1(i5).j4(tL_messages_webPage.users, false);
                    ce7.s1(i5).c4(tL_messages_webPage.chats, false);
                    webPage = tL_messages_webPage.webpage;
                    m0dVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            m0dVar.h = webPage;
                        }
                    }
                    m0dVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    m0dVar.h = null;
                }
                if (!kha.t0 && webPage2 != null && (qm1Var = m0dVar.l) != null) {
                    qm1Var.run();
                }
                m0dVar.c();
                return;
            case 8:
                ((m0d) this.b).m.remove((ryc) this.c);
                return;
            case 9:
                final d1d d1dVar = (d1d) this.b;
                d1dVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: c1d
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str5 = (String) obj;
                        d1d d1dVar2 = d1d.this;
                        String[] strArr = d1dVar2.c;
                        strArr[0] = strArr[0].replace(d1dVar2.d, "/signature/".concat(str5.substring(1, str5.length() - 1)));
                        d1dVar2.b.countDown();
                    }
                });
                return;
            case 10:
                m1d m1dVar = (m1d) this.b;
                l1d l1dVar = (l1d) this.c;
                m1dVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = l1dVar.b.getInputStream();
                } catch (Exception unused) {
                    m1dVar.d(l1dVar, true);
                    return;
                }
                while (true) {
                    synchronized (m1dVar.a) {
                        while (!m1dVar.u && m1dVar.m.get(Integer.valueOf(l1dVar.a)) == l1dVar && (!m1dVar.t || !l1dVar.e || l1dVar.c == 0)) {
                            m1dVar.a.wait();
                        }
                        if (!m1dVar.u && m1dVar.m.get(Integer.valueOf(l1dVar.a)) == l1dVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, l1dVar.c));
                            if (read < 0) {
                                m1dVar.d(l1dVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (m1dVar.a) {
                                    if (!m1dVar.u && m1dVar.m.get(Integer.valueOf(l1dVar.a)) == l1dVar && m1dVar.t) {
                                        l1dVar.c -= read;
                                        m1dVar.n(2, l1dVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        m1dVar.d(l1dVar, true);
                        return;
                    }
                }
                return;
            case 11:
                m1d m1dVar2 = (m1d) this.b;
                String str5 = (String) this.c;
                m1dVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str5.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        m1dVar2.h();
                    } else {
                        m1dVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    yc4.g(e, true);
                    m1dVar2.h();
                    return;
                }
            case 12:
                ((m1d) this.b).m((byte[]) this.c);
                return;
            case 13:
                f2d f2dVar = (f2d) this.b;
                String str6 = (String) this.c;
                g2d g2dVar = f2dVar.a;
                Activity parentActivity = g2dVar.getParentActivity();
                y57 y57Var = g2dVar.n;
                if (parentActivity != null) {
                    if (g11.a) {
                        yc4.b(str6);
                    }
                    str6.getClass();
                    if (str6.equals("share_game")) {
                        y57Var.k.with_my_score = false;
                    } else if (str6.equals("share_score")) {
                        y57Var.k.with_my_score = true;
                    }
                    g2dVar.showDialog(xga.H0(g2dVar.getParentActivity(), y57Var, null, false, g2dVar.h));
                    return;
                }
                return;
            case 14:
                e3d e3dVar = (e3d) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                e3dVar.t = tL_messageMediaWidget;
                e3dVar.s = tL_messageMediaWidget.public_data_hash;
                h3d.a(e3dVar, h3d.D(tL_messageMediaWidget.chat_data), h3d.D(tL_messageMediaWidget.public_data));
                return;
            case 15:
                ((km3) this.b).a(null, (TLRPC.TL_error) this.c);
                return;
            case 16:
                a();
                return;
            case 17:
                e3d e3dVar2 = (e3d) this.b;
                String str7 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = h3d.c;
                e3dVar2.B = true;
                String a = e3dVar2.a();
                if (str7 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str7));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        yc4.g(e2, true);
                    }
                }
                n3d n3dVar4 = e3dVar2.v;
                if (n3dVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = sc6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    n3dVar4.s = str;
                    n3dVar4.t = jSONObject3;
                }
                vo9 vo9Var = e3dVar2.w;
                if (vo9Var != null && (n3dVar4 == null || n3dVar4.h <= 0)) {
                    vo9Var.o0("cached heights read");
                }
                if (e3dVar2.C) {
                    e3dVar2.C = false;
                    if (e3dVar2.z > 0 && n3dVar4 != null) {
                        h3d.B(e3dVar2);
                    }
                }
                h3d.o();
                return;
            case 18:
                TLObject tLObject2 = (TLObject) this.b;
                g3d g3dVar = (g3d) this.c;
                ConcurrentHashMap concurrentHashMap = h3d.a;
                TLRPC.messages_WidgetPublicData messages_widgetpublicdata = tLObject2 instanceof TLRPC.messages_WidgetPublicData ? (TLRPC.messages_WidgetPublicData) tLObject2 : null;
                g3dVar.f = 0;
                long j = g3dVar.b;
                int i6 = g3dVar.a;
                long j2 = g3dVar.c;
                HashMap hashMap2 = h3d.l;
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
                if (hashMap2.get(sb.toString()) == g3dVar) {
                    if (messages_widgetpublicdata != null) {
                        int i7 = messages_widgetpublicdata.period;
                        g3dVar.e = i7 <= 0 ? 30 : Math.max(5, Math.min(3600, i7));
                        if (messages_widgetpublicdata instanceof TLRPC.TL_messages_widgetPublicData) {
                            TLRPC.TL_messages_widgetPublicData tL_messages_widgetPublicData = (TLRPC.TL_messages_widgetPublicData) messages_widgetpublicdata;
                            long j3 = tL_messages_widgetPublicData.hash;
                            g3dVar.d = j3;
                            String str8 = tL_messages_widgetPublicData.data;
                            if (j2 != 0) {
                                String D = h3d.D(str8);
                                for (e3d e3dVar3 : concurrentHashMap.values()) {
                                    if (e3dVar3.o && e3dVar3.b == i6 && e3dVar3.n == j2) {
                                        e3dVar3.s = j3;
                                        h3d.a(e3dVar3, e3dVar3.q, D);
                                    }
                                }
                                TLRPC.UserFull Y1 = ce7.s1(i6).Y1(j2);
                                if (Y1 != null && (tL_botProfileWidget = Y1.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str8;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String D2 = h3d.D(str8);
                                for (e3d e3dVar4 : concurrentHashMap.values()) {
                                    if (e3dVar4.b == i6 && e3dVar4.l == j && !e3dVar4.k && (!TextUtils.equals(e3dVar4.r, D2) || e3dVar4.s != j3)) {
                                        e3dVar4.s = j3;
                                        h3d.a(e3dVar4, e3dVar4.q, D2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = e3dVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        long j4 = j3;
                                        rg7 a0 = rg7.a0(i6);
                                        a0.a.c(new qc2(a0, e3dVar4.d, e3dVar4.c, str8 == null ? "" : str8, j4, (String) null));
                                        j3 = j4;
                                    }
                                }
                            }
                        }
                    }
                    gl.e3(g3dVar.g, g3dVar.e * 1000);
                    return;
                }
                return;
            case 19:
                ((x) this.b).q((k3d) this.c, "did not make a session in 15000 ms");
                return;
            case 20:
                z zVar = (z) this.b;
                String str9 = (String) this.c;
                if (zVar.A || (n3dVar = zVar.R) == null || (s3dVar = n3dVar.g) == null) {
                    return;
                }
                if (s3dVar.F || (s3dVar.w && s3dVar.E)) {
                    s3dVar.a.setCursor(str9);
                    return;
                }
                return;
            case 21:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (n3dVar2 = zVar2.R) == null || n3dVar2.d == null) {
                    return;
                }
                e3d g = h3d.g(n3dVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            vo9 vo9Var2 = g.y;
                            if (vo9Var2 != null) {
                                view = vo9Var2.W;
                            } else {
                                sr0 sr0Var = g.p;
                                if (sr0Var != null) {
                                    view = sr0Var.h;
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
                if (TextUtils.isEmpty(optString3) || h3d.i || (S = LaunchActivity.S()) == null || S.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = S.getParentActivity();
                if (equals) {
                    n01.u(parentActivity2, optString3);
                    return;
                }
                h3d.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.S = sc6.M0(2131742495, null);
                alertDialog$Builder.a.U = sc6.a0(null, null, 2131742496, optString3);
                alertDialog$Builder.j(sc6.M0(2131747536, null), new kz9(parentActivity2, optString3, (byte) 28));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.setOnDismissListener(new h5((byte) 7));
                if (S.showDialog(hdVar) == null) {
                    h3d.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (n3dVar3 = zVar3.R) == null) {
                    return;
                }
                n3dVar3.g(zVar3.U);
                return;
        }
    }

    public /* synthetic */ ryc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
