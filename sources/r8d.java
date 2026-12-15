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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r8d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r8d(TLObject tLObject, mbd mbdVar) {
        this.a = (byte) 11;
        this.c = tLObject;
        this.b = mbdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        SQLiteCursor sQLiteCursor;
        ArrayList arrayList;
        zl7 zl7Var = (zl7) this.b;
        kbd kbdVar = (kbd) this.c;
        long j = kbdVar.c;
        int i = kbdVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = zl7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = zl7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            zl7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            bm.f3(new r8d(kbdVar, objArr, (byte) 10));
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
            lbd k = nbd.k(kbdVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        bm.f3(new r8d(kbdVar, objArr2, (byte) 10));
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
        tbd tbdVar;
        ybd ybdVar;
        tbd tbdVar2;
        e S;
        tbd tbdVar3;
        TLRPC.WebPage webPage2 = null;
        r5 = null;
        r5 = null;
        View view = null;
        switch (this.a) {
            case 0:
                s8d s8dVar = (s8d) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i = s8dVar.a;
                s8dVar.g = true;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    lj7.s1(i).k4(tL_messages_webPage.users, false);
                    lj7.s1(i).d4(tL_messages_webPage.chats, false);
                    webPage = tL_messages_webPage.webpage;
                    s8dVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            s8dVar.h = webPage;
                        }
                    }
                    s8dVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    s8dVar.h = null;
                }
                if (!goa.s0 && webPage2 != null && (wn1Var = s8dVar.l) != null) {
                    wn1Var.run();
                }
                s8dVar.c();
                return;
            case 1:
                ((s8d) this.b).m.remove((xxc) this.c);
                return;
            case 2:
                final j9d j9dVar = (j9d) this.b;
                j9dVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: i9d
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str2 = (String) obj;
                        j9d j9dVar2 = j9d.this;
                        String[] strArr = j9dVar2.c;
                        strArr[0] = strArr[0].replace(j9dVar2.d, "/signature/".concat(str2.substring(1, str2.length() - 1)));
                        j9dVar2.b.countDown();
                    }
                });
                return;
            case 3:
                s9d s9dVar = (s9d) this.b;
                r9d r9dVar = (r9d) this.c;
                s9dVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = r9dVar.b.getInputStream();
                } catch (Exception unused) {
                    s9dVar.d(r9dVar, true);
                    return;
                }
                while (true) {
                    synchronized (s9dVar.a) {
                        while (!s9dVar.u && s9dVar.m.get(Integer.valueOf(r9dVar.a)) == r9dVar && (!s9dVar.t || !r9dVar.e || r9dVar.c == 0)) {
                            s9dVar.a.wait();
                        }
                        if (!s9dVar.u && s9dVar.m.get(Integer.valueOf(r9dVar.a)) == r9dVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, r9dVar.c));
                            if (read < 0) {
                                s9dVar.d(r9dVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (s9dVar.a) {
                                    if (!s9dVar.u && s9dVar.m.get(Integer.valueOf(r9dVar.a)) == r9dVar && s9dVar.t) {
                                        r9dVar.c -= read;
                                        s9dVar.n(2, r9dVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        s9dVar.d(r9dVar, true);
                        return;
                    }
                }
                return;
            case 4:
                s9d s9dVar2 = (s9d) this.b;
                String str2 = (String) this.c;
                s9dVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str2.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        s9dVar2.h();
                    } else {
                        s9dVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    bg4.g(e, true);
                    s9dVar2.h();
                    return;
                }
            case 5:
                ((s9d) this.b).m((byte[]) this.c);
                return;
            case 6:
                kad kadVar = (kad) this.b;
                String str3 = (String) this.c;
                lad ladVar = kadVar.a;
                Activity parentActivity = ladVar.getParentActivity();
                ab7 ab7Var = ladVar.n;
                if (parentActivity != null) {
                    if (o21.a) {
                        bg4.b(str3);
                    }
                    str3.getClass();
                    if (str3.equals("share_game")) {
                        ab7Var.k.with_my_score = false;
                    } else if (str3.equals("share_score")) {
                        ab7Var.k.with_my_score = true;
                    }
                    ladVar.showDialog(tna.B0(ladVar.getParentActivity(), ab7Var, null, false, ladVar.h));
                    return;
                }
                return;
            case 7:
                kbd kbdVar = (kbd) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                kbdVar.t = tL_messageMediaWidget;
                kbdVar.s = tL_messageMediaWidget.public_data_hash;
                nbd.a(kbdVar, nbd.D(tL_messageMediaWidget.chat_data), nbd.D(tL_messageMediaWidget.public_data));
                return;
            case 8:
                ((so3) this.b).a(null, (TLRPC.TL_error) this.c);
                return;
            case 9:
                a();
                return;
            case 10:
                kbd kbdVar2 = (kbd) this.b;
                String str4 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = nbd.c;
                kbdVar2.B = true;
                String a = kbdVar2.a();
                if (str4 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str4));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        bg4.g(e2, true);
                    }
                }
                tbd tbdVar4 = kbdVar2.v;
                if (tbdVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = hi6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    tbdVar4.s = str;
                    tbdVar4.t = jSONObject3;
                }
                jv9 jv9Var = kbdVar2.w;
                if (jv9Var != null && (tbdVar4 == null || tbdVar4.h <= 0)) {
                    jv9Var.q0("cached heights read");
                }
                if (kbdVar2.C) {
                    kbdVar2.C = false;
                    if (kbdVar2.z > 0 && tbdVar4 != null) {
                        nbd.B(kbdVar2);
                    }
                }
                nbd.o();
                return;
            case 11:
                TLObject tLObject2 = (TLObject) this.c;
                mbd mbdVar = (mbd) this.b;
                ConcurrentHashMap concurrentHashMap = nbd.a;
                TLRPC.messages_WidgetPublicData messages_widgetpublicdata = tLObject2 instanceof TLRPC.messages_WidgetPublicData ? (TLRPC.messages_WidgetPublicData) tLObject2 : null;
                mbdVar.f = 0;
                long j = mbdVar.b;
                int i2 = mbdVar.a;
                long j2 = mbdVar.c;
                HashMap hashMap2 = nbd.l;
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
                if (hashMap2.get(sb.toString()) == mbdVar) {
                    if (messages_widgetpublicdata != null) {
                        int i3 = messages_widgetpublicdata.period;
                        mbdVar.e = i3 <= 0 ? 30 : Math.max(5, Math.min(3600, i3));
                        if (messages_widgetpublicdata instanceof TLRPC.TL_messages_widgetPublicData) {
                            TLRPC.TL_messages_widgetPublicData tL_messages_widgetPublicData = (TLRPC.TL_messages_widgetPublicData) messages_widgetpublicdata;
                            long j3 = tL_messages_widgetPublicData.hash;
                            mbdVar.d = j3;
                            String str5 = tL_messages_widgetPublicData.data;
                            if (j2 != 0) {
                                String D = nbd.D(str5);
                                for (kbd kbdVar3 : concurrentHashMap.values()) {
                                    if (kbdVar3.o && kbdVar3.b == i2 && kbdVar3.n == j2) {
                                        kbdVar3.s = j3;
                                        nbd.a(kbdVar3, kbdVar3.q, D);
                                    }
                                }
                                TLRPC.UserFull Y1 = lj7.s1(i2).Y1(j2);
                                if (Y1 != null && (tL_botProfileWidget = Y1.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str5;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String D2 = nbd.D(str5);
                                for (kbd kbdVar4 : concurrentHashMap.values()) {
                                    if (kbdVar4.b == i2 && kbdVar4.l == j && !kbdVar4.k && (!TextUtils.equals(kbdVar4.r, D2) || kbdVar4.s != j3)) {
                                        kbdVar4.s = j3;
                                        nbd.a(kbdVar4, kbdVar4.q, D2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = kbdVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        long j4 = j3;
                                        zl7 a0 = zl7.a0(i2);
                                        a0.a.b(new le2(a0, kbdVar4.d, kbdVar4.c, str5 == null ? "" : str5, j4, (String) null));
                                        j3 = j4;
                                    }
                                }
                            }
                        }
                    }
                    bm.g3(mbdVar.g, mbdVar.e * 1000);
                    return;
                }
                return;
            case 12:
                ((x) this.b).r((qbd) this.c, "did not make a session in 15000 ms");
                return;
            case 13:
                z zVar = (z) this.b;
                String str6 = (String) this.c;
                if (zVar.A || (tbdVar = zVar.R) == null || (ybdVar = tbdVar.g) == null) {
                    return;
                }
                if (ybdVar.F || (ybdVar.w && ybdVar.E)) {
                    ybdVar.a.setCursor(str6);
                    return;
                }
                return;
            case 14:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (tbdVar2 = zVar2.R) == null || tbdVar2.d == null) {
                    return;
                }
                kbd g = nbd.g(tbdVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            jv9 jv9Var2 = g.y;
                            if (jv9Var2 != null) {
                                view = jv9Var2.Y;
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
                if (TextUtils.isEmpty(optString3) || nbd.i || (S = LaunchActivity.S()) == null || S.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = S.getParentActivity();
                if (equals) {
                    v11.u(parentActivity2, optString3);
                    return;
                }
                nbd.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.S = hi6.M0(2131742329, null);
                alertDialog$Builder.a.U = hi6.a0(null, null, 2131742330, optString3);
                alertDialog$Builder.j(hi6.M0(2131747459, null), new k7d(parentActivity2, optString3));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                de deVar = alertDialog$Builder.a;
                deVar.setOnDismissListener(new h5((byte) 7));
                if (S.showDialog(deVar) == null) {
                    nbd.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (tbdVar3 = zVar3.R) == null) {
                    return;
                }
                tbdVar3.g(zVar3.U);
                return;
        }
    }

    public /* synthetic */ r8d(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
