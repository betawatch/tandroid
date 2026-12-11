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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class f6d extends thc implements nu7 {
    public oc8 e;
    public final tt f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public f6d(tt ttVar) {
        this.f = ttVar;
    }

    public static boolean e0(File file, Boolean bool) {
        boolean z;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                z = true;
                for (File file2 : listFiles) {
                    if ((bool == null || bool.booleanValue() == file2.getName().startsWith("Cookies")) && !e0(file2, bool)) {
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

    public static long f0(File file, Boolean bool) {
        long j = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    j += f0(file2, bool);
                }
                return j;
            }
        } else if (bool == null || bool.booleanValue() == file.getName().startsWith("Cookies")) {
            return file.length();
        }
        return 0L;
    }

    @Override // thc
    public final void a0(ArrayList arrayList, rhc rhcVar) {
        boolean S2 = getMessagesController().S2();
        arrayList.size();
        String M0 = jh6.M0(2131752832, null);
        ggc ggcVar = new ggc(9);
        ggcVar.d = 1;
        ggcVar.m = M0;
        ggcVar.M(S2);
        arrayList.add(ggcVar);
        arrayList.add(ggc.D(jh6.M0(2131752831, null)));
        int i = 0;
        if (!S2) {
            getMessagesController().U2();
            ggc i2 = ggc.i(17, jh6.M0(2131742411, null));
            i2.M(getMessagesController().U2());
            arrayList.add(i2);
            arrayList.add(ggc.D(jh6.M0(2131742410, null)));
            arrayList.add(ggc.v(jh6.M0(2131752840, null)));
            arrayList.size();
            oc8 oc8Var = this.e;
            String M02 = jh6.M0(2131752824, null);
            ggc ggcVar2 = new ggc(3);
            ggcVar2.d = 16;
            ggcVar2.H = oc8Var;
            ggcVar2.m = M02;
            ggcVar2.r = true;
            arrayList.add(ggcVar2);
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
                int i3 = d6d.b;
                ggc L = ggc.L(d6d.class);
                L.m = str;
                L.o = str2;
                L.C = j;
                arrayList.add(L);
            }
            arrayList.add(ggc.D(jh6.M0(2131752841, null)));
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.size();
            ggc e = ggc.e(5, jh6.M0(2131752823, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(ggc.D(null));
            return;
        }
        arrayList.size();
        String M03 = jh6.M0(2131752837, null);
        long j2 = this.n;
        arrayList.add(ggc.d(3, R.drawable.menu_clear_cookies, M03, j2 > 0 ? am.j0(j2, false, false) : ""));
        arrayList.size();
        String M04 = jh6.M0(2131752839, null);
        long j3 = this.h;
        arrayList.add(ggc.d(2, R.drawable.menu_clear_cache, M04, j3 > 0 ? am.j0(j3, false, false) : ""));
        arrayList.add(ggc.D(jh6.M0(2131752835, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(ggc.c(9, R.drawable.menu_clear_recent, jh6.M0(2131752825, null)));
            arrayList.size();
            arrayList.add(ggc.d(7, R.drawable.menu_clear_cache, jh6.M0(2131752830, null), jh6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(ggc.D(null));
        }
        arrayList.add(ggc.v(jh6.M0(2131752821, null)));
        arrayList.size();
        oc8 oc8Var2 = this.e;
        String M05 = jh6.M0(2131752824, null);
        ggc ggcVar3 = new ggc(3);
        ggcVar3.d = 15;
        ggcVar3.H = oc8Var2;
        ggcVar3.m = M05;
        ggcVar3.r = true;
        arrayList.add(ggcVar3);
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
            int i5 = d6d.b;
            ggc L2 = ggc.L(d6d.class);
            L2.m = str3;
            L2.o = str4;
            L2.C = j4;
            arrayList.add(L2);
        }
        arrayList.add(ggc.D(jh6.M0(2131752822, null)));
        if (!arrayList3.isEmpty()) {
            arrayList.size();
            ggc e2 = ggc.e(5, jh6.M0(2131752823, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(ggc.D(null));
        }
        arrayList.size();
        arrayList.add(ggc.d(6, R.drawable.msg_search, jh6.M0(2131745455, null), q3a.a().a));
        arrayList.add(ggc.D(jh6.M0(2131752817, null)));
        boolean z = o21.a;
    }

    @Override // thc
    public final CharSequence b0() {
        return jh6.M0(2131752816, null);
    }

    @Override // thc
    public final void c0(ggc ggcVar, View view) {
        int i = ggcVar.d;
        byte b = 12;
        if (i == 12) {
            uma.I();
            ((ftb) view).setChecked(uma.r0);
            return;
        }
        final byte b2 = 1;
        if (i == 13) {
            uma.s0 = !uma.s0;
            SharedPreferences.Editor edit = li7.e1().edit();
            edit.putBoolean("onlyLocalInstantView", uma.s0);
            edit.apply();
            ((ftb) view).setChecked(uma.s0);
            return;
        }
        if (i == 17) {
            boolean z = !getMessagesController().U2();
            li7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.s5;
            if (tL_webBrowserSettings != null) {
                messagesController.K5(tL_webBrowserSettings.open_external_browser, z);
            }
            ((ftb) view).setChecked(z);
            this.a.h3.O(true);
            return;
        }
        final byte b3 = 0;
        if (i == 1) {
            li7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.s5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.K5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean S2 = getMessagesController().S2();
            ftb ftbVar = (ftb) view;
            ftbVar.setChecked(S2);
            ftbVar.b(jwb.x0(null, S2 ? jwb.f6 : jwb.e6, false), S2);
            this.a.h3.O(true);
            return;
        }
        if (i == 10) {
            li7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.s5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.K5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.h3.O(true);
            return;
        }
        if (i == 11) {
            li7 messagesController4 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings4 = messagesController4.s5;
            if (tL_webBrowserSettings4 != null) {
                messagesController4.K5(tL_webBrowserSettings4.open_external_browser, false);
            }
            this.a.h3.O(true);
            return;
        }
        final byte b4 = 2;
        if (i == 2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = jh6.M0(2131752839, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.a0(null, null, 2131752838, this.h != 0 ? j10.k(new StringBuilder(" ("), am.j0(this.h, false, false), ")") : "");
            alertDialog$Builder.j(jh6.M0(2131752060, null), new ud(this) { // from class: c6d
                public final /* synthetic */ f6d b;

                {
                    this.b = this;
                }

                @Override // ud
                public final void p(ce ceVar2, int i2) {
                    byte b5 = b3;
                    f6d f6dVar = this.b;
                    switch (b5) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(f6dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    f6d.e0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                lf4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    f6d.e0(file2, null);
                                }
                            } catch (Exception e2) {
                                lf4.g(e2, true);
                            }
                            qa4 c = qa4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            f6dVar.g0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    f6d.e0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                lf4.g(e3, true);
                            }
                            f6dVar.g0();
                            break;
                        case 2:
                            try {
                                e3e.c.clear();
                                e3e.d.clear();
                                File file4 = new File(gf4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                lf4.g(e4, true);
                            }
                            f6dVar.r = 0L;
                            f6dVar.a.h3.O(true);
                            break;
                        default:
                            li7 messagesController5 = f6dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new sc((byte) 0), new rd7(messagesController5, (byte) 4));
                            f6dVar.a.h3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
            return;
        }
        final byte b5 = 3;
        if (i == 3) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M02 = jh6.M0(2131752837, null);
            ce ceVar2 = alertDialog$Builder2.a;
            ceVar2.S = M02;
            ceVar2.U = jh6.a0(null, null, 2131752836, this.n != 0 ? j10.k(new StringBuilder(" ("), am.j0(this.n, false, false), ")") : "");
            alertDialog$Builder2.j(jh6.M0(2131752060, null), new ud(this) { // from class: c6d
                public final /* synthetic */ f6d b;

                {
                    this.b = this;
                }

                @Override // ud
                public final void p(ce ceVar22, int i2) {
                    byte b52 = b2;
                    f6d f6dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(f6dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    f6d.e0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                lf4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    f6d.e0(file2, null);
                                }
                            } catch (Exception e2) {
                                lf4.g(e2, true);
                            }
                            qa4 c = qa4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            f6dVar.g0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    f6d.e0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                lf4.g(e3, true);
                            }
                            f6dVar.g0();
                            break;
                        case 2:
                            try {
                                e3e.c.clear();
                                e3e.d.clear();
                                File file4 = new File(gf4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                lf4.g(e4, true);
                            }
                            f6dVar.r = 0L;
                            f6dVar.a.h3.O(true);
                            break;
                        default:
                            li7 messagesController5 = f6dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new sc((byte) 0), new rd7(messagesController5, (byte) 4));
                            f6dVar.a.h3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
            alertDialog$Builder2.c(-1);
            alertDialog$Builder2.o();
            return;
        }
        if (i == 7) {
            ArrayList a = e3e.a(null);
            int size = a.size();
            long j = Long.MAX_VALUE;
            int i2 = 0;
            while (i2 < size) {
                Object obj = a.get(i2);
                i2++;
                j = Math.min(j, ((w11) obj).b);
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M03 = jh6.M0(2131752830, null);
            ce ceVar3 = alertDialog$Builder3.a;
            ceVar3.S = M03;
            ceVar3.U = jh6.a0(null, null, 2131752829, jh6.u(j / 1000, false));
            alertDialog$Builder3.j(jh6.M0(2131752060, null), new ud(this) { // from class: c6d
                public final /* synthetic */ f6d b;

                {
                    this.b = this;
                }

                @Override // ud
                public final void p(ce ceVar22, int i22) {
                    byte b52 = b4;
                    f6d f6dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(f6dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    f6d.e0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                lf4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    f6d.e0(file2, null);
                                }
                            } catch (Exception e2) {
                                lf4.g(e2, true);
                            }
                            qa4 c = qa4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            f6dVar.g0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    f6d.e0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                lf4.g(e3, true);
                            }
                            f6dVar.g0();
                            break;
                        case 2:
                            try {
                                e3e.c.clear();
                                e3e.d.clear();
                                File file4 = new File(gf4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                lf4.g(e4, true);
                            }
                            f6dVar.r = 0L;
                            f6dVar.a.h3.O(true);
                            break;
                        default:
                            li7 messagesController5 = f6dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new sc((byte) 0), new rd7(messagesController5, (byte) 4));
                            f6dVar.a.h3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder3.g(jh6.M0(2131752564, null), null);
            alertDialog$Builder3.c(-1);
            alertDialog$Builder3.o();
            return;
        }
        if (i == 9) {
            am5[] am5VarArr = {null};
            e am5Var = new am5(null, new yn9(this, am5VarArr, (byte) 27));
            am5VarArr[0] = am5Var;
            presentFragment(am5Var);
            return;
        }
        if (i == 5) {
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M04 = jh6.M0(2131742414, null);
            ce ceVar4 = alertDialog$Builder4.a;
            ceVar4.S = M04;
            ceVar4.U = jh6.M0(2131742415, null);
            alertDialog$Builder4.j(jh6.M0(2131751557, null), new ud(this) { // from class: c6d
                public final /* synthetic */ f6d b;

                {
                    this.b = this;
                }

                @Override // ud
                public final void p(ce ceVar22, int i22) {
                    byte b52 = b5;
                    f6d f6dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(f6dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    f6d.e0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                lf4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    f6d.e0(file2, null);
                                }
                            } catch (Exception e2) {
                                lf4.g(e2, true);
                            }
                            qa4 c = qa4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            f6dVar.g0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    f6d.e0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                lf4.g(e3, true);
                            }
                            f6dVar.g0();
                            break;
                        case 2:
                            try {
                                e3e.c.clear();
                                e3e.d.clear();
                                File file4 = new File(gf4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                lf4.g(e4, true);
                            }
                            f6dVar.r = 0L;
                            f6dVar.a.h3.O(true);
                            break;
                        default:
                            li7 messagesController5 = f6dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new sc((byte) 0), new rd7(messagesController5, (byte) 4));
                            f6dVar.a.h3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder4.g(jh6.M0(2131752564, null), null);
            alertDialog$Builder4.c(-1);
            alertDialog$Builder4.o();
            return;
        }
        if (ggcVar.I(d6d.class)) {
            e6d e6dVar = (e6d) view;
            String str = e6dVar.e;
            uz5 I = uz5.I((ViewGroup) this.fragmentView, null, e6dVar);
            I.s = (short) 40;
            I.b(R.drawable.menu_delete_old, jh6.M0(2131745979, null), new xvc(this, str, (byte) 29), false);
            I.c0();
            return;
        }
        int i3 = ggcVar.d;
        if (i3 == 6) {
            if (getParentActivity() != null) {
                AtomicReference atomicReference = new AtomicReference();
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ArrayList b6 = q3a.b();
                int size2 = b6.size();
                CharSequence[] charSequenceArr = new CharSequence[size2];
                int i4 = 0;
                while (i4 < size2) {
                    charSequenceArr[i4] = ((q3a) b6.get(i4)).a;
                    ha9 ha9Var = new ha9(getParentActivity(), null);
                    ha9Var.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
                    ha9Var.a(jwb.x0(null, jwb.g7, false), jwb.x0(null, jwb.E5, false));
                    ha9Var.b(charSequenceArr[i4], i4 == uma.l0);
                    int i5 = jwb.i6;
                    pg0 f0 = jwb.f0(jwb.x0(null, i5, false), 2, -1);
                    dxb M = hxb.M(i5);
                    ha9Var.setBackground(f0);
                    hxb.j(ha9Var, f0, null, M, null);
                    linearLayout.addView(ha9Var);
                    ha9Var.setOnClickListener(new te(i4, view, atomicReference));
                    i4++;
                }
                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                String M05 = jh6.M0(2131745455, null);
                ce ceVar5 = alertDialog$Builder5.a;
                ceVar5.S = M05;
                alertDialog$Builder5.n(linearLayout);
                alertDialog$Builder5.g(jh6.M0(2131752564, null), null);
                atomicReference.set(ceVar5);
                showDialog(ceVar5);
                return;
            }
            return;
        }
        if (i3 == 15 || i3 == 16) {
            boolean S22 = getMessagesController().S2();
            if (getMessagesController().R2(S22)) {
                ck.r0(this, jh6.M0(2131742412, null), jh6.M0(2131742413, null), null);
                return;
            }
            Activity parentActivity = getParentActivity();
            ewb resourceProvider = getResourceProvider();
            ua uaVar = new ua(b, this, S22);
            Pattern pattern = ck.a;
            Activity X = am.X(parentActivity);
            View currentFocus = X != null ? X.getCurrentFocus() : null;
            ce[] ceVarArr = new ce[1];
            AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
            String M06 = jh6.M0(S22 ? 2131752843 : 2131752842, null);
            ce ceVar6 = alertDialog$Builder6.a;
            ceVar6.S = M06;
            ceVar6.U = jh6.M0(S22 ? 2131752845 : 2131752844, null);
            bk bkVar = new bk(parentActivity);
            bkVar.setTextSize(1, 16.0f);
            int i6 = jwb.j5;
            hxb.X(bkVar, i6, resourceProvider);
            hxb.D(bkVar, jwb.Mi, resourceProvider);
            bkVar.setHint(jh6.M0(2131752846, null));
            bkVar.setInputType(17);
            bkVar.setImeOptions(6);
            bkVar.setSingleLine(true);
            bkVar.setFocusable(true);
            bkVar.setPadding(am.M(16.0f), am.M(13.0f), am.M(16.0f), am.M(13.0f));
            bkVar.setCursorWidth(1.5f);
            bkVar.B(jwb.q6, resourceProvider);
            ShapeDrawable b0 = jwb.b0(am.M(22.0f), jwb.r1(0.06f, jwb.w0(i6, resourceProvider)));
            dxb K = hxb.K(0.06f, i6);
            bkVar.setBackground(b0);
            hxb.j(bkVar, b0, K, null, resourceProvider);
            bf7 bf7Var = new bf7(bkVar, uaVar, ceVarArr, currentFocus, (byte) 7);
            bkVar.setOnEditorActionListener(new t6(bf7Var, (byte) 1));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.addView(bkVar, b1f.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
            alertDialog$Builder6.b();
            alertDialog$Builder6.n(linearLayout2);
            ceVar6.a = Math.min(am.M(320.0f), (am.q.x * 85) / 100);
            alertDialog$Builder6.j(jh6.M0(2131751313, null), new m0(bf7Var, (byte) 17));
            alertDialog$Builder6.g(jh6.M0(2131752564, null), new ug((byte) 17));
            ceVarArr[0] = ceVar6;
            ceVar6.k0 = false;
            ceVar6.setOnDismissListener(new o1(bkVar, (byte) 4));
            ceVarArr[0].setOnShowListener(new xf(bkVar, (byte) 1));
            ceVarArr[0].show();
        }
    }

    @Override // thc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(R.drawable.poll_add_circle).mutate();
        Drawable e = j10.e(context, R.drawable.poll_add_plus);
        int themedColor = getThemedColor(jwb.N6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(jwb.k7), mode));
        oc8 oc8Var = new oc8(mutate, e, (byte) 4);
        oc8Var.y = am.M(2.0f);
        this.e = oc8Var;
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // thc
    public final boolean d0(ggc ggcVar, View view) {
        return false;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ya yaVar;
        if (i != ru7.W5 || (yaVar = this.a) == null) {
            return;
        }
        yaVar.h3.O(true);
    }

    public final void g0() {
        rhc rhcVar;
        if (e3e.a(new ox9(this, (byte) 29)) != null) {
            this.r = r0.size();
            ya yaVar = this.a;
            if (yaVar != null && (rhcVar = yaVar.h3) != null && yaVar.H) {
                rhcVar.O(true);
            }
        }
        Utilities.e.b(new j2d(this, (byte) 5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        g0();
        getNotificationCenter().b(this, ru7.W5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ru7.W5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            oc8 oc8Var = this.e;
            if (oc8Var != null) {
                int themedColor = getThemedColor(jwb.N6);
                int themedColor2 = getThemedColor(jwb.k7);
                if (themedColor == this.s && themedColor2 == this.w) {
                    return;
                }
                this.s = themedColor;
                this.w = themedColor2;
                Drawable drawable = oc8Var.a;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = oc8Var.b;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                }
                ya yaVar = this.a;
                if (yaVar != null) {
                    yaVar.m1();
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
