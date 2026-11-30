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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uyc(Object obj, Object obj2, byte b) {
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
        uh7 uh7Var = (uh7) this.b;
        w4d w4dVar = (w4d) this.c;
        long j = w4dVar.c;
        int i = w4dVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = uh7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = uh7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            uh7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            hl.d3(new uyc(w4dVar, objArr, (byte) 18));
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
            x4d k = z4d.k(w4dVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        hl.d3(new uyc(w4dVar, objArr2, (byte) 18));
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
        f5d f5dVar;
        k5d k5dVar;
        f5d f5dVar2;
        e S;
        f5d f5dVar3;
        byte b = 2;
        TLRPC.WebPage webPage2 = null;
        r5 = null;
        r5 = null;
        View view = null;
        switch (this.a) {
            case 0:
                ((ViewGroup) this.c).removeView(((xyc) this.b).h);
                return;
            case 1:
                j0d j0dVar = (j0d) this.b;
                int[] iArr = (int[]) this.c;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    j0dVar.a.D0(true);
                    return;
                }
                return;
            case 2:
                p0d p0dVar = (p0d) this.b;
                String str2 = (String) this.c;
                p0dVar.d.clear();
                p0dVar.e.clear();
                p0dVar.f = true;
                p0dVar.F(str2, "", true);
                p0dVar.h = str2;
                p0dVar.f();
                p0dVar.E = null;
                return;
            case 3:
                p0d p0dVar2 = (p0d) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = p0dVar2.F;
                i = ((e) wallpapersListActivity).currentAccount;
                ef7.s1(i).j4(tL_contacts_resolvedPeer.users, false);
                i2 = ((e) wallpapersListActivity).currentAccount;
                ef7.s1(i2).c4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str3 = p0dVar2.y;
                p0dVar2.y = null;
                p0dVar2.F(str3, "", false);
                return;
            case 4:
                int[] iArr2 = (int[]) this.b;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.c;
                int i4 = iArr2[0];
                if (i4 != 0) {
                    connectionsManager.cancelRequest(i4, true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 5:
                ((wt) this.b).g0.a((Integer) this.c);
                return;
            case 6:
                a8 a8Var = (a8) this.b;
                a8Var.setEnabled(((e2d) this.c).b() != null);
                a8Var.animate().alpha(a8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            case 7:
                x1d x1dVar = (x1d) this.b;
                String str4 = (String) this.c;
                ef7 messagesController = x1dVar.getMessagesController();
                messagesController.getClass();
                TL_account.toggleWebBrowserSettingsException togglewebbrowsersettingsexception = new TL_account.toggleWebBrowserSettingsException();
                togglewebbrowsersettingsexception.url = str4;
                togglewebbrowsersettingsexception.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(togglewebbrowsersettingsexception, new oa7(messagesController, b));
                x1dVar.a.g3.O(true);
                return;
            case 8:
                e2d e2dVar = (e2d) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i5 = e2dVar.a;
                e2dVar.g = true;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    ef7.s1(i5).j4(tL_messages_webPage.users, false);
                    ef7.s1(i5).c4(tL_messages_webPage.chats, false);
                    webPage = tL_messages_webPage.webpage;
                    e2dVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            e2dVar.h = webPage;
                        }
                    }
                    e2dVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    e2dVar.h = null;
                }
                if (!qia.t0 && webPage2 != null && (qm1Var = e2dVar.l) != null) {
                    qm1Var.run();
                }
                e2dVar.c();
                return;
            case 9:
                ((e2d) this.b).m.remove((uyc) this.c);
                return;
            case 10:
                final v2d v2dVar = (v2d) this.b;
                v2dVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: u2d
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str5 = (String) obj;
                        v2d v2dVar2 = v2d.this;
                        String[] strArr = v2dVar2.c;
                        strArr[0] = strArr[0].replace(v2dVar2.d, "/signature/".concat(str5.substring(1, str5.length() - 1)));
                        v2dVar2.b.countDown();
                    }
                });
                return;
            case 11:
                e3d e3dVar = (e3d) this.b;
                d3d d3dVar = (d3d) this.c;
                e3dVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = d3dVar.b.getInputStream();
                } catch (Exception unused) {
                    e3dVar.d(d3dVar, true);
                    return;
                }
                while (true) {
                    synchronized (e3dVar.a) {
                        while (!e3dVar.u && e3dVar.m.get(Integer.valueOf(d3dVar.a)) == d3dVar && (!e3dVar.t || !d3dVar.e || d3dVar.c == 0)) {
                            e3dVar.a.wait();
                        }
                        if (!e3dVar.u && e3dVar.m.get(Integer.valueOf(d3dVar.a)) == d3dVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, d3dVar.c));
                            if (read < 0) {
                                e3dVar.d(d3dVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (e3dVar.a) {
                                    if (!e3dVar.u && e3dVar.m.get(Integer.valueOf(d3dVar.a)) == d3dVar && e3dVar.t) {
                                        d3dVar.c -= read;
                                        e3dVar.n(2, d3dVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        e3dVar.d(d3dVar, true);
                        return;
                    }
                }
                return;
            case 12:
                e3d e3dVar2 = (e3d) this.b;
                String str5 = (String) this.c;
                e3dVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str5.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        e3dVar2.h();
                    } else {
                        e3dVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    ed4.g(e, true);
                    e3dVar2.h();
                    return;
                }
            case 13:
                ((e3d) this.b).m((byte[]) this.c);
                return;
            case 14:
                w3d w3dVar = (w3d) this.b;
                String str6 = (String) this.c;
                x3d x3dVar = w3dVar.a;
                Activity parentActivity = x3dVar.getParentActivity();
                a77 a77Var = x3dVar.n;
                if (parentActivity != null) {
                    if (g11.a) {
                        ed4.b(str6);
                    }
                    str6.getClass();
                    if (str6.equals("share_game")) {
                        a77Var.k.with_my_score = false;
                    } else if (str6.equals("share_score")) {
                        a77Var.k.with_my_score = true;
                    }
                    x3dVar.showDialog(dia.H0(x3dVar.getParentActivity(), a77Var, null, false, x3dVar.h));
                    return;
                }
                return;
            case 15:
                w4d w4dVar = (w4d) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                w4dVar.t = tL_messageMediaWidget;
                w4dVar.s = tL_messageMediaWidget.public_data_hash;
                z4d.a(w4dVar, z4d.D(tL_messageMediaWidget.chat_data), z4d.D(tL_messageMediaWidget.public_data));
                return;
            case 16:
                ((mm3) this.b).a(null, (TLRPC.TL_error) this.c);
                return;
            case 17:
                a();
                return;
            case 18:
                w4d w4dVar2 = (w4d) this.b;
                String str7 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = z4d.c;
                w4dVar2.B = true;
                String a = w4dVar2.a();
                if (str7 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str7));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                    }
                }
                f5d f5dVar4 = w4dVar2.v;
                if (f5dVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = xd6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    f5dVar4.s = str;
                    f5dVar4.t = jSONObject3;
                }
                dq9 dq9Var = w4dVar2.w;
                if (dq9Var != null && (f5dVar4 == null || f5dVar4.h <= 0)) {
                    dq9Var.q0("cached heights read");
                }
                if (w4dVar2.C) {
                    w4dVar2.C = false;
                    if (w4dVar2.z > 0 && f5dVar4 != null) {
                        z4d.B(w4dVar2);
                    }
                }
                z4d.o();
                return;
            case 19:
                TLObject tLObject2 = (TLObject) this.b;
                y4d y4dVar = (y4d) this.c;
                ConcurrentHashMap concurrentHashMap = z4d.a;
                TLRPC.messages_WidgetPublicData messages_widgetpublicdata = tLObject2 instanceof TLRPC.messages_WidgetPublicData ? (TLRPC.messages_WidgetPublicData) tLObject2 : null;
                y4dVar.f = 0;
                long j = y4dVar.b;
                int i6 = y4dVar.a;
                long j2 = y4dVar.c;
                HashMap hashMap2 = z4d.l;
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
                if (hashMap2.get(sb.toString()) == y4dVar) {
                    if (messages_widgetpublicdata != null) {
                        int i7 = messages_widgetpublicdata.period;
                        y4dVar.e = i7 <= 0 ? 30 : Math.max(5, Math.min(3600, i7));
                        if (messages_widgetpublicdata instanceof TLRPC.TL_messages_widgetPublicData) {
                            TLRPC.TL_messages_widgetPublicData tL_messages_widgetPublicData = (TLRPC.TL_messages_widgetPublicData) messages_widgetpublicdata;
                            long j3 = tL_messages_widgetPublicData.hash;
                            y4dVar.d = j3;
                            String str8 = tL_messages_widgetPublicData.data;
                            if (j2 != 0) {
                                String D = z4d.D(str8);
                                for (w4d w4dVar3 : concurrentHashMap.values()) {
                                    if (w4dVar3.o && w4dVar3.b == i6 && w4dVar3.n == j2) {
                                        w4dVar3.s = j3;
                                        z4d.a(w4dVar3, w4dVar3.q, D);
                                    }
                                }
                                TLRPC.UserFull Y1 = ef7.s1(i6).Y1(j2);
                                if (Y1 != null && (tL_botProfileWidget = Y1.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str8;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String D2 = z4d.D(str8);
                                for (w4d w4dVar4 : concurrentHashMap.values()) {
                                    if (w4dVar4.b == i6 && w4dVar4.l == j && !w4dVar4.k && (!TextUtils.equals(w4dVar4.r, D2) || w4dVar4.s != j3)) {
                                        w4dVar4.s = j3;
                                        z4d.a(w4dVar4, w4dVar4.q, D2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = w4dVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        long j4 = j3;
                                        uh7 a0 = uh7.a0(i6);
                                        a0.a.c(new rc2(a0, w4dVar4.d, w4dVar4.c, str8 == null ? "" : str8, j4, (String) null));
                                        j3 = j4;
                                    }
                                }
                            }
                        }
                    }
                    hl.e3(y4dVar.g, y4dVar.e * 1000);
                    return;
                }
                return;
            case 20:
                ((x) this.b).q((c5d) this.c, "did not make a session in 15000 ms");
                return;
            case 21:
                z zVar = (z) this.b;
                String str9 = (String) this.c;
                if (zVar.A || (f5dVar = zVar.R) == null || (k5dVar = f5dVar.g) == null) {
                    return;
                }
                if (k5dVar.F || (k5dVar.w && k5dVar.E)) {
                    k5dVar.a.setCursor(str9);
                    return;
                }
                return;
            case 22:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (f5dVar2 = zVar2.R) == null || f5dVar2.d == null) {
                    return;
                }
                w4d g = z4d.g(f5dVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            dq9 dq9Var2 = g.y;
                            if (dq9Var2 != null) {
                                view = dq9Var2.Y;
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
                if (TextUtils.isEmpty(optString3) || z4d.i || (S = LaunchActivity.S()) == null || S.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = S.getParentActivity();
                if (equals) {
                    n01.u(parentActivity2, optString3);
                    return;
                }
                z4d.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.S = xd6.M0(2131742422, null);
                alertDialog$Builder.a.U = xd6.a0(null, null, 2131742423, optString3);
                alertDialog$Builder.j(xd6.M0(2131747536, null), new r0a(parentActivity2, optString3, (byte) 28));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                id idVar = alertDialog$Builder.a;
                idVar.setOnDismissListener(new h5((byte) 7));
                if (S.showDialog(idVar) == null) {
                    z4d.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (f5dVar3 = zVar3.R) == null) {
                    return;
                }
                f5dVar3.g(zVar3.U);
                return;
        }
    }
}
