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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pzc(Object obj, Object obj2, byte b) {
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
        oj7 oj7Var = (oj7) this.b;
        x6d x6dVar = (x6d) this.c;
        long j = x6dVar.c;
        int i = x6dVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = oj7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = oj7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            oj7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            ol.d3(new pzc(x6dVar, objArr, (byte) 19));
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
            y6d k = b7d.k(x6dVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        ol.d3(new pzc(x6dVar, objArr2, (byte) 19));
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
        pn1 pn1Var;
        InputStream inputStream;
        String str;
        StringBuilder sb;
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        i7d i7dVar;
        n7d n7dVar;
        i7d i7dVar2;
        e S;
        i7d i7dVar3;
        byte b = 2;
        TLRPC.WebPage webPage2 = null;
        r5 = null;
        r5 = null;
        View view = null;
        switch (this.a) {
            case 0:
                pd[] pdVarArr = (pd[]) this.b;
                Runnable runnable = (Runnable) this.c;
                pdVarArr[0].dismiss();
                runnable.run();
                return;
            case 1:
                ((ViewGroup) this.c).removeView(((v0d) this.b).h);
                return;
            case 2:
                l2d l2dVar = (l2d) this.b;
                int[] iArr = (int[]) this.c;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    l2dVar.a.E0(true);
                    return;
                }
                return;
            case 3:
                r2d r2dVar = (r2d) this.b;
                String str2 = (String) this.c;
                r2dVar.d.clear();
                r2dVar.e.clear();
                r2dVar.f = true;
                r2dVar.F(str2, "", true);
                r2dVar.h = str2;
                r2dVar.f();
                r2dVar.E = null;
                return;
            case 4:
                r2d r2dVar2 = (r2d) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = r2dVar2.F;
                i = ((e) wallpapersListActivity).currentAccount;
                yg7.s1(i).i4(tL_contacts_resolvedPeer.users, false);
                i2 = ((e) wallpapersListActivity).currentAccount;
                yg7.s1(i2).b4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str3 = r2dVar2.y;
                r2dVar2.y = null;
                r2dVar2.F(str3, "", false);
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
                ((iu) this.b).g0.a((Integer) this.c);
                return;
            case 7:
                a8 a8Var = (a8) this.b;
                a8Var.setEnabled(((g4d) this.c).b() != null);
                a8Var.animate().alpha(a8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            case 8:
                z3d z3dVar = (z3d) this.b;
                String str4 = (String) this.c;
                yg7 messagesController = z3dVar.getMessagesController();
                messagesController.getClass();
                TL_account.toggleWebBrowserSettingsException togglewebbrowsersettingsexception = new TL_account.toggleWebBrowserSettingsException();
                togglewebbrowsersettingsexception.url = str4;
                togglewebbrowsersettingsexception.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(togglewebbrowsersettingsexception, new hc7(messagesController, b));
                z3dVar.a.g3.O(true);
                return;
            case 9:
                g4d g4dVar = (g4d) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i5 = g4dVar.a;
                g4dVar.g = true;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    yg7.s1(i5).i4(tL_messages_webPage.users, false);
                    yg7.s1(i5).b4(tL_messages_webPage.chats, false);
                    webPage = tL_messages_webPage.webpage;
                    g4dVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            g4dVar.h = webPage;
                        }
                    }
                    g4dVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    g4dVar.h = null;
                }
                if (!lka.s0 && webPage2 != null && (pn1Var = g4dVar.l) != null) {
                    pn1Var.run();
                }
                g4dVar.c();
                return;
            case 10:
                ((g4d) this.b).m.remove((pzc) this.c);
                return;
            case 11:
                final x4d x4dVar = (x4d) this.b;
                x4dVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: w4d
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str5 = (String) obj;
                        x4d x4dVar2 = x4d.this;
                        String[] strArr = x4dVar2.c;
                        strArr[0] = strArr[0].replace(x4dVar2.d, "/signature/".concat(str5.substring(1, str5.length() - 1)));
                        x4dVar2.b.countDown();
                    }
                });
                return;
            case 12:
                g5d g5dVar = (g5d) this.b;
                f5d f5dVar = (f5d) this.c;
                g5dVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = f5dVar.b.getInputStream();
                } catch (Exception unused) {
                    g5dVar.d(f5dVar, true);
                    return;
                }
                while (true) {
                    synchronized (g5dVar.a) {
                        while (!g5dVar.u && g5dVar.m.get(Integer.valueOf(f5dVar.a)) == f5dVar && (!g5dVar.t || !f5dVar.e || f5dVar.c == 0)) {
                            g5dVar.a.wait();
                        }
                        if (!g5dVar.u && g5dVar.m.get(Integer.valueOf(f5dVar.a)) == f5dVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, f5dVar.c));
                            if (read < 0) {
                                g5dVar.d(f5dVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (g5dVar.a) {
                                    if (!g5dVar.u && g5dVar.m.get(Integer.valueOf(f5dVar.a)) == f5dVar && g5dVar.t) {
                                        f5dVar.c -= read;
                                        g5dVar.n(2, f5dVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        g5dVar.d(f5dVar, true);
                        return;
                    }
                }
                return;
            case 13:
                g5d g5dVar2 = (g5d) this.b;
                String str5 = (String) this.c;
                g5dVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str5.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        g5dVar2.h();
                    } else {
                        g5dVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    ue4.g(e, true);
                    g5dVar2.h();
                    return;
                }
            case 14:
                ((g5d) this.b).m((byte[]) this.c);
                return;
            case 15:
                y5d y5dVar = (y5d) this.b;
                String str6 = (String) this.c;
                z5d z5dVar = y5dVar.a;
                Activity parentActivity = z5dVar.getParentActivity();
                s87 s87Var = z5dVar.n;
                if (parentActivity != null) {
                    if (d21.a) {
                        ue4.b(str6);
                    }
                    str6.getClass();
                    if (str6.equals("share_game")) {
                        s87Var.k.with_my_score = false;
                    } else if (str6.equals("share_score")) {
                        s87Var.k.with_my_score = true;
                    }
                    z5dVar.showDialog(yja.B0(z5dVar.getParentActivity(), s87Var, null, false, z5dVar.h));
                    return;
                }
                return;
            case 16:
                x6d x6dVar = (x6d) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                x6dVar.t = tL_messageMediaWidget;
                x6dVar.s = tL_messageMediaWidget.public_data_hash;
                b7d.a(x6dVar, b7d.D(tL_messageMediaWidget.chat_data), b7d.D(tL_messageMediaWidget.public_data));
                return;
            case 17:
                ((xn3) this.b).a(null, (TLRPC.TL_error) this.c);
                return;
            case 18:
                a();
                return;
            case 19:
                x6d x6dVar2 = (x6d) this.b;
                String str7 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = b7d.c;
                x6dVar2.B = true;
                String a = x6dVar2.a();
                if (str7 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str7));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        ue4.g(e2, true);
                    }
                }
                i7d i7dVar4 = x6dVar2.v;
                if (i7dVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = of6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    i7dVar4.s = str;
                    i7dVar4.t = jSONObject3;
                }
                wr9 wr9Var = x6dVar2.w;
                if (wr9Var != null && (i7dVar4 == null || i7dVar4.h <= 0)) {
                    wr9Var.q0("cached heights read");
                }
                if (x6dVar2.C) {
                    x6dVar2.C = false;
                    if (x6dVar2.z > 0 && i7dVar4 != null) {
                        b7d.B(x6dVar2);
                    }
                }
                b7d.o();
                return;
            case 20:
                TLObject tLObject2 = (TLObject) this.b;
                a7d a7dVar = (a7d) this.c;
                ConcurrentHashMap concurrentHashMap = b7d.a;
                TLRPC.messages_WidgetPublicData messages_widgetpublicdata = tLObject2 instanceof TLRPC.messages_WidgetPublicData ? (TLRPC.messages_WidgetPublicData) tLObject2 : null;
                a7dVar.f = 0;
                long j = a7dVar.b;
                int i6 = a7dVar.a;
                long j2 = a7dVar.c;
                HashMap hashMap2 = b7d.l;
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
                if (hashMap2.get(sb.toString()) == a7dVar) {
                    if (messages_widgetpublicdata != null) {
                        int i7 = messages_widgetpublicdata.period;
                        a7dVar.e = i7 <= 0 ? 30 : Math.max(5, Math.min(3600, i7));
                        if (messages_widgetpublicdata instanceof TLRPC.TL_messages_widgetPublicData) {
                            TLRPC.TL_messages_widgetPublicData tL_messages_widgetPublicData = (TLRPC.TL_messages_widgetPublicData) messages_widgetpublicdata;
                            long j3 = tL_messages_widgetPublicData.hash;
                            a7dVar.d = j3;
                            String str8 = tL_messages_widgetPublicData.data;
                            if (j2 != 0) {
                                String D = b7d.D(str8);
                                for (x6d x6dVar3 : concurrentHashMap.values()) {
                                    if (x6dVar3.o && x6dVar3.b == i6 && x6dVar3.n == j2) {
                                        x6dVar3.s = j3;
                                        b7d.a(x6dVar3, x6dVar3.q, D);
                                    }
                                }
                                TLRPC.UserFull Y1 = yg7.s1(i6).Y1(j2);
                                if (Y1 != null && (tL_botProfileWidget = Y1.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str8;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String D2 = b7d.D(str8);
                                for (x6d x6dVar4 : concurrentHashMap.values()) {
                                    if (x6dVar4.b == i6 && x6dVar4.l == j && !x6dVar4.k && (!TextUtils.equals(x6dVar4.r, D2) || x6dVar4.s != j3)) {
                                        x6dVar4.s = j3;
                                        b7d.a(x6dVar4, x6dVar4.q, D2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = x6dVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        long j4 = j3;
                                        oj7 a0 = oj7.a0(i6);
                                        a0.a.c(new xd2(a0, x6dVar4.d, x6dVar4.c, str8 == null ? "" : str8, j4, (String) null));
                                        j3 = j4;
                                    }
                                }
                            }
                        }
                    }
                    ol.e3(a7dVar.g, a7dVar.e * 1000);
                    return;
                }
                return;
            case 21:
                ((x) this.b).q((e7d) this.c, "did not make a session in 15000 ms");
                return;
            case 22:
                z zVar = (z) this.b;
                String str9 = (String) this.c;
                if (zVar.A || (i7dVar = zVar.R) == null || (n7dVar = i7dVar.g) == null) {
                    return;
                }
                if (n7dVar.F || (n7dVar.w && n7dVar.E)) {
                    n7dVar.a.setCursor(str9);
                    return;
                }
                return;
            case 23:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (i7dVar2 = zVar2.R) == null || i7dVar2.d == null) {
                    return;
                }
                x6d g = b7d.g(i7dVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            wr9 wr9Var2 = g.y;
                            if (wr9Var2 != null) {
                                view = wr9Var2.Y;
                            } else {
                                ps0 ps0Var = g.p;
                                if (ps0Var != null) {
                                    view = ps0Var.h;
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
                if (TextUtils.isEmpty(optString3) || b7d.i || (S = LaunchActivity.S()) == null || S.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = S.getParentActivity();
                if (equals) {
                    k11.u(parentActivity2, optString3);
                    return;
                }
                b7d.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.S = of6.M0(2131742416, null);
                alertDialog$Builder.a.U = of6.a0(null, null, 2131742417, optString3);
                alertDialog$Builder.j(of6.M0(2131747531, null), new j2a(parentActivity2, optString3, (byte) 28));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.setOnDismissListener(new h5((byte) 7));
                if (S.showDialog(pdVar) == null) {
                    b7d.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (i7dVar3 = zVar3.R) == null) {
                    return;
                }
                i7dVar3.g(zVar3.U);
                return;
        }
    }
}
