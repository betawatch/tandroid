// default package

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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rz2(xf1 xf1Var, Throwable th) {
        this.a = (byte) 7;
        Map map = Collections.EMPTY_MAP;
        this.b = xf1Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        pn9 pn9Var;
        int i = 0;
        boolean equals = false;
        switch (this.a) {
            case 0:
                ((a03) this.b).a((TLRPC.User) this.c);
                return;
            case 1:
                a03 a03Var = (a03) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (a03Var.s) {
                    return;
                }
                a03Var.s = true;
                HashMap hashMap = new HashMap();
                HashMap H = a03Var.H();
                HashMap hashMap2 = new HashMap();
                Iterator it = H.entrySet().iterator();
                while (it.hasNext()) {
                    xz2 xz2Var = (xz2) ((Map.Entry) it.next()).getValue();
                    for (int i2 = 0; i2 < xz2Var.g.size(); i2++) {
                        hashMap2.put((String) xz2Var.g.get(i2), xz2Var.b);
                    }
                }
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    xz2 xz2Var2 = (xz2) sparseArray.valueAt(i3);
                    int i4 = 0;
                    while (true) {
                        if (i4 >= xz2Var2.g.size()) {
                            break;
                        }
                        String str3 = (String) hashMap2.get((String) xz2Var2.g.get(i4));
                        if (str3 != null) {
                            xz2Var2.b = str3;
                            hashMap.put(str3, xz2Var2);
                        } else {
                            i4++;
                        }
                    }
                }
                if (z31.a) {
                    lk4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                }
                a03Var.getMessagesStorage().e1(hashMap, true, false);
                return;
            case 2:
                pn9 pn9Var2 = (pn9) this.b;
                Object obj = this.c;
                if (pn9Var2 != null) {
                    pn9Var2.setOnItemClickListener((dn9) obj);
                    return;
                }
                return;
            case 3:
                q62 q62Var = (q62) this.b;
                String lowerCase = ((String) this.c).trim().toLowerCase();
                byte b = 4;
                if (lowerCase.length() == 0) {
                    an.h3(new rz2(q62Var, new ArrayList(), b));
                    return;
                }
                String N3 = an.N3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = q62Var.f;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    v23 v23Var = (v23) obj2;
                    String str4 = v23Var.a;
                    if (str4 == null) {
                        str4 = str;
                    }
                    String lowerCase2 = str4.toLowerCase();
                    String lowerCase3 = an.N3(v23Var.a).toLowerCase();
                    String str5 = v23Var.b;
                    if (str5 == null) {
                        str5 = str;
                    }
                    String lowerCase4 = str5.toLowerCase();
                    String lowerCase5 = an.N3(v23Var.b).toLowerCase();
                    String str6 = v23Var.c;
                    if (str6 == null) {
                        str6 = str;
                    }
                    String concat = TextUtils.isEmpty(str6) ? str : "+".concat(str6);
                    if (lowerCase2.startsWith(lowerCase)) {
                        str2 = str;
                    } else {
                        str2 = str;
                        str = (lowerCase2.contains(" ".concat(lowerCase)) || lowerCase3.startsWith(N3) || lowerCase3.contains(" ".concat(N3)) || lowerCase4.startsWith(lowerCase) || lowerCase4.contains(" ".concat(lowerCase)) || lowerCase5.startsWith(N3) || lowerCase5.contains(" ".concat(N3)) || str6.startsWith(lowerCase) || concat.startsWith(lowerCase)) ? "" : str2;
                    }
                    arrayList.add(v23Var);
                }
                an.h3(new rz2((Object) q62Var, (Object) arrayList, (byte) 4));
                return;
            case 4:
                q62 q62Var2 = (q62) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                z23 z23Var = (z23) q62Var2.n;
                if (z23Var.f) {
                    q62Var2.e = arrayList3;
                    if (z23Var.e && (pn9Var = z23Var.a) != null) {
                        un9 adapter = pn9Var.getAdapter();
                        q62 q62Var3 = z23Var.d;
                        if (adapter != q62Var3) {
                            z23Var.a.setAdapter(q62Var3);
                            z23Var.a.setFastScrollVisible(false);
                        }
                    }
                    q62Var2.f();
                    return;
                }
                return;
            case 5:
                ((m33) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 6:
                xf1 xf1Var = (xf1) this.b;
                String str7 = (String) this.c;
                sl4 sl4Var = ((m33) xf1Var.f).d;
                String b2 = ma6.b(1024, str7);
                synchronized (((AtomicMarkableReference) sl4Var.h)) {
                    String str8 = (String) ((AtomicMarkableReference) sl4Var.h).getReference();
                    if (b2 != null) {
                        equals = b2.equals(str8);
                    } else if (str8 == null) {
                        equals = true;
                    }
                    if (equals) {
                        return;
                    }
                    ((AtomicMarkableReference) sl4Var.h).set(b2, true);
                    ((x43) ((fa7) sl4Var.c).c).a(new u6e(sl4Var, (byte) 9));
                    return;
                }
            case 7:
                xf1 xf1Var2 = (xf1) this.b;
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                m33 m33Var = (m33) xf1Var2.f;
                Thread currentThread = Thread.currentThread();
                m33Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                w43 w43Var = m33Var.n;
                if (w43Var == null || !w43Var.e.get()) {
                    long j = currentTimeMillis / 1000;
                    String e = m33Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    ac4 ac4Var = new ac4(e, j, map);
                    ura uraVar = m33Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    uraVar.g(th, currentThread, "error", ac4Var, false);
                    return;
                }
                return;
            case 8:
                d01 d01Var = (d01) this.b;
                Context context = (Context) this.c;
                d01Var.dismiss();
                f31.u(context, "https://t.me/BotFather?start=deletebot");
                return;
            case 9:
                p04 p04Var = (p04) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = p04Var.getText().toString();
                String str9 = (j53.a(charSequence, "bot") || j53.c(charSequence, treeSet) != null) ? "" : "bot";
                o04 o04Var = p04Var.d;
                o04Var.setRightText(str9);
                o04Var.setPadding(0, an.M(15.0f), an.M(TextUtils.isEmpty(str9) ? 21.0f : 63.0f), an.M(15.0f));
                return;
            case 10:
                wp7.w1(((a63) this.b).a).f4((TLRPC.Updates) this.c, false);
                return;
            case 11:
                ((z63) this.b).onResult((l63) this.c);
                return;
            case 12:
                i63 i63Var = (i63) this.b;
                u53 u53Var = (u53) this.c;
                z63 z63Var = i63Var.f;
                if (z63Var != null) {
                    z63Var.onResult(u53Var);
                    return;
                } else {
                    g46.f("callback");
                    throw null;
                }
            case 13:
                ((z63) this.b).v((m53) this.c);
                return;
            case 14:
                p63 p63Var = (p63) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject == null || !(tLObject instanceof aoc)) {
                    return;
                }
                aoc aocVar = (aoc) tLObject;
                p63Var.V1 = aocVar.url;
                p63Var.W1 = aocVar.key;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(p63Var.W1);
                p63Var.X1 = spannableStringBuilder;
                xod xodVar = new xod();
                xodVar.a |= 256;
                xodVar.b = 0;
                xodVar.c = spannableStringBuilder.length();
                p63Var.X1.setSpan(new yod(xodVar, 0), 0, p63Var.X1.length(), 0);
                p63Var.Y1.O(false);
                return;
            case 15:
                ((g73) this.b).e().v((p45) this.c);
                return;
            case 16:
                ((g73) this.b).e().onResult((t45) this.c);
                return;
            case 17:
                ((g73) this.b).e().v(((ap9) this.c).a);
                return;
            case 18:
                ((z63) this.b).v(this.c);
                return;
            case 19:
                n73 n73Var = (n73) this.b;
                l63 l63Var = (l63) this.c;
                z63 z63Var2 = n73Var.f;
                if (z63Var2 != null) {
                    z63Var2.onResult(l63Var);
                    return;
                } else {
                    g46.f("callback");
                    throw null;
                }
            case 20:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24((z63) this.b, (Exception) this.c);
                return;
            case 21:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12((z63) this.b, (ap9) this.c);
                return;
            case 22:
                w93 w93Var = (w93) this.b;
                wk9 wk9Var = (wk9) this.c;
                w93Var.l = true;
                w93Var.a.invalidate();
                wk9Var.g1 = false;
                wk9Var.invalidate();
                w93Var.c(true);
                return;
            case 23:
                ea3 ea3Var = (ea3) this.b;
                ta taVar = (ta) this.c;
                ea3Var.getText().delete(ea3Var.getText().getSpanStart(taVar), ea3Var.getText().getSpanEnd(taVar));
                ea3Var.setCursorVisible(true);
                ea3Var.setLongClickable(true);
                return;
            case 24:
                ia3 ia3Var = (ia3) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(ia3Var.c);
                StrictMode.ThreadPolicy threadPolicy = ia3Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 25:
                fe3 fe3Var = (fe3) this.b;
                dv6 dv6Var = (dv6) this.c;
                ge3 ge3Var = fe3Var.T2;
                w51.x(ge3Var.getParentActivity(), ge3Var.b, dv6Var.m(), dv6Var.m() == 1 ? ((TLRPC.Dialog) dv6Var.n(0)).id : 0L, fqd.u0(fqd.oj, fe3Var.K0), fqd.u0(fqd.qj, fe3Var.K0)).j();
                return;
            case 26:
                bg3 bg3Var = (bg3) this.b;
                bx4 bx4Var = (bx4) this.c;
                cg3 cg3Var = bg3Var.d;
                if (cg3Var.I == 0 || bg3Var.c) {
                    return;
                }
                Looper looper = cg3Var.M;
                looper.getClass();
                bg3Var.b = cg3Var.a(looper, bg3Var.a, bx4Var, false);
                cg3Var.y.add(bg3Var);
                return;
            case 27:
                wg3 wg3Var = (wg3) this.b;
                Uri uri = (Uri) this.c;
                wg3Var.s = false;
                if (wg3Var.a.equals(wg3Var.y.L) || wg3Var.x) {
                    wg3Var.b(uri);
                    return;
                }
                return;
            case 28:
                mi3 mi3Var = (mi3) this.b;
                e eVar = (e) this.c;
                oi3 oi3Var = (oi3) mi3Var.c;
                oi3Var.a();
                oi3Var.c();
                int v0 = fqd.v0(null, fqd.k6, false);
                qi9 qi9Var = oi3Var.d;
                qi9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                boolean j1 = fqd.j1();
                ymd ymdVar = oi3Var.e;
                if (j1) {
                    ymdVar.p(oo6.M0(2131745022, null), qi9Var, true);
                    ymdVar.y += 2;
                } else {
                    ymdVar.p(oo6.M0(2131745023, null), qi9Var, true);
                    ymdVar.y += 2;
                }
                fqd.M1(eVar);
                return;
            default:
                ((qj3) this.b).h.l(((pj3) this.c).b.F);
                return;
        }
    }

    public /* synthetic */ rz2(fe3 fe3Var, dv6 dv6Var, int i) {
        this.a = (byte) 25;
        this.b = fe3Var;
        this.c = dv6Var;
    }

    public /* synthetic */ rz2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
