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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.x;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class i2g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i2g(Object obj, Object obj2, byte b) {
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
        hg7 hg7Var = (hg7) this.b;
        i9g i9gVar = (i9g) this.c;
        long j = i9gVar.c;
        int i = i9gVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = hg7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = hg7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            hg7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            pm.h3(new i2g(i9gVar, objArr, (byte) 18));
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
            j9g k = l9g.k(i9gVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        pm.h3(new i2g(i9gVar, objArr2, (byte) 18));
    }

    /* JADX WARN: Code restructure failed: missing block: B:294:?, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        xcd xcdVar;
        tm1 tm1Var;
        InputStream inputStream;
        String str;
        StringBuilder sb;
        ohb ohbVar;
        r9g r9gVar;
        w9g w9gVar;
        r9g r9gVar2;
        e T;
        r9g r9gVar3;
        byte b = 5;
        byte b2 = 2;
        xcd xcdVar2 = null;
        r6 = null;
        r6 = null;
        View view = null;
        switch (this.a) {
            case 0:
                bf[] bfVarArr = (bf[]) this.b;
                Runnable runnable = (Runnable) this.c;
                bfVarArr[0].dismiss();
                runnable.run();
                return;
            case 1:
                ((ViewGroup) this.c).removeView(((n3g) this.b).h);
                return;
            case 2:
                d0f d0fVar = (d0f) this.b;
                int[] iArr = (int[]) this.c;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    ((WallpapersListActivity) d0fVar.b).M0(true);
                    return;
                }
                return;
            case 3:
                d5g d5gVar = (d5g) this.b;
                String str2 = (String) this.c;
                d5gVar.d.clear();
                d5gVar.e.clear();
                d5gVar.f = true;
                d5gVar.F(str2, "", true);
                d5gVar.h = str2;
                d5gVar.f();
                d5gVar.H = null;
                return;
            case 4:
                d5g d5gVar2 = (d5g) this.b;
                mid midVar = (mid) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = d5gVar2.I;
                i = ((e) wallpapersListActivity).currentAccount;
                rd7.w1(i).o4(midVar.users, false);
                i2 = ((e) wallpapersListActivity).currentAccount;
                rd7.w1(i2).h4(midVar.chats, false);
                wallpapersListActivity.getMessagesStorage().s1(midVar.users, midVar.chats, true, true);
                String str3 = d5gVar2.y;
                d5gVar2.y = null;
                d5gVar2.F(str3, "", false);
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
                ((gv) this.b).j0.a((Integer) this.c);
                return;
            case 7:
                c8 c8Var = (c8) this.b;
                c8Var.setEnabled(((r6g) this.c).b() != null);
                c8Var.animate().alpha(c8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            case 8:
                j6g j6gVar = (j6g) this.b;
                String str4 = (String) this.c;
                rd7 messagesController = j6gVar.getMessagesController();
                messagesController.getClass();
                yyd yydVar = new yyd();
                yydVar.url = str4;
                yydVar.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(yydVar, new y87(messagesController, b2));
                j6gVar.a.j3.O(true);
                return;
            case 9:
                r6g r6gVar = (r6g) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i5 = r6gVar.a;
                r6gVar.g = true;
                if (tLObject instanceof xpd) {
                    xpd xpdVar = (xpd) tLObject;
                    rd7.w1(i5).o4(xpdVar.users, false);
                    rd7.w1(i5).h4(xpdVar.chats, false);
                    xcdVar = xpdVar.webpage;
                    r6gVar.h = xcdVar;
                } else {
                    if (tLObject instanceof hdd) {
                        xcdVar = (hdd) tLObject;
                        if (xcdVar.cached_page instanceof flc) {
                            r6gVar.h = xcdVar;
                        }
                    }
                    r6gVar.h = null;
                    xcdVar = null;
                }
                if (xcdVar == null || xcdVar.cached_page != null) {
                    xcdVar2 = xcdVar;
                } else {
                    r6gVar.h = null;
                }
                if (!yda.r0 && xcdVar2 != null && (tm1Var = r6gVar.l) != null) {
                    tm1Var.run();
                }
                r6gVar.c();
                return;
            case 10:
                ((r6g) this.b).m.remove((i2g) this.c);
                return;
            case 11:
                final h7g h7gVar = (h7g) this.b;
                h7gVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: g7g
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str5 = (String) obj;
                        h7g h7gVar2 = h7g.this;
                        String[] strArr = h7gVar2.c;
                        strArr[0] = strArr[0].replace(h7gVar2.d, "/signature/".concat(str5.substring(1, str5.length() - 1)));
                        h7gVar2.b.countDown();
                    }
                });
                return;
            case 12:
                q7g q7gVar = (q7g) this.b;
                p7g p7gVar = (p7g) this.c;
                q7gVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = p7gVar.b.getInputStream();
                } catch (Exception unused) {
                    q7gVar.d(p7gVar, true);
                    return;
                }
                while (true) {
                    synchronized (q7gVar.a) {
                        while (!q7gVar.u && q7gVar.m.get(Integer.valueOf(p7gVar.a)) == p7gVar && (!q7gVar.t || !p7gVar.e || p7gVar.c == 0)) {
                            q7gVar.a.wait();
                        }
                        if (!q7gVar.u && q7gVar.m.get(Integer.valueOf(p7gVar.a)) == p7gVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, p7gVar.c));
                            if (read < 0) {
                                q7gVar.d(p7gVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (q7gVar.a) {
                                    if (!q7gVar.u && q7gVar.m.get(Integer.valueOf(p7gVar.a)) == p7gVar && q7gVar.t) {
                                        p7gVar.c -= read;
                                        q7gVar.n(2, p7gVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        q7gVar.d(p7gVar, true);
                        return;
                    }
                }
                return;
            case 13:
                q7g q7gVar2 = (q7g) this.b;
                String str5 = (String) this.c;
                q7gVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str5.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        q7gVar2.h();
                    } else {
                        q7gVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    xc4.g(e, true);
                    q7gVar2.h();
                    return;
                }
            case 14:
                ((q7g) this.b).m((byte[]) this.c);
                return;
            case 15:
                h8g h8gVar = (h8g) this.b;
                String str6 = (String) this.c;
                i8g i8gVar = h8gVar.a;
                Activity parentActivity = i8gVar.getParentActivity();
                n57 n57Var = i8gVar.n;
                if (parentActivity != null) {
                    if (i21.a) {
                        xc4.b(str6);
                    }
                    str6.getClass();
                    if (str6.equals("share_game")) {
                        n57Var.k.with_my_score = false;
                    } else if (str6.equals("share_score")) {
                        n57Var.k.with_my_score = true;
                    }
                    i8gVar.showDialog(lda.C0(i8gVar.getParentActivity(), n57Var, null, false, i8gVar.h));
                    return;
                }
                return;
            case 16:
                i9g i9gVar = (i9g) this.b;
                kfc kfcVar = (kfc) this.c;
                i9gVar.t = kfcVar;
                i9gVar.s = kfcVar.public_data_hash;
                l9g.a(i9gVar, l9g.C(kfcVar.chat_data), l9g.C(kfcVar.public_data));
                return;
            case 17:
                a();
                return;
            case 18:
                i9g i9gVar2 = (i9g) this.b;
                String str7 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = l9g.c;
                i9gVar2.B = true;
                String a = i9gVar2.a();
                if (str7 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str7));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                    }
                }
                r9g r9gVar4 = i9gVar2.v;
                if (r9gVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = md6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    r9gVar4.s = str;
                    r9gVar4.t = jSONObject3;
                }
                yl9 yl9Var = i9gVar2.w;
                if (yl9Var != null && (r9gVar4 == null || r9gVar4.h <= 0)) {
                    yl9Var.q0("cached heights read");
                }
                if (i9gVar2.C) {
                    i9gVar2.C = false;
                    if (i9gVar2.z > 0 && r9gVar4 != null) {
                        l9g.A(i9gVar2);
                    }
                }
                l9g.o();
                return;
            case 19:
                TLObject tLObject2 = (TLObject) this.b;
                k9g k9gVar = (k9g) this.c;
                ConcurrentHashMap concurrentHashMap = l9g.a;
                zpd zpdVar = tLObject2 instanceof zpd ? (zpd) tLObject2 : null;
                k9gVar.f = 0;
                long j = k9gVar.b;
                int i6 = k9gVar.a;
                long j2 = k9gVar.c;
                HashMap hashMap2 = l9g.k;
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
                if (hashMap2.get(sb.toString()) == k9gVar) {
                    if (zpdVar != null) {
                        int i7 = zpdVar.period;
                        k9gVar.e = i7 <= 0 ? 30 : Math.max(5, Math.min(3600, i7));
                        if (zpdVar instanceof aqd) {
                            aqd aqdVar = (aqd) zpdVar;
                            long j3 = aqdVar.hash;
                            k9gVar.d = j3;
                            String str8 = aqdVar.data;
                            if (j2 != 0) {
                                String C = l9g.C(str8);
                                for (i9g i9gVar3 : concurrentHashMap.values()) {
                                    if (i9gVar3.o && i9gVar3.b == i6 && i9gVar3.n == j2) {
                                        i9gVar3.s = j3;
                                        l9g.a(i9gVar3, i9gVar3.q, C);
                                    }
                                }
                                x8d c2 = rd7.w1(i6).c2(j2);
                                if (c2 != null && (ohbVar = c2.bot_profile_widget) != null) {
                                    ohbVar.public_data = str8;
                                    ohbVar.public_data_hash = j3;
                                }
                            } else {
                                String C2 = l9g.C(str8);
                                for (i9g i9gVar4 : concurrentHashMap.values()) {
                                    if (i9gVar4.b == i6 && i9gVar4.l == j && !i9gVar4.k && (!TextUtils.equals(i9gVar4.r, C2) || i9gVar4.s != j3)) {
                                        i9gVar4.s = j3;
                                        l9g.a(i9gVar4, i9gVar4.q, C2);
                                        kfc kfcVar2 = i9gVar4.t;
                                        if (kfcVar2 != null) {
                                            kfcVar2.public_data_hash = j3;
                                        }
                                        hg7 c0 = hg7.c0(i6);
                                        c0.a.b(new yb2(c0, i9gVar4.d, i9gVar4.c, str8 == null ? "" : str8, j3, (String) null));
                                    }
                                }
                            }
                        }
                    }
                    pm.i3(k9gVar.g, k9gVar.e * 1000);
                    return;
                }
                return;
            case 20:
                ((x) this.b).r((o9g) this.c, "did not make a session in 15000 ms");
                return;
            case 21:
                z zVar = (z) this.b;
                String str9 = (String) this.c;
                if (zVar.A || (r9gVar = zVar.R) == null || (w9gVar = r9gVar.g) == null) {
                    return;
                }
                if (w9gVar.F || (w9gVar.w && w9gVar.E)) {
                    w9gVar.a.setCursor(str9);
                    return;
                }
                return;
            case 22:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (r9gVar2 = zVar2.R) == null || r9gVar2.d == null) {
                    return;
                }
                i9g g = l9g.g(r9gVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            yl9 yl9Var2 = g.y;
                            if (yl9Var2 != null) {
                                view = yl9Var2.b0;
                            } else {
                                xs0 xs0Var = g.p;
                                if (xs0Var != null) {
                                    view = xs0Var.h;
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
                if (TextUtils.isEmpty(optString3) || l9g.i || (T = LaunchActivity.T()) == null || T.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = T.getParentActivity();
                if (equals) {
                    i4h.u(parentActivity2, optString3);
                    return;
                }
                l9g.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, T.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.V = md6.M0(2131742119, null);
                alertDialog$Builder.a.X = md6.a0(null, null, 2131742120, optString3);
                alertDialog$Builder.j(md6.M0(2131747349, null), new ttf(parentActivity2, optString3, b));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.setOnDismissListener(new j5((byte) 7));
                if (T.showDialog(bfVar) == null) {
                    l9g.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (r9gVar3 = zVar3.R) == null) {
                    return;
                }
                r9gVar3.g(zVar3.U);
                return;
        }
    }
}
