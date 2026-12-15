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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class a8d extends mjc implements kv7 {
    public qd8 e;
    public final ut f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public a8d(ut utVar) {
        this.f = utVar;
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

    @Override // mjc
    public final void a0(ArrayList arrayList, kjc kjcVar) {
        boolean S2 = getMessagesController().S2();
        arrayList.size();
        String M0 = fi6.M0(2131752832, null);
        zhc zhcVar = new zhc(9);
        zhcVar.d = 1;
        zhcVar.m = M0;
        zhcVar.N(S2);
        arrayList.add(zhcVar);
        arrayList.add(zhc.E(fi6.M0(2131752831, null)));
        int i = 0;
        if (!S2) {
            getMessagesController().U2();
            zhc i2 = zhc.i(17, fi6.M0(2131742391, null));
            i2.N(getMessagesController().U2());
            arrayList.add(i2);
            arrayList.add(zhc.E(fi6.M0(2131742390, null)));
            arrayList.add(zhc.v(fi6.M0(2131752840, null)));
            arrayList.size();
            qd8 qd8Var = this.e;
            String M02 = fi6.M0(2131752824, null);
            zhc zhcVar2 = new zhc(3);
            zhcVar2.d = 16;
            zhcVar2.H = qd8Var;
            zhcVar2.m = M02;
            zhcVar2.r = true;
            arrayList.add(zhcVar2);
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
                int i3 = y7d.b;
                zhc M = zhc.M(y7d.class);
                M.m = str;
                M.o = str2;
                M.C = j;
                arrayList.add(M);
            }
            arrayList.add(zhc.E(fi6.M0(2131752841, null)));
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.size();
            zhc e = zhc.e(5, fi6.M0(2131752823, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(zhc.E(null));
            return;
        }
        arrayList.size();
        String M03 = fi6.M0(2131752837, null);
        long j2 = this.n;
        arrayList.add(zhc.d(3, R.drawable.menu_clear_cookies, M03, j2 > 0 ? bm.j0(j2, false, false) : ""));
        arrayList.size();
        String M04 = fi6.M0(2131752839, null);
        long j3 = this.h;
        arrayList.add(zhc.d(2, R.drawable.menu_clear_cache, M04, j3 > 0 ? bm.j0(j3, false, false) : ""));
        arrayList.add(zhc.E(fi6.M0(2131752835, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(zhc.c(9, R.drawable.menu_clear_recent, fi6.M0(2131752825, null)));
            arrayList.size();
            arrayList.add(zhc.d(7, R.drawable.menu_clear_cache, fi6.M0(2131752830, null), fi6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(zhc.E(null));
        }
        arrayList.add(zhc.v(fi6.M0(2131752821, null)));
        arrayList.size();
        qd8 qd8Var2 = this.e;
        String M05 = fi6.M0(2131752824, null);
        zhc zhcVar3 = new zhc(3);
        zhcVar3.d = 15;
        zhcVar3.H = qd8Var2;
        zhcVar3.m = M05;
        zhcVar3.r = true;
        arrayList.add(zhcVar3);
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
            int i5 = y7d.b;
            zhc M2 = zhc.M(y7d.class);
            M2.m = str3;
            M2.o = str4;
            M2.C = j4;
            arrayList.add(M2);
        }
        arrayList.add(zhc.E(fi6.M0(2131752822, null)));
        if (!arrayList3.isEmpty()) {
            arrayList.size();
            zhc e2 = zhc.e(5, fi6.M0(2131752823, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(zhc.E(null));
        }
        arrayList.size();
        arrayList.add(zhc.d(6, R.drawable.msg_search, fi6.M0(2131745439, null), v4a.a().a));
        arrayList.add(zhc.E(fi6.M0(2131752817, null)));
        boolean z = o21.a;
    }

    @Override // mjc
    public final CharSequence b0() {
        return fi6.M0(2131752816, null);
    }

    @Override // mjc
    public final void c0(zhc zhcVar, View view) {
        int i = zhcVar.d;
        byte b = 12;
        if (i == 12) {
            doa.I();
            ((tub) view).setChecked(doa.r0);
            return;
        }
        final byte b2 = 1;
        if (i == 13) {
            doa.s0 = !doa.s0;
            SharedPreferences.Editor edit = ij7.e1().edit();
            edit.putBoolean("onlyLocalInstantView", doa.s0);
            edit.apply();
            ((tub) view).setChecked(doa.s0);
            return;
        }
        if (i == 17) {
            boolean z = !getMessagesController().U2();
            ij7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.s5;
            if (tL_webBrowserSettings != null) {
                messagesController.K5(tL_webBrowserSettings.open_external_browser, z);
            }
            ((tub) view).setChecked(z);
            this.a.h3.O(true);
            return;
        }
        final byte b3 = 0;
        if (i == 1) {
            ij7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.s5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.K5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean S2 = getMessagesController().S2();
            tub tubVar = (tub) view;
            tubVar.setChecked(S2);
            tubVar.b(vxb.v0(null, S2 ? vxb.Z5 : vxb.Y5, false), S2);
            this.a.h3.O(true);
            return;
        }
        if (i == 10) {
            ij7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.s5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.K5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.h3.O(true);
            return;
        }
        if (i == 11) {
            ij7 messagesController4 = getMessagesController();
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
            String M0 = fi6.M0(2131752839, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = fi6.a0(null, null, 2131752838, this.h != 0 ? o40.l(new StringBuilder(" ("), bm.j0(this.h, false, false), ")") : "");
            alertDialog$Builder.j(fi6.M0(2131752060, null), new vd(this) { // from class: w7d
                public final /* synthetic */ a8d b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void o(de deVar2, int i2) {
                    byte b5 = b3;
                    a8d a8dVar = this.b;
                    switch (b5) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(a8dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    a8d.e0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    a8d.e0(file2, null);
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
                            a8dVar.g0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    a8d.e0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                zf4.g(e3, true);
                            }
                            a8dVar.g0();
                            break;
                        case 2:
                            try {
                                w4e.c.clear();
                                w4e.d.clear();
                                File file4 = new File(uf4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                zf4.g(e4, true);
                            }
                            a8dVar.r = 0L;
                            a8dVar.a.h3.O(true);
                            break;
                        default:
                            ij7 messagesController5 = a8dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new oe7(messagesController5, (byte) 4));
                            a8dVar.a.h3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
            return;
        }
        final byte b5 = 3;
        if (i == 3) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M02 = fi6.M0(2131752837, null);
            de deVar2 = alertDialog$Builder2.a;
            deVar2.S = M02;
            deVar2.U = fi6.a0(null, null, 2131752836, this.n != 0 ? o40.l(new StringBuilder(" ("), bm.j0(this.n, false, false), ")") : "");
            alertDialog$Builder2.j(fi6.M0(2131752060, null), new vd(this) { // from class: w7d
                public final /* synthetic */ a8d b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void o(de deVar22, int i2) {
                    byte b52 = b2;
                    a8d a8dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(a8dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    a8d.e0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    a8d.e0(file2, null);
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
                            a8dVar.g0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    a8d.e0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                zf4.g(e3, true);
                            }
                            a8dVar.g0();
                            break;
                        case 2:
                            try {
                                w4e.c.clear();
                                w4e.d.clear();
                                File file4 = new File(uf4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                zf4.g(e4, true);
                            }
                            a8dVar.r = 0L;
                            a8dVar.a.h3.O(true);
                            break;
                        default:
                            ij7 messagesController5 = a8dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new oe7(messagesController5, (byte) 4));
                            a8dVar.a.h3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder2.g(fi6.M0(2131752564, null), null);
            alertDialog$Builder2.c(-1);
            alertDialog$Builder2.o();
            return;
        }
        if (i == 7) {
            ArrayList a = w4e.a(null);
            int size = a.size();
            long j = Long.MAX_VALUE;
            int i2 = 0;
            while (i2 < size) {
                Object obj = a.get(i2);
                i2++;
                j = Math.min(j, ((w11) obj).b);
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M03 = fi6.M0(2131752830, null);
            de deVar3 = alertDialog$Builder3.a;
            deVar3.S = M03;
            deVar3.U = fi6.a0(null, null, 2131752829, fi6.u(j / 1000, false));
            alertDialog$Builder3.j(fi6.M0(2131752060, null), new vd(this) { // from class: w7d
                public final /* synthetic */ a8d b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void o(de deVar22, int i22) {
                    byte b52 = b4;
                    a8d a8dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(a8dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    a8d.e0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    a8d.e0(file2, null);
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
                            a8dVar.g0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    a8d.e0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                zf4.g(e3, true);
                            }
                            a8dVar.g0();
                            break;
                        case 2:
                            try {
                                w4e.c.clear();
                                w4e.d.clear();
                                File file4 = new File(uf4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                zf4.g(e4, true);
                            }
                            a8dVar.r = 0L;
                            a8dVar.a.h3.O(true);
                            break;
                        default:
                            ij7 messagesController5 = a8dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new oe7(messagesController5, (byte) 4));
                            a8dVar.a.h3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder3.g(fi6.M0(2131752564, null), null);
            alertDialog$Builder3.c(-1);
            alertDialog$Builder3.o();
            return;
        }
        if (i == 9) {
            vm5[] vm5VarArr = {null};
            e vm5Var = new vm5(null, new qo9(this, vm5VarArr, (byte) 29));
            vm5VarArr[0] = vm5Var;
            presentFragment(vm5Var);
            return;
        }
        if (i == 5) {
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M04 = fi6.M0(2131742394, null);
            de deVar4 = alertDialog$Builder4.a;
            deVar4.S = M04;
            deVar4.U = fi6.M0(2131742395, null);
            alertDialog$Builder4.j(fi6.M0(2131751557, null), new vd(this) { // from class: w7d
                public final /* synthetic */ a8d b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void o(de deVar22, int i22) {
                    byte b52 = b5;
                    a8d a8dVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(a8dVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    a8d.e0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    a8d.e0(file2, null);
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
                            a8dVar.g0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    a8d.e0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                zf4.g(e3, true);
                            }
                            a8dVar.g0();
                            break;
                        case 2:
                            try {
                                w4e.c.clear();
                                w4e.d.clear();
                                File file4 = new File(uf4.A(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                zf4.g(e4, true);
                            }
                            a8dVar.r = 0L;
                            a8dVar.a.h3.O(true);
                            break;
                        default:
                            ij7 messagesController5 = a8dVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.s5.inapp_exceptions.clear();
                                messagesController5.f5(messagesController5.s5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new oe7(messagesController5, (byte) 4));
                            a8dVar.a.h3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder4.g(fi6.M0(2131752564, null), null);
            alertDialog$Builder4.c(-1);
            alertDialog$Builder4.o();
            return;
        }
        if (zhcVar.J(y7d.class)) {
            z7d z7dVar = (z7d) view;
            String str = z7dVar.e;
            q06 I = q06.I((ViewGroup) this.fragmentView, null, z7dVar);
            I.s = (short) 40;
            I.b(R.drawable.menu_delete_old, fi6.M0(2131745963, null), new qxc(this, str, (byte) 29), false);
            I.c0();
            return;
        }
        int i3 = zhcVar.d;
        if (i3 == 6) {
            if (getParentActivity() != null) {
                AtomicReference atomicReference = new AtomicReference();
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ArrayList b6 = v4a.b();
                int size2 = b6.size();
                CharSequence[] charSequenceArr = new CharSequence[size2];
                int i4 = 0;
                while (i4 < size2) {
                    charSequenceArr[i4] = ((v4a) b6.get(i4)).a;
                    ib9 ib9Var = new ib9(getParentActivity(), null);
                    ib9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                    ib9Var.a(vxb.v0(null, vxb.a7, false), vxb.v0(null, vxb.y5, false));
                    ib9Var.b(charSequenceArr[i4], i4 == doa.l0);
                    int i5 = vxb.c6;
                    tv9 c0 = vxb.c0(vxb.v0(null, i5, false), 2, -1);
                    tyb M = xyb.M(i5);
                    ib9Var.setBackground(c0);
                    xyb.j(ib9Var, c0, null, M, null);
                    linearLayout.addView(ib9Var);
                    ib9Var.setOnClickListener(new ue(i4, view, atomicReference));
                    i4++;
                }
                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                String M05 = fi6.M0(2131745439, null);
                de deVar5 = alertDialog$Builder5.a;
                deVar5.S = M05;
                alertDialog$Builder5.n(linearLayout);
                alertDialog$Builder5.g(fi6.M0(2131752564, null), null);
                atomicReference.set(deVar5);
                showDialog(deVar5);
                return;
            }
            return;
        }
        if (i3 == 15 || i3 == 16) {
            boolean S22 = getMessagesController().S2();
            if (getMessagesController().R2(S22)) {
                dk.r0(this, fi6.M0(2131742392, null), fi6.M0(2131742393, null), null);
                return;
            }
            Activity parentActivity = getParentActivity();
            rxb resourceProvider = getResourceProvider();
            va vaVar = new va(b, this, S22);
            Pattern pattern = dk.a;
            Activity X = bm.X(parentActivity);
            View currentFocus = X != null ? X.getCurrentFocus() : null;
            de[] deVarArr = new de[1];
            AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
            String M06 = fi6.M0(S22 ? 2131752843 : 2131752842, null);
            de deVar6 = alertDialog$Builder6.a;
            deVar6.S = M06;
            deVar6.U = fi6.M0(S22 ? 2131752845 : 2131752844, null);
            ck ckVar = new ck(parentActivity);
            ckVar.setTextSize(1, 16.0f);
            int i6 = vxb.d5;
            xyb.X(ckVar, i6, resourceProvider);
            xyb.D(ckVar, vxb.Gi, resourceProvider);
            ckVar.setHint(fi6.M0(2131752846, null));
            ckVar.setInputType(17);
            ckVar.setImeOptions(6);
            ckVar.setSingleLine(true);
            ckVar.setFocusable(true);
            ckVar.setPadding(bm.M(16.0f), bm.M(13.0f), bm.M(16.0f), bm.M(13.0f));
            ckVar.setCursorWidth(1.5f);
            ckVar.B(vxb.k6, resourceProvider);
            ShapeDrawable Y = vxb.Y(bm.M(22.0f), vxb.p1(0.06f, vxb.u0(i6, resourceProvider)));
            tyb K = xyb.K(0.06f, i6);
            ckVar.setBackground(Y);
            xyb.j(ckVar, Y, K, null, resourceProvider);
            yf7 yf7Var = new yf7(ckVar, vaVar, deVarArr, currentFocus, (byte) 7);
            ckVar.setOnEditorActionListener(new t6(yf7Var, (byte) 1));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.addView(ckVar, x2f.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
            alertDialog$Builder6.b();
            alertDialog$Builder6.n(linearLayout2);
            deVar6.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
            alertDialog$Builder6.j(fi6.M0(2131751313, null), new m0(yf7Var, (byte) 17));
            alertDialog$Builder6.g(fi6.M0(2131752564, null), new vg((byte) 17));
            deVarArr[0] = deVar6;
            deVar6.k0 = false;
            deVar6.setOnDismissListener(new o1(ckVar, (byte) 4));
            deVarArr[0].setOnShowListener(new yf(ckVar, (byte) 1));
            deVarArr[0].show();
        }
    }

    @Override // mjc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(R.drawable.poll_add_circle).mutate();
        Drawable e = o40.e(context, R.drawable.poll_add_plus);
        int themedColor = getThemedColor(vxb.H6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(vxb.e7), mode));
        qd8 qd8Var = new qd8(mutate, e, (byte) 4);
        qd8Var.y = bm.M(2.0f);
        this.e = qd8Var;
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // mjc
    public final boolean d0(zhc zhcVar, View view) {
        return false;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i != ov7.W5 || (zaVar = this.a) == null) {
            return;
        }
        zaVar.h3.O(true);
    }

    public final void g0() {
        kjc kjcVar;
        if (w4e.a(new x7d(this, (byte) 0)) != null) {
            this.r = r0.size();
            za zaVar = this.a;
            if (zaVar != null && (kjcVar = zaVar.h3) != null && zaVar.H) {
                kjcVar.O(true);
            }
        }
        Utilities.e.b(new q2d(this, (byte) 8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ag9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        g0();
        getNotificationCenter().b(this, ov7.W5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ov7.W5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            qd8 qd8Var = this.e;
            if (qd8Var != null) {
                int themedColor = getThemedColor(vxb.H6);
                int themedColor2 = getThemedColor(vxb.e7);
                if (themedColor == this.s && themedColor2 == this.w) {
                    return;
                }
                this.s = themedColor;
                this.w = themedColor2;
                Drawable drawable = qd8Var.a;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = qd8Var.b;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                }
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.m1();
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
