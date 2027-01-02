// default package

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.os.Looper;
import android.os.Process;
import android.os.StrictMode;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class mu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mu2(vd1 vd1Var, Throwable th) {
        this.a = (byte) 7;
        Map map = Collections.EMPTY_MAP;
        this.b = vd1Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a89 a89Var;
        byte b = 4;
        int i = 0;
        boolean equals = false;
        int i2 = 0;
        switch (this.a) {
            case 0:
                wu2 wu2Var = (wu2) this.b;
                rp8 rp8Var = (rp8) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    wu2Var.a = null;
                    int i3 = 0;
                    while (i3 < accountsByType.length) {
                        Account account = accountsByType[i3];
                        int i4 = i;
                        while (true) {
                            if (i4 >= 4) {
                                break;
                            }
                            w8d f = yhf.h(i4).f();
                            if (f != null) {
                                if (account.name.equals("" + f.id)) {
                                    accountManager.removeAccount(account, null, null);
                                }
                            }
                            i4++;
                        }
                        i3++;
                        i = 0;
                    }
                } catch (Throwable unused) {
                }
                try {
                    Account account2 = new Account("" + wu2Var.getUserConfig().e(), "org.telegram.messenger");
                    wu2Var.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                wu2Var.getMessagesStorage().f1(new HashMap(), false, true);
                wu2Var.getMessagesStorage().i1(new ArrayList(), true);
                wu2Var.e0.clear();
                wu2Var.i0.clear();
                wu2Var.j0.clear();
                wu2Var.k0.clear();
                wu2Var.m0.clear();
                wu2Var.l0.clear();
                wu2Var.f0.clear();
                wu2Var.g0.clear();
                wu2Var.h0.clear();
                wu2Var.x.clear();
                wu2Var.n0.clear();
                wu2Var.o0.clear();
                wu2Var.p0.clear();
                wu2Var.getNotificationCenter().k(25, new Object[0]);
                wu2Var.A(0L, false);
                rp8Var.run();
                return;
            case 1:
                ((wu2) this.b).a((w8d) this.c);
                return;
            case 2:
                a89 a89Var2 = (a89) this.b;
                Object obj = this.c;
                if (a89Var2 != null) {
                    a89Var2.setOnItemClickListener((o79) obj);
                    return;
                }
                return;
            case 3:
                d32 d32Var = (d32) this.b;
                String str = "";
                String lowerCase = ((String) this.c).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    pm.h3(new mu2(d32Var, new ArrayList(), b));
                    return;
                }
                String N3 = pm.N3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = d32Var.f;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    ox2 ox2Var = (ox2) obj2;
                    String str2 = ox2Var.a;
                    if (str2 == null) {
                        str2 = str;
                    }
                    String lowerCase2 = str2.toLowerCase();
                    String lowerCase3 = pm.N3(ox2Var.a).toLowerCase();
                    String str3 = ox2Var.b;
                    if (str3 == null) {
                        str3 = str;
                    }
                    String lowerCase4 = str3.toLowerCase();
                    String lowerCase5 = pm.N3(ox2Var.b).toLowerCase();
                    String str4 = ox2Var.c;
                    if (str4 == null) {
                        str4 = str;
                    }
                    String concat = TextUtils.isEmpty(str4) ? str : "+".concat(str4);
                    String str5 = str;
                    if (lowerCase2.startsWith(lowerCase) || lowerCase2.contains(" ".concat(lowerCase)) || lowerCase3.startsWith(N3) || lowerCase3.contains(" ".concat(N3)) || lowerCase4.startsWith(lowerCase) || lowerCase4.contains(" ".concat(lowerCase)) || lowerCase5.startsWith(N3) || lowerCase5.contains(" ".concat(N3)) || str4.startsWith(lowerCase) || concat.startsWith(lowerCase)) {
                        arrayList.add(ox2Var);
                    }
                    str = str5;
                }
                pm.h3(new mu2((Object) d32Var, (Object) arrayList, (byte) 4));
                return;
            case 4:
                d32 d32Var2 = (d32) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                sx2 sx2Var = (sx2) d32Var2.n;
                if (sx2Var.f) {
                    d32Var2.e = arrayList3;
                    if (sx2Var.e && (a89Var = sx2Var.a) != null) {
                        d89 adapter = a89Var.getAdapter();
                        d32 d32Var3 = sx2Var.d;
                        if (adapter != d32Var3) {
                            sx2Var.a.setAdapter(d32Var3);
                            sx2Var.a.setFastScrollVisible(false);
                        }
                    }
                    d32Var2.f();
                    return;
                }
                return;
            case 5:
                ((fy2) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 6:
                vd1 vd1Var = (vd1) this.b;
                String str6 = (String) this.c;
                ee4 ee4Var = ((fy2) vd1Var.f).d;
                String b2 = fz5.b(1024, str6);
                synchronized (((AtomicMarkableReference) ee4Var.h)) {
                    String str7 = (String) ((AtomicMarkableReference) ee4Var.h).getReference();
                    if (b2 != null) {
                        equals = b2.equals(str7);
                    } else if (str7 == null) {
                        equals = true;
                    }
                    if (equals) {
                        return;
                    }
                    ((AtomicMarkableReference) ee4Var.h).set(b2, true);
                    ((pz2) ((yy6) ee4Var.c).c).a(new t9f(ee4Var, (byte) 14));
                    return;
                }
            case 7:
                vd1 vd1Var2 = (vd1) this.b;
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                fy2 fy2Var = (fy2) vd1Var2.f;
                Thread currentThread = Thread.currentThread();
                fy2Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                oz2 oz2Var = fy2Var.n;
                if (oz2Var == null || !oz2Var.e.get()) {
                    long j = currentTimeMillis / 1000;
                    String e = fy2Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    u44 u44Var = new u44(e, j, map);
                    k9a k9aVar = fy2Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    k9aVar.g(th, currentThread, "error", u44Var, false);
                    return;
                }
                return;
            case 8:
                ny0 ny0Var = (ny0) this.b;
                Context context = (Context) this.c;
                ny0Var.dismiss();
                i4h.u(context, "https://t.me/BotFather?start=deletebot");
                return;
            case 9:
                qu3 qu3Var = (qu3) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = qu3Var.getText().toString();
                String str8 = (brh.a(charSequence, "bot") || brh.c(charSequence, treeSet) != null) ? "" : "bot";
                pu3 pu3Var = qu3Var.d;
                pu3Var.setRightText(str8);
                pu3Var.setPadding(0, pm.M(15.0f), pm.M(TextUtils.isEmpty(str8) ? 21.0f : 63.0f), pm.M(15.0f));
                return;
            case 10:
                rd7.w1(((o03) this.b).a).d4((k8d) this.c, false);
                return;
            case 11:
                ((l13) this.b).onResult((z03) this.c);
                return;
            case 12:
                w03 w03Var = (w03) this.b;
                j03 j03Var = (j03) this.c;
                l13 l13Var = w03Var.f;
                if (l13Var != null) {
                    l13Var.onResult(j03Var);
                    return;
                } else {
                    mt5.e("callback");
                    throw null;
                }
            case 13:
                ((l13) this.b).B((c03) this.c);
                return;
            case 14:
                d13 d13Var = (d13) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject == null || !(tLObject instanceof lsd)) {
                    return;
                }
                lsd lsdVar = (lsd) tLObject;
                d13Var.V1 = lsdVar.url;
                d13Var.W1 = lsdVar.key;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(d13Var.W1);
                d13Var.X1 = spannableStringBuilder;
                ute uteVar = new ute();
                uteVar.a |= 256;
                uteVar.b = 0;
                uteVar.c = spannableStringBuilder.length();
                d13Var.X1.setSpan(new vte(uteVar, 0), 0, d13Var.X1.length(), 0);
                d13Var.Y1.O(false);
                return;
            case 15:
                ((t13) this.b).e().B((gw4) this.c);
                return;
            case 16:
                ((t13) this.b).e().onResult((kw4) this.c);
                return;
            case 17:
                ((t13) this.b).e().B(((j99) this.c).a);
                return;
            case 18:
                ((l13) this.b).B(this.c);
                return;
            case 19:
                a23 a23Var = (a23) this.b;
                z03 z03Var = (z03) this.c;
                l13 l13Var2 = a23Var.f;
                if (l13Var2 != null) {
                    l13Var2.onResult(z03Var);
                    return;
                } else {
                    mt5.e("callback");
                    throw null;
                }
            case 20:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24((l13) this.b, (Exception) this.c);
                return;
            case 21:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12((l13) this.b, (j99) this.c);
                return;
            case 22:
                j43 j43Var = (j43) this.b;
                o59 o59Var = (o59) this.c;
                j43Var.l = true;
                j43Var.a.invalidate();
                o59Var.g1 = false;
                o59Var.invalidate();
                j43Var.c(true);
                return;
            case 23:
                q43 q43Var = (q43) this.b;
                ta taVar = (ta) this.c;
                q43Var.getText().delete(q43Var.getText().getSpanStart(taVar), q43Var.getText().getSpanEnd(taVar));
                q43Var.setCursorVisible(true);
                q43Var.setLongClickable(true);
                return;
            case 24:
                u43 u43Var = (u43) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(u43Var.c);
                StrictMode.ThreadPolicy threadPolicy = u43Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 25:
                v vVar = (v) this.b;
                xj6 xj6Var = (xj6) this.c;
                r83 r83Var = (r83) vVar.U2;
                d41.x(r83Var.getParentActivity(), r83Var.b, xj6Var.m(), xj6Var.m() == 1 ? ((krb) xj6Var.n(0)).id : 0L, eve.u0(eve.oj, vVar.K0), eve.u0(eve.qj, vVar.K0)).j();
                return;
            case 26:
                ma3 ma3Var = (ma3) this.b;
                wo4 wo4Var = (wo4) this.c;
                na3 na3Var = ma3Var.d;
                if (na3Var.I == 0 || ma3Var.c) {
                    return;
                }
                Looper looper = na3Var.M;
                looper.getClass();
                ma3Var.b = na3Var.b(looper, ma3Var.a, wo4Var, false);
                na3Var.y.add(ma3Var);
                return;
            case 27:
                ib3 ib3Var = (ib3) this.b;
                Uri uri = (Uri) this.c;
                ib3Var.s = false;
                if (ib3Var.a.equals(ib3Var.y.L) || ib3Var.x) {
                    ib3Var.b(uri);
                    return;
                }
                return;
            case 28:
                yc3 yc3Var = (yc3) this.b;
                e eVar = (e) this.c;
                ad3 ad3Var = (ad3) yc3Var.c;
                ad3Var.a();
                ad3Var.c();
                int v0 = eve.v0(null, eve.k6, false);
                n39 n39Var = ad3Var.d;
                n39Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                boolean j1 = eve.j1();
                wre wreVar = ad3Var.e;
                if (j1) {
                    wreVar.p(md6.M0(2131744989, null), n39Var, true);
                    wreVar.y += 2;
                } else {
                    wreVar.p(md6.M0(2131744990, null), n39Var, true);
                    wreVar.y += 2;
                }
                eve.M1(eVar);
                return;
            default:
                ((ce3) this.b).h.m(((be3) this.c).b.F);
                return;
        }
    }

    public /* synthetic */ mu2(v vVar, xj6 xj6Var, int i) {
        this.a = (byte) 25;
        this.b = vVar;
        this.c = xj6Var;
    }

    public /* synthetic */ mu2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
