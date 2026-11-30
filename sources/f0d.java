// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.LinearLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class f0d extends ecc implements ap7 {
    public b78 e;
    public final us f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public f0d(us usVar) {
        this.f = usVar;
    }

    public static boolean b0(File file, Boolean bool) {
        boolean z;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                z = true;
                for (File file2 : listFiles) {
                    if ((bool == null || bool.booleanValue() == file2.getName().startsWith("Cookies")) && !b0(file2, bool)) {
                        z = false;
                    }
                }
            } else {
                z = true;
            }
            if (z) {
                file.delete();
            }
        } else {
            if (bool != null && bool.booleanValue() != file.getName().startsWith("Cookies")) {
                return false;
            }
            file.delete();
        }
        return true;
    }

    public static long c0(File file, Boolean bool) {
        long j = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    j += c0(file2, bool);
                }
                return j;
            }
        } else if (bool == null || bool.booleanValue() == file.getName().startsWith("Cookies")) {
            return file.length();
        }
        return 0L;
    }

    @Override // ecc
    public final void X(ArrayList arrayList, ccc cccVar) {
        boolean S2 = getMessagesController().S2();
        arrayList.size();
        String M0 = sc6.M0(2131752830, null);
        tac tacVar = new tac(9);
        tacVar.d = 1;
        tacVar.m = M0;
        tacVar.L(S2);
        arrayList.add(tacVar);
        arrayList.add(tac.C(sc6.M0(2131752829, null)));
        int i = 0;
        if (!S2) {
            getMessagesController().U2();
            tac i2 = tac.i(17, sc6.M0(2131742557, null));
            i2.L(getMessagesController().U2());
            arrayList.add(i2);
            arrayList.add(tac.C(sc6.M0(2131742556, null)));
            arrayList.add(tac.u(sc6.M0(2131752838, null)));
            arrayList.size();
            b78 b78Var = this.e;
            String M02 = sc6.M0(2131752822, null);
            tac tacVar2 = new tac(3);
            tacVar2.d = 16;
            tacVar2.H = b78Var;
            tacVar2.m = M02;
            tacVar2.r = true;
            arrayList.add(tacVar2);
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = getMessagesController().o5;
            ArrayList<TL_account.WebDomainException> arrayList2 = tL_webBrowserSettings == null ? new ArrayList<>() : tL_webBrowserSettings.inapp_exceptions;
            int size = arrayList2.size();
            while (i < size) {
                TL_account.WebDomainException webDomainException = arrayList2.get(i);
                i++;
                TL_account.WebDomainException webDomainException2 = webDomainException;
                String str = webDomainException2.domain;
                String str2 = webDomainException2.title;
                long j = webDomainException2.favicon;
                int i3 = d0d.b;
                tac K = tac.K(d0d.class);
                K.m = str;
                K.o = str2;
                K.C = j;
                arrayList.add(K);
            }
            arrayList.add(tac.C(sc6.M0(2131752839, null)));
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.size();
            tac e = tac.e(5, sc6.M0(2131752821, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(tac.C(null));
            return;
        }
        arrayList.size();
        String M03 = sc6.M0(2131752835, null);
        long j2 = this.n;
        arrayList.add(tac.d(3, R.drawable.menu_clear_cookies, M03, j2 > 0 ? gl.j0(j2, false, false) : ""));
        arrayList.size();
        String M04 = sc6.M0(2131752837, null);
        long j3 = this.h;
        arrayList.add(tac.d(2, R.drawable.menu_clear_cache, M04, j3 > 0 ? gl.j0(j3, false, false) : ""));
        arrayList.add(tac.C(sc6.M0(2131752833, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(tac.c(9, R.drawable.menu_clear_recent, sc6.M0(2131752823, null)));
            arrayList.size();
            arrayList.add(tac.d(7, R.drawable.menu_clear_cache, sc6.M0(2131752828, null), sc6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(tac.C(null));
        }
        arrayList.add(tac.u(sc6.M0(2131752819, null)));
        arrayList.size();
        b78 b78Var2 = this.e;
        String M05 = sc6.M0(2131752822, null);
        tac tacVar3 = new tac(3);
        tacVar3.d = 15;
        tacVar3.H = b78Var2;
        tacVar3.m = M05;
        tacVar3.r = true;
        arrayList.add(tacVar3);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = getMessagesController().o5;
        ArrayList<TL_account.WebDomainException> arrayList3 = tL_webBrowserSettings2 == null ? new ArrayList<>() : tL_webBrowserSettings2.external_exceptions;
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            TL_account.WebDomainException webDomainException3 = arrayList3.get(i4);
            i4++;
            TL_account.WebDomainException webDomainException4 = webDomainException3;
            String str3 = webDomainException4.domain;
            String str4 = webDomainException4.title;
            long j4 = webDomainException4.favicon;
            int i5 = d0d.b;
            tac K2 = tac.K(d0d.class);
            K2.m = str3;
            K2.o = str4;
            K2.C = j4;
            arrayList.add(K2);
        }
        arrayList.add(tac.C(sc6.M0(2131752820, null)));
        if (!arrayList3.isEmpty()) {
            arrayList.size();
            tac e2 = tac.e(5, sc6.M0(2131752821, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(tac.C(null));
        }
        arrayList.size();
        arrayList.add(tac.d(6, R.drawable.msg_search, sc6.M0(2131745519, null), ly9.a().a));
        arrayList.add(tac.C(sc6.M0(2131752815, null)));
        boolean z = g11.a;
    }

    @Override // ecc
    public final CharSequence Y() {
        return sc6.M0(2131752814, null);
    }

    @Override // ecc
    public final void Z(tac tacVar, View view) {
        int i = tacVar.d;
        if (i == 12) {
            kha.I();
            ((lnb) view).setChecked(kha.s0);
            return;
        }
        final byte b = 1;
        if (i == 13) {
            kha.t0 = !kha.t0;
            SharedPreferences.Editor edit = ce7.e1().edit();
            edit.putBoolean("onlyLocalInstantView", kha.t0);
            edit.apply();
            ((lnb) view).setChecked(kha.t0);
            return;
        }
        if (i == 17) {
            boolean z = !getMessagesController().U2();
            ce7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.o5;
            if (tL_webBrowserSettings != null) {
                messagesController.I5(tL_webBrowserSettings.open_external_browser, z);
            }
            ((lnb) view).setChecked(z);
            this.a.g3.O(true);
            return;
        }
        final byte b2 = 0;
        if (i == 1) {
            ce7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.o5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.I5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean S2 = getMessagesController().S2();
            lnb lnbVar = (lnb) view;
            lnbVar.setChecked(S2);
            lnbVar.b(pqb.w0(null, S2 ? pqb.f6 : pqb.e6, false), S2);
            this.a.g3.O(true);
            return;
        }
        if (i == 10) {
            ce7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.o5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.I5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.g3.O(true);
            return;
        }
        byte b3 = 11;
        if (i == 11) {
            ce7 messagesController4 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings4 = messagesController4.o5;
            if (tL_webBrowserSettings4 != null) {
                messagesController4.I5(tL_webBrowserSettings4.open_external_browser, false);
            }
            this.a.g3.O(true);
            return;
        }
        final byte b4 = 2;
        if (i == 2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = sc6.M0(2131752837, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.a0(null, null, 2131752836, this.h != 0 ? b00.k(new StringBuilder(" ("), gl.j0(this.h, false, false), ")") : "");
            alertDialog$Builder.j(sc6.M0(2131752058, null), new ed(this) { // from class: c0d
                public final /* synthetic */ f0d b;

                {
                    this.b = this;
                }

                @Override // ed
                public final void w(hd hdVar2, int i2) {
                    byte b5 = b2;
                    f0d f0dVar = this.b;
                    switch (b5) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(f0dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    f0d.b0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                yc4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    f0d.b0(file2, null);
                                }
                            } catch (Exception e2) {
                                yc4.g(e2, true);
                            }
                            s84 c = s84.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            f0dVar.d0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    f0d.b0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                yc4.g(e3, true);
                            }
                            f0dVar.d0();
                            break;
                        case 2:
                            try {
                                mwd.c.clear();
                                mwd.d.clear();
                                File file4 = new File(tc4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                yc4.g(e4, true);
                            }
                            f0dVar.r = 0L;
                            f0dVar.a.g3.O(true);
                            break;
                        default:
                            ce7 messagesController5 = f0dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.o5.inapp_exceptions.clear();
                                messagesController5.e5(messagesController5.o5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new hc((byte) 0), new m97(messagesController5, (byte) 4));
                            f0dVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
            return;
        }
        final byte b5 = 3;
        if (i == 3) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M02 = sc6.M0(2131752835, null);
            hd hdVar2 = alertDialog$Builder2.a;
            hdVar2.S = M02;
            hdVar2.U = sc6.a0(null, null, 2131752834, this.n != 0 ? b00.k(new StringBuilder(" ("), gl.j0(this.n, false, false), ")") : "");
            alertDialog$Builder2.j(sc6.M0(2131752058, null), new ed(this) { // from class: c0d
                public final /* synthetic */ f0d b;

                {
                    this.b = this;
                }

                @Override // ed
                public final void w(hd hdVar22, int i2) {
                    byte b52 = b;
                    f0d f0dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(f0dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    f0d.b0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                yc4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    f0d.b0(file2, null);
                                }
                            } catch (Exception e2) {
                                yc4.g(e2, true);
                            }
                            s84 c = s84.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            f0dVar.d0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    f0d.b0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                yc4.g(e3, true);
                            }
                            f0dVar.d0();
                            break;
                        case 2:
                            try {
                                mwd.c.clear();
                                mwd.d.clear();
                                File file4 = new File(tc4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                yc4.g(e4, true);
                            }
                            f0dVar.r = 0L;
                            f0dVar.a.g3.O(true);
                            break;
                        default:
                            ce7 messagesController5 = f0dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.o5.inapp_exceptions.clear();
                                messagesController5.e5(messagesController5.o5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new hc((byte) 0), new m97(messagesController5, (byte) 4));
                            f0dVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
            alertDialog$Builder2.c(-1);
            alertDialog$Builder2.o();
            return;
        }
        if (i == 7) {
            ArrayList a = mwd.a(null);
            int size = a.size();
            long j = Long.MAX_VALUE;
            int i2 = 0;
            while (i2 < size) {
                Object obj = a.get(i2);
                i2++;
                j = Math.min(j, ((o01) obj).b);
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M03 = sc6.M0(2131752828, null);
            hd hdVar3 = alertDialog$Builder3.a;
            hdVar3.S = M03;
            hdVar3.U = sc6.a0(null, null, 2131752827, sc6.u(j / 1000, false));
            alertDialog$Builder3.j(sc6.M0(2131752058, null), new ed(this) { // from class: c0d
                public final /* synthetic */ f0d b;

                {
                    this.b = this;
                }

                @Override // ed
                public final void w(hd hdVar22, int i22) {
                    byte b52 = b4;
                    f0d f0dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(f0dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    f0d.b0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                yc4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    f0d.b0(file2, null);
                                }
                            } catch (Exception e2) {
                                yc4.g(e2, true);
                            }
                            s84 c = s84.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            f0dVar.d0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    f0d.b0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                yc4.g(e3, true);
                            }
                            f0dVar.d0();
                            break;
                        case 2:
                            try {
                                mwd.c.clear();
                                mwd.d.clear();
                                File file4 = new File(tc4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                yc4.g(e4, true);
                            }
                            f0dVar.r = 0L;
                            f0dVar.a.g3.O(true);
                            break;
                        default:
                            ce7 messagesController5 = f0dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.o5.inapp_exceptions.clear();
                                messagesController5.e5(messagesController5.o5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new hc((byte) 0), new m97(messagesController5, (byte) 4));
                            f0dVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder3.g(sc6.M0(2131752562, null), null);
            alertDialog$Builder3.c(-1);
            alertDialog$Builder3.o();
            return;
        }
        if (i == 9) {
            mh5[] mh5VarArr = {null};
            e mh5Var = new mh5(null, new tw9(this, mh5VarArr, (byte) 25));
            mh5VarArr[0] = mh5Var;
            presentFragment(mh5Var);
            return;
        }
        if (i == 5) {
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M04 = sc6.M0(2131742560, null);
            hd hdVar4 = alertDialog$Builder4.a;
            hdVar4.S = M04;
            hdVar4.U = sc6.M0(2131742561, null);
            alertDialog$Builder4.j(sc6.M0(2131751555, null), new ed(this) { // from class: c0d
                public final /* synthetic */ f0d b;

                {
                    this.b = this;
                }

                @Override // ed
                public final void w(hd hdVar22, int i22) {
                    byte b52 = b5;
                    f0d f0dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(f0dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    f0d.b0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                yc4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    f0d.b0(file2, null);
                                }
                            } catch (Exception e2) {
                                yc4.g(e2, true);
                            }
                            s84 c = s84.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            f0dVar.d0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    f0d.b0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                yc4.g(e3, true);
                            }
                            f0dVar.d0();
                            break;
                        case 2:
                            try {
                                mwd.c.clear();
                                mwd.d.clear();
                                File file4 = new File(tc4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                yc4.g(e4, true);
                            }
                            f0dVar.r = 0L;
                            f0dVar.a.g3.O(true);
                            break;
                        default:
                            ce7 messagesController5 = f0dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.o5.inapp_exceptions.clear();
                                messagesController5.e5(messagesController5.o5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new hc((byte) 0), new m97(messagesController5, (byte) 4));
                            f0dVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder4.g(sc6.M0(2131752562, null), null);
            alertDialog$Builder4.c(-1);
            alertDialog$Builder4.o();
            return;
        }
        if (tacVar.H(d0d.class)) {
            e0d e0dVar = (e0d) view;
            String str = e0dVar.e;
            gv5 I = gv5.I((ViewGroup) this.fragmentView, null, e0dVar);
            I.s = (short) 40;
            I.b(R.drawable.menu_delete_old, sc6.M0(2131746040, null), new ryc(this, str, (byte) 6), false);
            I.c0();
            return;
        }
        int i3 = tacVar.d;
        if (i3 == 6) {
            if (getParentActivity() != null) {
                AtomicReference atomicReference = new AtomicReference();
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ArrayList b6 = ly9.b();
                int size2 = b6.size();
                CharSequence[] charSequenceArr = new CharSequence[size2];
                int i4 = 0;
                while (i4 < size2) {
                    charSequenceArr[i4] = ((ly9) b6.get(i4)).a;
                    r49 r49Var = new r49(getParentActivity(), null);
                    r49Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                    r49Var.a(pqb.w0(null, pqb.g7, false), pqb.w0(null, pqb.E5, false));
                    r49Var.b(charSequenceArr[i4], i4 == kha.m0);
                    int i5 = pqb.i6;
                    hf0 f0 = pqb.f0(pqb.w0(null, i5, false), 2, -1);
                    jrb M = nrb.M(i5);
                    r49Var.setBackground(f0);
                    nrb.j(r49Var, f0, null, M, null);
                    linearLayout.addView(r49Var);
                    r49Var.setOnClickListener(new zd(i4, view, atomicReference));
                    i4++;
                }
                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                String M05 = sc6.M0(2131745519, null);
                hd hdVar5 = alertDialog$Builder5.a;
                hdVar5.S = M05;
                alertDialog$Builder5.n(linearLayout);
                alertDialog$Builder5.g(sc6.M0(2131752562, null), null);
                atomicReference.set(hdVar5);
                showDialog(hdVar5);
                return;
            }
            return;
        }
        if (i3 == 15 || i3 == 16) {
            boolean S22 = getMessagesController().S2();
            if (getMessagesController().R2(S22)) {
                ij.r0(this, sc6.M0(2131742558, null), sc6.M0(2131742559, null), null);
                return;
            }
            Activity parentActivity = getParentActivity();
            kqb resourceProvider = getResourceProvider();
            ra raVar = new ra(b3, this, S22);
            Pattern pattern = ij.a;
            Activity X = gl.X(parentActivity);
            View currentFocus = X != null ? X.getCurrentFocus() : null;
            hd[] hdVarArr = new hd[1];
            AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
            String M06 = sc6.M0(S22 ? 2131752841 : 2131752840, null);
            hd hdVar6 = alertDialog$Builder6.a;
            hdVar6.S = M06;
            hdVar6.U = sc6.M0(S22 ? 2131752843 : 2131752842, null);
            hj hjVar = new hj(parentActivity);
            hjVar.setTextSize(1, 16.0f);
            int i6 = pqb.j5;
            nrb.X(hjVar, i6, resourceProvider);
            nrb.D(hjVar, pqb.Oi, resourceProvider);
            hjVar.setHint(sc6.M0(2131752844, null));
            hjVar.setInputType(17);
            hjVar.setImeOptions(6);
            hjVar.setSingleLine(true);
            hjVar.setFocusable(true);
            hjVar.setPadding(gl.M(16.0f), gl.M(13.0f), gl.M(16.0f), gl.M(13.0f));
            hjVar.setCursorWidth(1.5f);
            hjVar.A(pqb.q6, resourceProvider);
            ShapeDrawable b0 = pqb.b0(gl.M(22.0f), pqb.p1(0.06f, pqb.v0(i6, resourceProvider)));
            jrb K = nrb.K(0.06f, i6);
            hjVar.setBackground(b0);
            nrb.j(hjVar, b0, K, null, resourceProvider);
            va7 va7Var = new va7(hjVar, raVar, hdVarArr, currentFocus, (byte) 7);
            hjVar.setOnEditorActionListener(new j(va7Var, b4));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.addView(hjVar, que.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
            alertDialog$Builder6.b();
            alertDialog$Builder6.n(linearLayout2);
            hdVar6.a = Math.min(gl.M(320.0f), (gl.q.x * 85) / 100);
            alertDialog$Builder6.j(sc6.M0(2131751311, null), new m0(va7Var, (byte) 17));
            alertDialog$Builder6.g(sc6.M0(2131752562, null), new ag((byte) 17));
            hdVarArr[0] = hdVar6;
            hdVar6.k0 = false;
            hdVar6.setOnDismissListener(new o1(hjVar, (byte) 4));
            hdVarArr[0].setOnShowListener(new cf(hjVar, (byte) 1));
            hdVarArr[0].show();
        }
    }

    @Override // ecc
    public final boolean a0(tac tacVar, View view) {
        return false;
    }

    @Override // ecc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(R.drawable.poll_add_circle).mutate();
        Drawable e = b00.e(context, R.drawable.poll_add_plus);
        int themedColor = getThemedColor(pqb.N6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(pqb.k7), mode));
        b78 b78Var = new b78(mutate, e, (byte) 4);
        b78Var.y = gl.M(2.0f);
        this.e = b78Var;
        this.fragmentView = super.createView(context);
        this.a.u1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    public final void d0() {
        ccc cccVar;
        if (mwd.a(new ak9(this, (byte) 29)) != null) {
            this.r = r0.size();
            va vaVar = this.a;
            if (vaVar != null && (cccVar = vaVar.g3) != null && vaVar.H) {
                cccVar.O(true);
            }
        }
        Utilities.e.c(new snc(this, (byte) 20));
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        va vaVar;
        if (i != ep7.U5 || (vaVar = this.a) == null) {
            return;
        }
        vaVar.g3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        d0();
        getNotificationCenter().b(this, ep7.U5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ep7.U5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            b78 b78Var = this.e;
            if (b78Var != null) {
                int themedColor = getThemedColor(pqb.N6);
                int themedColor2 = getThemedColor(pqb.k7);
                if (themedColor == this.s && themedColor2 == this.w) {
                    return;
                }
                this.s = themedColor;
                this.w = themedColor2;
                Drawable drawable = b78Var.a;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = b78Var.b;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                }
                va vaVar = this.a;
                if (vaVar != null) {
                    vaVar.k1();
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
