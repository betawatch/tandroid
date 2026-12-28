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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.x;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gvf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gvf(TLObject tLObject, eyf eyfVar) {
        this.a = (byte) 10;
        this.c = tLObject;
        this.b = eyfVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        SQLiteCursor sQLiteCursor;
        ArrayList arrayList;
        xl7 xl7Var = (xl7) this.b;
        cyf cyfVar = (cyf) this.c;
        long j = cyfVar.c;
        int i = cyfVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = xl7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = xl7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            xl7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            nm.h3(new gvf(cyfVar, objArr, (byte) 9));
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
            dyf k = fyf.k(cyfVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        nm.h3(new gvf(cyfVar, objArr2, (byte) 9));
    }

    /* JADX WARN: Code restructure failed: missing block: B:294:?, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        j2d j2dVar;
        yn1 yn1Var;
        InputStream inputStream;
        String str;
        StringBuilder sb;
        nrb nrbVar;
        lyf lyfVar;
        qyf qyfVar;
        lyf lyfVar2;
        e T;
        lyf lyfVar3;
        byte b = 5;
        j2d j2dVar2 = null;
        r6 = null;
        r6 = null;
        View view = null;
        switch (this.a) {
            case 0:
                hvf hvfVar = (hvf) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i = hvfVar.a;
                hvfVar.g = true;
                if (tLObject instanceof ked) {
                    ked kedVar = (ked) tLObject;
                    gj7.w1(i).q4(kedVar.users, false);
                    gj7.w1(i).j4(kedVar.chats, false);
                    j2dVar = kedVar.webpage;
                    hvfVar.h = j2dVar;
                } else {
                    if (tLObject instanceof k2d) {
                        j2dVar = (k2d) tLObject;
                        if (j2dVar.cached_page instanceof shc) {
                            hvfVar.h = j2dVar;
                        }
                    }
                    hvfVar.h = null;
                    j2dVar = null;
                }
                if (j2dVar == null || j2dVar.cached_page != null) {
                    j2dVar2 = j2dVar;
                } else {
                    hvfVar.h = null;
                }
                if (!fna.r0 && j2dVar2 != null && (yn1Var = hvfVar.l) != null) {
                    yn1Var.run();
                }
                hvfVar.c();
                return;
            case 1:
                ((hvf) this.b).m.remove((qkf) this.c);
                return;
            case 2:
                final zvf zvfVar = (zvf) this.b;
                zvfVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: yvf
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str2 = (String) obj;
                        zvf zvfVar2 = zvf.this;
                        String[] strArr = zvfVar2.c;
                        strArr[0] = strArr[0].replace(zvfVar2.d, "/signature/".concat(str2.substring(1, str2.length() - 1)));
                        zvfVar2.b.countDown();
                    }
                });
                return;
            case 3:
                iwf iwfVar = (iwf) this.b;
                hwf hwfVar = (hwf) this.c;
                iwfVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = hwfVar.b.getInputStream();
                } catch (Exception unused) {
                    iwfVar.d(hwfVar, true);
                    return;
                }
                while (true) {
                    synchronized (iwfVar.a) {
                        while (!iwfVar.u && iwfVar.m.get(Integer.valueOf(hwfVar.a)) == hwfVar && (!iwfVar.t || !hwfVar.e || hwfVar.c == 0)) {
                            iwfVar.a.wait();
                        }
                        if (!iwfVar.u && iwfVar.m.get(Integer.valueOf(hwfVar.a)) == hwfVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, hwfVar.c));
                            if (read < 0) {
                                iwfVar.d(hwfVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (iwfVar.a) {
                                    if (!iwfVar.u && iwfVar.m.get(Integer.valueOf(hwfVar.a)) == hwfVar && iwfVar.t) {
                                        hwfVar.c -= read;
                                        iwfVar.n(2, hwfVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        iwfVar.d(hwfVar, true);
                        return;
                    }
                }
                return;
            case 4:
                iwf iwfVar2 = (iwf) this.b;
                String str2 = (String) this.c;
                iwfVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str2.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        iwfVar2.h();
                    } else {
                        iwfVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    tg4.g(e, true);
                    iwfVar2.h();
                    return;
                }
            case 5:
                ((iwf) this.b).m((byte[]) this.c);
                return;
            case 6:
                bxf bxfVar = (bxf) this.b;
                String str3 = (String) this.c;
                cxf cxfVar = bxfVar.a;
                Activity parentActivity = cxfVar.getParentActivity();
                xa7 xa7Var = cxfVar.n;
                if (parentActivity != null) {
                    if (y21.a) {
                        tg4.b(str3);
                    }
                    str3.getClass();
                    if (str3.equals("share_game")) {
                        xa7Var.k.with_my_score = false;
                    } else if (str3.equals("share_score")) {
                        xa7Var.k.with_my_score = true;
                    }
                    cxfVar.showDialog(rma.C0(cxfVar.getParentActivity(), xa7Var, null, false, cxfVar.h));
                    return;
                }
                return;
            case 7:
                cyf cyfVar = (cyf) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                cyfVar.t = tL_messageMediaWidget;
                cyfVar.s = tL_messageMediaWidget.public_data_hash;
                fyf.a(cyfVar, fyf.C(tL_messageMediaWidget.chat_data), fyf.C(tL_messageMediaWidget.public_data));
                return;
            case 8:
                a();
                return;
            case 9:
                cyf cyfVar2 = (cyf) this.b;
                String str4 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = fyf.c;
                cyfVar2.B = true;
                String a = cyfVar2.a();
                if (str4 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str4));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        tg4.g(e2, true);
                    }
                }
                lyf lyfVar4 = cyfVar2.v;
                if (lyfVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = ki6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    lyfVar4.s = str;
                    lyfVar4.t = jSONObject3;
                }
                ku9 ku9Var = cyfVar2.w;
                if (ku9Var != null && (lyfVar4 == null || lyfVar4.h <= 0)) {
                    ku9Var.q0("cached heights read");
                }
                if (cyfVar2.C) {
                    cyfVar2.C = false;
                    if (cyfVar2.z > 0 && lyfVar4 != null) {
                        fyf.A(cyfVar2);
                    }
                }
                fyf.o();
                return;
            case 10:
                TLObject tLObject2 = (TLObject) this.c;
                eyf eyfVar = (eyf) this.b;
                ConcurrentHashMap concurrentHashMap = fyf.a;
                med medVar = tLObject2 instanceof med ? (med) tLObject2 : null;
                eyfVar.f = 0;
                long j = eyfVar.b;
                int i2 = eyfVar.a;
                long j2 = eyfVar.c;
                HashMap hashMap2 = fyf.k;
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
                if (hashMap2.get(sb.toString()) == eyfVar) {
                    if (medVar != null) {
                        int i3 = medVar.period;
                        eyfVar.e = i3 <= 0 ? 30 : Math.max(5, Math.min(3600, i3));
                        if (medVar instanceof ned) {
                            ned nedVar = (ned) medVar;
                            long j3 = nedVar.hash;
                            eyfVar.d = j3;
                            String str5 = nedVar.data;
                            if (j2 != 0) {
                                String C = fyf.C(str5);
                                for (cyf cyfVar3 : concurrentHashMap.values()) {
                                    if (cyfVar3.o && cyfVar3.b == i2 && cyfVar3.n == j2) {
                                        cyfVar3.s = j3;
                                        fyf.a(cyfVar3, cyfVar3.q, C);
                                    }
                                }
                                rzc c2 = gj7.w1(i2).c2(j2);
                                if (c2 != null && (nrbVar = c2.bot_profile_widget) != null) {
                                    nrbVar.public_data = str5;
                                    nrbVar.public_data_hash = j3;
                                }
                            } else {
                                String C2 = fyf.C(str5);
                                for (cyf cyfVar4 : concurrentHashMap.values()) {
                                    if (cyfVar4.b == i2 && cyfVar4.l == j && !cyfVar4.k && (!TextUtils.equals(cyfVar4.r, C2) || cyfVar4.s != j3)) {
                                        cyfVar4.s = j3;
                                        fyf.a(cyfVar4, cyfVar4.q, C2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = cyfVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        xl7 b0 = xl7.b0(i2);
                                        b0.a.b(new be2(b0, cyfVar4.d, cyfVar4.c, str5 == null ? "" : str5, j3, (String) null));
                                    }
                                }
                            }
                        }
                    }
                    nm.i3(eyfVar.g, eyfVar.e * 1000);
                    return;
                }
                return;
            case 11:
                ((x) this.b).r((iyf) this.c, "did not make a session in 15000 ms");
                return;
            case 12:
                z zVar = (z) this.b;
                String str6 = (String) this.c;
                if (zVar.A || (lyfVar = zVar.R) == null || (qyfVar = lyfVar.g) == null) {
                    return;
                }
                if (qyfVar.F || (qyfVar.w && qyfVar.E)) {
                    qyfVar.a.setCursor(str6);
                    return;
                }
                return;
            case 13:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (lyfVar2 = zVar2.R) == null || lyfVar2.d == null) {
                    return;
                }
                cyf g = fyf.g(lyfVar2);
                String optString = jSONObject4.optString("kind");
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            ku9 ku9Var2 = g.y;
                            if (ku9Var2 != null) {
                                view = ku9Var2.b0;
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
                if (TextUtils.isEmpty(optString3) || fyf.i || (T = LaunchActivity.T()) == null || T.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity2 = T.getParentActivity();
                if (equals) {
                    e21.u(parentActivity2, optString3);
                    return;
                }
                fyf.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, T.getResourceProvider(), parentActivity2);
                alertDialog$Builder.a.V = ki6.M0(2131742218, null);
                alertDialog$Builder.a.X = ki6.a0(null, null, 2131742219, optString3);
                alertDialog$Builder.j(ki6.M0(2131747382, null), new vhf(parentActivity2, optString3, b));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.setOnDismissListener(new h5((byte) 7));
                if (T.showDialog(zeVar) == null) {
                    fyf.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (lyfVar3 = zVar3.R) == null) {
                    return;
                }
                lyfVar3.g(zVar3.U);
                return;
        }
    }

    public /* synthetic */ gvf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
