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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i8d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i8d(TLObject tLObject, dbd dbdVar) {
        this.a = (byte) 11;
        this.c = tLObject;
        this.b = dbdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        SQLiteCursor sQLiteCursor;
        ArrayList arrayList;
        wl7 wl7Var = (wl7) this.b;
        bbd bbdVar = (bbd) this.c;
        long j = bbdVar.c;
        int i = bbdVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = wl7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = wl7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            wl7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            bm.f3(new i8d(bbdVar, objArr, (byte) 10));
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
            cbd k = ebd.k(bbdVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        bm.f3(new i8d(bbdVar, objArr2, (byte) 10));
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
        kbd kbdVar;
        pbd pbdVar;
        kbd kbdVar2;
        e S;
        kbd kbdVar3;
        TLRPC.WebPage webPage2 = null;
        r5 = null;
        r5 = null;
        View view = null;
        switch (this.a) {
            case 0:
                j8d j8dVar = (j8d) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i = j8dVar.a;
                j8dVar.g = true;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    ij7.s1(i).k4(tL_messages_webPage.users, false);
                    ij7.s1(i).d4(tL_messages_webPage.chats, false);
                    webPage = tL_messages_webPage.webpage;
                    j8dVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            j8dVar.h = webPage;
                        }
                    }
                    j8dVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    j8dVar.h = null;
                }
                if (!doa.s0 && webPage2 != null && (wn1Var = j8dVar.l) != null) {
                    wn1Var.run();
                }
                j8dVar.c();
                return;
            case 1:
                ((j8d) this.b).m.remove((qxc) this.c);
                return;
            case 2:
                final a9d a9dVar = (a9d) this.b;
                a9dVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: z8d
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str2 = (String) obj;
                        a9d a9dVar2 = a9d.this;
                        String[] strArr = a9dVar2.c;
                        strArr[0] = strArr[0].replace(a9dVar2.d, "/signature/".concat(str2.substring(1, str2.length() - 1)));
                        a9dVar2.b.countDown();
                    }
                });
                return;
            case 3:
                j9d j9dVar = (j9d) this.b;
                i9d i9dVar = (i9d) this.c;
                j9dVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = i9dVar.b.getInputStream();
                } catch (Exception unused) {
                    j9dVar.d(i9dVar, true);
                    return;
                }
                while (true) {
                    synchronized (j9dVar.a) {
                        while (!j9dVar.u && j9dVar.m.get(Integer.valueOf(i9dVar.a)) == i9dVar && (!j9dVar.t || !i9dVar.e || i9dVar.c == 0)) {
                            j9dVar.a.wait();
                        }
                        if (!j9dVar.u && j9dVar.m.get(Integer.valueOf(i9dVar.a)) == i9dVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, i9dVar.c));
                            if (read < 0) {
                                j9dVar.d(i9dVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (j9dVar.a) {
                                    if (!j9dVar.u && j9dVar.m.get(Integer.valueOf(i9dVar.a)) == i9dVar && j9dVar.t) {
                                        i9dVar.c -= read;
                                        j9dVar.n(2, i9dVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        j9dVar.d(i9dVar, true);
                        return;
                    }
                }
                return;
            case 4:
                j9d j9dVar2 = (j9d) this.b;
                String str2 = (String) this.c;
                j9dVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str2.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        j9dVar2.h();
                    } else {
                        j9dVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    zf4.g(e, true);
                    j9dVar2.h();
                    return;
                }
            case 5:
                ((j9d) this.b).m((byte[]) this.c);
                return;
            case 6:
                bad badVar = (bad) this.b;
                String str3 = (String) this.c;
                cad cadVar = badVar.a;
                Activity parentActivity = cadVar.getParentActivity();
                xa7 xa7Var = cadVar.n;
                if (parentActivity != null) {
                    if (o21.a) {
                        zf4.b(str3);
                    }
                    str3.getClass();
                    if (str3.equals("share_game")) {
                        xa7Var.k.with_my_score = false;
                    } else if (str3.equals("share_score")) {
                        xa7Var.k.with_my_score = true;
                    }
                    cadVar.showDialog(qna.B0(cadVar.getParentActivity(), xa7Var, null, false, cadVar.h));
                    return;
                }
                return;
            case 7:
                bbd bbdVar = (bbd) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                bbdVar.t = tL_messageMediaWidget;
                bbdVar.s = tL_messageMediaWidget.public_data_hash;
                ebd.a(bbdVar, ebd.D(tL_messageMediaWidget.chat_data), ebd.D(tL_messageMediaWidget.public_data));
                return;
            case 8:
                ((so3) this.b).a(null, (TLRPC.TL_error) this.c);
                return;
            case 9:
                a();
                return;
            case 10:
                bbd bbdVar2 = (bbd) this.b;
                String str4 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = ebd.c;
                bbdVar2.B = true;
                String a = bbdVar2.a();
                if (str4 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str4));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                    }
                }
                kbd kbdVar4 = bbdVar2.v;
                if (kbdVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = fi6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    kbdVar4.s = str;
                    kbdVar4.t = jSONObject3;
                }
                gv9 gv9Var = bbdVar2.w;
                if (gv9Var != null && (kbdVar4 == null || kbdVar4.h <= 0)) {
                    gv9Var.q0("cached heights read");
                }
                if (bbdVar2.C) {
                    bbdVar2.C = false;
                    if (bbdVar2.z > 0 && kbdVar4 != null) {
                        ebd.B(bbdVar2);
                    }
                }
                ebd.o();
                return;
            case 11:
                TLObject tLObject2 = (TLObject) this.c;
                dbd dbdVar = (dbd) this.b;
                ConcurrentHashMap concurrentHashMap = ebd.a;
                TLRPC.messages_WidgetPublicData messages_widgetpublicdata = tLObject2 instanceof TLRPC.messages_WidgetPublicData ? (TLRPC.messages_WidgetPublicData) tLObject2 : null;
                dbdVar.f = 0;
                long j = dbdVar.b;
                int i2 = dbdVar.a;
                long j2 = dbdVar.c;
                HashMap hashMap2 = ebd.l;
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
                if (hashMap2.get(sb.toString()) == dbdVar) {
                    if (messages_widgetpublicdata != null) {
                        int i3 = messages_widgetpublicdata.period;
                        dbdVar.e = i3 <= 0 ? 30 : Math.max(5, Math.min(3600, i3));
                        if (messages_widgetpublicdata instanceof TLRPC.TL_messages_widgetPublicData) {
                            TLRPC.TL_messages_widgetPublicData tL_messages_widgetPublicData = (TLRPC.TL_messages_widgetPublicData) messages_widgetpublicdata;
                            long j3 = tL_messages_widgetPublicData.hash;
                            dbdVar.d = j3;
                            String str5 = tL_messages_widgetPublicData.data;
                            if (j2 != 0) {
                                String D = ebd.D(str5);
                                for (bbd bbdVar3 : concurrentHashMap.values()) {
                                    if (bbdVar3.o && bbdVar3.b == i2 && bbdVar3.n == j2) {
                                        bbdVar3.s = j3;
                                        ebd.a(bbdVar3, bbdVar3.q, D);
                                    }
                                }
                                TLRPC.UserFull Y1 = ij7.s1(i2).Y1(j2);
                                if (Y1 != null && (tL_botProfileWidget = Y1.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str5;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String D2 = ebd.D(str5);
                                for (bbd bbdVar4 : concurrentHashMap.values()) {
                                    if (bbdVar4.b == i2 && bbdVar4.l == j && !bbdVar4.k && (!TextUtils.equals(bbdVar4.r, D2) || bbdVar4.s != j3)) {
                                        bbdVar4.s = j3;
                                        ebd.a(bbdVar4, bbdVar4.q, D2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = bbdVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        long j4 = j3;
                                        wl7 a0 = wl7.a0(i2);
                                        a0.a.b(new le2(a0, bbdVar4.d, bbdVar4.c, str5 == null ? "" : str5, j4, (String) null));
                                        j3 = j4;
                                    }
                                }
                            }
                        }
                    }
                    bm.g3(dbdVar.g, dbdVar.e * 1000);
                    return;
                }
                return;
            case 12:
                ((x) this.b).r((hbd) this.c, "did not make a session in 15000 ms");
                return;
            case 13:
                z zVar = (z) this.b;
                String str6 = (String) this.c;
                if (zVar.A || (kbdVar = zVar.R) == null || (pbdVar = kbdVar.g) == null) {
                    return;
                }
                if (pbdVar.F || (pbdVar.w && pbdVar.E)) {
                    pbdVar.a.setCursor(str6);
                    return;
                }
                return;
            case 14:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (kbdVar2 = zVar2.R) == null || kbdVar2.d == null) {
                    return;
                }
                bbd g = ebd.g(kbdVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            gv9 gv9Var2 = g.y;
                            if (gv9Var2 != null) {
                                view = gv9Var2.Y;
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
                if (TextUtils.isEmpty(optString3) || ebd.i || (S = LaunchActivity.S()) == null || S.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = S.getParentActivity();
                if (equals) {
                    v11.u(parentActivity2, optString3);
                    return;
                }
                ebd.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.S = fi6.M0(2131742329, null);
                alertDialog$Builder.a.U = fi6.a0(null, null, 2131742330, optString3);
                alertDialog$Builder.j(fi6.M0(2131747459, null), new a7d(parentActivity2, optString3));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                de deVar = alertDialog$Builder.a;
                deVar.setOnDismissListener(new h5((byte) 7));
                if (S.showDialog(deVar) == null) {
                    ebd.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (kbdVar3 = zVar3.R) == null) {
                    return;
                }
                kbdVar3.g(zVar3.U);
                return;
        }
    }

    public /* synthetic */ i8d(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
