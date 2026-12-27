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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f4f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f4f(Object obj, Object obj2, byte b) {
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
        at7 at7Var = (at7) this.b;
        r7f r7fVar = (r7f) this.c;
        long j = r7fVar.c;
        int i = r7fVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = at7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = at7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            at7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            an.h3(new f4f(r7fVar, objArr, (byte) 12));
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
            s7f k = v7f.k(r7fVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        an.h3(new f4f(r7fVar, objArr2, (byte) 12));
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
        jp1 jp1Var;
        InputStream inputStream;
        String str;
        StringBuilder sb;
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        b8f b8fVar;
        g8f g8fVar;
        b8f b8fVar2;
        e T;
        b8f b8fVar3;
        byte b = 5;
        byte b2 = 2;
        TLRPC.WebPage webPage2 = null;
        r6 = null;
        r6 = null;
        View view = null;
        switch (this.a) {
            case 0:
                ((tv) this.b).j0.a((Integer) this.c);
                return;
            case 1:
                c8 c8Var = (c8) this.b;
                c8Var.setEnabled(((x4f) this.c).b() != null);
                c8Var.animate().alpha(c8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            case 2:
                q4f q4fVar = (q4f) this.b;
                String str2 = (String) this.c;
                kq7 messagesController = q4fVar.getMessagesController();
                messagesController.getClass();
                ruc rucVar = new ruc();
                rucVar.url = str2;
                rucVar.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(rucVar, new ol7(messagesController, b2));
                q4fVar.a.j3.O(true);
                return;
            case 3:
                x4f x4fVar = (x4f) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i = x4fVar.a;
                x4fVar.g = true;
                if (tLObject instanceof tnc) {
                    tnc tncVar = (tnc) tLObject;
                    kq7.w1(i).q4(tncVar.users, false);
                    kq7.w1(i).j4(tncVar.chats, false);
                    webPage = tncVar.webpage;
                    x4fVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            x4fVar.h = webPage;
                        }
                    }
                    x4fVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    x4fVar.h = null;
                }
                if (!pxa.r0 && webPage2 != null && (jp1Var = x4fVar.l) != null) {
                    jp1Var.run();
                }
                x4fVar.c();
                return;
            case 4:
                ((x4f) this.b).m.remove((f4f) this.c);
                return;
            case 5:
                final o5f o5fVar = (o5f) this.b;
                o5fVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: n5f
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str3 = (String) obj;
                        o5f o5fVar2 = o5f.this;
                        String[] strArr = o5fVar2.c;
                        strArr[0] = strArr[0].replace(o5fVar2.d, "/signature/".concat(str3.substring(1, str3.length() - 1)));
                        o5fVar2.b.countDown();
                    }
                });
                return;
            case 6:
                x5f x5fVar = (x5f) this.b;
                w5f w5fVar = (w5f) this.c;
                x5fVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = w5fVar.b.getInputStream();
                } catch (Exception unused) {
                    x5fVar.d(w5fVar, true);
                    return;
                }
                while (true) {
                    synchronized (x5fVar.a) {
                        while (!x5fVar.u && x5fVar.m.get(Integer.valueOf(w5fVar.a)) == w5fVar && (!x5fVar.t || !w5fVar.e || w5fVar.c == 0)) {
                            x5fVar.a.wait();
                        }
                        if (!x5fVar.u && x5fVar.m.get(Integer.valueOf(w5fVar.a)) == w5fVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, w5fVar.c));
                            if (read < 0) {
                                x5fVar.d(w5fVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (x5fVar.a) {
                                    if (!x5fVar.u && x5fVar.m.get(Integer.valueOf(w5fVar.a)) == w5fVar && x5fVar.t) {
                                        w5fVar.c -= read;
                                        x5fVar.n(2, w5fVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        x5fVar.d(w5fVar, true);
                        return;
                    }
                }
                return;
            case 7:
                x5f x5fVar2 = (x5f) this.b;
                String str3 = (String) this.c;
                x5fVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str3.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        x5fVar2.h();
                    } else {
                        x5fVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    mk4.g(e, true);
                    x5fVar2.h();
                    return;
                }
            case 8:
                ((x5f) this.b).m((byte[]) this.c);
                return;
            case 9:
                q6f q6fVar = (q6f) this.b;
                String str4 = (String) this.c;
                r6f r6fVar = q6fVar.a;
                Activity parentActivity = r6fVar.getParentActivity();
                vh7 vh7Var = r6fVar.n;
                if (parentActivity != null) {
                    if (a41.a) {
                        mk4.b(str4);
                    }
                    str4.getClass();
                    if (str4.equals("share_game")) {
                        vh7Var.k.with_my_score = false;
                    } else if (str4.equals("share_score")) {
                        vh7Var.k.with_my_score = true;
                    }
                    r6fVar.showDialog(bxa.C0(r6fVar.getParentActivity(), vh7Var, null, false, r6fVar.h));
                    return;
                }
                return;
            case 10:
                r7f r7fVar = (r7f) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                r7fVar.t = tL_messageMediaWidget;
                r7fVar.s = tL_messageMediaWidget.public_data_hash;
                v7f.a(r7fVar, v7f.C(tL_messageMediaWidget.chat_data), v7f.C(tL_messageMediaWidget.public_data));
                return;
            case 11:
                a();
                return;
            case 12:
                r7f r7fVar2 = (r7f) this.b;
                String str5 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = v7f.c;
                r7fVar2.B = true;
                String a = r7fVar2.a();
                if (str5 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str5));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                    }
                }
                b8f b8fVar4 = r7fVar2.v;
                if (b8fVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = qo6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    b8fVar4.s = str;
                    b8fVar4.t = jSONObject3;
                }
                s3a s3aVar = r7fVar2.w;
                if (s3aVar != null && (b8fVar4 == null || b8fVar4.h <= 0)) {
                    s3aVar.q0("cached heights read");
                }
                if (r7fVar2.C) {
                    r7fVar2.C = false;
                    if (r7fVar2.z > 0 && b8fVar4 != null) {
                        v7f.A(r7fVar2);
                    }
                }
                v7f.o();
                return;
            case 13:
                TLObject tLObject2 = (TLObject) this.b;
                u7f u7fVar = (u7f) this.c;
                ConcurrentHashMap concurrentHashMap = v7f.a;
                unc uncVar = tLObject2 instanceof unc ? (unc) tLObject2 : null;
                u7fVar.f = 0;
                long j = u7fVar.b;
                int i2 = u7fVar.a;
                long j2 = u7fVar.c;
                HashMap hashMap2 = v7f.k;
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
                if (hashMap2.get(sb.toString()) == u7fVar) {
                    if (uncVar != null) {
                        int i3 = uncVar.period;
                        u7fVar.e = i3 <= 0 ? 30 : Math.max(5, Math.min(3600, i3));
                        if (uncVar instanceof vnc) {
                            vnc vncVar = (vnc) uncVar;
                            long j3 = vncVar.hash;
                            u7fVar.d = j3;
                            String str6 = vncVar.data;
                            if (j2 != 0) {
                                String C = v7f.C(str6);
                                for (r7f r7fVar3 : concurrentHashMap.values()) {
                                    if (r7fVar3.o && r7fVar3.b == i2 && r7fVar3.n == j2) {
                                        r7fVar3.s = j3;
                                        v7f.a(r7fVar3, r7fVar3.q, C);
                                    }
                                }
                                TLRPC.UserFull c2 = kq7.w1(i2).c2(j2);
                                if (c2 != null && (tL_botProfileWidget = c2.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str6;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String C2 = v7f.C(str6);
                                for (r7f r7fVar4 : concurrentHashMap.values()) {
                                    if (r7fVar4.b == i2 && r7fVar4.l == j && !r7fVar4.k && (!TextUtils.equals(r7fVar4.r, C2) || r7fVar4.s != j3)) {
                                        r7fVar4.s = j3;
                                        v7f.a(r7fVar4, r7fVar4.q, C2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = r7fVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        at7 b0 = at7.b0(i2);
                                        b0.a.b(new jg2(b0, r7fVar4.d, r7fVar4.c, str6 == null ? "" : str6, j3, (String) null));
                                    }
                                }
                            }
                        }
                    }
                    an.i3(u7fVar.g, u7fVar.e * 1000);
                    return;
                }
                return;
            case 14:
                ((x) this.b).r((y7f) this.c, "did not make a session in 15000 ms");
                return;
            case 15:
                z zVar = (z) this.b;
                String str7 = (String) this.c;
                if (zVar.A || (b8fVar = zVar.R) == null || (g8fVar = b8fVar.g) == null) {
                    return;
                }
                if (g8fVar.F || (g8fVar.w && g8fVar.E)) {
                    g8fVar.a.setCursor(str7);
                    return;
                }
                return;
            case 16:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (b8fVar2 = zVar2.R) == null || b8fVar2.d == null) {
                    return;
                }
                r7f g = v7f.g(b8fVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            s3a s3aVar2 = g.y;
                            if (s3aVar2 != null) {
                                view = s3aVar2.b0;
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
                if (TextUtils.isEmpty(optString3) || v7f.i || (T = LaunchActivity.T()) == null || T.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = T.getParentActivity();
                if (equals) {
                    g31.u(parentActivity2, optString3);
                    return;
                }
                v7f.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, T.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.V = qo6.M0(2131742218, null);
                alertDialog$Builder.a.X = qo6.a0(null, null, 2131742219, optString3);
                alertDialog$Builder.j(qo6.M0(2131747382, null), new ire(parentActivity2, optString3, b));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                df dfVar = alertDialog$Builder.a;
                dfVar.setOnDismissListener(new h5((byte) 7));
                if (T.showDialog(dfVar) == null) {
                    v7f.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (b8fVar3 = zVar3.R) == null) {
                    return;
                }
                b8fVar3.g(zVar3.U);
                return;
        }
    }
}
