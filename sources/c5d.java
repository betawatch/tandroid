// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_toggleWebBrowserSettingsException;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.x;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c5d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c5d(Object obj, Object obj2, byte b) {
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
        en7 en7Var = (en7) this.b;
        wed wedVar = (wed) this.c;
        long j = wedVar.c;
        int i = wedVar.d;
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor2 = null;
        r11 = null;
        r11 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLiteCursor sQLiteCursor4 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = en7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT local FROM widget_state WHERE uid = " + j + " AND mid = " + i, new Object[0]);
                try {
                    if (queryFinalized.next() && !queryFinalized.isNull(0)) {
                        sQLiteCursor3 = queryFinalized.stringValue(0);
                    }
                    queryFinalized.dispose();
                    SQLiteCursor queryFinalized2 = en7Var.b.queryFinalized("SELECT width, height, anchor FROM widget_heights WHERE uid = " + j + " AND mid = " + i + " ORDER BY date DESC", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            arrayList2.add(new int[]{queryFinalized2.intValue(0), queryFinalized2.intValue(1), queryFinalized2.intValue(2)});
                        } catch (Exception e) {
                            SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                            sQLiteCursor4 = queryFinalized2;
                            e = e;
                            sQLiteCursor = sQLiteCursor5;
                            en7Var.p(e, true);
                            if (sQLiteCursor4 != null) {
                                sQLiteCursor4.dispose();
                            }
                            sQLiteCursor2 = sQLiteCursor;
                            Object[] objArr = {sQLiteCursor2, arrayList2};
                            arrayList = (ArrayList) objArr[1];
                            if (!arrayList.isEmpty()) {
                            }
                            bm.g3(new c5d(wedVar, objArr, (byte) 26));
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
            xed k = zed.k(wedVar.a());
            synchronized (k) {
                if (k.a.isEmpty()) {
                    for (int i2 = 0; i2 < arrayList.size() && i2 < 4; i2++) {
                        k.a.add((int[]) arrayList.get(i2));
                    }
                }
            }
        }
        bm.g3(new c5d(wedVar, objArr2, (byte) 26));
    }

    /* JADX WARN: Code restructure failed: missing block: B:229:?, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        TLRPC.WebPage webPage;
        sn1 sn1Var;
        InputStream inputStream;
        String str;
        StringBuilder sb;
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        ffd ffdVar;
        kfd kfdVar;
        byte b = 2;
        TLRPC.WebPage webPage2 = null;
        switch (this.a) {
            case 0:
                ((b5d) this.b).f((Canvas) this.c);
                return;
            case 1:
                ((ViewGroup) this.c).removeView(((n5d) this.b).h);
                return;
            case 2:
                p5d p5dVar = (p5d) this.b;
                r5d r5dVar = (r5d) this.c;
                p5dVar.getClass();
                try {
                    EGLDisplay eGLDisplay = p5dVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = p5dVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, p5dVar.j);
                        EGLSurface eGLSurface2 = r5dVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(p5dVar.i, eGLSurface2);
                        }
                        r5dVar.h = EGL14.EGL_NO_SURFACE;
                        if (p5dVar.f.length == 0) {
                            p5dVar.b();
                        }
                    }
                    return;
                } finally {
                    r5dVar.b.release();
                }
            case 3:
                ((cqc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 4:
                x6d x6dVar = (x6d) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (x6dVar.b1 || userFull == null) {
                    return;
                }
                x6dVar.D1 = SystemClock.elapsedRealtime();
                TL_wallet.card cardVar = userFull.wallet_card;
                if (cardVar == null) {
                    cardVar = new TL_wallet.card();
                }
                x6dVar.d(cardVar);
                return;
            case 5:
                b7d b7dVar = (b7d) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof s4d) {
                    b7dVar.getClass();
                    if (j41.a(eVar)) {
                        j41.b0(eVar).I(R.raw.contact_check, wi6.M0(2131742559, null), wi6.M0(2131742558, null)).j();
                    }
                }
                b7dVar.finishFragment();
                return;
            case 6:
                h7d h7dVar = (h7d) this.b;
                y95 y95Var = (y95) this.c;
                h7dVar.getClass();
                y95Var.C();
                h7dVar.a.g3.O(true);
                return;
            case 7:
                h7d h7dVar2 = (h7d) this.b;
                c cVar = (c) this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h7dVar2.getResourceProvider(), h7dVar2.getParentActivity());
                alertDialog$Builder.a.S = wi6.M0(2131742602, null);
                alertDialog$Builder.a.U = wi6.M0(2131742604, null);
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.j(wi6.M0(2131742607, null), new n2a(h7dVar2, cVar, (byte) 29));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 8:
                de[] deVarArr = (de[]) this.b;
                Runnable runnable = (Runnable) this.c;
                deVarArr[0].dismiss();
                runnable.run();
                return;
            case 9:
                ((ViewGroup) this.c).removeView(((q8d) this.b).h);
                return;
            case 10:
                iad iadVar = (iad) this.b;
                int[] iArr = (int[]) this.c;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    iadVar.a.F0(true);
                    return;
                }
                return;
            case 11:
                nad nadVar = (nad) this.b;
                String str2 = (String) this.c;
                nadVar.d.clear();
                nadVar.e.clear();
                nadVar.f = true;
                nadVar.F(str2, "", true);
                nadVar.h = str2;
                nadVar.f();
                nadVar.E = null;
                return;
            case 12:
                nad nadVar2 = (nad) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = nadVar2.F;
                i = ((e) wallpapersListActivity).currentAccount;
                pk7.u1(i).m4(tL_contacts_resolvedPeer.users, false);
                i2 = ((e) wallpapersListActivity).currentAccount;
                pk7.u1(i2).f4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str3 = nadVar2.y;
                nadVar2.y = null;
                nadVar2.F(str3, "", false);
                return;
            case 13:
                int[] iArr2 = (int[]) this.b;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.c;
                int i4 = iArr2[0];
                if (i4 != 0) {
                    connectionsManager.cancelRequest(i4, true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 14:
                ((tu) this.b).g0.a((Integer) this.c);
                return;
            case 15:
                c8 c8Var = (c8) this.b;
                c8Var.setEnabled(((bcd) this.c).b() != null);
                c8Var.animate().alpha(c8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            case 16:
                ubd ubdVar = (ubd) this.b;
                String str4 = (String) this.c;
                pk7 messagesController = ubdVar.getMessagesController();
                messagesController.getClass();
                TLMethod_account_toggleWebBrowserSettingsException tLMethod_account_toggleWebBrowserSettingsException = new TLMethod_account_toggleWebBrowserSettingsException();
                tLMethod_account_toggleWebBrowserSettingsException.url = str4;
                tLMethod_account_toggleWebBrowserSettingsException.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(tLMethod_account_toggleWebBrowserSettingsException, new yf7(messagesController, b));
                ubdVar.a.g3.O(true);
                return;
            case 17:
                bcd bcdVar = (bcd) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i5 = bcdVar.a;
                bcdVar.g = true;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    pk7.u1(i5).m4(tL_messages_webPage.users, false);
                    pk7.u1(i5).f4(tL_messages_webPage.chats, false);
                    webPage = tL_messages_webPage.webpage;
                    bcdVar.h = webPage;
                } else {
                    if (tLObject instanceof TLRPC.TL_webPage) {
                        webPage = (TLRPC.TL_webPage) tLObject;
                        if (webPage.cached_page instanceof TL_iv.TL_page) {
                            bcdVar.h = webPage;
                        }
                    }
                    bcdVar.h = null;
                    webPage = null;
                }
                if (webPage == null || webPage.cached_page != null) {
                    webPage2 = webPage;
                } else {
                    bcdVar.h = null;
                }
                if (!hqa.r0 && webPage2 != null && (sn1Var = bcdVar.l) != null) {
                    sn1Var.run();
                }
                bcdVar.c();
                return;
            case 18:
                ((bcd) this.b).m.remove((c5d) this.c);
                return;
            case 19:
                final scd scdVar = (scd) this.b;
                scdVar.e.b.evaluateJavascript((String) this.c, new ValueCallback() { // from class: rcd
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        String str5 = (String) obj;
                        scd scdVar2 = scd.this;
                        String[] strArr = scdVar2.c;
                        strArr[0] = strArr[0].replace(scdVar2.d, "/signature/".concat(str5.substring(1, str5.length() - 1)));
                        scdVar2.b.countDown();
                    }
                });
                return;
            case 20:
                bdd bddVar = (bdd) this.b;
                add addVar = (add) this.c;
                bddVar.getClass();
                byte[] bArr = new byte[65536];
                try {
                    inputStream = addVar.b.getInputStream();
                } catch (Exception unused) {
                    bddVar.d(addVar, true);
                    return;
                }
                while (true) {
                    synchronized (bddVar.a) {
                        while (!bddVar.u && bddVar.m.get(Integer.valueOf(addVar.a)) == addVar && (!bddVar.t || !addVar.e || addVar.c == 0)) {
                            bddVar.a.wait();
                        }
                        if (!bddVar.u && bddVar.m.get(Integer.valueOf(addVar.a)) == addVar) {
                            int read = inputStream.read(bArr, 0, (int) Math.min(65536L, addVar.c));
                            if (read < 0) {
                                bddVar.d(addVar, true);
                                return;
                            }
                            if (read != 0) {
                                byte[] bArr2 = new byte[read];
                                System.arraycopy(bArr, 0, bArr2, 0, read);
                                synchronized (bddVar.a) {
                                    if (!bddVar.u && bddVar.m.get(Integer.valueOf(addVar.a)) == addVar && bddVar.t) {
                                        addVar.c -= read;
                                        bddVar.n(2, addVar.a, bArr2);
                                    }
                                }
                            }
                        }
                        bddVar.d(addVar, true);
                        return;
                    }
                }
                return;
            case 21:
                bdd bddVar2 = (bdd) this.b;
                String str5 = (String) this.c;
                bddVar2.getClass();
                try {
                    byte[] decode = Base64.decode(str5.substring(14), 2);
                    if (decode.length < 8 || decode.length > 1048584) {
                        bddVar2.h();
                    } else {
                        bddVar2.m(decode);
                    }
                    return;
                } catch (IllegalArgumentException e) {
                    zf4.g(e, true);
                    bddVar2.h();
                    return;
                }
            case 22:
                ((bdd) this.b).m((byte[]) this.c);
                return;
            case 23:
                udd uddVar = (udd) this.b;
                String str6 = (String) this.c;
                vdd vddVar = uddVar.a;
                Activity parentActivity = vddVar.getParentActivity();
                fc7 fc7Var = vddVar.n;
                if (parentActivity != null) {
                    if (l21.a) {
                        zf4.b(str6);
                    }
                    str6.getClass();
                    if (str6.equals("share_game")) {
                        fc7Var.k.with_my_score = false;
                    } else if (str6.equals("share_score")) {
                        fc7Var.k.with_my_score = true;
                    }
                    vddVar.showDialog(tpa.C0(vddVar.getParentActivity(), fc7Var, null, false, vddVar.h));
                    return;
                }
                return;
            case 24:
                wed wedVar = (wed) this.b;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) this.c;
                wedVar.t = tL_messageMediaWidget;
                wedVar.s = tL_messageMediaWidget.public_data_hash;
                zed.a(wedVar, zed.C(tL_messageMediaWidget.chat_data), zed.C(tL_messageMediaWidget.public_data));
                return;
            case 25:
                a();
                return;
            case 26:
                wed wedVar2 = (wed) this.b;
                String str7 = (String) ((Object[]) this.c)[0];
                HashMap hashMap = zed.c;
                wedVar2.B = true;
                String a = wedVar2.a();
                if (str7 != null && !hashMap.containsKey(a)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("local", new JSONObject(str7));
                        hashMap.put(a, jSONObject);
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                    }
                }
                ffd ffdVar2 = wedVar2.v;
                if (ffdVar2 != null) {
                    JSONObject jSONObject2 = (JSONObject) hashMap.get(a);
                    try {
                        str = wi6.D0().y.toLanguageTag();
                    } catch (Exception unused2) {
                        str = null;
                    }
                    String jSONObject3 = jSONObject2 != null ? jSONObject2.toString() : null;
                    ffdVar2.s = str;
                    ffdVar2.t = jSONObject3;
                }
                hx9 hx9Var = wedVar2.w;
                if (hx9Var != null && (ffdVar2 == null || ffdVar2.h <= 0)) {
                    hx9Var.q0("cached heights read");
                }
                if (wedVar2.C) {
                    wedVar2.C = false;
                    if (wedVar2.z > 0 && ffdVar2 != null) {
                        zed.A(wedVar2);
                    }
                }
                zed.o();
                return;
            case 27:
                TLObject tLObject2 = (TLObject) this.b;
                yed yedVar = (yed) this.c;
                ConcurrentHashMap concurrentHashMap = zed.a;
                TLRPC.messages_WidgetPublicData messages_widgetpublicdata = tLObject2 instanceof TLRPC.messages_WidgetPublicData ? (TLRPC.messages_WidgetPublicData) tLObject2 : null;
                yedVar.f = 0;
                long j = yedVar.b;
                int i6 = yedVar.a;
                long j2 = yedVar.c;
                HashMap hashMap2 = zed.k;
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
                if (hashMap2.get(sb.toString()) == yedVar) {
                    if (messages_widgetpublicdata != null) {
                        int i7 = messages_widgetpublicdata.period;
                        yedVar.e = i7 <= 0 ? 30 : Math.max(5, Math.min(3600, i7));
                        if (messages_widgetpublicdata instanceof TLRPC.TL_messages_widgetPublicData) {
                            TLRPC.TL_messages_widgetPublicData tL_messages_widgetPublicData = (TLRPC.TL_messages_widgetPublicData) messages_widgetpublicdata;
                            long j3 = tL_messages_widgetPublicData.hash;
                            yedVar.d = j3;
                            String str8 = tL_messages_widgetPublicData.data;
                            if (j2 != 0) {
                                String C = zed.C(str8);
                                for (wed wedVar3 : concurrentHashMap.values()) {
                                    if (wedVar3.o && wedVar3.b == i6 && wedVar3.n == j2) {
                                        wedVar3.s = j3;
                                        zed.a(wedVar3, wedVar3.q, C);
                                    }
                                }
                                TLRPC.UserFull a2 = pk7.u1(i6).a2(j2);
                                if (a2 != null && (tL_botProfileWidget = a2.bot_profile_widget) != null) {
                                    tL_botProfileWidget.public_data = str8;
                                    tL_botProfileWidget.public_data_hash = j3;
                                }
                            } else {
                                String C2 = zed.C(str8);
                                for (wed wedVar4 : concurrentHashMap.values()) {
                                    if (wedVar4.b == i6 && wedVar4.l == j && !wedVar4.k && (!TextUtils.equals(wedVar4.r, C2) || wedVar4.s != j3)) {
                                        wedVar4.s = j3;
                                        zed.a(wedVar4, wedVar4.q, C2);
                                        TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = wedVar4.t;
                                        if (tL_messageMediaWidget2 != null) {
                                            tL_messageMediaWidget2.public_data_hash = j3;
                                        }
                                        long j4 = j3;
                                        en7 a0 = en7.a0(i6);
                                        a0.a.b(new le2(a0, wedVar4.d, wedVar4.c, str8 == null ? "" : str8, j4, (String) null));
                                        j3 = j4;
                                    }
                                }
                            }
                        }
                    }
                    bm.h3(yedVar.g, yedVar.e * 1000);
                    return;
                }
                return;
            case 28:
                ((x) this.b).r((cfd) this.c, "did not make a session in 15000 ms");
                return;
            default:
                z zVar = (z) this.b;
                String str9 = (String) this.c;
                if (zVar.A || (ffdVar = zVar.R) == null || (kfdVar = ffdVar.g) == null) {
                    return;
                }
                if (kfdVar.F || (kfdVar.w && kfdVar.E)) {
                    kfdVar.a.setCursor(str9);
                    return;
                }
                return;
        }
    }
}
