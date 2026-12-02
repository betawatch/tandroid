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
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class fw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fw2(nd1 nd1Var, Throwable th) {
        this.a = (byte) 6;
        Map map = Collections.EMPTY_MAP;
        this.b = nd1Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        ub9 ub9Var;
        int i = 0;
        boolean equals = false;
        switch (this.a) {
            case 0:
                pw2 pw2Var = (pw2) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (pw2Var.s) {
                    return;
                }
                pw2Var.s = true;
                HashMap hashMap = new HashMap();
                HashMap H = pw2Var.H();
                HashMap hashMap2 = new HashMap();
                Iterator it = H.entrySet().iterator();
                while (it.hasNext()) {
                    mw2 mw2Var = (mw2) ((Map.Entry) it.next()).getValue();
                    for (int i2 = 0; i2 < mw2Var.g.size(); i2++) {
                        hashMap2.put((String) mw2Var.g.get(i2), mw2Var.b);
                    }
                }
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    mw2 mw2Var2 = (mw2) sparseArray.valueAt(i3);
                    int i4 = 0;
                    while (true) {
                        if (i4 >= mw2Var2.g.size()) {
                            break;
                        }
                        String str3 = (String) hashMap2.get((String) mw2Var2.g.get(i4));
                        if (str3 != null) {
                            mw2Var2.b = str3;
                            hashMap.put(str3, mw2Var2);
                        } else {
                            i4++;
                        }
                    }
                }
                if (r11.a) {
                    zd4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                }
                pw2Var.getMessagesStorage().a1(hashMap, true, false);
                return;
            case 1:
                ub9 ub9Var2 = (ub9) this.b;
                Object obj = this.c;
                if (ub9Var2 != null) {
                    ub9Var2.setOnItemClickListener((ib9) obj);
                    return;
                }
                return;
            case 2:
                h42 h42Var = (h42) this.b;
                String lowerCase = ((String) this.c).trim().toLowerCase();
                byte b = 3;
                if (lowerCase.length() == 0) {
                    gl.d3(new fw2(h42Var, new ArrayList(), b));
                    return;
                }
                String J3 = gl.J3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = h42Var.f;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    kz2 kz2Var = (kz2) obj2;
                    String str4 = kz2Var.a;
                    if (str4 == null) {
                        str4 = str;
                    }
                    String lowerCase2 = str4.toLowerCase();
                    String lowerCase3 = gl.J3(kz2Var.a).toLowerCase();
                    String str5 = kz2Var.b;
                    if (str5 == null) {
                        str5 = str;
                    }
                    String lowerCase4 = str5.toLowerCase();
                    String lowerCase5 = gl.J3(kz2Var.b).toLowerCase();
                    String str6 = kz2Var.c;
                    if (str6 == null) {
                        str6 = str;
                    }
                    String concat = TextUtils.isEmpty(str6) ? str : "+".concat(str6);
                    if (lowerCase2.startsWith(lowerCase)) {
                        str2 = str;
                    } else {
                        str2 = str;
                        str = (lowerCase2.contains(" ".concat(lowerCase)) || lowerCase3.startsWith(J3) || lowerCase3.contains(" ".concat(J3)) || lowerCase4.startsWith(lowerCase) || lowerCase4.contains(" ".concat(lowerCase)) || lowerCase5.startsWith(J3) || lowerCase5.contains(" ".concat(J3)) || str6.startsWith(lowerCase) || concat.startsWith(lowerCase)) ? "" : str2;
                    }
                    arrayList.add(kz2Var);
                }
                gl.d3(new fw2((Object) h42Var, (Object) arrayList, (byte) 3));
                return;
            case 3:
                h42 h42Var2 = (h42) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                oz2 oz2Var = (oz2) h42Var2.n;
                if (oz2Var.f) {
                    h42Var2.e = arrayList3;
                    if (oz2Var.e && (ub9Var = oz2Var.a) != null) {
                        cc9 adapter = ub9Var.getAdapter();
                        h42 h42Var3 = oz2Var.d;
                        if (adapter != h42Var3) {
                            oz2Var.a.setAdapter(h42Var3);
                            oz2Var.a.setFastScrollVisible(false);
                        }
                    }
                    h42Var2.f();
                    return;
                }
                return;
            case 4:
                ((b03) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 5:
                nd1 nd1Var = (nd1) this.b;
                String str7 = (String) this.c;
                as2 as2Var = ((b03) nd1Var.f).d;
                String b2 = w06.b(1024, str7);
                synchronized (((AtomicMarkableReference) as2Var.h)) {
                    String str8 = (String) ((AtomicMarkableReference) as2Var.h).getReference();
                    if (b2 != null) {
                        equals = b2.equals(str8);
                    } else if (str8 == null) {
                        equals = true;
                    }
                    if (equals) {
                        return;
                    }
                    ((AtomicMarkableReference) as2Var.h).set(b2, true);
                    ((l13) ((u07) as2Var.b).c).a(new hxb(as2Var, (byte) 17));
                    return;
                }
            case 6:
                nd1 nd1Var2 = (nd1) this.b;
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                b03 b03Var = (b03) nd1Var2.f;
                Thread currentThread = Thread.currentThread();
                b03Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                k13 k13Var = b03Var.n;
                if (k13Var == null || !k13Var.e.get()) {
                    long j = currentTimeMillis / 1000;
                    String e = b03Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    m64 m64Var = new m64(e, j, map);
                    dfa dfaVar = b03Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    dfaVar.g(th, currentThread, "error", m64Var, false);
                    return;
                }
                return;
            case 7:
                yx0 yx0Var = (yx0) this.b;
                Context context = (Context) this.c;
                yx0Var.dismiss();
                y01.u(context, "https://t.me/BotFather?start=deletebot");
                return;
            case 8:
                hv3 hv3Var = (hv3) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = hv3Var.getText().toString();
                String str9 = (w13.a(charSequence, "bot") || w13.c(charSequence, treeSet) != null) ? "" : "bot";
                gv3 gv3Var = hv3Var.d;
                gv3Var.setRightText(str9);
                gv3Var.setPadding(0, gl.M(15.0f), gl.M(TextUtils.isEmpty(str9) ? 21.0f : 63.0f), gl.M(15.0f));
                return;
            case 9:
                fg7.s1(((n23) this.b).a).Y3((TLRPC.Updates) this.c, false);
                return;
            case 10:
                ((l33) this.b).onResult((y23) this.c);
                return;
            case 11:
                v23 v23Var = (v23) this.b;
                h23 h23Var = (h23) this.c;
                l33 l33Var = v23Var.f;
                if (l33Var != null) {
                    l33Var.onResult(h23Var);
                    return;
                } else {
                    uu5.e("callback");
                    throw null;
                }
            case 12:
                ((l33) this.b).a((z13) this.c);
                return;
            case 13:
                c33 c33Var = (c33) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject == null || !(tLObject instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    return;
                }
                TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject;
                c33Var.S1 = groupcallstreamrtmpurl.url;
                c33Var.T1 = groupcallstreamrtmpurl.key;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c33Var.T1);
                c33Var.U1 = spannableStringBuilder;
                wrb wrbVar = new wrb();
                wrbVar.a |= 256;
                wrbVar.b = 0;
                wrbVar.c = spannableStringBuilder.length();
                c33Var.U1.setSpan(new xrb(wrbVar, 0), 0, c33Var.U1.length(), 0);
                c33Var.V1.O(false);
                return;
            case 14:
                ((t33) this.b).e().a((lx4) this.c);
                return;
            case 15:
                ((t33) this.b).e().onResult((px4) this.c);
                return;
            case 16:
                ((t33) this.b).e().a(((jd9) this.c).a);
                return;
            case 17:
                ((l33) this.b).a(this.c);
                return;
            case 18:
                a43 a43Var = (a43) this.b;
                y23 y23Var = (y23) this.c;
                l33 l33Var2 = a43Var.f;
                if (l33Var2 != null) {
                    l33Var2.onResult(y23Var);
                    return;
                } else {
                    uu5.e("callback");
                    throw null;
                }
            case 19:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24((l33) this.b, (Exception) this.c);
                return;
            case 20:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12((l33) this.b, (jd9) this.c);
                return;
            case 21:
                k63 k63Var = (k63) this.b;
                a99 a99Var = (a99) this.c;
                k63Var.l = true;
                k63Var.a.invalidate();
                a99Var.d1 = false;
                a99Var.invalidate();
                k63Var.c(true);
                return;
            case 22:
                s63 s63Var = (s63) this.b;
                pa paVar = (pa) this.c;
                s63Var.getText().delete(s63Var.getText().getSpanStart(paVar), s63Var.getText().getSpanEnd(paVar));
                s63Var.setCursorVisible(true);
                s63Var.setLongClickable(true);
                return;
            case 23:
                w63 w63Var = (w63) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(w63Var.c);
                StrictMode.ThreadPolicy threadPolicy = w63Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 24:
                pa3 pa3Var = (pa3) this.b;
                fl6 fl6Var = (fl6) this.c;
                qa3 qa3Var = pa3Var.Q2;
                p31.x(qa3Var.getParentActivity(), qa3Var.b, fl6Var.m(), fl6Var.m() == 1 ? ((TLRPC.Dialog) fl6Var.n(0)).id : 0L, etb.v0(etb.wj, pa3Var.H0), etb.v0(etb.yj, pa3Var.H0)).j();
                return;
            case 25:
                bc3 bc3Var = (bc3) this.b;
                jq4 jq4Var = (jq4) this.c;
                cc3 cc3Var = bc3Var.d;
                if (cc3Var.F == 0 || bc3Var.c) {
                    return;
                }
                Looper looper = cc3Var.J;
                looper.getClass();
                bc3Var.b = cc3Var.b(looper, bc3Var.a, jq4Var, false);
                cc3Var.y.add(bc3Var);
                return;
            case 26:
                qc3 qc3Var = (qc3) this.b;
                Uri uri = (Uri) this.c;
                qc3Var.s = false;
                if (qc3Var.a.equals(qc3Var.y.I) || qc3Var.x) {
                    qc3Var.b(uri);
                    return;
                }
                return;
            case 27:
                ee3 ee3Var = (ee3) this.b;
                e eVar = (e) this.c;
                ge3 ge3Var = (ge3) ee3Var.c;
                ge3Var.a();
                ge3Var.c();
                int w0 = etb.w0(null, etb.q6, false);
                t69 t69Var = ge3Var.d;
                t69Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                boolean i1 = etb.i1();
                xpb xpbVar = ge3Var.e;
                if (i1) {
                    xpbVar.p(ue6.M0(2131745181, null), t69Var, true);
                    xpbVar.x += 2;
                } else {
                    xpbVar.p(ue6.M0(2131745182, null), t69Var, true);
                    xpbVar.x += 2;
                }
                etb.K1(eVar);
                return;
            case 28:
                ((we3) ((ni2) this.b).c).i.a((nlc) this.c);
                return;
            default:
                Callable callable = (Callable) this.b;
                jf3 jf3Var = (jf3) ((l25) this.c).a;
                try {
                    jf3Var.k(callable.call());
                    return;
                } catch (Exception e2) {
                    jf3Var.l(e2);
                    return;
                }
        }
    }

    public /* synthetic */ fw2(pa3 pa3Var, fl6 fl6Var, int i) {
        this.a = (byte) 24;
        this.b = pa3Var;
        this.c = fl6Var;
    }

    public /* synthetic */ fw2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
