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
import org.telegram.tlgen.TLMethod_account_deleteWebBrowserSettingsExceptions;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class ubd extends lmc implements tw7 {
    public lf8 e;
    public final ut f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public ubd(ut utVar) {
        this.f = utVar;
    }

    public static boolean d0(File file, Boolean bool) {
        boolean z;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                z = true;
                for (File file2 : listFiles) {
                    if ((bool == null || bool.booleanValue() == file2.getName().startsWith("Cookies")) && !d0(file2, bool)) {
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

    public static long e0(File file, Boolean bool) {
        long j = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    j += e0(file2, bool);
                }
                return j;
            }
        } else if (bool == null || bool.booleanValue() == file.getName().startsWith("Cookies")) {
            return file.length();
        }
        return 0L;
    }

    @Override // lmc
    public final void Z(ArrayList arrayList, jmc jmcVar) {
        boolean T2 = getMessagesController().T2();
        arrayList.size();
        String M0 = wi6.M0(2131752832, null);
        ykc ykcVar = new ykc(9);
        ykcVar.d = 1;
        ykcVar.m = M0;
        ykcVar.N(T2);
        arrayList.add(ykcVar);
        arrayList.add(ykc.E(wi6.M0(2131752831, null)));
        int i = 0;
        if (!T2) {
            getMessagesController().V2();
            ykc i2 = ykc.i(17, wi6.M0(2131742308, null));
            i2.N(getMessagesController().V2());
            arrayList.add(i2);
            arrayList.add(ykc.E(wi6.M0(2131742307, null)));
            arrayList.add(ykc.v(wi6.M0(2131752840, null)));
            arrayList.size();
            lf8 lf8Var = this.e;
            String M02 = wi6.M0(2131752824, null);
            ykc ykcVar2 = new ykc(3);
            ykcVar2.d = 16;
            ykcVar2.H = lf8Var;
            ykcVar2.m = M02;
            ykcVar2.r = true;
            arrayList.add(ykcVar2);
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = getMessagesController().s5;
            ArrayList<TL_account.WebDomainException> arrayList2 = tL_webBrowserSettings == null ? new ArrayList<>() : tL_webBrowserSettings.inapp_exceptions;
            int size = arrayList2.size();
            while (i < size) {
                TL_account.WebDomainException webDomainException = arrayList2.get(i);
                i++;
                TL_account.WebDomainException webDomainException2 = webDomainException;
                String str = webDomainException2.domain;
                String str2 = webDomainException2.title;
                long j = webDomainException2.favicon;
                int i3 = sbd.b;
                ykc M = ykc.M(sbd.class);
                M.m = str;
                M.o = str2;
                M.C = j;
                arrayList.add(M);
            }
            arrayList.add(ykc.E(wi6.M0(2131752841, null)));
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.size();
            ykc e = ykc.e(5, wi6.M0(2131752823, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(ykc.E(null));
            return;
        }
        arrayList.size();
        String M03 = wi6.M0(2131752837, null);
        long j2 = this.n;
        arrayList.add(ykc.d(3, R.drawable.menu_clear_cookies, M03, j2 > 0 ? bm.j0(j2, false, false) : ""));
        arrayList.size();
        String M04 = wi6.M0(2131752839, null);
        long j3 = this.h;
        arrayList.add(ykc.d(2, R.drawable.menu_clear_cache, M04, j3 > 0 ? bm.j0(j3, false, false) : ""));
        arrayList.add(ykc.E(wi6.M0(2131752835, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(ykc.c(9, R.drawable.menu_clear_recent, wi6.M0(2131752825, null)));
            arrayList.size();
            arrayList.add(ykc.d(7, R.drawable.menu_clear_cache, wi6.M0(2131752830, null), wi6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(ykc.E(null));
        }
        arrayList.add(ykc.v(wi6.M0(2131752821, null)));
        arrayList.size();
        lf8 lf8Var2 = this.e;
        String M05 = wi6.M0(2131752824, null);
        ykc ykcVar3 = new ykc(3);
        ykcVar3.d = 15;
        ykcVar3.H = lf8Var2;
        ykcVar3.m = M05;
        ykcVar3.r = true;
        arrayList.add(ykcVar3);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = getMessagesController().s5;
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
            int i5 = sbd.b;
            ykc M2 = ykc.M(sbd.class);
            M2.m = str3;
            M2.o = str4;
            M2.C = j4;
            arrayList.add(M2);
        }
        arrayList.add(ykc.E(wi6.M0(2131752822, null)));
        if (!arrayList3.isEmpty()) {
            arrayList.size();
            ykc e2 = ykc.e(5, wi6.M0(2131752823, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(ykc.E(null));
        }
        arrayList.size();
        arrayList.add(ykc.d(6, R.drawable.msg_search, wi6.M0(2131745389, null), x6a.a().a));
        arrayList.add(ykc.E(wi6.M0(2131752817, null)));
        boolean z = l21.a;
    }

    @Override // lmc
    public final CharSequence a0() {
        return wi6.M0(2131752816, null);
    }

    @Override // lmc
    public final void b0(ykc ykcVar, View view) {
        int i = ykcVar.d;
        byte b = 12;
        if (i == 12) {
            hqa.K();
            ((kxb) view).setChecked(hqa.q0);
            return;
        }
        final byte b2 = 1;
        if (i == 13) {
            hqa.r0 = !hqa.r0;
            SharedPreferences.Editor edit = pk7.e1().edit();
            edit.putBoolean("onlyLocalInstantView", hqa.r0);
            edit.apply();
            ((kxb) view).setChecked(hqa.r0);
            return;
        }
        if (i == 17) {
            boolean z = !getMessagesController().V2();
            pk7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.s5;
            if (tL_webBrowserSettings != null) {
                messagesController.M5(tL_webBrowserSettings.open_external_browser, z);
            }
            ((kxb) view).setChecked(z);
            this.a.g3.O(true);
            return;
        }
        final byte b3 = 0;
        if (i == 1) {
            pk7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.s5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.M5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean T2 = getMessagesController().T2();
            kxb kxbVar = (kxb) view;
            kxbVar.setChecked(T2);
            kxbVar.b(p0c.v0(null, T2 ? p0c.Z5 : p0c.Y5, false), T2);
            this.a.g3.O(true);
            return;
        }
        if (i == 10) {
            pk7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.s5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.M5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.g3.O(true);
            return;
        }
        if (i == 11) {
            pk7 messagesController4 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings4 = messagesController4.s5;
            if (tL_webBrowserSettings4 != null) {
                messagesController4.M5(tL_webBrowserSettings4.open_external_browser, false);
            }
            this.a.g3.O(true);
            return;
        }
        final byte b4 = 2;
        if (i == 2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = wi6.M0(2131752839, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.a0(null, null, 2131752838, this.h != 0 ? o40.l(new StringBuilder(" ("), bm.j0(this.h, false, false), ")") : "");
            alertDialog$Builder.j(wi6.M0(2131752057, null), new vd(this) { // from class: rbd
                public final /* synthetic */ ubd b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void u(de deVar2, int i2) {
                    byte b5 = b3;
                    ubd ubdVar = this.b;
                    switch (b5) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(ubdVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    ubd.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    ubd.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                            }
                            eb4 c = eb4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            ubdVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    ubd.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                zf4.g(e3, true);
                            }
                            ubdVar.f0();
                            break;
                        case 2:
                            try {
                                g8e.c.clear();
                                g8e.d.clear();
                                File file4 = new File(uf4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                zf4.g(e4, true);
                            }
                            ubdVar.r = 0L;
                            ubdVar.a.g3.O(true);
                            break;
                        default:
                            pk7 messagesController5 = ubdVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.h5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TLMethod_account_deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new yf7(messagesController5, (byte) 4));
                            ubdVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
            return;
        }
        final byte b5 = 3;
        if (i == 3) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M02 = wi6.M0(2131752837, null);
            de deVar2 = alertDialog$Builder2.a;
            deVar2.S = M02;
            deVar2.U = wi6.a0(null, null, 2131752836, this.n != 0 ? o40.l(new StringBuilder(" ("), bm.j0(this.n, false, false), ")") : "");
            alertDialog$Builder2.j(wi6.M0(2131752057, null), new vd(this) { // from class: rbd
                public final /* synthetic */ ubd b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void u(de deVar22, int i2) {
                    byte b52 = b2;
                    ubd ubdVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(ubdVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    ubd.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    ubd.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                            }
                            eb4 c = eb4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            ubdVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    ubd.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                zf4.g(e3, true);
                            }
                            ubdVar.f0();
                            break;
                        case 2:
                            try {
                                g8e.c.clear();
                                g8e.d.clear();
                                File file4 = new File(uf4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                zf4.g(e4, true);
                            }
                            ubdVar.r = 0L;
                            ubdVar.a.g3.O(true);
                            break;
                        default:
                            pk7 messagesController5 = ubdVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.h5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TLMethod_account_deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new yf7(messagesController5, (byte) 4));
                            ubdVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
            alertDialog$Builder2.c(-1);
            alertDialog$Builder2.o();
            return;
        }
        if (i == 7) {
            ArrayList a = g8e.a(null);
            int size = a.size();
            long j = Long.MAX_VALUE;
            int i2 = 0;
            while (i2 < size) {
                Object obj = a.get(i2);
                i2++;
                j = Math.min(j, ((t11) obj).b);
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M03 = wi6.M0(2131752830, null);
            de deVar3 = alertDialog$Builder3.a;
            deVar3.S = M03;
            deVar3.U = wi6.a0(null, null, 2131752829, wi6.u(j / 1000, false));
            alertDialog$Builder3.j(wi6.M0(2131752057, null), new vd(this) { // from class: rbd
                public final /* synthetic */ ubd b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void u(de deVar22, int i22) {
                    byte b52 = b4;
                    ubd ubdVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(ubdVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    ubd.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    ubd.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                            }
                            eb4 c = eb4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            ubdVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    ubd.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                zf4.g(e3, true);
                            }
                            ubdVar.f0();
                            break;
                        case 2:
                            try {
                                g8e.c.clear();
                                g8e.d.clear();
                                File file4 = new File(uf4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                zf4.g(e4, true);
                            }
                            ubdVar.r = 0L;
                            ubdVar.a.g3.O(true);
                            break;
                        default:
                            pk7 messagesController5 = ubdVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.h5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TLMethod_account_deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new yf7(messagesController5, (byte) 4));
                            ubdVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder3.g(wi6.M0(2131752564, null), null);
            alertDialog$Builder3.c(-1);
            alertDialog$Builder3.o();
            return;
        }
        if (i == 9) {
            ln5[] ln5VarArr = {null};
            e ln5Var = new ln5(null, new a7d(this, ln5VarArr, (byte) 4));
            ln5VarArr[0] = ln5Var;
            presentFragment(ln5Var);
            return;
        }
        if (i == 5) {
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M04 = wi6.M0(2131742311, null);
            de deVar4 = alertDialog$Builder4.a;
            deVar4.S = M04;
            deVar4.U = wi6.M0(2131742312, null);
            alertDialog$Builder4.j(wi6.M0(2131751554, null), new vd(this) { // from class: rbd
                public final /* synthetic */ ubd b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void u(de deVar22, int i22) {
                    byte b52 = b5;
                    ubd ubdVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(ubdVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    ubd.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    ubd.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                            }
                            eb4 c = eb4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            ubdVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    ubd.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                zf4.g(e3, true);
                            }
                            ubdVar.f0();
                            break;
                        case 2:
                            try {
                                g8e.c.clear();
                                g8e.d.clear();
                                File file4 = new File(uf4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                zf4.g(e4, true);
                            }
                            ubdVar.r = 0L;
                            ubdVar.a.g3.O(true);
                            break;
                        default:
                            pk7 messagesController5 = ubdVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.h5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TLMethod_account_deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new yf7(messagesController5, (byte) 4));
                            ubdVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder4.g(wi6.M0(2131752564, null), null);
            alertDialog$Builder4.c(-1);
            alertDialog$Builder4.o();
            return;
        }
        if (ykcVar.J(sbd.class)) {
            tbd tbdVar = (tbd) view;
            String str = tbdVar.e;
            g16 I = g16.I((ViewGroup) this.fragmentView, null, tbdVar);
            I.s = (short) 40;
            I.b(R.drawable.menu_delete_old, wi6.M0(2131745913, null), new c5d(this, str, (byte) 16), false);
            I.c0();
            return;
        }
        int i3 = ykcVar.d;
        if (i3 == 6) {
            if (getParentActivity() != null) {
                AtomicReference atomicReference = new AtomicReference();
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ArrayList b6 = x6a.b();
                int size2 = b6.size();
                CharSequence[] charSequenceArr = new CharSequence[size2];
                int i4 = 0;
                while (i4 < size2) {
                    charSequenceArr[i4] = ((x6a) b6.get(i4)).a;
                    kd9 kd9Var = new kd9(getParentActivity(), null);
                    kd9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                    kd9Var.a(p0c.v0(null, p0c.a7, false), p0c.v0(null, p0c.y5, false));
                    kd9Var.b(charSequenceArr[i4], i4 == hqa.k0);
                    int i5 = p0c.c6;
                    tx9 d0 = p0c.d0(p0c.v0(null, i5, false), 2, -1);
                    n1c M = r1c.M(i5);
                    kd9Var.setBackground(d0);
                    r1c.j(kd9Var, d0, null, M, null);
                    linearLayout.addView(kd9Var);
                    kd9Var.setOnClickListener(new ue(i4, view, atomicReference));
                    i4++;
                }
                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                String M05 = wi6.M0(2131745389, null);
                de deVar5 = alertDialog$Builder5.a;
                deVar5.S = M05;
                alertDialog$Builder5.n(linearLayout);
                alertDialog$Builder5.g(wi6.M0(2131752564, null), null);
                atomicReference.set(deVar5);
                showDialog(deVar5);
                return;
            }
            return;
        }
        if (i3 == 15 || i3 == 16) {
            boolean T22 = getMessagesController().T2();
            if (getMessagesController().S2(T22)) {
                dk.r0(this, wi6.M0(2131742309, null), wi6.M0(2131742310, null), null);
                return;
            }
            Activity parentActivity = getParentActivity();
            k0c resourceProvider = getResourceProvider();
            va vaVar = new va(b, this, T22);
            Pattern pattern = dk.a;
            Activity X = bm.X(parentActivity);
            View currentFocus = X != null ? X.getCurrentFocus() : null;
            de[] deVarArr = new de[1];
            AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
            String M06 = wi6.M0(T22 ? 2131752843 : 2131752842, null);
            de deVar6 = alertDialog$Builder6.a;
            deVar6.S = M06;
            deVar6.U = wi6.M0(T22 ? 2131752845 : 2131752844, null);
            ck ckVar = new ck(parentActivity);
            ckVar.setTextSize(1, 16.0f);
            int i6 = p0c.d5;
            r1c.X(ckVar, i6, resourceProvider);
            r1c.D(ckVar, p0c.Gi, resourceProvider);
            ckVar.setHint(wi6.M0(2131752846, null));
            ckVar.setInputType(17);
            ckVar.setImeOptions(6);
            ckVar.setSingleLine(true);
            ckVar.setFocusable(true);
            ckVar.setPadding(bm.M(16.0f), bm.M(13.0f), bm.M(16.0f), bm.M(13.0f));
            ckVar.setCursorWidth(1.5f);
            ckVar.B(p0c.k6, resourceProvider);
            ShapeDrawable Z = p0c.Z(bm.M(22.0f), p0c.p1(0.06f, p0c.u0(i6, resourceProvider)));
            n1c K = r1c.K(0.06f, i6);
            ckVar.setBackground(Z);
            r1c.j(ckVar, Z, K, null, resourceProvider);
            og7 og7Var = new og7(ckVar, vaVar, deVarArr, currentFocus, (byte) 7);
            ckVar.setOnEditorActionListener(new t6(og7Var, (byte) 1));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.addView(ckVar, n6f.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
            alertDialog$Builder6.b();
            alertDialog$Builder6.n(linearLayout2);
            deVar6.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
            alertDialog$Builder6.j(wi6.M0(2131751310, null), new m0(og7Var, (byte) 17));
            alertDialog$Builder6.g(wi6.M0(2131752564, null), new vg((byte) 17));
            deVarArr[0] = deVar6;
            deVar6.k0 = false;
            deVar6.setOnDismissListener(new o1(ckVar, (byte) 4));
            deVarArr[0].setOnShowListener(new yf(ckVar, (byte) 1));
            deVarArr[0].show();
        }
    }

    @Override // lmc
    public final boolean c0(ykc ykcVar, View view) {
        return false;
    }

    @Override // lmc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(R.drawable.poll_add_circle).mutate();
        Drawable e = o40.e(context, R.drawable.poll_add_plus);
        int themedColor = getThemedColor(p0c.H6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(p0c.e7), mode));
        lf8 lf8Var = new lf8(mutate, e, (byte) 4);
        lf8Var.y = bm.M(2.0f);
        this.e = lf8Var;
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i != xw7.Z5 || (zaVar = this.a) == null) {
            return;
        }
        zaVar.g3.O(true);
    }

    public final void f0() {
        jmc jmcVar;
        if (g8e.a(new wxc(this, (byte) 5)) != null) {
            this.r = r0.size();
            za zaVar = this.a;
            if (zaVar != null && (jmcVar = zaVar.g3) != null && zaVar.H) {
                jmcVar.O(true);
            }
        }
        Utilities.e.b(new j6d(this, (byte) 9));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        f0();
        getNotificationCenter().b(this, xw7.Z5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, xw7.Z5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            lf8 lf8Var = this.e;
            if (lf8Var != null) {
                int themedColor = getThemedColor(p0c.H6);
                int themedColor2 = getThemedColor(p0c.e7);
                if (themedColor == this.s && themedColor2 == this.w) {
                    return;
                }
                this.s = themedColor;
                this.w = themedColor2;
                Drawable drawable = lf8Var.a;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = lf8Var.b;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                }
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.n1();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
