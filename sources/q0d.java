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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class q0d extends pcc implements kp7 {
    public l78 e;
    public final vt f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public q0d(vt vtVar) {
        this.f = vtVar;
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

    @Override // pcc
    public final void Z(ArrayList arrayList, ncc nccVar) {
        boolean T2 = getMessagesController().T2();
        arrayList.size();
        String M0 = nd6.M0(2131752806, null);
        ebc ebcVar = new ebc(9);
        ebcVar.d = 1;
        ebcVar.m = M0;
        ebcVar.L(T2);
        arrayList.add(ebcVar);
        arrayList.add(ebc.C(nd6.M0(2131752805, null)));
        int i = 0;
        if (!T2) {
            getMessagesController().V2();
            ebc i2 = ebc.i(17, nd6.M0(2131742533, null));
            i2.L(getMessagesController().V2());
            arrayList.add(i2);
            arrayList.add(ebc.C(nd6.M0(2131742532, null)));
            arrayList.add(ebc.u(nd6.M0(2131752814, null)));
            arrayList.size();
            l78 l78Var = this.e;
            String M02 = nd6.M0(2131752798, null);
            ebc ebcVar2 = new ebc(3);
            ebcVar2.d = 16;
            ebcVar2.H = l78Var;
            ebcVar2.m = M02;
            ebcVar2.r = true;
            arrayList.add(ebcVar2);
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = getMessagesController().p5;
            ArrayList<TL_account.WebDomainException> arrayList2 = tL_webBrowserSettings == null ? new ArrayList<>() : tL_webBrowserSettings.inapp_exceptions;
            int size = arrayList2.size();
            while (i < size) {
                TL_account.WebDomainException webDomainException = arrayList2.get(i);
                i++;
                TL_account.WebDomainException webDomainException2 = webDomainException;
                String str = webDomainException2.domain;
                String str2 = webDomainException2.title;
                long j = webDomainException2.favicon;
                int i3 = o0d.b;
                ebc K = ebc.K(o0d.class);
                K.m = str;
                K.o = str2;
                K.C = j;
                arrayList.add(K);
            }
            arrayList.add(ebc.C(nd6.M0(2131752815, null)));
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.size();
            ebc e = ebc.e(5, nd6.M0(2131752797, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(ebc.C(null));
            return;
        }
        arrayList.size();
        String M03 = nd6.M0(2131752811, null);
        long j2 = this.n;
        arrayList.add(ebc.d(3, R.drawable.menu_clear_cookies, M03, j2 > 0 ? hm.i0(j2, false, false) : ""));
        arrayList.size();
        String M04 = nd6.M0(2131752813, null);
        long j3 = this.h;
        arrayList.add(ebc.d(2, R.drawable.menu_clear_cache, M04, j3 > 0 ? hm.i0(j3, false, false) : ""));
        arrayList.add(ebc.C(nd6.M0(2131752809, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(ebc.c(9, R.drawable.menu_clear_recent, nd6.M0(2131752799, null)));
            arrayList.size();
            arrayList.add(ebc.d(7, R.drawable.menu_clear_cache, nd6.M0(2131752804, null), nd6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(ebc.C(null));
        }
        arrayList.add(ebc.u(nd6.M0(2131752795, null)));
        arrayList.size();
        l78 l78Var2 = this.e;
        String M05 = nd6.M0(2131752798, null);
        ebc ebcVar3 = new ebc(3);
        ebcVar3.d = 15;
        ebcVar3.H = l78Var2;
        ebcVar3.m = M05;
        ebcVar3.r = true;
        arrayList.add(ebcVar3);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = getMessagesController().p5;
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
            int i5 = o0d.b;
            ebc K2 = ebc.K(o0d.class);
            K2.m = str3;
            K2.o = str4;
            K2.C = j4;
            arrayList.add(K2);
        }
        arrayList.add(ebc.C(nd6.M0(2131752796, null)));
        if (!arrayList3.isEmpty()) {
            arrayList.size();
            ebc e2 = ebc.e(5, nd6.M0(2131752797, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(ebc.C(null));
        }
        arrayList.size();
        arrayList.add(ebc.d(6, R.drawable.msg_search, nd6.M0(2131745495, null), ty9.a().a));
        arrayList.add(ebc.C(nd6.M0(2131752791, null)));
        boolean z = f21.a;
    }

    @Override // pcc
    public final CharSequence a0() {
        return nd6.M0(2131752790, null);
    }

    @Override // pcc
    public final void b0(ebc ebcVar, View view) {
        int i = ebcVar.d;
        if (i == 12) {
            rha.I();
            ((xnb) view).setChecked(rha.s0);
            return;
        }
        final byte b = 1;
        if (i == 13) {
            rha.t0 = !rha.t0;
            SharedPreferences.Editor edit = ye7.f1().edit();
            edit.putBoolean("onlyLocalInstantView", rha.t0);
            edit.apply();
            ((xnb) view).setChecked(rha.t0);
            return;
        }
        if (i == 17) {
            boolean z = !getMessagesController().V2();
            ye7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.p5;
            if (tL_webBrowserSettings != null) {
                messagesController.J5(tL_webBrowserSettings.open_external_browser, z);
            }
            ((xnb) view).setChecked(z);
            this.a.g3.O(true);
            return;
        }
        final byte b2 = 0;
        if (i == 1) {
            ye7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.p5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.J5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean T2 = getMessagesController().T2();
            xnb xnbVar = (xnb) view;
            xnbVar.setChecked(T2);
            xnbVar.b(brb.w0(null, T2 ? brb.f6 : brb.e6, false), T2);
            this.a.g3.O(true);
            return;
        }
        if (i == 10) {
            ye7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.p5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.J5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.g3.O(true);
            return;
        }
        byte b3 = 11;
        if (i == 11) {
            ye7 messagesController4 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings4 = messagesController4.p5;
            if (tL_webBrowserSettings4 != null) {
                messagesController4.J5(tL_webBrowserSettings4.open_external_browser, false);
            }
            this.a.g3.O(true);
            return;
        }
        final byte b4 = 2;
        if (i == 2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = nd6.M0(2131752813, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.a0(null, null, 2131752812, this.h != 0 ? b10.k(new StringBuilder(" ("), hm.i0(this.h, false, false), ")") : "");
            alertDialog$Builder.j(nd6.M0(2131752034, null), new fe(this) { // from class: n0d
                public final /* synthetic */ q0d b;

                {
                    this.b = this;
                }

                @Override // fe
                public final void v(ie ieVar2, int i2) {
                    byte b5 = b2;
                    q0d q0dVar = this.b;
                    switch (b5) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(q0dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    q0d.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                fd4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    q0d.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                fd4.g(e2, true);
                            }
                            m94 c = m94.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            q0dVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    q0d.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                fd4.g(e3, true);
                            }
                            q0dVar.f0();
                            break;
                        case 2:
                            try {
                                dxd.c.clear();
                                dxd.d.clear();
                                File file4 = new File(ad4.z(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                fd4.g(e4, true);
                            }
                            q0dVar.r = 0L;
                            q0dVar.a.g3.O(true);
                            break;
                        default:
                            ye7 messagesController5 = q0dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.p5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.p5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.p5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new lc((byte) 0), new ia7(messagesController5, (byte) 4));
                            q0dVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
            return;
        }
        final byte b5 = 3;
        if (i == 3) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M02 = nd6.M0(2131752811, null);
            ie ieVar2 = alertDialog$Builder2.a;
            ieVar2.S = M02;
            ieVar2.U = nd6.a0(null, null, 2131752810, this.n != 0 ? b10.k(new StringBuilder(" ("), hm.i0(this.n, false, false), ")") : "");
            alertDialog$Builder2.j(nd6.M0(2131752034, null), new fe(this) { // from class: n0d
                public final /* synthetic */ q0d b;

                {
                    this.b = this;
                }

                @Override // fe
                public final void v(ie ieVar22, int i2) {
                    byte b52 = b;
                    q0d q0dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(q0dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    q0d.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                fd4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    q0d.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                fd4.g(e2, true);
                            }
                            m94 c = m94.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            q0dVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    q0d.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                fd4.g(e3, true);
                            }
                            q0dVar.f0();
                            break;
                        case 2:
                            try {
                                dxd.c.clear();
                                dxd.d.clear();
                                File file4 = new File(ad4.z(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                fd4.g(e4, true);
                            }
                            q0dVar.r = 0L;
                            q0dVar.a.g3.O(true);
                            break;
                        default:
                            ye7 messagesController5 = q0dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.p5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.p5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.p5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new lc((byte) 0), new ia7(messagesController5, (byte) 4));
                            q0dVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
            alertDialog$Builder2.c(-1);
            alertDialog$Builder2.o();
            return;
        }
        if (i == 7) {
            ArrayList a = dxd.a(null);
            int size = a.size();
            long j = Long.MAX_VALUE;
            int i2 = 0;
            while (i2 < size) {
                Object obj = a.get(i2);
                i2++;
                j = Math.min(j, ((n11) obj).b);
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M03 = nd6.M0(2131752804, null);
            ie ieVar3 = alertDialog$Builder3.a;
            ieVar3.S = M03;
            ieVar3.U = nd6.a0(null, null, 2131752803, nd6.u(j / 1000, false));
            alertDialog$Builder3.j(nd6.M0(2131752034, null), new fe(this) { // from class: n0d
                public final /* synthetic */ q0d b;

                {
                    this.b = this;
                }

                @Override // fe
                public final void v(ie ieVar22, int i22) {
                    byte b52 = b4;
                    q0d q0dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(q0dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    q0d.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                fd4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    q0d.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                fd4.g(e2, true);
                            }
                            m94 c = m94.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            q0dVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    q0d.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                fd4.g(e3, true);
                            }
                            q0dVar.f0();
                            break;
                        case 2:
                            try {
                                dxd.c.clear();
                                dxd.d.clear();
                                File file4 = new File(ad4.z(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                fd4.g(e4, true);
                            }
                            q0dVar.r = 0L;
                            q0dVar.a.g3.O(true);
                            break;
                        default:
                            ye7 messagesController5 = q0dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.p5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.p5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.p5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new lc((byte) 0), new ia7(messagesController5, (byte) 4));
                            q0dVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder3.g(nd6.M0(2131752538, null), null);
            alertDialog$Builder3.c(-1);
            alertDialog$Builder3.o();
            return;
        }
        if (i == 9) {
            ii5[] ii5VarArr = {null};
            e ii5Var = new ii5(null, new xt9(this, ii5VarArr, (byte) 26));
            ii5VarArr[0] = ii5Var;
            presentFragment(ii5Var);
            return;
        }
        if (i == 5) {
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M04 = nd6.M0(2131742536, null);
            ie ieVar4 = alertDialog$Builder4.a;
            ieVar4.S = M04;
            ieVar4.U = nd6.M0(2131742537, null);
            alertDialog$Builder4.j(nd6.M0(2131751531, null), new fe(this) { // from class: n0d
                public final /* synthetic */ q0d b;

                {
                    this.b = this;
                }

                @Override // fe
                public final void v(ie ieVar22, int i22) {
                    byte b52 = b5;
                    q0d q0dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(q0dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    q0d.d0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                fd4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    q0d.d0(file2, null);
                                }
                            } catch (Exception e2) {
                                fd4.g(e2, true);
                            }
                            m94 c = m94.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            q0dVar.f0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    q0d.d0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                fd4.g(e3, true);
                            }
                            q0dVar.f0();
                            break;
                        case 2:
                            try {
                                dxd.c.clear();
                                dxd.d.clear();
                                File file4 = new File(ad4.z(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                fd4.g(e4, true);
                            }
                            q0dVar.r = 0L;
                            q0dVar.a.g3.O(true);
                            break;
                        default:
                            ye7 messagesController5 = q0dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.p5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.p5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.p5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new lc((byte) 0), new ia7(messagesController5, (byte) 4));
                            q0dVar.a.g3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder4.g(nd6.M0(2131752538, null), null);
            alertDialog$Builder4.c(-1);
            alertDialog$Builder4.o();
            return;
        }
        if (ebcVar.H(o0d.class)) {
            p0d p0dVar = (p0d) view;
            String str = p0dVar.e;
            bw5 G = bw5.G((ViewGroup) this.fragmentView, null, p0dVar);
            G.s = (short) 40;
            G.b(R.drawable.menu_delete_old, nd6.M0(2131746016, null), new hzc(this, str, (byte) 4), false);
            G.a0();
            return;
        }
        int i3 = ebcVar.d;
        if (i3 == 6) {
            if (getParentActivity() != null) {
                AtomicReference atomicReference = new AtomicReference();
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ArrayList b6 = ty9.b();
                int size2 = b6.size();
                CharSequence[] charSequenceArr = new CharSequence[size2];
                int i4 = 0;
                while (i4 < size2) {
                    charSequenceArr[i4] = ((ty9) b6.get(i4)).a;
                    y49 y49Var = new y49(getParentActivity(), null);
                    y49Var.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
                    y49Var.a(brb.w0(null, brb.g7, false), brb.w0(null, brb.E5, false));
                    y49Var.b(charSequenceArr[i4], i4 == rha.m0);
                    int i5 = brb.i6;
                    hg0 f0 = brb.f0(brb.w0(null, i5, false), 2, -1);
                    wrb M = asb.M(i5);
                    y49Var.setBackground(f0);
                    asb.j(y49Var, f0, null, M, null);
                    linearLayout.addView(y49Var);
                    y49Var.setOnClickListener(new af(i4, view, atomicReference));
                    i4++;
                }
                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                String M05 = nd6.M0(2131745495, null);
                ie ieVar5 = alertDialog$Builder5.a;
                ieVar5.S = M05;
                alertDialog$Builder5.n(linearLayout);
                alertDialog$Builder5.g(nd6.M0(2131752538, null), null);
                atomicReference.set(ieVar5);
                showDialog(ieVar5);
                return;
            }
            return;
        }
        if (i3 == 15 || i3 == 16) {
            boolean T22 = getMessagesController().T2();
            if (getMessagesController().S2(T22)) {
                jk.r0(this, nd6.M0(2131742534, null), nd6.M0(2131742535, null), null);
                return;
            }
            Activity parentActivity = getParentActivity();
            wqb resourceProvider = getResourceProvider();
            sa saVar = new sa(b3, this, T22);
            Pattern pattern = jk.a;
            Activity W = hm.W(parentActivity);
            View currentFocus = W != null ? W.getCurrentFocus() : null;
            ie[] ieVarArr = new ie[1];
            AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
            String M06 = nd6.M0(T22 ? 2131752817 : 2131752816, null);
            ie ieVar6 = alertDialog$Builder6.a;
            ieVar6.S = M06;
            ieVar6.U = nd6.M0(T22 ? 2131752819 : 2131752818, null);
            ik ikVar = new ik(parentActivity);
            ikVar.setTextSize(1, 16.0f);
            int i6 = brb.j5;
            asb.X(ikVar, i6, resourceProvider);
            asb.D(ikVar, brb.Oi, resourceProvider);
            ikVar.setHint(nd6.M0(2131752820, null));
            ikVar.setInputType(17);
            ikVar.setImeOptions(6);
            ikVar.setSingleLine(true);
            ikVar.setFocusable(true);
            ikVar.setPadding(hm.L(16.0f), hm.L(13.0f), hm.L(16.0f), hm.L(13.0f));
            ikVar.setCursorWidth(1.5f);
            ikVar.A(brb.q6, resourceProvider);
            ShapeDrawable b0 = brb.b0(hm.L(22.0f), brb.p1(0.06f, brb.v0(i6, resourceProvider)));
            wrb K = asb.K(0.06f, i6);
            ikVar.setBackground(b0);
            asb.j(ikVar, b0, K, null, resourceProvider);
            rb7 rb7Var = new rb7(ikVar, saVar, ieVarArr, currentFocus, (byte) 7);
            ikVar.setOnEditorActionListener(new j(rb7Var, b5));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.addView(ikVar, dve.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
            alertDialog$Builder6.b();
            alertDialog$Builder6.n(linearLayout2);
            ieVar6.a = Math.min(hm.L(320.0f), (hm.q.x * 85) / 100);
            alertDialog$Builder6.j(nd6.M0(2131751287, null), new m0(rb7Var, (byte) 19));
            alertDialog$Builder6.g(nd6.M0(2131752538, null), new bh((byte) 17));
            ieVarArr[0] = ieVar6;
            ieVar6.k0 = false;
            ieVar6.setOnDismissListener(new o1(ikVar, (byte) 4));
            ieVarArr[0].setOnShowListener(new eg(ikVar, (byte) 1));
            ieVarArr[0].show();
        }
    }

    @Override // pcc
    public final boolean c0(ebc ebcVar, View view) {
        return false;
    }

    @Override // pcc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(R.drawable.poll_add_circle).mutate();
        Drawable e = b10.e(context, R.drawable.poll_add_plus);
        int themedColor = getThemedColor(brb.N6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(brb.k7), mode));
        l78 l78Var = new l78(mutate, e, (byte) 4);
        l78Var.y = hm.L(2.0f);
        this.e = l78Var;
        this.fragmentView = super.createView(context);
        this.a.t1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        if (i != op7.U5 || (waVar = this.a) == null) {
            return;
        }
        waVar.g3.O(true);
    }

    public final void f0() {
        ncc nccVar;
        if (dxd.a(new kk9(this, (byte) 29)) != null) {
            this.r = r0.size();
            wa waVar = this.a;
            if (waVar != null && (nccVar = waVar.g3) != null && waVar.H) {
                nccVar.O(true);
            }
        }
        Utilities.e.c(new boc(this, (byte) 22));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        f0();
        getNotificationCenter().b(this, op7.U5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, op7.U5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            l78 l78Var = this.e;
            if (l78Var != null) {
                int themedColor = getThemedColor(brb.N6);
                int themedColor2 = getThemedColor(brb.k7);
                if (themedColor == this.s && themedColor2 == this.w) {
                    return;
                }
                this.s = themedColor;
                this.w = themedColor2;
                Drawable drawable = l78Var.a;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = l78Var.b;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                }
                wa waVar = this.a;
                if (waVar != null) {
                    waVar.j1();
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
