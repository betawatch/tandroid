// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.x;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uld implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uld(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:220:0x0388  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        ArrayList arrayList;
        String str;
        StringBuilder sb;
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        hmd hmdVar;
        mmd mmdVar;
        hmd hmdVar2;
        e S;
        hmd hmdVar3;
        SQLiteCursor sQLiteCursor2 = null;
        r4 = null;
        r4 = null;
        View view = null;
        r4 = null;
        r4 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        switch (this.a) {
            case 0:
                ((hr3) this.b).a(null, (TLRPC.TL_error) this.c);
                return;
            case 1:
                sr7 sr7Var = (sr7) this.b;
                xld xldVar = (xld) this.c;
                long j = xldVar.c;
                int i = xldVar.d;
                ArrayList arrayList2 = new ArrayList();
                byte b = 2;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = sr7Var.b;
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                        try {
                            if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                                sQLiteCursor3 = queryFinalized.stringValue(0);
                            }
                            queryFinalized.dispose();
                            SQLiteCursor queryFinalized2 = sr7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                                } catch (Exception e) {
                                    e = e;
                                    sQLiteCursor = sQLiteCursor3;
                                    sQLiteCursor4 = queryFinalized2;
                                    sr7Var.p(e, true);
                                    if (sQLiteCursor4 != null) {
                                        sQLiteCursor4.dispose();
                                    }
                                    sQLiteCursor2 = sQLiteCursor;
                                    Object[] objArr = {sQLiteCursor2, arrayList2};
                                    arrayList = (ArrayList) objArr[1];
                                    if (!arrayList.isEmpty()) {
                                    }
                                    cm.f3(new uld(xldVar, objArr, b));
                                    return;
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
                    yld k = amd.k(xldVar.a());
                    synchronized (k) {
                        if (k.a.isEmpty()) {
                            for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                                k.a.add((int[]) arrayList.get(i2));
                            }
                        }
                    }
                }
                cm.f3(new uld(xldVar, objArr2, b));
                return;
            case 2:
                xld xldVar2 = (xld) this.b;
                String str2 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = amd.c;
                xldVar2.B = true;
                String a = xldVar2.a();
                if (str2 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str2));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e4) {
                        pj4.g(e4, true);
                    }
                }
                hmd hmdVar4 = xldVar2.v;
                if (hmdVar4 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = on6.D0().y.toLanguageTag();
                    } catch (Exception unused) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    hmdVar4.s = str;
                    hmdVar4.t = jSONObject3;
                }
                j2a j2aVar = xldVar2.w;
                if (j2aVar != null && (hmdVar4 == null || hmdVar4.h <= 0)) {
                    j2aVar.q0("cached heights read");
                }
                if (xldVar2.C) {
                    xldVar2.C = false;
                    if (xldVar2.z > 0 && hmdVar4 != null) {
                        amd.B(xldVar2);
                    }
                }
                amd.o();
                return;
            case 3:
                TLObject tLObject = (TLObject) this.b;
                zld zldVar = (zld) this.c;
                ConcurrentHashMap concurrentHashMap = amd.a;
                TLRPC.messages_WidgetPublicData messages_widgetpublicdata = tLObject instanceof TLRPC.messages_WidgetPublicData ? (TLRPC.messages_WidgetPublicData) tLObject : null;
                zldVar.f = 0;
                long j2 = zldVar.b;
                int i3 = zldVar.a;
                long j3 = zldVar.c;
                HashMap hashMap2 = amd.l;
                if (j3 != 0) {
                    sb = new StringBuilder();
                    sb.append(i3);
                    sb.append("/bot");
                    sb.append(j3);
                } else {
                    sb = new StringBuilder();
                    sb.append(i3);
                    sb.append("/");
                    sb.append(j2);
                }
                if (hashMap2.get(sb.toString()) == zldVar) {
                    if (messages_widgetpublicdata != null) {
                        int i4 = messages_widgetpublicdata.period;
                        zldVar.e = i4 <= 0 ? 30 : Math.max(5, Math.min(3600, i4));
                        if (messages_widgetpublicdata instanceof TLRPC.TL_messages_widgetPublicData) {
                            TLRPC.TL_messages_widgetPublicData tL_messages_widgetPublicData = (TLRPC.TL_messages_widgetPublicData) messages_widgetpublicdata;
                            long j4 = tL_messages_widgetPublicData.hash;
                            zldVar.d = j4;
                            String str3 = tL_messages_widgetPublicData.data;
                            if (j3 != 0) {
                                String D = amd.D(str3);
                                for (xld xldVar3 : concurrentHashMap.values()) {
                                    if (xldVar3.o && xldVar3.b == i3 && xldVar3.n == j3) {
                                        xldVar3.s = j4;
                                        amd.a(xldVar3, xldVar3.q, D);
                                    }
                                }
                                TLRPC.UserFull Y1 = ep7.s1(i3).Y1(j3);
                                if (Y1 != null && (tL_botProfileWidget = Y1.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str3;
                                    tL_botProfileWidget.public_data_hash = j4;
                                }
                            } else {
                                String D2 = amd.D(str3);
                                for (xld xldVar4 : concurrentHashMap.values()) {
                                    if (xldVar4.b == i3 && xldVar4.l == j2 && !xldVar4.k && (!TextUtils.equals(xldVar4.r, D2) || xldVar4.s != j4)) {
                                        xldVar4.s = j4;
                                        amd.a(xldVar4, xldVar4.q, D2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget = xldVar4.t;
                                        if (tL_messageMediaWidget != null) {
                                            tL_messageMediaWidget.public_data_hash = j4;
                                        }
                                        long j5 = j4;
                                        sr7 a0 = sr7.a0(i3);
                                        a0.a.b(new of2(a0, xldVar4.d, xldVar4.c, str3 == null ? "" : str3, j5, (String) null));
                                        j4 = j5;
                                    }
                                }
                            }
                        }
                    }
                    cm.g3(zldVar.g, zldVar.e * 1000);
                    return;
                }
                return;
            case 4:
                ((x) this.b).r((dmd) this.c, "did not make a session in 15000 ms");
                return;
            case 5:
                z zVar = (z) this.b;
                String str4 = (String) this.c;
                if (zVar.A || (hmdVar = zVar.R) == null || (mmdVar = hmdVar.g) == null) {
                    return;
                }
                if (mmdVar.F || (mmdVar.w && mmdVar.E)) {
                    mmdVar.a.setCursor(str4);
                    return;
                }
                return;
            case 6:
                z zVar2 = (z) this.b;
                JSONObject jSONObject4 = (JSONObject) this.c;
                if (zVar2.A || (hmdVar2 = zVar2.R) == null || hmdVar2.d == null) {
                    return;
                }
                xld g = amd.g(hmdVar2);
                String optString = jSONObject4.optString("kind");
                byte b2 = 3;
                if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                    if ("haptic".equals(optString)) {
                        if (g != null && g.z != 0) {
                            j2a j2aVar2 = g.y;
                            if (j2aVar2 != null) {
                                view = j2aVar2.b0;
                            } else {
                                ot0 ot0Var = g.p;
                                if (ot0Var != null) {
                                    view = ot0Var.h;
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
                if (TextUtils.isEmpty(optString3) || amd.i || (S = LaunchActivity.S()) == null || S.getParentActivity() == null) {
                    return;
                }
                Activity parentActivity = S.getParentActivity();
                if (equals) {
                    l21.u(parentActivity, optString3);
                    return;
                }
                amd.i = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S.getResourceProvider(), parentActivity);
                alertDialog$Builder.a.V = on6.M0(2131742291, null);
                alertDialog$Builder.a.X = on6.a0(null, null, 2131742292, optString3);
                alertDialog$Builder.j(on6.M0(2131747423, null), new fed(parentActivity, optString3, b2));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.setOnDismissListener(new h5((byte) 7));
                if (S.showDialog(eeVar) == null) {
                    amd.i = false;
                    return;
                }
                return;
            default:
                z zVar3 = (z) this.b;
                zVar3.U = ((Exception) this.c).toString();
                if (zVar3.A || (hmdVar3 = zVar3.R) == null) {
                    return;
                }
                hmdVar3.g(zVar3.U);
                return;
        }
    }
}
