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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class q4f extends yde implements a38 {
    public ul8 e;
    public final uu f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public q4f(uu uuVar) {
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

    @Override // yde, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(R.drawable.poll_add_circle).mutate();
        Drawable e = w50.e(context, R.drawable.poll_add_plus);
        int themedColor = getThemedColor(ord.H6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(ord.e7), mode));
        ul8 ul8Var = new ul8(mutate, e, (byte) 4);
        ul8Var.y = an.M(2.0f);
        this.e = ul8Var;
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i != e38.a6 || (zaVar = this.a) == null) {
            return;
        }
        zaVar.j3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // yde
    public final void h0(ArrayList arrayList, wde wdeVar) {
        boolean W2 = getMessagesController().W2();
        arrayList.size();
        String M0 = qo6.M0(2131752800, null);
        lce lceVar = new lce(9);
        lceVar.d = 1;
        lceVar.m = M0;
        lceVar.N(W2);
        arrayList.add(lceVar);
        arrayList.add(lce.E(qo6.M0(2131752799, null)));
        int i = 0;
        if (!W2) {
            getMessagesController().Y2();
            lce i2 = lce.i(17, qo6.M0(2131742280, null));
            i2.N(getMessagesController().Y2());
            arrayList.add(i2);
            arrayList.add(lce.E(qo6.M0(2131742279, null)));
            arrayList.add(lce.v(qo6.M0(2131752808, null)));
            arrayList.size();
            ul8 ul8Var = this.e;
            String M02 = qo6.M0(2131752792, null);
            lce lceVar2 = new lce(3);
            lceVar2.d = 16;
            lceVar2.H = ul8Var;
            lceVar2.m = M02;
            lceVar2.r = true;
            arrayList.add(lceVar2);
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
                int i3 = o4f.b;
                lce M = lce.M(o4f.class);
                M.m = str;
                M.o = str2;
                M.C = j;
                arrayList.add(M);
            }
            arrayList.add(lce.E(qo6.M0(2131752809, null)));
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.size();
            lce e = lce.e(5, qo6.M0(2131752791, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(lce.E(null));
            return;
        }
        arrayList.size();
        String M03 = qo6.M0(2131752805, null);
        long j2 = this.n;
        arrayList.add(lce.d(3, R.drawable.menu_clear_cookies, M03, j2 > 0 ? an.j0(j2, false, false) : ""));
        arrayList.size();
        String M04 = qo6.M0(2131752807, null);
        long j3 = this.h;
        arrayList.add(lce.d(2, R.drawable.menu_clear_cache, M04, j3 > 0 ? an.j0(j3, false, false) : ""));
        arrayList.add(lce.E(qo6.M0(2131752803, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(lce.c(9, R.drawable.menu_clear_recent, qo6.M0(2131752793, null)));
            arrayList.size();
            arrayList.add(lce.d(7, R.drawable.menu_clear_cache, qo6.M0(2131752798, null), qo6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(lce.E(null));
        }
        arrayList.add(lce.v(qo6.M0(2131752789, null)));
        arrayList.size();
        ul8 ul8Var2 = this.e;
        String M05 = qo6.M0(2131752792, null);
        lce lceVar3 = new lce(3);
        lceVar3.d = 15;
        lceVar3.H = ul8Var2;
        lceVar3.m = M05;
        lceVar3.r = true;
        arrayList.add(lceVar3);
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
            int i5 = o4f.b;
            lce M2 = lce.M(o4f.class);
            M2.m = str3;
            M2.o = str4;
            M2.C = j4;
            arrayList.add(M2);
        }
        arrayList.add(lce.E(qo6.M0(2131752790, null)));
        if (!arrayList3.isEmpty()) {
            arrayList.size();
            lce e2 = lce.e(5, qo6.M0(2131752791, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(lce.E(null));
        }
        arrayList.size();
        arrayList.add(lce.d(6, R.drawable.msg_search, qo6.M0(2131745361, null), zda.a().a));
        arrayList.add(lce.E(qo6.M0(2131752785, null)));
        boolean z = a41.a;
    }

    @Override // yde
    public final CharSequence i0() {
        return qo6.M0(2131752784, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // yde
    public final void j0(lce lceVar, View view) {
        int i = lceVar.d;
        byte b = 12;
        if (i == 12) {
            pxa.K();
            ((lod) view).setChecked(pxa.q0);
            return;
        }
        final byte b2 = 1;
        if (i == 13) {
            pxa.r0 = !pxa.r0;
            SharedPreferences.Editor edit = kq7.g1().edit();
            edit.putBoolean("onlyLocalInstantView", pxa.r0);
            edit.apply();
            ((lod) view).setChecked(pxa.r0);
            return;
        }
        if (i == 17) {
            boolean z = !getMessagesController().Y2();
            kq7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.w5;
            if (tL_webBrowserSettings != null) {
                messagesController.Q5(tL_webBrowserSettings.open_external_browser, z);
            }
            ((lod) view).setChecked(z);
            this.a.j3.O(true);
            return;
        }
        final byte b3 = 0;
        if (i == 1) {
            kq7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.w5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.Q5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean W2 = getMessagesController().W2();
            lod lodVar = (lod) view;
            lodVar.setChecked(W2);
            lodVar.b(ord.v0(null, W2 ? ord.Z5 : ord.Y5, false), W2);
            this.a.j3.O(true);
            return;
        }
        if (i == 10) {
            kq7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.w5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.Q5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.j3.O(true);
            return;
        }
        if (i == 11) {
            kq7 messagesController4 = getMessagesController();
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
            String M0 = qo6.M0(2131752807, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.a0(null, null, 2131752806, this.h != 0 ? w50.k(new StringBuilder(" ("), an.j0(this.h, false, false), ")") : "");
            alertDialog$Builder.j(qo6.M0(2131752024, null), new ve(this) { // from class: n4f
                public final /* synthetic */ q4f b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i2) {
                    byte b5 = b3;
                    q4f q4fVar = this.b;
                    switch (b5) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(q4fVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    q4f.l0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                mk4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    q4f.l0(file2, null);
                                }
                            } catch (Exception e2) {
                                mk4.g(e2, true);
                            }
                            rf4 c = rf4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            q4fVar.n0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    q4f.l0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                mk4.g(e3, true);
                            }
                            q4fVar.n0();
                            break;
                        case 2:
                            try {
                                d2g.c.clear();
                                d2g.d.clear();
                                File file4 = new File(hk4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                mk4.g(e4, true);
                            }
                            q4fVar.r = 0L;
                            q4fVar.a.j3.O(true);
                            break;
                        default:
                            kq7 messagesController5 = q4fVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.w5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.l5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new xrc(), new oc((byte) 0), new ol7(messagesController5, (byte) 4));
                            q4fVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
            return;
        }
        final byte b5 = 3;
        if (i == 3) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M02 = qo6.M0(2131752805, null);
            df dfVar2 = alertDialog$Builder2.a;
            dfVar2.V = M02;
            dfVar2.X = qo6.a0(null, null, 2131752804, this.n != 0 ? w50.k(new StringBuilder(" ("), an.j0(this.n, false, false), ")") : "");
            alertDialog$Builder2.j(qo6.M0(2131752024, null), new ve(this) { // from class: n4f
                public final /* synthetic */ q4f b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar22, int i2) {
                    byte b52 = b2;
                    q4f q4fVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(q4fVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    q4f.l0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                mk4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    q4f.l0(file2, null);
                                }
                            } catch (Exception e2) {
                                mk4.g(e2, true);
                            }
                            rf4 c = rf4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            q4fVar.n0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    q4f.l0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                mk4.g(e3, true);
                            }
                            q4fVar.n0();
                            break;
                        case 2:
                            try {
                                d2g.c.clear();
                                d2g.d.clear();
                                File file4 = new File(hk4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                mk4.g(e4, true);
                            }
                            q4fVar.r = 0L;
                            q4fVar.a.j3.O(true);
                            break;
                        default:
                            kq7 messagesController5 = q4fVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.w5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.l5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new xrc(), new oc((byte) 0), new ol7(messagesController5, (byte) 4));
                            q4fVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
            alertDialog$Builder2.c(-1);
            alertDialog$Builder2.o();
            return;
        }
        if (i == 7) {
            ArrayList a = d2g.a(null);
            int size = a.size();
            long j = Long.MAX_VALUE;
            int i2 = 0;
            while (i2 < size) {
                Object obj = a.get(i2);
                i2++;
                j = Math.min(j, ((h31) obj).b);
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M03 = qo6.M0(2131752798, null);
            df dfVar3 = alertDialog$Builder3.a;
            dfVar3.V = M03;
            dfVar3.X = qo6.a0(null, null, 2131752797, qo6.u(j / 1000, false));
            alertDialog$Builder3.j(qo6.M0(2131752024, null), new ve(this) { // from class: n4f
                public final /* synthetic */ q4f b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar22, int i22) {
                    byte b52 = b4;
                    q4f q4fVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(q4fVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    q4f.l0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                mk4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    q4f.l0(file2, null);
                                }
                            } catch (Exception e2) {
                                mk4.g(e2, true);
                            }
                            rf4 c = rf4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            q4fVar.n0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    q4f.l0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                mk4.g(e3, true);
                            }
                            q4fVar.n0();
                            break;
                        case 2:
                            try {
                                d2g.c.clear();
                                d2g.d.clear();
                                File file4 = new File(hk4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                mk4.g(e4, true);
                            }
                            q4fVar.r = 0L;
                            q4fVar.a.j3.O(true);
                            break;
                        default:
                            kq7 messagesController5 = q4fVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.w5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.l5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new xrc(), new oc((byte) 0), new ol7(messagesController5, (byte) 4));
                            q4fVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder3.g(qo6.M0(2131752532, null), null);
            alertDialog$Builder3.c(-1);
            alertDialog$Builder3.o();
            return;
        }
        if (i == 9) {
            qs5[] qs5VarArr = {null};
            e qs5Var = new qs5(null, new xze(this, qs5VarArr, (byte) 4));
            qs5VarArr[0] = qs5Var;
            presentFragment(qs5Var);
            return;
        }
        if (i == 5) {
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M04 = qo6.M0(2131742283, null);
            df dfVar4 = alertDialog$Builder4.a;
            dfVar4.V = M04;
            dfVar4.X = qo6.M0(2131742284, null);
            alertDialog$Builder4.j(qo6.M0(2131751521, null), new ve(this) { // from class: n4f
                public final /* synthetic */ q4f b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar22, int i22) {
                    byte b52 = b5;
                    q4f q4fVar = this.b;
                    switch (b52) {
                        case 0:
                            a.b.deleteDatabase("webview.db");
                            a.b.deleteDatabase("webviewCache.db");
                            WebStorage.getInstance().deleteAllData();
                            try {
                                WebView webView = new WebView(q4fVar.getParentActivity());
                                webView.clearCache(true);
                                webView.clearHistory();
                                webView.destroy();
                            } catch (Exception unused) {
                            }
                            try {
                                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file.exists()) {
                                    q4f.l0(file, Boolean.FALSE);
                                }
                            } catch (Exception e) {
                                mk4.g(e, true);
                            }
                            try {
                                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                if (file2.exists()) {
                                    q4f.l0(file2, null);
                                }
                            } catch (Exception e2) {
                                mk4.g(e2, true);
                            }
                            rf4 c = rf4.c();
                            HashMap hashMap = (HashMap) c.d;
                            if (hashMap == null) {
                                c.b = false;
                                c.a = true;
                                c.d = new HashMap();
                            } else {
                                hashMap.clear();
                            }
                            c.e();
                            q4fVar.n0();
                            break;
                        case 1:
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.removeAllCookies(null);
                            cookieManager.flush();
                            try {
                                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                if (file3.exists()) {
                                    q4f.l0(file3, Boolean.TRUE);
                                }
                            } catch (Exception e3) {
                                mk4.g(e3, true);
                            }
                            q4fVar.n0();
                            break;
                        case 2:
                            try {
                                d2g.c.clear();
                                d2g.d.clear();
                                File file4 = new File(hk4.B(4), "webhistory.dat");
                                if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Exception e4) {
                                mk4.g(e4, true);
                            }
                            q4fVar.r = 0L;
                            q4fVar.a.j3.O(true);
                            break;
                        default:
                            kq7 messagesController5 = q4fVar.getMessagesController();
                            TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.w5;
                            if (tL_webBrowserSettings5 != null) {
                                tL_webBrowserSettings5.open_external_browser = true;
                                tL_webBrowserSettings5.display_close_button = true;
                                tL_webBrowserSettings5.external_exceptions.clear();
                                messagesController5.w5.inapp_exceptions.clear();
                                messagesController5.l5(messagesController5.w5);
                            }
                            messagesController5.getConnectionsManager().sendRequestTyped(new xrc(), new oc((byte) 0), new ol7(messagesController5, (byte) 4));
                            q4fVar.a.j3.O(true);
                            break;
                    }
                }
            });
            alertDialog$Builder4.g(qo6.M0(2131752532, null), null);
            alertDialog$Builder4.c(-1);
            alertDialog$Builder4.o();
            return;
        }
        if (lceVar.J(o4f.class)) {
            p4f p4fVar = (p4f) view;
            String str = p4fVar.e;
            y66 I = y66.I((ViewGroup) this.fragmentView, null, p4fVar);
            I.s = (short) 40;
            I.b(R.drawable.menu_delete_old, qo6.M0(2131745885, null), new f4f(this, str, (byte) 2), false);
            I.c0();
            return;
        }
        int i3 = lceVar.d;
        if (i3 == 6) {
            if (getParentActivity() != null) {
                AtomicReference atomicReference = new AtomicReference();
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ArrayList b6 = zda.b();
                int size2 = b6.size();
                CharSequence[] charSequenceArr = new CharSequence[size2];
                int i4 = 0;
                while (i4 < size2) {
                    charSequenceArr[i4] = ((zda) b6.get(i4)).a;
                    yj9 yj9Var = new yj9(getParentActivity(), null);
                    yj9Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                    yj9Var.a(ord.v0(null, ord.a7, false), ord.v0(null, ord.y5, false));
                    yj9Var.b(charSequenceArr[i4], i4 == pxa.k0);
                    int i5 = ord.c6;
                    e4a d0 = ord.d0(ord.v0(null, i5, false), 2, -1);
                    msd M = qsd.M(i5);
                    yj9Var.setBackground(d0);
                    qsd.j(yj9Var, d0, null, M, null);
                    linearLayout.addView(yj9Var);
                    yj9Var.setOnClickListener(new vf(i4, view, atomicReference));
                    i4++;
                }
                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                String M05 = qo6.M0(2131745361, null);
                df dfVar5 = alertDialog$Builder5.a;
                dfVar5.V = M05;
                alertDialog$Builder5.n(linearLayout);
                alertDialog$Builder5.g(qo6.M0(2131752532, null), null);
                atomicReference.set(dfVar5);
                showDialog(dfVar5);
                return;
            }
            return;
        }
        if (i3 == 15 || i3 == 16) {
            boolean W22 = getMessagesController().W2();
            if (getMessagesController().V2(W22)) {
                dl.r0(this, qo6.M0(2131742281, null), qo6.M0(2131742282, null), null);
                return;
            }
            Activity parentActivity = getParentActivity();
            krd resourceProvider = getResourceProvider();
            va vaVar = new va(b, this, W22);
            Pattern pattern = dl.a;
            Activity X = an.X(parentActivity);
            View currentFocus = X != null ? X.getCurrentFocus() : null;
            df[] dfVarArr = new df[1];
            AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
            String M06 = qo6.M0(W22 ? 2131752811 : 2131752810, null);
            df dfVar6 = alertDialog$Builder6.a;
            dfVar6.V = M06;
            dfVar6.X = qo6.M0(W22 ? 2131752813 : 2131752812, null);
            cl clVar = new cl(parentActivity);
            clVar.setTextSize(1, 16.0f);
            int i6 = ord.d5;
            qsd.X(clVar, i6, resourceProvider);
            qsd.D(clVar, ord.Gi, resourceProvider);
            clVar.setHint(qo6.M0(2131752814, null));
            clVar.setInputType(17);
            clVar.setImeOptions(6);
            clVar.setSingleLine(true);
            clVar.setFocusable(true);
            clVar.setPadding(an.M(16.0f), an.M(13.0f), an.M(16.0f), an.M(13.0f));
            clVar.setCursorWidth(1.5f);
            clVar.B(ord.k6, resourceProvider);
            ShapeDrawable Z = ord.Z(an.M(22.0f), ord.q1(0.06f, ord.u0(i6, resourceProvider)));
            msd K = qsd.K(0.06f, i6);
            clVar.setBackground(Z);
            qsd.j(clVar, Z, K, null, resourceProvider);
            dm7 dm7Var = new dm7(clVar, vaVar, dfVarArr, currentFocus, (byte) 7);
            clVar.setOnEditorActionListener(new t6(dm7Var, b4));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.addView(clVar, tzg.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
            alertDialog$Builder6.b();
            alertDialog$Builder6.n(linearLayout2);
            dfVar6.a = Math.min(an.M(320.0f), (an.q.x * 85) / 100);
            alertDialog$Builder6.j(qo6.M0(2131751277, null), new l0(dm7Var, (byte) 19));
            alertDialog$Builder6.g(qo6.M0(2131752532, null), new vh((byte) 18));
            dfVarArr[0] = dfVar6;
            dfVar6.n0 = false;
            dfVar6.setOnDismissListener(new n1(clVar, (byte) 4));
            dfVarArr[0].setOnShowListener(new yg(clVar, (byte) 1));
            dfVarArr[0].show();
        }
    }

    @Override // yde
    public final boolean k0(lce lceVar, View view) {
        return false;
    }

    public final void n0() {
        wde wdeVar;
        if (d2g.a(new gue(this, (byte) 3)) != null) {
            this.r = r0.size();
            za zaVar = this.a;
            if (zaVar != null && (wdeVar = zaVar.j3) != null && zaVar.K) {
                wdeVar.O(true);
            }
        }
        Utilities.e.b(new mre(this, (byte) 25));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        n0();
        getNotificationCenter().b(this, e38.a6);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, e38.a6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            ul8 ul8Var = this.e;
            if (ul8Var != null) {
                int themedColor = getThemedColor(ord.H6);
                int themedColor2 = getThemedColor(ord.e7);
                if (themedColor == this.s && themedColor2 == this.w) {
                    return;
                }
                this.s = themedColor;
                this.w = themedColor2;
                Drawable drawable = ul8Var.a;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = ul8Var.b;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                }
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.n1();
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
