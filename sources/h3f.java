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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h3f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h3f(TLObject tLObject, f6f f6fVar) {
        this.a = (byte) 10;
        this.c = tLObject;
        this.b = f6fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        SQLiteCursor sQLiteCursor;
        ArrayList arrayList;
        ms7 ms7Var = (ms7) this.b;
        c6f c6fVar = (c6f) this.c;
        long j = c6fVar.c;
        int i = c6fVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = ms7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = ms7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            ms7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            an.h3(new h3f(c6fVar, objArr, (byte) 9));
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
            d6f k = g6f.k(c6fVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        an.h3(new h3f(c6fVar, objArr2, (byte) 9));
    }

    /* JADX WARN: Code restructure failed: missing block: B:294:?, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.WebPage webPage;
        ip1 ip1Var;
        InputStream inputStream;
        String str;
        StringBuilder sb;
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        m6f m6fVar;
        r6f r6fVar;
        m6f m6fVar2;
        e T;
        m6f m6fVar3;
        byte b = 5;
        TLRPC.WebPage webPage2 = null;
        r6 = null;
        r6 = null;
        View view = null;
        switch (this.a) {
            case 0:
                i3f i3fVar = (i3f) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i = i3fVar.a;
                i3fVar.g = true;
                if (tLObject instanceof lmc) {
                    lmc lmcVar = (lmc) tLObject;
                    wp7.w1(i).q4(lmcVar.users, false);
                    wp7.w1(i).j4(lmcVar.chats, false);
                    webPage = lmcVar.webpage;
                    i3fVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            i3fVar.h = webPage;
                        }
                    }
                    i3fVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    i3fVar.h = null;
                }
                if (!pwa.r0 && webPage2 != null && (ip1Var = i3fVar.l) != null) {
                    ip1Var.run();
                }
                i3fVar.c();
                return;
            case 1:
                ((i3f) this.b).m.remove((pse) this.c);
                return;
            case 2:
                final z3f z3fVar = (z3f) this.b;
                z3fVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: y3f
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str2 = (String) obj;
                        z3f z3fVar2 = z3f.this;
                        String[] strArr = z3fVar2.c;
                        strArr[0] = strArr[0].replace(z3fVar2.d, "/signature/".concat(str2.substring(1, str2.length() - 1)));
                        z3fVar2.b.countDown();
                    }
                });
                return;
            case 3:
                i4f i4fVar = (i4f) this.b;
                h4f h4fVar = (h4f) this.c;
                i4fVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = h4fVar.b.getInputStream();
                } catch (Exception unused) {
                    i4fVar.d(h4fVar, true);
                    return;
                }
                while (true) {
                    synchronized (i4fVar.a) {
                        while (!i4fVar.u && i4fVar.m.get(Integer.valueOf(h4fVar.a)) == h4fVar && (!i4fVar.t || !h4fVar.e || h4fVar.c == 0)) {
                            i4fVar.a.wait();
                        }
                        if (!i4fVar.u && i4fVar.m.get(Integer.valueOf(h4fVar.a)) == h4fVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, h4fVar.c));
                            if (read < 0) {
                                i4fVar.d(h4fVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (i4fVar.a) {
                                    if (!i4fVar.u && i4fVar.m.get(Integer.valueOf(h4fVar.a)) == h4fVar && i4fVar.t) {
                                        h4fVar.c -= read;
                                        i4fVar.n(2, h4fVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        i4fVar.d(h4fVar, true);
                        return;
                    }
                }
                return;
            case 4:
                i4f i4fVar2 = (i4f) this.b;
                String str2 = (String) this.c;
                i4fVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str2.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        i4fVar2.h();
                    } else {
                        i4fVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    lk4.g(e, true);
                    i4fVar2.h();
                    return;
                }
            case 5:
                ((i4f) this.b).m((byte[]) this.c);
                return;
            case 6:
                b5f b5fVar = (b5f) this.b;
                String str3 = (String) this.c;
                c5f c5fVar = b5fVar.a;
                Activity parentActivity = c5fVar.getParentActivity();
                hh7 hh7Var = c5fVar.n;
                if (parentActivity != null) {
                    if (z31.a) {
                        lk4.b(str3);
                    }
                    str3.getClass();
                    if (str3.equals("share_game")) {
                        hh7Var.k.with_my_score = false;
                    } else if (str3.equals("share_score")) {
                        hh7Var.k.with_my_score = true;
                    }
                    c5fVar.showDialog(bwa.C0(c5fVar.getParentActivity(), hh7Var, null, false, c5fVar.h));
                    return;
                }
                return;
            case 7:
                c6f c6fVar = (c6f) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                c6fVar.t = tL_messageMediaWidget;
                c6fVar.s = tL_messageMediaWidget.public_data_hash;
                g6f.a(c6fVar, g6f.C(tL_messageMediaWidget.chat_data), g6f.C(tL_messageMediaWidget.public_data));
                return;
            case 8:
                a();
                return;
            case 9:
                c6f c6fVar2 = (c6f) this.b;
                String str4 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = g6f.c;
                c6fVar2.B = true;
                String a = c6fVar2.a();
                if (str4 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str4));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        lk4.g(e2, true);
                    }
                }
                m6f m6fVar4 = c6fVar2.v;
                if (m6fVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = oo6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    m6fVar4.s = str;
                    m6fVar4.t = jSONObject3;
                }
                t2a t2aVar = c6fVar2.w;
                if (t2aVar != null && (m6fVar4 == null || m6fVar4.h <= 0)) {
                    t2aVar.q0("cached heights read");
                }
                if (c6fVar2.C) {
                    c6fVar2.C = false;
                    if (c6fVar2.z > 0 && m6fVar4 != null) {
                        g6f.A(c6fVar2);
                    }
                }
                g6f.o();
                return;
            case 10:
                TLObject tLObject2 = (TLObject) this.c;
                f6f f6fVar = (f6f) this.b;
                ConcurrentHashMap concurrentHashMap = g6f.a;
                mmc mmcVar = tLObject2 instanceof mmc ? (mmc) tLObject2 : null;
                f6fVar.f = 0;
                long j = f6fVar.b;
                int i2 = f6fVar.a;
                long j2 = f6fVar.c;
                HashMap hashMap2 = g6f.k;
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
                if (hashMap2.get(sb.toString()) == f6fVar) {
                    if (mmcVar != null) {
                        int i3 = mmcVar.period;
                        f6fVar.e = i3 <= 0 ? 30 : Math.max(5, Math.min(3600, i3));
                        if (mmcVar instanceof nmc) {
                            nmc nmcVar = (nmc) mmcVar;
                            long j3 = nmcVar.hash;
                            f6fVar.d = j3;
                            String str5 = nmcVar.data;
                            if (j2 != 0) {
                                String C = g6f.C(str5);
                                for (c6f c6fVar3 : concurrentHashMap.values()) {
                                    if (c6fVar3.o && c6fVar3.b == i2 && c6fVar3.n == j2) {
                                        c6fVar3.s = j3;
                                        g6f.a(c6fVar3, c6fVar3.q, C);
                                    }
                                }
                                TLRPC.UserFull c2 = wp7.w1(i2).c2(j2);
                                if (c2 != null && (tL_botProfileWidget = c2.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str5;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String C2 = g6f.C(str5);
                                for (c6f c6fVar4 : concurrentHashMap.values()) {
                                    if (c6fVar4.b == i2 && c6fVar4.l == j && !c6fVar4.k && (!TextUtils.equals(c6fVar4.r, C2) || c6fVar4.s != j3)) {
                                        c6fVar4.s = j3;
                                        g6f.a(c6fVar4, c6fVar4.q, C2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = c6fVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        ms7 b0 = ms7.b0(i2);
                                        b0.a.b(new ig2(b0, c6fVar4.d, c6fVar4.c, str5 == null ? "" : str5, j3, (String) null));
                                    }
                                }
                            }
                        }
                    }
                    an.i3(f6fVar.g, f6fVar.e * 1000);
                    return;
                }
                return;
            case 11:
                ((x) this.b).r((j6f) this.c, "did not make a session in 15000 ms");
                return;
            case 12:
                z zVar = (z) this.b;
                String str6 = (String) this.c;
                if (zVar.A || (m6fVar = zVar.R) == null || (r6fVar = m6fVar.g) == null) {
                    return;
                }
                if (r6fVar.F || (r6fVar.w && r6fVar.E)) {
                    r6fVar.a.setCursor(str6);
                    return;
                }
                return;
            case 13:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (m6fVar2 = zVar2.R) == null || m6fVar2.d == null) {
                    return;
                }
                c6f g = g6f.g(m6fVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            t2a t2aVar2 = g.y;
                            if (t2aVar2 != null) {
                                view = t2aVar2.b0;
                            } else {
                                ju0 ju0Var = g.p;
                                if (ju0Var != null) {
                                    view = ju0Var.h;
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
                if (TextUtils.isEmpty(optString3) || g6f.i || (T = LaunchActivity.T()) == null || T.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = T.getParentActivity();
                if (equals) {
                    f31.u(parentActivity2, optString3);
                    return;
                }
                g6f.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, T.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.V = oo6.M0(2131742218, null);
                alertDialog$Builder.a.X = oo6.a0(null, null, 2131742219, optString3);
                alertDialog$Builder.j(oo6.M0(2131747382, null), new tpe(parentActivity2, optString3, b));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                df dfVar = alertDialog$Builder.a;
                dfVar.setOnDismissListener(new h5((byte) 7));
                if (T.showDialog(dfVar) == null) {
                    g6f.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (m6fVar3 = zVar3.R) == null) {
                    return;
                }
                m6fVar3.g(zVar3.U);
                return;
        }
    }

    public /* synthetic */ h3f(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
