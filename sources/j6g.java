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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class j6g extends lgf implements fq7 {
    public z78 e;
    public final hu f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public j6g(hu huVar) {
        this.f = huVar;
    }

    public static boolean j0(File file, Boolean bool) {
        boolean z;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                z = true;
                for (File file2 : listFiles) {
                    if ((bool == null || bool.booleanValue() == file2.getName().startsWith("Cookies")) && !j0(file2, bool)) {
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

    public static long k0(File file, Boolean bool) {
        long j = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    j += k0(file2, bool);
                }
                return j;
            }
        } else if (bool == null || bool.booleanValue() == file.getName().startsWith("Cookies")) {
            return file.length();
        }
        return 0L;
    }

    @Override // lgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(R.drawable.poll_add_circle).mutate();
        Drawable e = b50.e(context, R.drawable.poll_add_plus);
        int themedColor = getThemedColor(eve.H6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(eve.e7), mode));
        z78 z78Var = new z78(mutate, e, (byte) 4);
        z78Var.y = pm.M(2.0f);
        this.e = z78Var;
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i != jq7.a6 || (zaVar = this.a) == null) {
            return;
        }
        zaVar.j3.O(true);
    }

    @Override // lgf
    public final void e0(ArrayList arrayList, jgf jgfVar) {
        boolean U2 = getMessagesController().U2();
        arrayList.size();
        String M0 = md6.M0(2131752800, null);
        zef zefVar = new zef(9);
        zefVar.d = 1;
        zefVar.m = M0;
        zefVar.N(U2);
        arrayList.add(zefVar);
        arrayList.add(zef.E(md6.M0(2131752799, null)));
        int i = 0;
        if (!U2) {
            getMessagesController().W2();
            zef i2 = zef.i(17, md6.M0(2131742181, null));
            i2.N(getMessagesController().W2());
            arrayList.add(i2);
            arrayList.add(zef.E(md6.M0(2131742180, null)));
            arrayList.add(zef.v(md6.M0(2131752808, null)));
            arrayList.size();
            z78 z78Var = this.e;
            String M02 = md6.M0(2131752792, null);
            zef zefVar2 = new zef(3);
            zefVar2.d = 16;
            zefVar2.H = z78Var;
            zefVar2.m = M02;
            zefVar2.r = true;
            arrayList.add(zefVar2);
            ufd ufdVar = getMessagesController().w5;
            ArrayList<wcd> arrayList2 = ufdVar == null ? new ArrayList<>() : ufdVar.inapp_exceptions;
            int size = arrayList2.size();
            while (i < size) {
                wcd wcdVar = arrayList2.get(i);
                i++;
                wcd wcdVar2 = wcdVar;
                String str = wcdVar2.domain;
                String str2 = wcdVar2.title;
                long j = wcdVar2.favicon;
                int i3 = h6g.b;
                zef M = zef.M(h6g.class);
                M.m = str;
                M.o = str2;
                M.C = j;
                arrayList.add(M);
            }
            arrayList.add(zef.E(md6.M0(2131752809, null)));
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.size();
            zef e = zef.e(5, md6.M0(2131752791, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(zef.E(null));
            return;
        }
        arrayList.size();
        String M03 = md6.M0(2131752805, null);
        long j2 = this.n;
        arrayList.add(zef.d(3, R.drawable.menu_clear_cookies, M03, j2 > 0 ? pm.j0(j2, false, false) : ""));
        arrayList.size();
        String M04 = md6.M0(2131752807, null);
        long j3 = this.h;
        arrayList.add(zef.d(2, R.drawable.menu_clear_cache, M04, j3 > 0 ? pm.j0(j3, false, false) : ""));
        arrayList.add(zef.E(md6.M0(2131752803, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(zef.c(9, R.drawable.menu_clear_recent, md6.M0(2131752793, null)));
            arrayList.size();
            arrayList.add(zef.d(7, R.drawable.menu_clear_cache, md6.M0(2131752798, null), md6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(zef.E(null));
        }
        arrayList.add(zef.v(md6.M0(2131752789, null)));
        arrayList.size();
        z78 z78Var2 = this.e;
        String M05 = md6.M0(2131752792, null);
        zef zefVar3 = new zef(3);
        zefVar3.d = 15;
        zefVar3.H = z78Var2;
        zefVar3.m = M05;
        zefVar3.r = true;
        arrayList.add(zefVar3);
        ufd ufdVar2 = getMessagesController().w5;
        ArrayList<wcd> arrayList3 = ufdVar2 == null ? new ArrayList<>() : ufdVar2.external_exceptions;
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            wcd wcdVar3 = arrayList3.get(i4);
            i4++;
            wcd wcdVar4 = wcdVar3;
            String str3 = wcdVar4.domain;
            String str4 = wcdVar4.title;
            long j4 = wcdVar4.favicon;
            int i5 = h6g.b;
            zef M2 = zef.M(h6g.class);
            M2.m = str3;
            M2.o = str4;
            M2.C = j4;
            arrayList.add(M2);
        }
        arrayList.add(zef.E(md6.M0(2131752790, null)));
        if (!arrayList3.isEmpty()) {
            arrayList.size();
            zef e2 = zef.e(5, md6.M0(2131752791, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(zef.E(null));
        }
        arrayList.size();
        arrayList.add(zef.d(6, R.drawable.msg_search, md6.M0(2131745328, null), sv9.a().a));
        arrayList.add(zef.E(md6.M0(2131752785, null)));
        boolean z = i21.a;
    }

    @Override // lgf
    public final CharSequence g0() {
        return md6.M0(2131752784, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // lgf
    public final void h0(zef zefVar, View view) {
        int i = zefVar.d;
        byte b = 12;
        if (i == 12) {
            yda.K();
            ((ase) view).setChecked(yda.q0);
            return;
        }
        final byte b2 = 1;
        if (i == 13) {
            yda.r0 = !yda.r0;
            SharedPreferences.Editor edit = rd7.g1().edit();
            edit.putBoolean("onlyLocalInstantView", yda.r0);
            edit.apply();
            ((ase) view).setChecked(yda.r0);
            return;
        }
        if (i == 17) {
            boolean z = !getMessagesController().W2();
            rd7 messagesController = getMessagesController();
            ufd ufdVar = messagesController.w5;
            if (ufdVar != null) {
                messagesController.O5(ufdVar.open_external_browser, z);
            }
            ((ase) view).setChecked(z);
            this.a.j3.O(true);
            return;
        }
        final byte b3 = 0;
        if (i == 1) {
            rd7 messagesController2 = getMessagesController();
            ufd ufdVar2 = messagesController2.w5;
            if (ufdVar2 != null) {
                messagesController2.O5(!ufdVar2.open_external_browser, ufdVar2.display_close_button);
            }
            boolean U2 = getMessagesController().U2();
            ase aseVar = (ase) view;
            aseVar.setChecked(U2);
            aseVar.b(eve.v0(null, U2 ? eve.Z5 : eve.Y5, false), U2);
            this.a.j3.O(true);
            return;
        }
        if (i == 10) {
            rd7 messagesController3 = getMessagesController();
            ufd ufdVar3 = messagesController3.w5;
            if (ufdVar3 != null) {
                messagesController3.O5(ufdVar3.open_external_browser, true);
            }
            this.a.j3.O(true);
            return;
        }
        if (i == 11) {
            rd7 messagesController4 = getMessagesController();
            ufd ufdVar4 = messagesController4.w5;
            if (ufdVar4 != null) {
                messagesController4.O5(ufdVar4.open_external_browser, false);
            }
            this.a.j3.O(true);
            return;
        }
        final byte b4 = 2;
        if (i == 2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = md6.M0(2131752807, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.a0(null, null, 2131752806, this.h != 0 ? b50.k(new StringBuilder(" ("), pm.j0(this.h, false, false), ")") : "");
            alertDialog$Builder.j(md6.M0(2131752024, null), new te(this) { // from class: g6g
                public final /* synthetic */ j6g b;

                {
                    this.b = this;
                }

                @Override // te
                public final void r(bf bfVar2, int i2) {
                    byte b5 = b3;
                    j6g j6gVar = this.b;
                    switch (b5) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(j6gVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    j6g.j0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                xc4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    j6g.j0(file2, null);
                                }
                            } catch (Exception e2) {
                                xc4.g(e2, true);
                            }
                            j84 c = j84.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            j6gVar.l0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    j6g.j0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                xc4.g(e3, true);
                            }
                            j6gVar.l0();
                            break;
                        case 2:
                            try {
                                j4h.c.clear();
                                j4h.d.clear();
                                File file4 = new File(sc4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                xc4.g(e4, true);
                            }
                            j6gVar.r = 0L;
                            j6gVar.a.j3.O(true);
                            break;
                        default:
                            rd7 messagesController5 = j6gVar.getMessagesController();
                            ufd ufdVar5 = messagesController5.w5;
                            if (ufdVar5 != null) {
                                ufdVar5.open_external_browser = true;
                                ufdVar5.display_close_button = true;
                                ufdVar5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.j5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new jwd((byte) 0), new mc((byte) 0), new y87(messagesController5, (byte) 4));
                            j6gVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
            return;
        }
        final byte b5 = 3;
        if (i == 3) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M02 = md6.M0(2131752805, null);
            bf bfVar2 = alertDialog$Builder2.a;
            bfVar2.V = M02;
            bfVar2.X = md6.a0(null, null, 2131752804, this.n != 0 ? b50.k(new StringBuilder(" ("), pm.j0(this.n, false, false), ")") : "");
            alertDialog$Builder2.j(md6.M0(2131752024, null), new te(this) { // from class: g6g
                public final /* synthetic */ j6g b;

                {
                    this.b = this;
                }

                @Override // te
                public final void r(bf bfVar22, int i2) {
                    byte b52 = b2;
                    j6g j6gVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(j6gVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    j6g.j0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                xc4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    j6g.j0(file2, null);
                                }
                            } catch (Exception e2) {
                                xc4.g(e2, true);
                            }
                            j84 c = j84.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            j6gVar.l0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    j6g.j0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                xc4.g(e3, true);
                            }
                            j6gVar.l0();
                            break;
                        case 2:
                            try {
                                j4h.c.clear();
                                j4h.d.clear();
                                File file4 = new File(sc4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                xc4.g(e4, true);
                            }
                            j6gVar.r = 0L;
                            j6gVar.a.j3.O(true);
                            break;
                        default:
                            rd7 messagesController5 = j6gVar.getMessagesController();
                            ufd ufdVar5 = messagesController5.w5;
                            if (ufdVar5 != null) {
                                ufdVar5.open_external_browser = true;
                                ufdVar5.display_close_button = true;
                                ufdVar5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.j5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new jwd((byte) 0), new mc((byte) 0), new y87(messagesController5, (byte) 4));
                            j6gVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder2.g(md6.M0(2131752532, null), null);
            alertDialog$Builder2.c(-1);
            alertDialog$Builder2.o();
            return;
        }
        if (i == 7) {
            ArrayList a = j4h.a(null);
            int size = a.size();
            long j = Long.MAX_VALUE;
            int i2 = 0;
            while (i2 < size) {
                Object obj = a.get(i2);
                i2++;
                j = Math.min(j, ((p11) obj).b);
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M03 = md6.M0(2131752798, null);
            bf bfVar3 = alertDialog$Builder3.a;
            bfVar3.V = M03;
            bfVar3.X = md6.a0(null, null, 2131752797, md6.u(j / 1000, false));
            alertDialog$Builder3.j(md6.M0(2131752024, null), new te(this) { // from class: g6g
                public final /* synthetic */ j6g b;

                {
                    this.b = this;
                }

                @Override // te
                public final void r(bf bfVar22, int i22) {
                    byte b52 = b4;
                    j6g j6gVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(j6gVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    j6g.j0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                xc4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    j6g.j0(file2, null);
                                }
                            } catch (Exception e2) {
                                xc4.g(e2, true);
                            }
                            j84 c = j84.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            j6gVar.l0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    j6g.j0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                xc4.g(e3, true);
                            }
                            j6gVar.l0();
                            break;
                        case 2:
                            try {
                                j4h.c.clear();
                                j4h.d.clear();
                                File file4 = new File(sc4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                xc4.g(e4, true);
                            }
                            j6gVar.r = 0L;
                            j6gVar.a.j3.O(true);
                            break;
                        default:
                            rd7 messagesController5 = j6gVar.getMessagesController();
                            ufd ufdVar5 = messagesController5.w5;
                            if (ufdVar5 != null) {
                                ufdVar5.open_external_browser = true;
                                ufdVar5.display_close_button = true;
                                ufdVar5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.j5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new jwd((byte) 0), new mc((byte) 0), new y87(messagesController5, (byte) 4));
                            j6gVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder3.g(md6.M0(2131752532, null), null);
            alertDialog$Builder3.c(-1);
            alertDialog$Builder3.o();
            return;
        }
        if (i == 9) {
            bi5[] bi5VarArr = {null};
            e bi5Var = new bi5(null, new x1g(this, bi5VarArr, (byte) 4));
            bi5VarArr[0] = bi5Var;
            presentFragment(bi5Var);
            return;
        }
        if (i == 5) {
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M04 = md6.M0(2131742184, null);
            bf bfVar4 = alertDialog$Builder4.a;
            bfVar4.V = M04;
            bfVar4.X = md6.M0(2131742185, null);
            alertDialog$Builder4.j(md6.M0(2131751521, null), new te(this) { // from class: g6g
                public final /* synthetic */ j6g b;

                {
                    this.b = this;
                }

                @Override // te
                public final void r(bf bfVar22, int i22) {
                    byte b52 = b5;
                    j6g j6gVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(j6gVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    j6g.j0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                xc4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    j6g.j0(file2, null);
                                }
                            } catch (Exception e2) {
                                xc4.g(e2, true);
                            }
                            j84 c = j84.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            j6gVar.l0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    j6g.j0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                xc4.g(e3, true);
                            }
                            j6gVar.l0();
                            break;
                        case 2:
                            try {
                                j4h.c.clear();
                                j4h.d.clear();
                                File file4 = new File(sc4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                xc4.g(e4, true);
                            }
                            j6gVar.r = 0L;
                            j6gVar.a.j3.O(true);
                            break;
                        default:
                            rd7 messagesController5 = j6gVar.getMessagesController();
                            ufd ufdVar5 = messagesController5.w5;
                            if (ufdVar5 != null) {
                                ufdVar5.open_external_browser = true;
                                ufdVar5.display_close_button = true;
                                ufdVar5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.j5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new jwd((byte) 0), new mc((byte) 0), new y87(messagesController5, (byte) 4));
                            j6gVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder4.g(md6.M0(2131752532, null), null);
            alertDialog$Builder4.c(-1);
            alertDialog$Builder4.o();
            return;
        }
        if (zefVar.J(h6g.class)) {
            i6g i6gVar = (i6g) view;
            String str = i6gVar.e;
            uv5 I = uv5.I((ViewGroup) this.fragmentView, null, i6gVar);
            I.s = (short) 40;
            I.b(R.drawable.menu_delete_old, md6.M0(2131745852, null), new i2g(this, str, (byte) 8), false);
            I.c0();
            return;
        }
        int i3 = zefVar.d;
        if (i3 == 6) {
            if (getParentActivity() != null) {
                AtomicReference atomicReference = new AtomicReference();
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ArrayList b6 = sv9.b();
                int size2 = b6.size();
                CharSequence[] charSequenceArr = new CharSequence[size2];
                int i4 = 0;
                while (i4 < size2) {
                    charSequenceArr[i4] = ((sv9) b6.get(i4)).a;
                    u39 u39Var = new u39(getParentActivity(), null);
                    u39Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                    u39Var.a(eve.v0(null, eve.a7, false), eve.v0(null, eve.y5, false));
                    u39Var.b(charSequenceArr[i4], i4 == yda.k0);
                    int i5 = eve.c6;
                    km9 d0 = eve.d0(eve.v0(null, i5, false), 2, -1);
                    bwe M = fwe.M(i5);
                    u39Var.setBackground(d0);
                    fwe.j(u39Var, d0, null, M, null);
                    linearLayout.addView(u39Var);
                    u39Var.setOnClickListener(new ag(i4, view, atomicReference));
                    i4++;
                }
                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                String M05 = md6.M0(2131745328, null);
                bf bfVar5 = alertDialog$Builder5.a;
                bfVar5.V = M05;
                alertDialog$Builder5.n(linearLayout);
                alertDialog$Builder5.g(md6.M0(2131752532, null), null);
                atomicReference.set(bfVar5);
                showDialog(bfVar5);
                return;
            }
            return;
        }
        if (i3 == 15 || i3 == 16) {
            boolean U22 = getMessagesController().U2();
            if (getMessagesController().T2(U22)) {
                sk.r0(this, md6.M0(2131742182, null), md6.M0(2131742183, null), null);
                return;
            }
            Activity parentActivity = getParentActivity();
            ave resourceProvider = getResourceProvider();
            va vaVar = new va(this, U22, b);
            Pattern pattern = sk.a;
            Activity X = pm.X(parentActivity);
            View currentFocus = X != null ? X.getCurrentFocus() : null;
            bf[] bfVarArr = new bf[1];
            AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
            String M06 = md6.M0(U22 ? 2131752811 : 2131752810, null);
            bf bfVar6 = alertDialog$Builder6.a;
            bfVar6.V = M06;
            bfVar6.X = md6.M0(U22 ? 2131752813 : 2131752812, null);
            rk rkVar = new rk(parentActivity);
            rkVar.setTextSize(1, 16.0f);
            int i6 = eve.d5;
            fwe.X(rkVar, i6, resourceProvider);
            fwe.D(rkVar, eve.Gi, resourceProvider);
            rkVar.setHint(md6.M0(2131752814, null));
            rkVar.setInputType(17);
            rkVar.setImeOptions(6);
            rkVar.setSingleLine(true);
            rkVar.setFocusable(true);
            rkVar.setPadding(pm.M(16.0f), pm.M(13.0f), pm.M(16.0f), pm.M(13.0f));
            rkVar.setCursorWidth(1.5f);
            rkVar.B(eve.k6, resourceProvider);
            ShapeDrawable Z = eve.Z(pm.M(22.0f), eve.q1(0.06f, eve.u0(i6, resourceProvider)));
            bwe K = fwe.K(0.06f, i6);
            rkVar.setBackground(Z);
            fwe.j(rkVar, Z, K, null, resourceProvider);
            v97 v97Var = new v97(rkVar, vaVar, bfVarArr, currentFocus, (byte) 7);
            rkVar.setOnEditorActionListener(new u6(v97Var, b4));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.addView(rkVar, f2i.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
            alertDialog$Builder6.b();
            alertDialog$Builder6.n(linearLayout2);
            bfVar6.a = Math.min(pm.M(320.0f), (pm.q.x * 85) / 100);
            alertDialog$Builder6.j(md6.M0(2131751277, null), new l0(v97Var, (byte) 19));
            alertDialog$Builder6.g(md6.M0(2131752532, null), new wh((byte) 18));
            bfVarArr[0] = bfVar6;
            bfVar6.n0 = false;
            bfVar6.setOnDismissListener(new n1(rkVar, (byte) 4));
            bfVarArr[0].setOnShowListener(new zg(rkVar, (byte) 1));
            bfVarArr[0].show();
        }
    }

    @Override // lgf
    public final boolean i0(zef zefVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0() {
        jgf jgfVar;
        if (j4h.a(new owf(this, (byte) 3)) != null) {
            this.r = r0.size();
            za zaVar = this.a;
            if (zaVar != null && (jgfVar = zaVar.j3) != null && zaVar.K) {
                jgfVar.O(true);
            }
        }
        Utilities.e.b(new e5g(this, (byte) 2));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        l0();
        getNotificationCenter().b(this, jq7.a6);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, jq7.a6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            z78 z78Var = this.e;
            if (z78Var != null) {
                int themedColor = getThemedColor(eve.H6);
                int themedColor2 = getThemedColor(eve.e7);
                if (themedColor == this.s && themedColor2 == this.w) {
                    return;
                }
                this.s = themedColor;
                this.w = themedColor2;
                Drawable drawable = z78Var.a;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = z78Var.b;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                }
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.n1();
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
