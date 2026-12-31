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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class n6g extends mgf implements ss7 {
    public sa8 e;
    public final hu f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public n6g(hu huVar) {
        this.f = huVar;
    }

    public static boolean k0(File file, Boolean bool) {
        boolean z;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                z = true;
                for (File file2 : listFiles) {
                    if ((bool == null || bool.booleanValue() == file2.getName().startsWith("Cookies")) && !k0(file2, bool)) {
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

    public static long l0(File file, Boolean bool) {
        long j = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    j += l0(file2, bool);
                }
                return j;
            }
        } else if (bool == null || bool.booleanValue() == file.getName().startsWith("Cookies")) {
            return file.length();
        }
        return 0L;
    }

    @Override // mgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(R.drawable.poll_add_circle).mutate();
        Drawable e = c50.e(context, R.drawable.poll_add_plus);
        int themedColor = getThemedColor(ave.H6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(ave.e7), mode));
        sa8 sa8Var = new sa8(mutate, e, (byte) 4);
        sa8Var.y = pm.M(2.0f);
        this.e = sa8Var;
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i != ws7.a6 || (zaVar = this.a) == null) {
            return;
        }
        zaVar.j3.O(true);
    }

    @Override // mgf
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        boolean U2 = getMessagesController().U2();
        arrayList.size();
        String M0 = rf6.M0(2131752800, null);
        aff affVar = new aff(9);
        affVar.d = 1;
        affVar.m = M0;
        affVar.N(U2);
        arrayList.add(affVar);
        arrayList.add(aff.E(rf6.M0(2131752799, null)));
        int i = 0;
        if (!U2) {
            getMessagesController().W2();
            aff i2 = aff.i(17, rf6.M0(2131742243, null));
            i2.N(getMessagesController().W2());
            arrayList.add(i2);
            arrayList.add(aff.E(rf6.M0(2131742242, null)));
            arrayList.add(aff.v(rf6.M0(2131752808, null)));
            arrayList.size();
            sa8 sa8Var = this.e;
            String M02 = rf6.M0(2131752792, null);
            aff affVar2 = new aff(3);
            affVar2.d = 16;
            affVar2.H = sa8Var;
            affVar2.m = M02;
            affVar2.r = true;
            arrayList.add(affVar2);
            rfd rfdVar = getMessagesController().w5;
            ArrayList<scd> arrayList2 = rfdVar == null ? new ArrayList<>() : rfdVar.inapp_exceptions;
            int size = arrayList2.size();
            while (i < size) {
                scd scdVar = arrayList2.get(i);
                i++;
                scd scdVar2 = scdVar;
                String str = scdVar2.domain;
                String str2 = scdVar2.title;
                long j = scdVar2.favicon;
                int i3 = l6g.b;
                aff M = aff.M(l6g.class);
                M.m = str;
                M.o = str2;
                M.C = j;
                arrayList.add(M);
            }
            arrayList.add(aff.E(rf6.M0(2131752809, null)));
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.size();
            aff e = aff.e(5, rf6.M0(2131752791, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(aff.E(null));
            return;
        }
        arrayList.size();
        String M03 = rf6.M0(2131752805, null);
        long j2 = this.n;
        arrayList.add(aff.d(3, R.drawable.menu_clear_cookies, M03, j2 > 0 ? pm.j0(j2, false, false) : ""));
        arrayList.size();
        String M04 = rf6.M0(2131752807, null);
        long j3 = this.h;
        arrayList.add(aff.d(2, R.drawable.menu_clear_cache, M04, j3 > 0 ? pm.j0(j3, false, false) : ""));
        arrayList.add(aff.E(rf6.M0(2131752803, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(aff.c(9, R.drawable.menu_clear_recent, rf6.M0(2131752793, null)));
            arrayList.size();
            arrayList.add(aff.d(7, R.drawable.menu_clear_cache, rf6.M0(2131752798, null), rf6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(aff.E(null));
        }
        arrayList.add(aff.v(rf6.M0(2131752789, null)));
        arrayList.size();
        sa8 sa8Var2 = this.e;
        String M05 = rf6.M0(2131752792, null);
        aff affVar3 = new aff(3);
        affVar3.d = 15;
        affVar3.H = sa8Var2;
        affVar3.m = M05;
        affVar3.r = true;
        arrayList.add(affVar3);
        rfd rfdVar2 = getMessagesController().w5;
        ArrayList<scd> arrayList3 = rfdVar2 == null ? new ArrayList<>() : rfdVar2.external_exceptions;
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            scd scdVar3 = arrayList3.get(i4);
            i4++;
            scd scdVar4 = scdVar3;
            String str3 = scdVar4.domain;
            String str4 = scdVar4.title;
            long j4 = scdVar4.favicon;
            int i5 = l6g.b;
            aff M2 = aff.M(l6g.class);
            M2.m = str3;
            M2.o = str4;
            M2.C = j4;
            arrayList.add(M2);
        }
        arrayList.add(aff.E(rf6.M0(2131752790, null)));
        if (!arrayList3.isEmpty()) {
            arrayList.size();
            aff e2 = aff.e(5, rf6.M0(2131752791, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(aff.E(null));
        }
        arrayList.size();
        arrayList.add(aff.d(6, R.drawable.msg_search, rf6.M0(2131745328, null), c0a.a().a));
        arrayList.add(aff.E(rf6.M0(2131752785, null)));
        boolean z = n21.a;
    }

    @Override // mgf
    public final CharSequence f0() {
        return rf6.M0(2131752784, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // mgf
    public final void i0(aff affVar, View view) {
        int i = affVar.d;
        byte b = 12;
        if (i == 12) {
            oia.K();
            ((vre) view).setChecked(oia.q0);
            return;
        }
        final byte b2 = 1;
        if (i == 13) {
            oia.r0 = !oia.r0;
            SharedPreferences.Editor edit = gg7.g1().edit();
            edit.putBoolean("onlyLocalInstantView", oia.r0);
            edit.apply();
            ((vre) view).setChecked(oia.r0);
            return;
        }
        if (i == 17) {
            boolean z = !getMessagesController().W2();
            gg7 messagesController = getMessagesController();
            rfd rfdVar = messagesController.w5;
            if (rfdVar != null) {
                messagesController.O5(rfdVar.open_external_browser, z);
            }
            ((vre) view).setChecked(z);
            this.a.j3.O(true);
            return;
        }
        final byte b3 = 0;
        if (i == 1) {
            gg7 messagesController2 = getMessagesController();
            rfd rfdVar2 = messagesController2.w5;
            if (rfdVar2 != null) {
                messagesController2.O5(!rfdVar2.open_external_browser, rfdVar2.display_close_button);
            }
            boolean U2 = getMessagesController().U2();
            vre vreVar = (vre) view;
            vreVar.setChecked(U2);
            vreVar.b(ave.v0(null, U2 ? ave.Z5 : ave.Y5, false), U2);
            this.a.j3.O(true);
            return;
        }
        if (i == 10) {
            gg7 messagesController3 = getMessagesController();
            rfd rfdVar3 = messagesController3.w5;
            if (rfdVar3 != null) {
                messagesController3.O5(rfdVar3.open_external_browser, true);
            }
            this.a.j3.O(true);
            return;
        }
        if (i == 11) {
            gg7 messagesController4 = getMessagesController();
            rfd rfdVar4 = messagesController4.w5;
            if (rfdVar4 != null) {
                messagesController4.O5(rfdVar4.open_external_browser, false);
            }
            this.a.j3.O(true);
            return;
        }
        final byte b4 = 2;
        if (i == 2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = rf6.M0(2131752807, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.a0(null, null, 2131752806, this.h != 0 ? c50.k(new StringBuilder(" ("), pm.j0(this.h, false, false), ")") : "");
            alertDialog$Builder.j(rf6.M0(2131752024, null), new te(this) { // from class: k6g
                public final /* synthetic */ n6g b;

                {
                    this.b = this;
                }

                @Override // te
                public final void q(bf bfVar2, int i2) {
                    byte b5 = b3;
                    n6g n6gVar = this.b;
                    switch (b5) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(n6gVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    n6g.k0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                qe4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    n6g.k0(file2, null);
                                }
                            } catch (Exception e2) {
                                qe4.g(e2, true);
                            }
                            ba4 c = ba4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            n6gVar.m0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    n6g.k0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                qe4.g(e3, true);
                            }
                            n6gVar.m0();
                            break;
                        case 2:
                            try {
                                p4h.c.clear();
                                p4h.d.clear();
                                File file4 = new File(le4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                qe4.g(e4, true);
                            }
                            n6gVar.r = 0L;
                            n6gVar.a.j3.O(true);
                            break;
                        default:
                            gg7 messagesController5 = n6gVar.getMessagesController();
                            rfd rfdVar5 = messagesController5.w5;
                            if (rfdVar5 != null) {
                                rfdVar5.open_external_browser = true;
                                rfdVar5.display_close_button = true;
                                rfdVar5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.j5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new ewd((byte) 0), new mc((byte) 0), new mb7(messagesController5, (byte) 4));
                            n6gVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
            return;
        }
        final byte b5 = 3;
        if (i == 3) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M02 = rf6.M0(2131752805, null);
            bf bfVar2 = alertDialog$Builder2.a;
            bfVar2.V = M02;
            bfVar2.X = rf6.a0(null, null, 2131752804, this.n != 0 ? c50.k(new StringBuilder(" ("), pm.j0(this.n, false, false), ")") : "");
            alertDialog$Builder2.j(rf6.M0(2131752024, null), new te(this) { // from class: k6g
                public final /* synthetic */ n6g b;

                {
                    this.b = this;
                }

                @Override // te
                public final void q(bf bfVar22, int i2) {
                    byte b52 = b2;
                    n6g n6gVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(n6gVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    n6g.k0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                qe4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    n6g.k0(file2, null);
                                }
                            } catch (Exception e2) {
                                qe4.g(e2, true);
                            }
                            ba4 c = ba4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            n6gVar.m0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    n6g.k0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                qe4.g(e3, true);
                            }
                            n6gVar.m0();
                            break;
                        case 2:
                            try {
                                p4h.c.clear();
                                p4h.d.clear();
                                File file4 = new File(le4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                qe4.g(e4, true);
                            }
                            n6gVar.r = 0L;
                            n6gVar.a.j3.O(true);
                            break;
                        default:
                            gg7 messagesController5 = n6gVar.getMessagesController();
                            rfd rfdVar5 = messagesController5.w5;
                            if (rfdVar5 != null) {
                                rfdVar5.open_external_browser = true;
                                rfdVar5.display_close_button = true;
                                rfdVar5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.j5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new ewd((byte) 0), new mc((byte) 0), new mb7(messagesController5, (byte) 4));
                            n6gVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
            alertDialog$Builder2.c(-1);
            alertDialog$Builder2.o();
            return;
        }
        if (i == 7) {
            ArrayList a = p4h.a(null);
            int size = a.size();
            long j = Long.MAX_VALUE;
            int i2 = 0;
            while (i2 < size) {
                Object obj = a.get(i2);
                i2++;
                j = Math.min(j, ((u11) obj).b);
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M03 = rf6.M0(2131752798, null);
            bf bfVar3 = alertDialog$Builder3.a;
            bfVar3.V = M03;
            bfVar3.X = rf6.a0(null, null, 2131752797, rf6.u(j / 1000, false));
            alertDialog$Builder3.j(rf6.M0(2131752024, null), new te(this) { // from class: k6g
                public final /* synthetic */ n6g b;

                {
                    this.b = this;
                }

                @Override // te
                public final void q(bf bfVar22, int i22) {
                    byte b52 = b4;
                    n6g n6gVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(n6gVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    n6g.k0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                qe4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    n6g.k0(file2, null);
                                }
                            } catch (Exception e2) {
                                qe4.g(e2, true);
                            }
                            ba4 c = ba4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            n6gVar.m0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    n6g.k0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                qe4.g(e3, true);
                            }
                            n6gVar.m0();
                            break;
                        case 2:
                            try {
                                p4h.c.clear();
                                p4h.d.clear();
                                File file4 = new File(le4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                qe4.g(e4, true);
                            }
                            n6gVar.r = 0L;
                            n6gVar.a.j3.O(true);
                            break;
                        default:
                            gg7 messagesController5 = n6gVar.getMessagesController();
                            rfd rfdVar5 = messagesController5.w5;
                            if (rfdVar5 != null) {
                                rfdVar5.open_external_browser = true;
                                rfdVar5.display_close_button = true;
                                rfdVar5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.j5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new ewd((byte) 0), new mc((byte) 0), new mb7(messagesController5, (byte) 4));
                            n6gVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder3.g(rf6.M0(2131752532, null), null);
            alertDialog$Builder3.c(-1);
            alertDialog$Builder3.o();
            return;
        }
        if (i == 9) {
            zj5[] zj5VarArr = {null};
            e zj5Var = new zj5(null, new b2g(this, zj5VarArr, (byte) 4));
            zj5VarArr[0] = zj5Var;
            presentFragment(zj5Var);
            return;
        }
        if (i == 5) {
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M04 = rf6.M0(2131742246, null);
            bf bfVar4 = alertDialog$Builder4.a;
            bfVar4.V = M04;
            bfVar4.X = rf6.M0(2131742247, null);
            alertDialog$Builder4.j(rf6.M0(2131751521, null), new te(this) { // from class: k6g
                public final /* synthetic */ n6g b;

                {
                    this.b = this;
                }

                @Override // te
                public final void q(bf bfVar22, int i22) {
                    byte b52 = b5;
                    n6g n6gVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(n6gVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    n6g.k0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                qe4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    n6g.k0(file2, null);
                                }
                            } catch (Exception e2) {
                                qe4.g(e2, true);
                            }
                            ba4 c = ba4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            n6gVar.m0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    n6g.k0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                qe4.g(e3, true);
                            }
                            n6gVar.m0();
                            break;
                        case 2:
                            try {
                                p4h.c.clear();
                                p4h.d.clear();
                                File file4 = new File(le4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                qe4.g(e4, true);
                            }
                            n6gVar.r = 0L;
                            n6gVar.a.j3.O(true);
                            break;
                        default:
                            gg7 messagesController5 = n6gVar.getMessagesController();
                            rfd rfdVar5 = messagesController5.w5;
                            if (rfdVar5 != null) {
                                rfdVar5.open_external_browser = true;
                                rfdVar5.display_close_button = true;
                                rfdVar5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.j5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new ewd((byte) 0), new mc((byte) 0), new mb7(messagesController5, (byte) 4));
                            n6gVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder4.g(rf6.M0(2131752532, null), null);
            alertDialog$Builder4.c(-1);
            alertDialog$Builder4.o();
            return;
        }
        if (affVar.J(l6g.class)) {
            m6g m6gVar = (m6g) view;
            String str = m6gVar.e;
            wx5 I = wx5.I((ViewGroup) this.fragmentView, null, m6gVar);
            I.s = (short) 40;
            I.b(R.drawable.menu_delete_old, rf6.M0(2131745852, null), new d5g(this, str, (byte) 6), false);
            I.c0();
            return;
        }
        int i3 = affVar.d;
        if (i3 == 6) {
            if (getParentActivity() != null) {
                AtomicReference atomicReference = new AtomicReference();
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ArrayList b6 = c0a.b();
                int size2 = b6.size();
                CharSequence[] charSequenceArr = new CharSequence[size2];
                int i4 = 0;
                while (i4 < size2) {
                    charSequenceArr[i4] = ((c0a) b6.get(i4)).a;
                    i79 i79Var = new i79(getParentActivity(), null);
                    i79Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                    i79Var.a(ave.v0(null, ave.a7, false), ave.v0(null, ave.y5, false));
                    i79Var.b(charSequenceArr[i4], i4 == oia.k0);
                    int i5 = ave.c6;
                    rq9 d0 = ave.d0(ave.v0(null, i5, false), 2, -1);
                    xve M = bwe.M(i5);
                    i79Var.setBackground(d0);
                    bwe.j(i79Var, d0, null, M, null);
                    linearLayout.addView(i79Var);
                    i79Var.setOnClickListener(new ag(i4, view, atomicReference));
                    i4++;
                }
                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                String M05 = rf6.M0(2131745328, null);
                bf bfVar5 = alertDialog$Builder5.a;
                bfVar5.V = M05;
                alertDialog$Builder5.n(linearLayout);
                alertDialog$Builder5.g(rf6.M0(2131752532, null), null);
                atomicReference.set(bfVar5);
                showDialog(bfVar5);
                return;
            }
            return;
        }
        if (i3 == 15 || i3 == 16) {
            boolean U22 = getMessagesController().U2();
            if (getMessagesController().T2(U22)) {
                sk.r0(this, rf6.M0(2131742244, null), rf6.M0(2131742245, null), null);
                return;
            }
            Activity parentActivity = getParentActivity();
            wue resourceProvider = getResourceProvider();
            va vaVar = new va(this, U22, b);
            Pattern pattern = sk.a;
            Activity X = pm.X(parentActivity);
            View currentFocus = X != null ? X.getCurrentFocus() : null;
            bf[] bfVarArr = new bf[1];
            AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
            String M06 = rf6.M0(U22 ? 2131752811 : 2131752810, null);
            bf bfVar6 = alertDialog$Builder6.a;
            bfVar6.V = M06;
            bfVar6.X = rf6.M0(U22 ? 2131752813 : 2131752812, null);
            rk rkVar = new rk(parentActivity);
            rkVar.setTextSize(1, 16.0f);
            int i6 = ave.d5;
            bwe.X(rkVar, i6, resourceProvider);
            bwe.D(rkVar, ave.Gi, resourceProvider);
            rkVar.setHint(rf6.M0(2131752814, null));
            rkVar.setInputType(17);
            rkVar.setImeOptions(6);
            rkVar.setSingleLine(true);
            rkVar.setFocusable(true);
            rkVar.setPadding(pm.M(16.0f), pm.M(13.0f), pm.M(16.0f), pm.M(13.0f));
            rkVar.setCursorWidth(1.5f);
            rkVar.B(ave.k6, resourceProvider);
            ShapeDrawable Z = ave.Z(pm.M(22.0f), ave.q1(0.06f, ave.u0(i6, resourceProvider)));
            xve K = bwe.K(0.06f, i6);
            rkVar.setBackground(Z);
            bwe.j(rkVar, Z, K, null, resourceProvider);
            ic7 ic7Var = new ic7(rkVar, vaVar, bfVarArr, currentFocus, (byte) 7);
            rkVar.setOnEditorActionListener(new u6(ic7Var, b4));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.addView(rkVar, g2i.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
            alertDialog$Builder6.b();
            alertDialog$Builder6.n(linearLayout2);
            bfVar6.a = Math.min(pm.M(320.0f), (pm.q.x * 85) / 100);
            alertDialog$Builder6.j(rf6.M0(2131751277, null), new l0(ic7Var, (byte) 19));
            alertDialog$Builder6.g(rf6.M0(2131752532, null), new uh((byte) 18));
            bfVarArr[0] = bfVar6;
            bfVar6.n0 = false;
            bfVar6.setOnDismissListener(new n1(rkVar, (byte) 4));
            bfVarArr[0].setOnShowListener(new wg(rkVar, (byte) 1));
            bfVarArr[0].show();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // mgf
    public final boolean j0(aff affVar, View view) {
        return false;
    }

    public final void m0() {
        kgf kgfVar;
        if (p4h.a(new qwf(this, (byte) 3)) != null) {
            this.r = r0.size();
            za zaVar = this.a;
            if (zaVar != null && (kgfVar = zaVar.j3) != null && zaVar.K) {
                kgfVar.O(true);
            }
        }
        Utilities.e.b(new b5g(this, (byte) 3));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        m0();
        getNotificationCenter().b(this, ws7.a6);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ws7.a6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            sa8 sa8Var = this.e;
            if (sa8Var != null) {
                int themedColor = getThemedColor(ave.H6);
                int themedColor2 = getThemedColor(ave.e7);
                if (themedColor == this.s && themedColor2 == this.w) {
                    return;
                }
                this.s = themedColor;
                this.w = themedColor2;
                Drawable drawable = sa8Var.a;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = sa8Var.b;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                }
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.n1();
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
