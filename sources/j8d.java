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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j8d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j8d(Object obj, Object obj2, byte b) {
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
        am7 am7Var = (am7) this.b;
        mbd mbdVar = (mbd) this.c;
        long j = mbdVar.c;
        int i = mbdVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = am7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = am7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            am7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            bm.f3(new j8d(mbdVar, objArr, (byte) 11));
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
            nbd k = pbd.k(mbdVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        bm.f3(new j8d(mbdVar, objArr2, (byte) 11));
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
        vbd vbdVar;
        acd acdVar;
        vbd vbdVar2;
        e S;
        vbd vbdVar3;
        byte b = 2;
        TLRPC.WebPage webPage2 = null;
        r5 = null;
        r5 = null;
        View view = null;
        switch (this.a) {
            case 0:
                m8d m8dVar = (m8d) this.b;
                String str2 = (String) this.c;
                mj7 messagesController = m8dVar.getMessagesController();
                messagesController.getClass();
                TL_account.toggleWebBrowserSettingsException togglewebbrowsersettingsexception = new TL_account.toggleWebBrowserSettingsException();
                togglewebbrowsersettingsexception.url = str2;
                togglewebbrowsersettingsexception.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(togglewebbrowsersettingsexception, new se7(messagesController, b));
                m8dVar.a.h3.O(true);
                return;
            case 1:
                u8d u8dVar = (u8d) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i = u8dVar.a;
                u8dVar.g = true;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    mj7.s1(i).k4(tL_messages_webPage.users, false);
                    mj7.s1(i).d4(tL_messages_webPage.chats, false);
                    webPage = tL_messages_webPage.webpage;
                    u8dVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            u8dVar.h = webPage;
                        }
                    }
                    u8dVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    u8dVar.h = null;
                }
                if (!hoa.s0 && webPage2 != null && (wn1Var = u8dVar.l) != null) {
                    wn1Var.run();
                }
                u8dVar.c();
                return;
            case 2:
                ((u8d) this.b).m.remove((iwc) this.c);
                return;
            case 3:
                final l9d l9dVar = (l9d) this.b;
                l9dVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: k9d
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str3 = (String) obj;
                        l9d l9dVar2 = l9d.this;
                        String[] strArr = l9dVar2.c;
                        strArr[0] = strArr[0].replace(l9dVar2.d, "/signature/".concat(str3.substring(1, str3.length() - 1)));
                        l9dVar2.b.countDown();
                    }
                });
                return;
            case 4:
                u9d u9dVar = (u9d) this.b;
                t9d t9dVar = (t9d) this.c;
                u9dVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = t9dVar.b.getInputStream();
                } catch (Exception unused) {
                    u9dVar.d(t9dVar, true);
                    return;
                }
                while (true) {
                    synchronized (u9dVar.a) {
                        while (!u9dVar.u && u9dVar.m.get(Integer.valueOf(t9dVar.a)) == t9dVar && (!u9dVar.t || !t9dVar.e || t9dVar.c == 0)) {
                            u9dVar.a.wait();
                        }
                        if (!u9dVar.u && u9dVar.m.get(Integer.valueOf(t9dVar.a)) == t9dVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, t9dVar.c));
                            if (read < 0) {
                                u9dVar.d(t9dVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (u9dVar.a) {
                                    if (!u9dVar.u && u9dVar.m.get(Integer.valueOf(t9dVar.a)) == t9dVar && u9dVar.t) {
                                        t9dVar.c -= read;
                                        u9dVar.n(2, t9dVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        u9dVar.d(t9dVar, true);
                        return;
                    }
                }
                return;
            case 5:
                u9d u9dVar2 = (u9d) this.b;
                String str3 = (String) this.c;
                u9dVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str3.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        u9dVar2.h();
                    } else {
                        u9dVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    cg4.g(e, true);
                    u9dVar2.h();
                    return;
                }
            case 6:
                ((u9d) this.b).m((byte[]) this.c);
                return;
            case 7:
                mad madVar = (mad) this.b;
                String str4 = (String) this.c;
                nad nadVar = madVar.a;
                Activity parentActivity = nadVar.getParentActivity();
                bb7 bb7Var = nadVar.n;
                if (parentActivity != null) {
                    if (o21.a) {
                        cg4.b(str4);
                    }
                    str4.getClass();
                    if (str4.equals("share_game")) {
                        bb7Var.k.with_my_score = false;
                    } else if (str4.equals("share_score")) {
                        bb7Var.k.with_my_score = true;
                    }
                    nadVar.showDialog(una.B0(nadVar.getParentActivity(), bb7Var, null, false, nadVar.h));
                    return;
                }
                return;
            case 8:
                mbd mbdVar = (mbd) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                mbdVar.t = tL_messageMediaWidget;
                mbdVar.s = tL_messageMediaWidget.public_data_hash;
                pbd.a(mbdVar, pbd.D(tL_messageMediaWidget.chat_data), pbd.D(tL_messageMediaWidget.public_data));
                return;
            case 9:
                ((so3) this.b).a(null, (TLRPC.TL_error) this.c);
                return;
            case 10:
                a();
                return;
            case 11:
                mbd mbdVar2 = (mbd) this.b;
                String str5 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = pbd.c;
                mbdVar2.B = true;
                String a = mbdVar2.a();
                if (str5 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str5));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                    }
                }
                vbd vbdVar4 = mbdVar2.v;
                if (vbdVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = ii6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    vbdVar4.s = str;
                    vbdVar4.t = jSONObject3;
                }
                kv9 kv9Var = mbdVar2.w;
                if (kv9Var != null && (vbdVar4 == null || vbdVar4.h <= 0)) {
                    kv9Var.q0("cached heights read");
                }
                if (mbdVar2.C) {
                    mbdVar2.C = false;
                    if (mbdVar2.z > 0 && vbdVar4 != null) {
                        pbd.B(mbdVar2);
                    }
                }
                pbd.o();
                return;
            case 12:
                TLObject tLObject2 = (TLObject) this.b;
                obd obdVar = (obd) this.c;
                ConcurrentHashMap concurrentHashMap = pbd.a;
                TLRPC.messages_WidgetPublicData messages_widgetpublicdata = tLObject2 instanceof TLRPC.messages_WidgetPublicData ? (TLRPC.messages_WidgetPublicData) tLObject2 : null;
                obdVar.f = 0;
                long j = obdVar.b;
                int i2 = obdVar.a;
                long j2 = obdVar.c;
                HashMap hashMap2 = pbd.l;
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
                if (hashMap2.get(sb.toString()) == obdVar) {
                    if (messages_widgetpublicdata != null) {
                        int i3 = messages_widgetpublicdata.period;
                        obdVar.e = i3 <= 0 ? 30 : Math.max(5, Math.min(3600, i3));
                        if (messages_widgetpublicdata instanceof TLRPC.TL_messages_widgetPublicData) {
                            TLRPC.TL_messages_widgetPublicData tL_messages_widgetPublicData = (TLRPC.TL_messages_widgetPublicData) messages_widgetpublicdata;
                            long j3 = tL_messages_widgetPublicData.hash;
                            obdVar.d = j3;
                            String str6 = tL_messages_widgetPublicData.data;
                            if (j2 != 0) {
                                String D = pbd.D(str6);
                                for (mbd mbdVar3 : concurrentHashMap.values()) {
                                    if (mbdVar3.o && mbdVar3.b == i2 && mbdVar3.n == j2) {
                                        mbdVar3.s = j3;
                                        pbd.a(mbdVar3, mbdVar3.q, D);
                                    }
                                }
                                TLRPC.UserFull Y1 = mj7.s1(i2).Y1(j2);
                                if (Y1 != null && (tL_botProfileWidget = Y1.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str6;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String D2 = pbd.D(str6);
                                for (mbd mbdVar4 : concurrentHashMap.values()) {
                                    if (mbdVar4.b == i2 && mbdVar4.l == j && !mbdVar4.k && (!TextUtils.equals(mbdVar4.r, D2) || mbdVar4.s != j3)) {
                                        mbdVar4.s = j3;
                                        pbd.a(mbdVar4, mbdVar4.q, D2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = mbdVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        long j4 = j3;
                                        am7 a0 = am7.a0(i2);
                                        a0.a.b(new le2(a0, mbdVar4.d, mbdVar4.c, str6 == null ? "" : str6, j4, (String) null));
                                        j3 = j4;
                                    }
                                }
                            }
                        }
                    }
                    bm.g3(obdVar.g, obdVar.e * 1000);
                    return;
                }
                return;
            case 13:
                ((x) this.b).r((sbd) this.c, "did not make a session in 15000 ms");
                return;
            case 14:
                z zVar = (z) this.b;
                String str7 = (String) this.c;
                if (zVar.A || (vbdVar = zVar.R) == null || (acdVar = vbdVar.g) == null) {
                    return;
                }
                if (acdVar.F || (acdVar.w && acdVar.E)) {
                    acdVar.a.setCursor(str7);
                    return;
                }
                return;
            case 15:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (vbdVar2 = zVar2.R) == null || vbdVar2.d == null) {
                    return;
                }
                mbd g = pbd.g(vbdVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            kv9 kv9Var2 = g.y;
                            if (kv9Var2 != null) {
                                view = kv9Var2.Y;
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
                if (TextUtils.isEmpty(optString3) || pbd.i || (S = LaunchActivity.S()) == null || S.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = S.getParentActivity();
                if (equals) {
                    v11.u(parentActivity2, optString3);
                    return;
                }
                pbd.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.S = ii6.M0(2131742329, null);
                alertDialog$Builder.a.U = ii6.a0(null, null, 2131742330, optString3);
                alertDialog$Builder.j(ii6.M0(2131747459, null), new m7d(parentActivity2, optString3));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                de deVar = alertDialog$Builder.a;
                deVar.setOnDismissListener(new h5((byte) 7));
                if (S.showDialog(deVar) == null) {
                    pbd.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (vbdVar3 = zVar3.R) == null) {
                    return;
                }
                vbdVar3.g(zVar3.U);
                return;
        }
    }
}
