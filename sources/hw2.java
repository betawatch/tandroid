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
import android.util.SparseArray;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class hw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hw2(ae1 ae1Var, Throwable th) {
        this.a = (byte) 8;
        Map map = Collections.EMPTY_MAP;
        this.b = ae1Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        u99 u99Var;
        int i = 0;
        boolean equals = false;
        int i2 = 0;
        switch (this.a) {
            case 0:
                rw2 rw2Var = (rw2) this.b;
                bq8 bq8Var = (bq8) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    rw2Var.a = null;
                    int i3 = 0;
                    while (i3 < accountsByType.length) {
                        Account account = accountsByType[i3];
                        int i4 = i;
                        while (true) {
                            if (i4 >= 4) {
                                break;
                            }
                            TLRPC.User f = aec.h(i4).f();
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
                    Account account2 = new Account("" + rw2Var.getUserConfig().e(), "org.telegram.messenger");
                    rw2Var.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                rw2Var.getMessagesStorage().a1(new HashMap(), false, true);
                rw2Var.getMessagesStorage().d1(new ArrayList(), true);
                rw2Var.b0.clear();
                rw2Var.f0.clear();
                rw2Var.g0.clear();
                rw2Var.h0.clear();
                rw2Var.j0.clear();
                rw2Var.i0.clear();
                rw2Var.c0.clear();
                rw2Var.d0.clear();
                rw2Var.e0.clear();
                rw2Var.x.clear();
                rw2Var.k0.clear();
                rw2Var.l0.clear();
                rw2Var.m0.clear();
                rw2Var.getNotificationCenter().k(25, new Object[0]);
                rw2Var.A(0L, false);
                bq8Var.run();
                return;
            case 1:
                ((rw2) this.b).a((TLRPC.User) this.c);
                return;
            case 2:
                rw2 rw2Var2 = (rw2) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (rw2Var2.s) {
                    return;
                }
                rw2Var2.s = true;
                HashMap hashMap = new HashMap();
                HashMap H = rw2Var2.H();
                HashMap hashMap2 = new HashMap();
                Iterator it = H.entrySet().iterator();
                while (it.hasNext()) {
                    ow2 ow2Var = (ow2) ((Map.Entry) it.next()).getValue();
                    for (int i5 = 0; i5 < ow2Var.g.size(); i5++) {
                        hashMap2.put((String) ow2Var.g.get(i5), ow2Var.b);
                    }
                }
                for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                    ow2 ow2Var2 = (ow2) sparseArray.valueAt(i6);
                    int i7 = 0;
                    while (true) {
                        if (i7 >= ow2Var2.g.size()) {
                            break;
                        }
                        String str3 = (String) hashMap2.get((String) ow2Var2.g.get(i7));
                        if (str3 != null) {
                            ow2Var2.b = str3;
                            hashMap.put(str3, ow2Var2);
                        } else {
                            i7++;
                        }
                    }
                }
                if (f21.a) {
                    fd4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                }
                rw2Var2.getMessagesStorage().a1(hashMap, true, false);
                return;
            case 3:
                u99 u99Var2 = (u99) this.b;
                Object obj = this.c;
                if (u99Var2 != null) {
                    u99Var2.setOnItemClickListener((i99) obj);
                    return;
                }
                return;
            case 4:
                n42 n42Var = (n42) this.b;
                String lowerCase = ((String) this.c).trim().toLowerCase();
                byte b = 5;
                if (lowerCase.length() == 0) {
                    hm.c3(new hw2(n42Var, new ArrayList(), b));
                    return;
                }
                String I3 = hm.I3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = n42Var.f;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    mz2 mz2Var = (mz2) obj2;
                    String str4 = mz2Var.a;
                    if (str4 == null) {
                        str4 = str;
                    }
                    String lowerCase2 = str4.toLowerCase();
                    String lowerCase3 = hm.I3(mz2Var.a).toLowerCase();
                    String str5 = mz2Var.b;
                    if (str5 == null) {
                        str5 = str;
                    }
                    String lowerCase4 = str5.toLowerCase();
                    String lowerCase5 = hm.I3(mz2Var.b).toLowerCase();
                    String str6 = mz2Var.c;
                    if (str6 == null) {
                        str6 = str;
                    }
                    String concat = TextUtils.isEmpty(str6) ? str : "+".concat(str6);
                    if (lowerCase2.startsWith(lowerCase)) {
                        str2 = str;
                    } else {
                        str2 = str;
                        str = (lowerCase2.contains(" ".concat(lowerCase)) || lowerCase3.startsWith(I3) || lowerCase3.contains(" ".concat(I3)) || lowerCase4.startsWith(lowerCase) || lowerCase4.contains(" ".concat(lowerCase)) || lowerCase5.startsWith(I3) || lowerCase5.contains(" ".concat(I3)) || str6.startsWith(lowerCase) || concat.startsWith(lowerCase)) ? "" : str2;
                    }
                    arrayList.add(mz2Var);
                }
                hm.c3(new hw2((Object) n42Var, (Object) arrayList, (byte) 5));
                return;
            case 5:
                n42 n42Var2 = (n42) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                qz2 qz2Var = (qz2) n42Var2.n;
                if (qz2Var.f) {
                    n42Var2.e = arrayList3;
                    if (qz2Var.e && (u99Var = qz2Var.a) != null) {
                        aa9 adapter = u99Var.getAdapter();
                        n42 n42Var3 = qz2Var.d;
                        if (adapter != n42Var3) {
                            qz2Var.a.setAdapter(n42Var3);
                            qz2Var.a.setFastScrollVisible(false);
                        }
                    }
                    n42Var2.f();
                    return;
                }
                return;
            case 6:
                ((d03) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 7:
                ae1 ae1Var = (ae1) this.b;
                String str7 = (String) this.c;
                je4 je4Var = ((d03) ae1Var.f).d;
                String b2 = rz5.b(1024, str7);
                synchronized (((AtomicMarkableReference) je4Var.g)) {
                    String str8 = (String) ((AtomicMarkableReference) je4Var.g).getReference();
                    if (b2 != null) {
                        equals = b2.equals(str8);
                    } else if (str8 == null) {
                        equals = true;
                    }
                    if (equals) {
                        return;
                    }
                    ((AtomicMarkableReference) je4Var.g).set(b2, true);
                    ((n13) ((oz6) je4Var.c).c).a(new l0c(je4Var, (byte) 13));
                    return;
                }
            case 8:
                ae1 ae1Var2 = (ae1) this.b;
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                d03 d03Var = (d03) ae1Var2.f;
                Thread currentThread = Thread.currentThread();
                d03Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                m13 m13Var = d03Var.n;
                if (m13Var == null || !m13Var.e.get()) {
                    long j = currentTimeMillis / 1000;
                    String e = d03Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    k64 k64Var = new k64(e, j, map);
                    yca ycaVar = d03Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    ycaVar.g(th, currentThread, "error", k64Var, false);
                    return;
                }
                return;
            case 9:
                my0 my0Var = (my0) this.b;
                Context context = (Context) this.c;
                my0Var.dismiss();
                m11.u(context, "https://t.me/BotFather?start=deletebot");
                return;
            case 10:
                iv3 iv3Var = (iv3) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = iv3Var.getText().toString();
                String str9 = (y13.a(charSequence, "bot") || y13.c(charSequence, treeSet) != null) ? "" : "bot";
                hv3 hv3Var = iv3Var.d;
                hv3Var.setRightText(str9);
                hv3Var.setPadding(0, hm.L(15.0f), hm.L(TextUtils.isEmpty(str9) ? 21.0f : 63.0f), hm.L(15.0f));
                return;
            case 11:
                ye7.t1(((p23) this.b).a).Z3((TLRPC.Updates) this.c, false);
                return;
            case 12:
                ((o33) this.b).onResult((a33) this.c);
                return;
            case 13:
                x23 x23Var = (x23) this.b;
                j23 j23Var = (j23) this.c;
                o33 o33Var = x23Var.f;
                if (o33Var != null) {
                    o33Var.onResult(j23Var);
                    return;
                } else {
                    pt5.e("callback");
                    throw null;
                }
            case 14:
                ((o33) this.b).a((b23) this.c);
                return;
            case 15:
                e33 e33Var = (e33) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject == null || !(tLObject instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    return;
                }
                TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject;
                e33Var.W1 = groupcallstreamrtmpurl.url;
                e33Var.X1 = groupcallstreamrtmpurl.key;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(e33Var.X1);
                e33Var.Y1 = spannableStringBuilder;
                spb spbVar = new spb();
                spbVar.a |= 256;
                spbVar.b = 0;
                spbVar.c = spannableStringBuilder.length();
                e33Var.Y1.setSpan(new tpb(spbVar, 0), 0, e33Var.Y1.length(), 0);
                e33Var.Z1.O(false);
                return;
            case 16:
                ((v33) this.b).e().a((pw4) this.c);
                return;
            case 17:
                ((v33) this.b).e().onResult((tw4) this.c);
                return;
            case 18:
                ((v33) this.b).e().a(((hb9) this.c).a);
                return;
            case 19:
                ((o33) this.b).a(this.c);
                return;
            case 20:
                c43 c43Var = (c43) this.b;
                a33 a33Var = (a33) this.c;
                o33 o33Var2 = c43Var.f;
                if (o33Var2 != null) {
                    o33Var2.onResult(a33Var);
                    return;
                } else {
                    pt5.e("callback");
                    throw null;
                }
            case 21:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24((o33) this.b, (Exception) this.c);
                return;
            case 22:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12((o33) this.b, (hb9) this.c);
                return;
            case 23:
                l63 l63Var = (l63) this.b;
                x69 x69Var = (x69) this.c;
                l63Var.l = true;
                l63Var.a.invalidate();
                x69Var.d1 = false;
                x69Var.invalidate();
                l63Var.c(true);
                return;
            case 24:
                t63 t63Var = (t63) this.b;
                qa qaVar = (qa) this.c;
                t63Var.getText().delete(t63Var.getText().getSpanStart(qaVar), t63Var.getText().getSpanEnd(qaVar));
                t63Var.setCursorVisible(true);
                t63Var.setLongClickable(true);
                return;
            case 25:
                x63 x63Var = (x63) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(x63Var.c);
                StrictMode.ThreadPolicy threadPolicy = x63Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 26:
                ra3 ra3Var = (ra3) this.b;
                zj6 zj6Var = (zj6) this.c;
                sa3 sa3Var = ra3Var.U2;
                d41.x(sa3Var.getParentActivity(), sa3Var.b, zj6Var.m(), zj6Var.m() == 1 ? ((TLRPC.Dialog) zj6Var.n(0)).id : 0L, brb.v0(brb.wj, ra3Var.J0), brb.v0(brb.yj, ra3Var.J0)).j();
                return;
            case 27:
                dc3 dc3Var = (dc3) this.b;
                np4 np4Var = (np4) this.c;
                ec3 ec3Var = dc3Var.d;
                if (ec3Var.F == 0 || dc3Var.c) {
                    return;
                }
                Looper looper = ec3Var.J;
                looper.getClass();
                dc3Var.b = ec3Var.b(looper, dc3Var.a, np4Var, false);
                ec3Var.y.add(dc3Var);
                return;
            case 28:
                sc3 sc3Var = (sc3) this.b;
                Uri uri = (Uri) this.c;
                sc3Var.s = false;
                if (sc3Var.a.equals(sc3Var.y.I) || sc3Var.x) {
                    sc3Var.b(uri);
                    return;
                }
                return;
            default:
                ge3 ge3Var = (ge3) this.b;
                e eVar = (e) this.c;
                ie3 ie3Var = (ie3) ge3Var.c;
                ie3Var.a();
                ie3Var.c();
                int w0 = brb.w0(null, brb.q6, false);
                q49 q49Var = ie3Var.d;
                q49Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                boolean i1 = brb.i1();
                tnb tnbVar = ie3Var.e;
                if (i1) {
                    tnbVar.p(nd6.M0(2131745162, null), q49Var, true);
                    tnbVar.x += 2;
                } else {
                    tnbVar.p(nd6.M0(2131745163, null), q49Var, true);
                    tnbVar.x += 2;
                }
                brb.K1(eVar);
                return;
        }
    }

    public /* synthetic */ hw2(ra3 ra3Var, zj6 zj6Var, int i) {
        this.a = (byte) 26;
        this.b = ra3Var;
        this.c = zj6Var;
    }

    public /* synthetic */ hw2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
