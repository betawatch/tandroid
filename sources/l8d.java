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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.x;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l8d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l8d(Object obj, Object obj2, byte b) {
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
        cm7 cm7Var = (cm7) this.b;
        obd obdVar = (obd) this.c;
        long j = obdVar.c;
        int i = obdVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = cm7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = cm7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            cm7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            bm.f3(new l8d(obdVar, objArr, (byte) 11));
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
            pbd k = rbd.k(obdVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        bm.f3(new l8d(obdVar, objArr2, (byte) 11));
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
        wn1 wn1Var;
        InputStream inputStream;
        String str;
        StringBuilder sb;
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        xbd xbdVar;
        ccd ccdVar;
        xbd xbdVar2;
        e S;
        xbd xbdVar3;
        byte b = 2;
        TLRPC.WebPage webPage2 = null;
        r5 = null;
        r5 = null;
        View view = null;
        switch (this.a) {
            case 0:
                o8d o8dVar = (o8d) this.b;
                String str2 = (String) this.c;
                oj7 messagesController = o8dVar.getMessagesController();
                messagesController.getClass();
                TL_account.toggleWebBrowserSettingsException togglewebbrowsersettingsexception = new TL_account.toggleWebBrowserSettingsException();
                togglewebbrowsersettingsexception.url = str2;
                togglewebbrowsersettingsexception.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(togglewebbrowsersettingsexception, new ue7(messagesController, b));
                o8dVar.a.h3.O(true);
                return;
            case 1:
                w8d w8dVar = (w8d) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i = w8dVar.a;
                w8dVar.g = true;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    oj7.s1(i).k4(tL_messages_webPage.users, false);
                    oj7.s1(i).d4(tL_messages_webPage.chats, false);
                    webPage = tL_messages_webPage.webpage;
                    w8dVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            w8dVar.h = webPage;
                        }
                    }
                    w8dVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    w8dVar.h = null;
                }
                if (!joa.s0 && webPage2 != null && (wn1Var = w8dVar.l) != null) {
                    wn1Var.run();
                }
                w8dVar.c();
                return;
            case 2:
                ((w8d) this.b).m.remove((kwc) this.c);
                return;
            case 3:
                final n9d n9dVar = (n9d) this.b;
                n9dVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: m9d
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str3 = (String) obj;
                        n9d n9dVar2 = n9d.this;
                        String[] strArr = n9dVar2.c;
                        strArr[0] = strArr[0].replace(n9dVar2.d, "/signature/".concat(str3.substring(1, str3.length() - 1)));
                        n9dVar2.b.countDown();
                    }
                });
                return;
            case 4:
                w9d w9dVar = (w9d) this.b;
                v9d v9dVar = (v9d) this.c;
                w9dVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = v9dVar.b.getInputStream();
                } catch (Exception unused) {
                    w9dVar.d(v9dVar, true);
                    return;
                }
                while (true) {
                    synchronized (w9dVar.a) {
                        while (!w9dVar.u && w9dVar.m.get(Integer.valueOf(v9dVar.a)) == v9dVar && (!w9dVar.t || !v9dVar.e || v9dVar.c == 0)) {
                            w9dVar.a.wait();
                        }
                        if (!w9dVar.u && w9dVar.m.get(Integer.valueOf(v9dVar.a)) == v9dVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, v9dVar.c));
                            if (read < 0) {
                                w9dVar.d(v9dVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (w9dVar.a) {
                                    if (!w9dVar.u && w9dVar.m.get(Integer.valueOf(v9dVar.a)) == v9dVar && w9dVar.t) {
                                        v9dVar.c -= read;
                                        w9dVar.n(2, v9dVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        w9dVar.d(v9dVar, true);
                        return;
                    }
                }
                return;
            case 5:
                w9d w9dVar2 = (w9d) this.b;
                String str3 = (String) this.c;
                w9dVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str3.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        w9dVar2.h();
                    } else {
                        w9dVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    cg4.g(e, true);
                    w9dVar2.h();
                    return;
                }
            case 6:
                ((w9d) this.b).m((byte[]) this.c);
                return;
            case 7:
                oad oadVar = (oad) this.b;
                String str4 = (String) this.c;
                pad padVar = oadVar.a;
                Activity parentActivity = padVar.getParentActivity();
                db7 db7Var = padVar.n;
                if (parentActivity != null) {
                    if (o21.a) {
                        cg4.b(str4);
                    }
                    str4.getClass();
                    if (str4.equals("share_game")) {
                        db7Var.k.with_my_score = false;
                    } else if (str4.equals("share_score")) {
                        db7Var.k.with_my_score = true;
                    }
                    padVar.showDialog(wna.B0(padVar.getParentActivity(), db7Var, null, false, padVar.h));
                    return;
                }
                return;
            case 8:
                obd obdVar = (obd) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                obdVar.t = tL_messageMediaWidget;
                obdVar.s = tL_messageMediaWidget.public_data_hash;
                rbd.a(obdVar, rbd.D(tL_messageMediaWidget.chat_data), rbd.D(tL_messageMediaWidget.public_data));
                return;
            case 9:
                ((so3) this.b).a(null, (TLRPC.TL_error) this.c);
                return;
            case 10:
                a();
                return;
            case 11:
                obd obdVar2 = (obd) this.b;
                String str5 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = rbd.c;
                obdVar2.B = true;
                String a = obdVar2.a();
                if (str5 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str5));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                    }
                }
                xbd xbdVar4 = obdVar2.v;
                if (xbdVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = ki6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    xbdVar4.s = str;
                    xbdVar4.t = jSONObject3;
                }
                mv9 mv9Var = obdVar2.w;
                if (mv9Var != null && (xbdVar4 == null || xbdVar4.h <= 0)) {
                    mv9Var.q0("cached heights read");
                }
                if (obdVar2.C) {
                    obdVar2.C = false;
                    if (obdVar2.z > 0 && xbdVar4 != null) {
                        rbd.B(obdVar2);
                    }
                }
                rbd.o();
                return;
            case 12:
                TLObject tLObject2 = (TLObject) this.b;
                qbd qbdVar = (qbd) this.c;
                ConcurrentHashMap concurrentHashMap = rbd.a;
                TLRPC.messages_WidgetPublicData messages_widgetpublicdata = tLObject2 instanceof TLRPC.messages_WidgetPublicData ? (TLRPC.messages_WidgetPublicData) tLObject2 : null;
                qbdVar.f = 0;
                long j = qbdVar.b;
                int i2 = qbdVar.a;
                long j2 = qbdVar.c;
                HashMap hashMap2 = rbd.l;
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
                if (hashMap2.get(sb.toString()) == qbdVar) {
                    if (messages_widgetpublicdata != null) {
                        int i3 = messages_widgetpublicdata.period;
                        qbdVar.e = i3 <= 0 ? 30 : Math.max(5, Math.min(3600, i3));
                        if (messages_widgetpublicdata instanceof TLRPC.TL_messages_widgetPublicData) {
                            TLRPC.TL_messages_widgetPublicData tL_messages_widgetPublicData = (TLRPC.TL_messages_widgetPublicData) messages_widgetpublicdata;
                            long j3 = tL_messages_widgetPublicData.hash;
                            qbdVar.d = j3;
                            String str6 = tL_messages_widgetPublicData.data;
                            if (j2 != 0) {
                                String D = rbd.D(str6);
                                for (obd obdVar3 : concurrentHashMap.values()) {
                                    if (obdVar3.o && obdVar3.b == i2 && obdVar3.n == j2) {
                                        obdVar3.s = j3;
                                        rbd.a(obdVar3, obdVar3.q, D);
                                    }
                                }
                                TLRPC.UserFull Y1 = oj7.s1(i2).Y1(j2);
                                if (Y1 != null && (tL_botProfileWidget = Y1.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str6;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String D2 = rbd.D(str6);
                                for (obd obdVar4 : concurrentHashMap.values()) {
                                    if (obdVar4.b == i2 && obdVar4.l == j && !obdVar4.k && (!TextUtils.equals(obdVar4.r, D2) || obdVar4.s != j3)) {
                                        obdVar4.s = j3;
                                        rbd.a(obdVar4, obdVar4.q, D2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = obdVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        long j4 = j3;
                                        cm7 a0 = cm7.a0(i2);
                                        a0.a.b(new le2(a0, obdVar4.d, obdVar4.c, str6 == null ? "" : str6, j4, (String) null));
                                        j3 = j4;
                                    }
                                }
                            }
                        }
                    }
                    bm.g3(qbdVar.g, qbdVar.e * 1000);
                    return;
                }
                return;
            case 13:
                ((x) this.b).r((ubd) this.c, "did not make a session in 15000 ms");
                return;
            case 14:
                z zVar = (z) this.b;
                String str7 = (String) this.c;
                if (zVar.A || (xbdVar = zVar.R) == null || (ccdVar = xbdVar.g) == null) {
                    return;
                }
                if (ccdVar.F || (ccdVar.w && ccdVar.E)) {
                    ccdVar.a.setCursor(str7);
                    return;
                }
                return;
            case 15:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (xbdVar2 = zVar2.R) == null || xbdVar2.d == null) {
                    return;
                }
                obd g = rbd.g(xbdVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            mv9 mv9Var2 = g.y;
                            if (mv9Var2 != null) {
                                view = mv9Var2.Y;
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
                if (TextUtils.isEmpty(optString3) || rbd.i || (S = LaunchActivity.S()) == null || S.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = S.getParentActivity();
                if (equals) {
                    v11.u(parentActivity2, optString3);
                    return;
                }
                rbd.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.S = ki6.M0(2131742329, null);
                alertDialog$Builder.a.U = ki6.a0(null, null, 2131742330, optString3);
                alertDialog$Builder.j(ki6.M0(2131747459, null), new o7d(parentActivity2, optString3));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                de deVar = alertDialog$Builder.a;
                deVar.setOnDismissListener(new h5((byte) 7));
                if (S.showDialog(deVar) == null) {
                    rbd.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (xbdVar3 = zVar3.R) == null) {
                    return;
                }
                xbdVar3.g(zVar3.U);
                return;
        }
    }
}
