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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.x;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jxf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jxf(int[] iArr, ConnectionsManager connectionsManager) {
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
        cn7 cn7Var = (cn7) this.b;
        w1g w1gVar = (w1g) this.c;
        long j = w1gVar.c;
        int i = w1gVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = cn7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = cn7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            cn7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            nm.h3(new jxf(w1gVar, objArr, (byte) 16));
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
            x1g k = z1g.k(w1gVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        nm.h3(new jxf(w1gVar, objArr2, (byte) 16));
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
        d5d d5dVar;
        zn1 zn1Var;
        InputStream inputStream;
        String str;
        StringBuilder sb;
        vtb vtbVar;
        f2g f2gVar;
        k2g k2gVar;
        f2g f2gVar2;
        e T;
        f2g f2gVar3;
        byte b = 2;
        d5d d5dVar2 = null;
        r5 = null;
        r5 = null;
        View view = null;
        switch (this.a) {
            case 0:
                kxf kxfVar = (kxf) this.b;
                int[] iArr = (int[]) this.c;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    kxfVar.a.M0(true);
                    return;
                }
                return;
            case 1:
                pxf pxfVar = (pxf) this.b;
                String str2 = (String) this.c;
                pxfVar.d.clear();
                pxfVar.e.clear();
                pxfVar.f = true;
                pxfVar.F(str2, "", true);
                pxfVar.h = str2;
                pxfVar.f();
                pxfVar.H = null;
                return;
            case 2:
                pxf pxfVar2 = (pxf) this.b;
                fad fadVar = (fad) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = pxfVar2.I;
                i = ((e) wallpapersListActivity).currentAccount;
                mk7.w1(i).o4(fadVar.users, false);
                i2 = ((e) wallpapersListActivity).currentAccount;
                mk7.w1(i2).h4(fadVar.chats, false);
                wallpapersListActivity.getMessagesStorage().s1(fadVar.users, fadVar.chats, true, true);
                String str3 = pxfVar2.y;
                pxfVar2.y = null;
                pxfVar2.F(str3, "", false);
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
                ((fv) this.b).j0.a((Integer) this.c);
                return;
            case 5:
                a8 a8Var = (a8) this.b;
                a8Var.setEnabled(((dzf) this.c).b() != null);
                a8Var.animate().alpha(a8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            case 6:
                vyf vyfVar = (vyf) this.b;
                String str4 = (String) this.c;
                mk7 messagesController = vyfVar.getMessagesController();
                messagesController.getClass();
                rpd rpdVar = new rpd();
                rpdVar.url = str4;
                rpdVar.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(rpdVar, new sf7(messagesController, b));
                vyfVar.a.j3.O(true);
                return;
            case 7:
                dzf dzfVar = (dzf) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i5 = dzfVar.a;
                dzfVar.g = true;
                if (tLObject instanceof ehd) {
                    ehd ehdVar = (ehd) tLObject;
                    mk7.w1(i5).o4(ehdVar.users, false);
                    mk7.w1(i5).h4(ehdVar.chats, false);
                    d5dVar = ehdVar.webpage;
                    dzfVar.h = d5dVar;
                } else {
                    if (tLObject instanceof e5d) {
                        d5dVar = (e5d) tLObject;
                        if (d5dVar.cached_page instanceof kkc) {
                            dzfVar.h = d5dVar;
                        }
                    }
                    dzfVar.h = null;
                    d5dVar = null;
                }
                if (d5dVar == null || d5dVar.cached_page != null) {
                    d5dVar2 = d5dVar;
                } else {
                    dzfVar.h = null;
                }
                if (!apa.r0 && d5dVar2 != null && (zn1Var = dzfVar.l) != null) {
                    zn1Var.run();
                }
                dzfVar.c();
                return;
            case 8:
                ((dzf) this.b).m.remove((jxf) this.c);
                return;
            case 9:
                final uzf uzfVar = (uzf) this.b;
                uzfVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: tzf
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str5 = (String) obj;
                        uzf uzfVar2 = uzf.this;
                        String[] strArr = uzfVar2.c;
                        strArr[0] = strArr[0].replace(uzfVar2.d, "/signature/".concat(str5.substring(1, str5.length() - 1)));
                        uzfVar2.b.countDown();
                    }
                });
                return;
            case 10:
                d0g d0gVar = (d0g) this.b;
                c0g c0gVar = (c0g) this.c;
                d0gVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = c0gVar.b.getInputStream();
                } catch (Exception unused) {
                    d0gVar.d(c0gVar, true);
                    return;
                }
                while (true) {
                    synchronized (d0gVar.a) {
                        while (!d0gVar.u && d0gVar.m.get(Integer.valueOf(c0gVar.a)) == c0gVar && (!d0gVar.t || !c0gVar.e || c0gVar.c == 0)) {
                            d0gVar.a.wait();
                        }
                        if (!d0gVar.u && d0gVar.m.get(Integer.valueOf(c0gVar.a)) == c0gVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, c0gVar.c));
                            if (read < 0) {
                                d0gVar.d(c0gVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (d0gVar.a) {
                                    if (!d0gVar.u && d0gVar.m.get(Integer.valueOf(c0gVar.a)) == c0gVar && d0gVar.t) {
                                        c0gVar.c -= read;
                                        d0gVar.n(2, c0gVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        d0gVar.d(c0gVar, true);
                        return;
                    }
                }
                return;
            case 11:
                d0g d0gVar2 = (d0g) this.b;
                String str5 = (String) this.c;
                d0gVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str5.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        d0gVar2.h();
                    } else {
                        d0gVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    ug4.g(e, true);
                    d0gVar2.h();
                    return;
                }
            case 12:
                ((d0g) this.b).m((byte[]) this.c);
                return;
            case 13:
                v0g v0gVar = (v0g) this.b;
                String str6 = (String) this.c;
                w0g w0gVar = v0gVar.a;
                Activity parentActivity = w0gVar.getParentActivity();
                dc7 dc7Var = w0gVar.n;
                if (parentActivity != null) {
                    if (z21.a) {
                        ug4.b(str6);
                    }
                    str6.getClass();
                    if (str6.equals("share_game")) {
                        dc7Var.k.with_my_score = false;
                    } else if (str6.equals("share_score")) {
                        dc7Var.k.with_my_score = true;
                    }
                    w0gVar.showDialog(noa.C0(w0gVar.getParentActivity(), dc7Var, null, false, w0gVar.h));
                    return;
                }
                return;
            case 14:
                w1g w1gVar = (w1g) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                w1gVar.t = tL_messageMediaWidget;
                w1gVar.s = tL_messageMediaWidget.public_data_hash;
                z1g.a(w1gVar, z1g.C(tL_messageMediaWidget.chat_data), z1g.C(tL_messageMediaWidget.public_data));
                return;
            case 15:
                a();
                return;
            case 16:
                w1g w1gVar2 = (w1g) this.b;
                String str7 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = z1g.c;
                w1gVar2.B = true;
                String a = w1gVar2.a();
                if (str7 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str7));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                    }
                }
                f2g f2gVar4 = w1gVar2.v;
                if (f2gVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = fj6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    f2gVar4.s = str;
                    f2gVar4.t = jSONObject3;
                }
                ew9 ew9Var = w1gVar2.w;
                if (ew9Var != null && (f2gVar4 == null || f2gVar4.h <= 0)) {
                    ew9Var.q0("cached heights read");
                }
                if (w1gVar2.C) {
                    w1gVar2.C = false;
                    if (w1gVar2.z > 0 && f2gVar4 != null) {
                        z1g.A(w1gVar2);
                    }
                }
                z1g.o();
                return;
            case 17:
                TLObject tLObject2 = (TLObject) this.b;
                y1g y1gVar = (y1g) this.c;
                ConcurrentHashMap concurrentHashMap = z1g.a;
                ghd ghdVar = tLObject2 instanceof ghd ? (ghd) tLObject2 : null;
                y1gVar.f = 0;
                long j = y1gVar.b;
                int i6 = y1gVar.a;
                long j2 = y1gVar.c;
                HashMap hashMap2 = z1g.k;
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
                if (hashMap2.get(sb.toString()) == y1gVar) {
                    if (ghdVar != null) {
                        int i7 = ghdVar.period;
                        y1gVar.e = i7 <= 0 ? 30 : Math.max(5, Math.min(3600, i7));
                        if (ghdVar instanceof hhd) {
                            hhd hhdVar = (hhd) ghdVar;
                            long j3 = hhdVar.hash;
                            y1gVar.d = j3;
                            String str8 = hhdVar.data;
                            if (j2 != 0) {
                                String C = z1g.C(str8);
                                for (w1g w1gVar3 : concurrentHashMap.values()) {
                                    if (w1gVar3.o && w1gVar3.b == i6 && w1gVar3.n == j2) {
                                        w1gVar3.s = j3;
                                        z1g.a(w1gVar3, w1gVar3.q, C);
                                    }
                                }
                                l2d c2 = mk7.w1(i6).c2(j2);
                                if (c2 != null && (vtbVar = c2.bot_profile_widget) != null) {
                                    vtbVar.public_data = str8;
                                    vtbVar.public_data_hash = j3;
                                }
                            } else {
                                String C2 = z1g.C(str8);
                                for (w1g w1gVar4 : concurrentHashMap.values()) {
                                    if (w1gVar4.b == i6 && w1gVar4.l == j && !w1gVar4.k && (!TextUtils.equals(w1gVar4.r, C2) || w1gVar4.s != j3)) {
                                        w1gVar4.s = j3;
                                        z1g.a(w1gVar4, w1gVar4.q, C2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = w1gVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        long j4 = j3;
                                        cn7 c0 = cn7.c0(i6);
                                        c0.a.b(new ce2(c0, w1gVar4.d, w1gVar4.c, str8 == null ? "" : str8, j4, (String) null));
                                        j3 = j4;
                                    }
                                }
                            }
                        }
                    }
                    nm.i3(y1gVar.g, y1gVar.e * 1000);
                    return;
                }
                return;
            case 18:
                ((x) this.b).r((c2g) this.c, "did not make a session in 15000 ms");
                return;
            case 19:
                z zVar = (z) this.b;
                String str9 = (String) this.c;
                if (zVar.A || (f2gVar = zVar.R) == null || (k2gVar = f2gVar.g) == null) {
                    return;
                }
                if (k2gVar.F || (k2gVar.w && k2gVar.E)) {
                    k2gVar.a.setCursor(str9);
                    return;
                }
                return;
            case 20:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (f2gVar2 = zVar2.R) == null || f2gVar2.d == null) {
                    return;
                }
                w1g g = z1g.g(f2gVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            ew9 ew9Var2 = g.y;
                            if (ew9Var2 != null) {
                                view = ew9Var2.b0;
                            } else {
                                lt0 lt0Var = g.p;
                                if (lt0Var != null) {
                                    view = lt0Var.h;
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
                if (TextUtils.isEmpty(optString3) || z1g.i || (T = LaunchActivity.T()) == null || T.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = T.getParentActivity();
                if (equals) {
                    f21.u(parentActivity2, optString3);
                    return;
                }
                z1g.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, T.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.V = fj6.M0(2131742183, null);
                alertDialog$Builder.a.X = fj6.a0(null, null, 2131742184, optString3);
                alertDialog$Builder.j(fj6.M0(2131747349, null), new wkf(parentActivity2, optString3, (byte) 6));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.setOnDismissListener(new h5((byte) 7));
                if (T.showDialog(zeVar) == null) {
                    z1g.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (f2gVar3 = zVar3.R) == null) {
                    return;
                }
                f2gVar3.g(zVar3.U);
                return;
        }
    }

    public /* synthetic */ jxf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
