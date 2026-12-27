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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a3f extends mce implements m28 {
    public uk8 e;
    public final uu f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public a3f(uu uuVar) {
        this.f = uuVar;
    }

    public static boolean l0(File file, Boolean bool) {
        boolean z;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                z = true;
                for (File file2 : listFiles) {
                    if ((bool == null || bool.booleanValue() == file2.getName().startsWith("Cookies")) && !l0(file2, bool)) {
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

    public static long m0(File file, Boolean bool) {
        long j = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    j += m0(file2, bool);
                }
                return j;
            }
        } else if (bool == null || bool.booleanValue() == file.getName().startsWith("Cookies")) {
            return file.length();
        }
        return 0L;
    }

    @Override // mce, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(R.drawable.poll_add_circle).mutate();
        Drawable e = w50.e(context, R.drawable.poll_add_plus);
        int themedColor = getThemedColor(fqd.H6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(fqd.e7), mode));
        uk8 uk8Var = new uk8(mutate, e, (byte) 4);
        uk8Var.y = an.M(2.0f);
        this.e = uk8Var;
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i != q28.a6 || (zaVar = this.a) == null) {
            return;
        }
        zaVar.j3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // mce
    public final void h0(ArrayList arrayList, kce kceVar) {
        boolean W2 = getMessagesController().W2();
        arrayList.size();
        String M0 = oo6.M0(2131752800, null);
        zae zaeVar = new zae(9);
        zaeVar.d = 1;
        zaeVar.m = M0;
        zaeVar.N(W2);
        arrayList.add(zaeVar);
        arrayList.add(zae.E(oo6.M0(2131752799, null)));
        int i = 0;
        if (!W2) {
            getMessagesController().Y2();
            zae i2 = zae.i(17, oo6.M0(2131742280, null));
            i2.N(getMessagesController().Y2());
            arrayList.add(i2);
            arrayList.add(zae.E(oo6.M0(2131742279, null)));
            arrayList.add(zae.v(oo6.M0(2131752808, null)));
            arrayList.size();
            uk8 uk8Var = this.e;
            String M02 = oo6.M0(2131752792, null);
            zae zaeVar2 = new zae(3);
            zaeVar2.d = 16;
            zaeVar2.H = uk8Var;
            zaeVar2.m = M02;
            zaeVar2.r = true;
            arrayList.add(zaeVar2);
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = getMessagesController().w5;
            ArrayList<TL_account.WebDomainException> arrayList2 = tL_webBrowserSettings == null ? new ArrayList<>() : tL_webBrowserSettings.inapp_exceptions;
            int size = arrayList2.size();
            while (i < size) {
                TL_account.WebDomainException webDomainException = arrayList2.get(i);
                i++;
                TL_account.WebDomainException webDomainException2 = webDomainException;
                String str = webDomainException2.domain;
                String str2 = webDomainException2.title;
                long j = webDomainException2.favicon;
                int i3 = y2f.b;
                zae M = zae.M(y2f.class);
                M.m = str;
                M.o = str2;
                M.C = j;
                arrayList.add(M);
            }
            arrayList.add(zae.E(oo6.M0(2131752809, null)));
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.size();
            zae e = zae.e(5, oo6.M0(2131752791, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(zae.E(null));
            return;
        }
        arrayList.size();
        String M03 = oo6.M0(2131752805, null);
        long j2 = this.n;
        arrayList.add(zae.d(3, R.drawable.menu_clear_cookies, M03, j2 > 0 ? an.j0(j2, false, false) : ""));
        arrayList.size();
        String M04 = oo6.M0(2131752807, null);
        long j3 = this.h;
        arrayList.add(zae.d(2, R.drawable.menu_clear_cache, M04, j3 > 0 ? an.j0(j3, false, false) : ""));
        arrayList.add(zae.E(oo6.M0(2131752803, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(zae.c(9, R.drawable.menu_clear_recent, oo6.M0(2131752793, null)));
            arrayList.size();
            arrayList.add(zae.d(7, R.drawable.menu_clear_cache, oo6.M0(2131752798, null), oo6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(zae.E(null));
        }
        arrayList.add(zae.v(oo6.M0(2131752789, null)));
        arrayList.size();
        uk8 uk8Var2 = this.e;
        String M05 = oo6.M0(2131752792, null);
        zae zaeVar3 = new zae(3);
        zaeVar3.d = 15;
        zaeVar3.H = uk8Var2;
        zaeVar3.m = M05;
        zaeVar3.r = true;
        arrayList.add(zaeVar3);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = getMessagesController().w5;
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
            int i5 = y2f.b;
            zae M2 = zae.M(y2f.class);
            M2.m = str3;
            M2.o = str4;
            M2.C = j4;
            arrayList.add(M2);
        }
        arrayList.add(zae.E(oo6.M0(2131752790, null)));
        if (!arrayList3.isEmpty()) {
            arrayList.size();
            zae e2 = zae.e(5, oo6.M0(2131752791, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(zae.E(null));
        }
        arrayList.size();
        arrayList.add(zae.d(6, R.drawable.msg_search, oo6.M0(2131745361, null), ada.a().a));
        arrayList.add(zae.E(oo6.M0(2131752785, null)));
        boolean z = z31.a;
    }

    @Override // mce
    public final CharSequence i0() {
        return oo6.M0(2131752784, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // mce
    public final void j0(zae zaeVar, View view) {
        int i = zaeVar.d;
        byte b = 12;
        if (i == 12) {
            pwa.K();
            ((cnd) view).setChecked(pwa.q0);
            return;
        }
        final byte b2 = 1;
        if (i == 13) {
            pwa.r0 = !pwa.r0;
            SharedPreferences.Editor edit = wp7.g1().edit();
            edit.putBoolean("onlyLocalInstantView", pwa.r0);
            edit.apply();
            ((cnd) view).setChecked(pwa.r0);
            return;
        }
        if (i == 17) {
            boolean z = !getMessagesController().Y2();
            wp7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.w5;
            if (tL_webBrowserSettings != null) {
                messagesController.Q5(tL_webBrowserSettings.open_external_browser, z);
            }
            ((cnd) view).setChecked(z);
            this.a.j3.O(true);
            return;
        }
        final byte b3 = 0;
        if (i == 1) {
            wp7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.w5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.Q5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean W2 = getMessagesController().W2();
            cnd cndVar = (cnd) view;
            cndVar.setChecked(W2);
            cndVar.b(fqd.v0(null, W2 ? fqd.Z5 : fqd.Y5, false), W2);
            this.a.j3.O(true);
            return;
        }
        if (i == 10) {
            wp7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.w5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.Q5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.j3.O(true);
            return;
        }
        if (i == 11) {
            wp7 messagesController4 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings4 = messagesController4.w5;
            if (tL_webBrowserSettings4 != null) {
                messagesController4.Q5(tL_webBrowserSettings4.open_external_browser, false);
            }
            this.a.j3.O(true);
            return;
        }
        final byte b4 = 2;
        if (i == 2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = oo6.M0(2131752807, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.a0(null, null, 2131752806, this.h != 0 ? w50.k(new StringBuilder(" ("), an.j0(this.h, false, false), ")") : "");
            alertDialog$Builder.j(oo6.M0(2131752024, null), new ve(this) { // from class: x2f
                public final /* synthetic */ a3f b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i2) {
                    byte b5 = b3;
                    a3f a3fVar = this.b;
                    switch (b5) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(a3fVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    a3f.l0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                lk4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    a3f.l0(file2, null);
                                }
                            } catch (Exception e2) {
                                lk4.g(e2, true);
                            }
                            qf4 c = qf4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            a3fVar.n0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    a3f.l0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                lk4.g(e3, true);
                            }
                            a3fVar.n0();
                            break;
                        case 2:
                            try {
                                p0g.c.clear();
                                p0g.d.clear();
                                File file4 = new File(gk4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                lk4.g(e4, true);
                            }
                            a3fVar.r = 0L;
                            a3fVar.a.j3.O(true);
                            break;
                        default:
                            wp7 messagesController5 = a3fVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.w5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.l5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new pqc(), new oc((byte) 0), new zk7(messagesController5, (byte) 4));
                            a3fVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
            return;
        }
        final byte b5 = 3;
        if (i == 3) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M02 = oo6.M0(2131752805, null);
            df dfVar2 = alertDialog$Builder2.a;
            dfVar2.V = M02;
            dfVar2.X = oo6.a0(null, null, 2131752804, this.n != 0 ? w50.k(new StringBuilder(" ("), an.j0(this.n, false, false), ")") : "");
            alertDialog$Builder2.j(oo6.M0(2131752024, null), new ve(this) { // from class: x2f
                public final /* synthetic */ a3f b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar22, int i2) {
                    byte b52 = b2;
                    a3f a3fVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(a3fVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    a3f.l0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                lk4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    a3f.l0(file2, null);
                                }
                            } catch (Exception e2) {
                                lk4.g(e2, true);
                            }
                            qf4 c = qf4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            a3fVar.n0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    a3f.l0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                lk4.g(e3, true);
                            }
                            a3fVar.n0();
                            break;
                        case 2:
                            try {
                                p0g.c.clear();
                                p0g.d.clear();
                                File file4 = new File(gk4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                lk4.g(e4, true);
                            }
                            a3fVar.r = 0L;
                            a3fVar.a.j3.O(true);
                            break;
                        default:
                            wp7 messagesController5 = a3fVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.w5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.l5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new pqc(), new oc((byte) 0), new zk7(messagesController5, (byte) 4));
                            a3fVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
            alertDialog$Builder2.c(-1);
            alertDialog$Builder2.o();
            return;
        }
        if (i == 7) {
            ArrayList a = p0g.a(null);
            int size = a.size();
            long j = Long.MAX_VALUE;
            int i2 = 0;
            while (i2 < size) {
                Object obj = a.get(i2);
                i2++;
                j = Math.min(j, ((g31) obj).b);
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M03 = oo6.M0(2131752798, null);
            df dfVar3 = alertDialog$Builder3.a;
            dfVar3.V = M03;
            dfVar3.X = oo6.a0(null, null, 2131752797, oo6.u(j / 1000, false));
            alertDialog$Builder3.j(oo6.M0(2131752024, null), new ve(this) { // from class: x2f
                public final /* synthetic */ a3f b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar22, int i22) {
                    byte b52 = b4;
                    a3f a3fVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(a3fVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    a3f.l0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                lk4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    a3f.l0(file2, null);
                                }
                            } catch (Exception e2) {
                                lk4.g(e2, true);
                            }
                            qf4 c = qf4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            a3fVar.n0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    a3f.l0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                lk4.g(e3, true);
                            }
                            a3fVar.n0();
                            break;
                        case 2:
                            try {
                                p0g.c.clear();
                                p0g.d.clear();
                                File file4 = new File(gk4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                lk4.g(e4, true);
                            }
                            a3fVar.r = 0L;
                            a3fVar.a.j3.O(true);
                            break;
                        default:
                            wp7 messagesController5 = a3fVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.w5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.l5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new pqc(), new oc((byte) 0), new zk7(messagesController5, (byte) 4));
                            a3fVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder3.g(oo6.M0(2131752532, null), null);
            alertDialog$Builder3.c(-1);
            alertDialog$Builder3.o();
            return;
        }
        if (i == 9) {
            os5[] os5VarArr = {null};
            e os5Var = new os5(null, new jye(this, os5VarArr, (byte) 4));
            os5VarArr[0] = os5Var;
            presentFragment(os5Var);
            return;
        }
        if (i == 5) {
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M04 = oo6.M0(2131742283, null);
            df dfVar4 = alertDialog$Builder4.a;
            dfVar4.V = M04;
            dfVar4.X = oo6.M0(2131742284, null);
            alertDialog$Builder4.j(oo6.M0(2131751521, null), new ve(this) { // from class: x2f
                public final /* synthetic */ a3f b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar22, int i22) {
                    byte b52 = b5;
                    a3f a3fVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(a3fVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    a3f.l0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                lk4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    a3f.l0(file2, null);
                                }
                            } catch (Exception e2) {
                                lk4.g(e2, true);
                            }
                            qf4 c = qf4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            a3fVar.n0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    a3f.l0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                lk4.g(e3, true);
                            }
                            a3fVar.n0();
                            break;
                        case 2:
                            try {
                                p0g.c.clear();
                                p0g.d.clear();
                                File file4 = new File(gk4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                lk4.g(e4, true);
                            }
                            a3fVar.r = 0L;
                            a3fVar.a.j3.O(true);
                            break;
                        default:
                            wp7 messagesController5 = a3fVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.w5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.l5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new pqc(), new oc((byte) 0), new zk7(messagesController5, (byte) 4));
                            a3fVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder4.g(oo6.M0(2131752532, null), null);
            alertDialog$Builder4.c(-1);
            alertDialog$Builder4.o();
            return;
        }
        if (zaeVar.J(y2f.class)) {
            z2f z2fVar = (z2f) view;
            String str = z2fVar.e;
            w66 I = w66.I((ViewGroup) this.fragmentView, null, z2fVar);
            I.s = (short) 40;
            I.b(R.drawable.menu_delete_old, oo6.M0(2131745885, null), new pse(this, str, (byte) 29), false);
            I.c0();
            return;
        }
        int i3 = zaeVar.d;
        if (i3 == 6) {
            if (getParentActivity() != null) {
                AtomicReference atomicReference = new AtomicReference();
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ArrayList b6 = ada.b();
                int size2 = b6.size();
                CharSequence[] charSequenceArr = new CharSequence[size2];
                int i4 = 0;
                while (i4 < size2) {
                    charSequenceArr[i4] = ((ada) b6.get(i4)).a;
                    yi9 yi9Var = new yi9(getParentActivity(), null);
                    yi9Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                    yi9Var.a(fqd.v0(null, fqd.a7, false), fqd.v0(null, fqd.y5, false));
                    yi9Var.b(charSequenceArr[i4], i4 == pwa.k0);
                    int i5 = fqd.c6;
                    f3a d0 = fqd.d0(fqd.v0(null, i5, false), 2, -1);
                    drd M = hrd.M(i5);
                    yi9Var.setBackground(d0);
                    hrd.j(yi9Var, d0, null, M, null);
                    linearLayout.addView(yi9Var);
                    yi9Var.setOnClickListener(new vf(i4, view, atomicReference));
                    i4++;
                }
                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                String M05 = oo6.M0(2131745361, null);
                df dfVar5 = alertDialog$Builder5.a;
                dfVar5.V = M05;
                alertDialog$Builder5.n(linearLayout);
                alertDialog$Builder5.g(oo6.M0(2131752532, null), null);
                atomicReference.set(dfVar5);
                showDialog(dfVar5);
                return;
            }
            return;
        }
        if (i3 == 15 || i3 == 16) {
            boolean W22 = getMessagesController().W2();
            if (getMessagesController().V2(W22)) {
                dl.r0(this, oo6.M0(2131742281, null), oo6.M0(2131742282, null), null);
                return;
            }
            Activity parentActivity = getParentActivity();
            bqd resourceProvider = getResourceProvider();
            va vaVar = new va(b, this, W22);
            Pattern pattern = dl.a;
            Activity X = an.X(parentActivity);
            View currentFocus = X != null ? X.getCurrentFocus() : null;
            df[] dfVarArr = new df[1];
            AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
            String M06 = oo6.M0(W22 ? 2131752811 : 2131752810, null);
            df dfVar6 = alertDialog$Builder6.a;
            dfVar6.V = M06;
            dfVar6.X = oo6.M0(W22 ? 2131752813 : 2131752812, null);
            cl clVar = new cl(parentActivity);
            clVar.setTextSize(1, 16.0f);
            int i6 = fqd.d5;
            hrd.X(clVar, i6, resourceProvider);
            hrd.D(clVar, fqd.Gi, resourceProvider);
            clVar.setHint(oo6.M0(2131752814, null));
            clVar.setInputType(17);
            clVar.setImeOptions(6);
            clVar.setSingleLine(true);
            clVar.setFocusable(true);
            clVar.setPadding(an.M(16.0f), an.M(13.0f), an.M(16.0f), an.M(13.0f));
            clVar.setCursorWidth(1.5f);
            clVar.B(fqd.k6, resourceProvider);
            ShapeDrawable Z = fqd.Z(an.M(22.0f), fqd.q1(0.06f, fqd.u0(i6, resourceProvider)));
            drd K = hrd.K(0.06f, i6);
            clVar.setBackground(Z);
            hrd.j(clVar, Z, K, null, resourceProvider);
            ol7 ol7Var = new ol7(clVar, vaVar, dfVarArr, currentFocus, (byte) 7);
            clVar.setOnEditorActionListener(new t6(ol7Var, b4));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.addView(clVar, hyg.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
            alertDialog$Builder6.b();
            alertDialog$Builder6.n(linearLayout2);
            dfVar6.a = Math.min(an.M(320.0f), (an.q.x * 85) / 100);
            alertDialog$Builder6.j(oo6.M0(2131751277, null), new l0(ol7Var, (byte) 19));
            alertDialog$Builder6.g(oo6.M0(2131752532, null), new vh((byte) 18));
            dfVarArr[0] = dfVar6;
            dfVar6.n0 = false;
            dfVar6.setOnDismissListener(new n1(clVar, (byte) 4));
            dfVarArr[0].setOnShowListener(new yg(clVar, (byte) 1));
            dfVarArr[0].show();
        }
    }

    @Override // mce
    public final boolean k0(zae zaeVar, View view) {
        return false;
    }

    public final void n0() {
        kce kceVar;
        if (p0g.a(new sse(this, (byte) 3)) != null) {
            this.r = r0.size();
            za zaVar = this.a;
            if (zaVar != null && (kceVar = zaVar.j3) != null && zaVar.K) {
                kceVar.O(true);
            }
        }
        Utilities.e.b(new xpe(this, (byte) 25));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        n0();
        getNotificationCenter().b(this, q28.a6);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, q28.a6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            uk8 uk8Var = this.e;
            if (uk8Var != null) {
                int themedColor = getThemedColor(fqd.H6);
                int themedColor2 = getThemedColor(fqd.e7);
                if (themedColor == this.s && themedColor2 == this.w) {
                    return;
                }
                this.s = themedColor;
                this.w = themedColor2;
                Drawable drawable = uk8Var.a;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = uk8Var.b;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                }
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.n1();
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
