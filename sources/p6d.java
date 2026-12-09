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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class p6d extends dic implements zu7 {
    public xc8 e;
    public final tt f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public p6d(tt ttVar) {
        this.f = ttVar;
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

    @Override // dic
    public final void Z(ArrayList arrayList, bic bicVar) {
        boolean S2 = getMessagesController().S2();
        arrayList.size();
        String M0 = kh6.M0(2131752831, null);
        sgc sgcVar = new sgc(9);
        sgcVar.d = 1;
        sgcVar.m = M0;
        sgcVar.M(S2);
        arrayList.add(sgcVar);
        arrayList.add(sgc.D(kh6.M0(2131752830, null)));
        int i = 0;
        if (!S2) {
            getMessagesController().U2();
            sgc i2 = sgc.i(17, kh6.M0(2131742425, null));
            i2.M(getMessagesController().U2());
            arrayList.add(i2);
            arrayList.add(sgc.D(kh6.M0(2131742424, null)));
            arrayList.add(sgc.v(kh6.M0(2131752839, null)));
            arrayList.size();
            xc8 xc8Var = this.e;
            String M02 = kh6.M0(2131752823, null);
            sgc sgcVar2 = new sgc(3);
            sgcVar2.d = 16;
            sgcVar2.H = xc8Var;
            sgcVar2.m = M02;
            sgcVar2.r = true;
            arrayList.add(sgcVar2);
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
                int i3 = n6d.b;
                sgc L = sgc.L(n6d.class);
                L.m = str;
                L.o = str2;
                L.C = j;
                arrayList.add(L);
            }
            arrayList.add(sgc.D(kh6.M0(2131752840, null)));
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.size();
            sgc e = sgc.e(5, kh6.M0(2131752822, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(sgc.D(null));
            return;
        }
        arrayList.size();
        String M03 = kh6.M0(2131752836, null);
        long j2 = this.n;
        arrayList.add(sgc.d(3, R.drawable.menu_clear_cookies, M03, j2 > 0 ? bm.j0(j2, false, false) : ""));
        arrayList.size();
        String M04 = kh6.M0(2131752838, null);
        long j3 = this.h;
        arrayList.add(sgc.d(2, R.drawable.menu_clear_cache, M04, j3 > 0 ? bm.j0(j3, false, false) : ""));
        arrayList.add(sgc.D(kh6.M0(2131752834, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(sgc.c(9, R.drawable.menu_clear_recent, kh6.M0(2131752824, null)));
            arrayList.size();
            arrayList.add(sgc.d(7, R.drawable.menu_clear_cache, kh6.M0(2131752829, null), kh6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(sgc.D(null));
        }
        arrayList.add(sgc.v(kh6.M0(2131752820, null)));
        arrayList.size();
        xc8 xc8Var2 = this.e;
        String M05 = kh6.M0(2131752823, null);
        sgc sgcVar3 = new sgc(3);
        sgcVar3.d = 15;
        sgcVar3.H = xc8Var2;
        sgcVar3.m = M05;
        sgcVar3.r = true;
        arrayList.add(sgcVar3);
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
            int i5 = n6d.b;
            sgc L2 = sgc.L(n6d.class);
            L2.m = str3;
            L2.o = str4;
            L2.C = j4;
            arrayList.add(L2);
        }
        arrayList.add(sgc.D(kh6.M0(2131752821, null)));
        if (!arrayList3.isEmpty()) {
            arrayList.size();
            sgc e2 = sgc.e(5, kh6.M0(2131752822, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(sgc.D(null));
        }
        arrayList.size();
        arrayList.add(sgc.d(6, R.drawable.msg_search, kh6.M0(2131745463, null), z3a.a().a));
        arrayList.add(sgc.D(kh6.M0(2131752816, null)));
        boolean z = o21.a;
    }

    @Override // dic
    public final CharSequence a0() {
        return kh6.M0(2131752815, null);
    }

    @Override // dic
    public final void b0(sgc sgcVar, View view) {
        int i = sgcVar.d;
        byte b = 12;
        if (i == 12) {
            bna.I();
            ((ktb) view).setChecked(bna.r0);
            return;
        }
        final byte b2 = 1;
        if (i == 13) {
            bna.s0 = !bna.s0;
            SharedPreferences.Editor edit = xi7.e1().edit();
            edit.putBoolean("onlyLocalInstantView", bna.s0);
            edit.apply();
            ((ktb) view).setChecked(bna.s0);
            return;
        }
        if (i == 17) {
            boolean z = !getMessagesController().U2();
            xi7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.s5;
            if (tL_webBrowserSettings != null) {
                messagesController.K5(tL_webBrowserSettings.open_external_browser, z);
            }
            ((ktb) view).setChecked(z);
            this.a.h3.O(true);
            return;
        }
        final byte b3 = 0;
        if (i == 1) {
            xi7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.s5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.K5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean S2 = getMessagesController().S2();
            ktb ktbVar = (ktb) view;
            ktbVar.setChecked(S2);
            ktbVar.b(nwb.x0(null, S2 ? nwb.f6 : nwb.e6, false), S2);
            this.a.h3.O(true);
            return;
        }
        if (i == 10) {
            xi7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.s5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.K5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.h3.O(true);
            return;
        }
        if (i == 11) {
            xi7 messagesController4 = getMessagesController();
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
            String M0 = kh6.M0(2131752838, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.a0(null, null, 2131752837, this.h != 0 ? k10.k(new StringBuilder(" ("), bm.j0(this.h, false, false), ")") : "");
            alertDialog$Builder.j(kh6.M0(2131752059, null), new vd(this) { // from class: m6d
                public final /* synthetic */ p6d b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void m(de deVar2, int i2) {
                    byte b5 = b3;
                    p6d p6dVar = this.b;
                    switch (b5) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(p6dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    p6d.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                mf4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    p6d.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                mf4.g(e2, true);
                            }
                            ra4 c = ra4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            p6dVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    p6d.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                mf4.g(e3, true);
                            }
                            p6dVar.f0();
                            break;
                        case 2:
                            try {
                                l3e.c.clear();
                                l3e.d.clear();
                                File file4 = new File(hf4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                mf4.g(e4, true);
                            }
                            p6dVar.r = 0L;
                            p6dVar.a.h3.O(true);
                            break;
                        default:
                            xi7 messagesController5 = p6dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new de7(messagesController5, (byte) 4));
                            p6dVar.a.h3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
            return;
        }
        final byte b5 = 3;
        if (i == 3) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M02 = kh6.M0(2131752836, null);
            de deVar2 = alertDialog$Builder2.a;
            deVar2.S = M02;
            deVar2.U = kh6.a0(null, null, 2131752835, this.n != 0 ? k10.k(new StringBuilder(" ("), bm.j0(this.n, false, false), ")") : "");
            alertDialog$Builder2.j(kh6.M0(2131752059, null), new vd(this) { // from class: m6d
                public final /* synthetic */ p6d b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void m(de deVar22, int i2) {
                    byte b52 = b2;
                    p6d p6dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(p6dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    p6d.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                mf4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    p6d.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                mf4.g(e2, true);
                            }
                            ra4 c = ra4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            p6dVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    p6d.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                mf4.g(e3, true);
                            }
                            p6dVar.f0();
                            break;
                        case 2:
                            try {
                                l3e.c.clear();
                                l3e.d.clear();
                                File file4 = new File(hf4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                mf4.g(e4, true);
                            }
                            p6dVar.r = 0L;
                            p6dVar.a.h3.O(true);
                            break;
                        default:
                            xi7 messagesController5 = p6dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new de7(messagesController5, (byte) 4));
                            p6dVar.a.h3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
            alertDialog$Builder2.c(-1);
            alertDialog$Builder2.o();
            return;
        }
        if (i == 7) {
            ArrayList a = l3e.a(null);
            int size = a.size();
            long j = Long.MAX_VALUE;
            int i2 = 0;
            while (i2 < size) {
                Object obj = a.get(i2);
                i2++;
                j = Math.min(j, ((w11) obj).b);
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M03 = kh6.M0(2131752829, null);
            de deVar3 = alertDialog$Builder3.a;
            deVar3.S = M03;
            deVar3.U = kh6.a0(null, null, 2131752828, kh6.u(j / 1000, false));
            alertDialog$Builder3.j(kh6.M0(2131752059, null), new vd(this) { // from class: m6d
                public final /* synthetic */ p6d b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void m(de deVar22, int i22) {
                    byte b52 = b4;
                    p6d p6dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(p6dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    p6d.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                mf4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    p6d.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                mf4.g(e2, true);
                            }
                            ra4 c = ra4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            p6dVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    p6d.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                mf4.g(e3, true);
                            }
                            p6dVar.f0();
                            break;
                        case 2:
                            try {
                                l3e.c.clear();
                                l3e.d.clear();
                                File file4 = new File(hf4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                mf4.g(e4, true);
                            }
                            p6dVar.r = 0L;
                            p6dVar.a.h3.O(true);
                            break;
                        default:
                            xi7 messagesController5 = p6dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new de7(messagesController5, (byte) 4));
                            p6dVar.a.h3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder3.g(kh6.M0(2131752563, null), null);
            alertDialog$Builder3.c(-1);
            alertDialog$Builder3.o();
            return;
        }
        if (i == 9) {
            bm5[] bm5VarArr = {null};
            e bm5Var = new bm5(null, new jp9(this, bm5VarArr, (byte) 27));
            bm5VarArr[0] = bm5Var;
            presentFragment(bm5Var);
            return;
        }
        if (i == 5) {
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M04 = kh6.M0(2131742428, null);
            de deVar4 = alertDialog$Builder4.a;
            deVar4.S = M04;
            deVar4.U = kh6.M0(2131742429, null);
            alertDialog$Builder4.j(kh6.M0(2131751556, null), new vd(this) { // from class: m6d
                public final /* synthetic */ p6d b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void m(de deVar22, int i22) {
                    byte b52 = b5;
                    p6d p6dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(p6dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    p6d.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                mf4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    p6d.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                mf4.g(e2, true);
                            }
                            ra4 c = ra4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            p6dVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    p6d.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                mf4.g(e3, true);
                            }
                            p6dVar.f0();
                            break;
                        case 2:
                            try {
                                l3e.c.clear();
                                l3e.d.clear();
                                File file4 = new File(hf4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                mf4.g(e4, true);
                            }
                            p6dVar.r = 0L;
                            p6dVar.a.h3.O(true);
                            break;
                        default:
                            xi7 messagesController5 = p6dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new de7(messagesController5, (byte) 4));
                            p6dVar.a.h3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder4.g(kh6.M0(2131752563, null), null);
            alertDialog$Builder4.c(-1);
            alertDialog$Builder4.o();
            return;
        }
        if (sgcVar.I(n6d.class)) {
            o6d o6dVar = (o6d) view;
            String str = o6dVar.e;
            wz5 I = wz5.I((ViewGroup) this.fragmentView, null, o6dVar);
            I.s = (short) 40;
            I.b(R.drawable.menu_delete_old, kh6.M0(2131745987, null), new gwc(this, str, (byte) 29), false);
            I.c0();
            return;
        }
        int i3 = sgcVar.d;
        if (i3 == 6) {
            if (getParentActivity() != null) {
                AtomicReference atomicReference = new AtomicReference();
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ArrayList b6 = z3a.b();
                int size2 = b6.size();
                CharSequence[] charSequenceArr = new CharSequence[size2];
                int i4 = 0;
                while (i4 < size2) {
                    charSequenceArr[i4] = ((z3a) b6.get(i4)).a;
                    qa9 qa9Var = new qa9(getParentActivity(), null);
                    qa9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                    qa9Var.a(nwb.x0(null, nwb.g7, false), nwb.x0(null, nwb.E5, false));
                    qa9Var.b(charSequenceArr[i4], i4 == bna.l0);
                    int i5 = nwb.i6;
                    pg0 f0 = nwb.f0(nwb.x0(null, i5, false), 2, -1);
                    hxb M = lxb.M(i5);
                    qa9Var.setBackground(f0);
                    lxb.j(qa9Var, f0, null, M, null);
                    linearLayout.addView(qa9Var);
                    qa9Var.setOnClickListener(new ue(i4, view, atomicReference));
                    i4++;
                }
                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                String M05 = kh6.M0(2131745463, null);
                de deVar5 = alertDialog$Builder5.a;
                deVar5.S = M05;
                alertDialog$Builder5.n(linearLayout);
                alertDialog$Builder5.g(kh6.M0(2131752563, null), null);
                atomicReference.set(deVar5);
                showDialog(deVar5);
                return;
            }
            return;
        }
        if (i3 == 15 || i3 == 16) {
            boolean S22 = getMessagesController().S2();
            if (getMessagesController().R2(S22)) {
                dk.r0(this, kh6.M0(2131742426, null), kh6.M0(2131742427, null), null);
                return;
            }
            Activity parentActivity = getParentActivity();
            iwb resourceProvider = getResourceProvider();
            va vaVar = new va(b, this, S22);
            Pattern pattern = dk.a;
            Activity X = bm.X(parentActivity);
            View currentFocus = X != null ? X.getCurrentFocus() : null;
            de[] deVarArr = new de[1];
            AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
            String M06 = kh6.M0(S22 ? 2131752842 : 2131752841, null);
            de deVar6 = alertDialog$Builder6.a;
            deVar6.S = M06;
            deVar6.U = kh6.M0(S22 ? 2131752844 : 2131752843, null);
            ck ckVar = new ck(parentActivity);
            ckVar.setTextSize(1, 16.0f);
            int i6 = nwb.j5;
            lxb.X(ckVar, i6, resourceProvider);
            lxb.D(ckVar, nwb.Mi, resourceProvider);
            ckVar.setHint(kh6.M0(2131752845, null));
            ckVar.setInputType(17);
            ckVar.setImeOptions(6);
            ckVar.setSingleLine(true);
            ckVar.setFocusable(true);
            ckVar.setPadding(bm.M(16.0f), bm.M(13.0f), bm.M(16.0f), bm.M(13.0f));
            ckVar.setCursorWidth(1.5f);
            ckVar.B(nwb.q6, resourceProvider);
            ShapeDrawable b0 = nwb.b0(bm.M(22.0f), nwb.r1(0.06f, nwb.w0(i6, resourceProvider)));
            hxb K = lxb.K(0.06f, i6);
            ckVar.setBackground(b0);
            lxb.j(ckVar, b0, K, null, resourceProvider);
            nf7 nf7Var = new nf7(ckVar, vaVar, deVarArr, currentFocus, (byte) 7);
            ckVar.setOnEditorActionListener(new t6(nf7Var, (byte) 1));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.addView(ckVar, k1f.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
            alertDialog$Builder6.b();
            alertDialog$Builder6.n(linearLayout2);
            deVar6.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
            alertDialog$Builder6.j(kh6.M0(2131751312, null), new m0(nf7Var, (byte) 17));
            alertDialog$Builder6.g(kh6.M0(2131752563, null), new vg((byte) 17));
            deVarArr[0] = deVar6;
            deVar6.k0 = false;
            deVar6.setOnDismissListener(new o1(ckVar, (byte) 4));
            deVarArr[0].setOnShowListener(new yf(ckVar, (byte) 1));
            deVarArr[0].show();
        }
    }

    @Override // dic
    public final boolean c0(sgc sgcVar, View view) {
        return false;
    }

    @Override // dic, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(R.drawable.poll_add_circle).mutate();
        Drawable e = k10.e(context, R.drawable.poll_add_plus);
        int themedColor = getThemedColor(nwb.N6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(nwb.k7), mode));
        xc8 xc8Var = new xc8(mutate, e, (byte) 4);
        xc8Var.y = bm.M(2.0f);
        this.e = xc8Var;
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i != dv7.W5 || (zaVar = this.a) == null) {
            return;
        }
        zaVar.h3.O(true);
    }

    public final void f0() {
        bic bicVar;
        if (l3e.a(new xx9(this, (byte) 29)) != null) {
            this.r = r0.size();
            za zaVar = this.a;
            if (zaVar != null && (bicVar = zaVar.h3) != null && zaVar.H) {
                bicVar.O(true);
            }
        }
        Utilities.e.b(new e2d(this, (byte) 7));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        f0();
        getNotificationCenter().b(this, dv7.W5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, dv7.W5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            xc8 xc8Var = this.e;
            if (xc8Var != null) {
                int themedColor = getThemedColor(nwb.N6);
                int themedColor2 = getThemedColor(nwb.k7);
                if (themedColor == this.s && themedColor2 == this.w) {
                    return;
                }
                this.s = themedColor;
                this.w = themedColor2;
                Drawable drawable = xc8Var.a;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = xc8Var.b;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                }
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.m1();
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
