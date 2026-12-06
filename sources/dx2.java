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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dx2(fe1 fe1Var, Throwable th) {
        this.a = (byte) 6;
        Map map = Collections.EMPTY_MAP;
        this.b = fe1Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        ce9 ce9Var;
        int i = 0;
        boolean equals = false;
        switch (this.a) {
            case 0:
                nx2 nx2Var = (nx2) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (nx2Var.s) {
                    return;
                }
                nx2Var.s = true;
                HashMap hashMap = new HashMap();
                HashMap H = nx2Var.H();
                HashMap hashMap2 = new HashMap();
                Iterator it = H.entrySet().iterator();
                while (it.hasNext()) {
                    kx2 kx2Var = (kx2) ((Map.Entry) it.next()).getValue();
                    for (int i2 = 0; i2 < kx2Var.g.size(); i2++) {
                        hashMap2.put((String) kx2Var.g.get(i2), kx2Var.b);
                    }
                }
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    kx2 kx2Var2 = (kx2) sparseArray.valueAt(i3);
                    int i4 = 0;
                    while (true) {
                        if (i4 >= kx2Var2.g.size()) {
                            break;
                        }
                        String str3 = (String) hashMap2.get((String) kx2Var2.g.get(i4));
                        if (str3 != null) {
                            kx2Var2.b = str3;
                            hashMap.put(str3, kx2Var2);
                        } else {
                            i4++;
                        }
                    }
                }
                if (j21.a) {
                    if4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                }
                nx2Var.getMessagesStorage().b1(hashMap, true, false);
                return;
            case 1:
                ce9 ce9Var2 = (ce9) this.b;
                Object obj = this.c;
                if (ce9Var2 != null) {
                    ce9Var2.setOnItemClickListener((qd9) obj);
                    return;
                }
                return;
            case 2:
                z42 z42Var = (z42) this.b;
                String lowerCase = ((String) this.c).trim().toLowerCase();
                byte b = 3;
                if (lowerCase.length() == 0) {
                    ul.e3(new dx2(z42Var, new ArrayList(), b));
                    return;
                }
                String K3 = ul.K3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = z42Var.f;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    i03 i03Var = (i03) obj2;
                    String str4 = i03Var.a;
                    if (str4 == null) {
                        str4 = str;
                    }
                    String lowerCase2 = str4.toLowerCase();
                    String lowerCase3 = ul.K3(i03Var.a).toLowerCase();
                    String str5 = i03Var.b;
                    if (str5 == null) {
                        str5 = str;
                    }
                    String lowerCase4 = str5.toLowerCase();
                    String lowerCase5 = ul.K3(i03Var.b).toLowerCase();
                    String str6 = i03Var.c;
                    if (str6 == null) {
                        str6 = str;
                    }
                    String concat = TextUtils.isEmpty(str6) ? str : "+".concat(str6);
                    if (lowerCase2.startsWith(lowerCase)) {
                        str2 = str;
                    } else {
                        str2 = str;
                        str = (lowerCase2.contains(" ".concat(lowerCase)) || lowerCase3.startsWith(K3) || lowerCase3.contains(" ".concat(K3)) || lowerCase4.startsWith(lowerCase) || lowerCase4.contains(" ".concat(lowerCase)) || lowerCase5.startsWith(K3) || lowerCase5.contains(" ".concat(K3)) || str6.startsWith(lowerCase) || concat.startsWith(lowerCase)) ? "" : str2;
                    }
                    arrayList.add(i03Var);
                }
                ul.e3(new dx2((Object) z42Var, (Object) arrayList, (byte) 3));
                return;
            case 3:
                z42 z42Var2 = (z42) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                m03 m03Var = (m03) z42Var2.n;
                if (m03Var.f) {
                    z42Var2.e = arrayList3;
                    if (m03Var.e && (ce9Var = m03Var.a) != null) {
                        ie9 adapter = ce9Var.getAdapter();
                        z42 z42Var3 = m03Var.d;
                        if (adapter != z42Var3) {
                            m03Var.a.setAdapter(z42Var3);
                            m03Var.a.setFastScrollVisible(false);
                        }
                    }
                    z42Var2.f();
                    return;
                }
                return;
            case 4:
                ((z03) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 5:
                fe1 fe1Var = (fe1) this.b;
                String str7 = (String) this.c;
                ss2 ss2Var = ((z03) fe1Var.f).d;
                String b2 = g26.b(1024, str7);
                synchronized (((AtomicMarkableReference) ss2Var.h)) {
                    String str8 = (String) ((AtomicMarkableReference) ss2Var.h).getReference();
                    if (b2 != null) {
                        equals = b2.equals(str8);
                    } else if (str8 == null) {
                        equals = true;
                    }
                    if (equals) {
                        return;
                    }
                    ((AtomicMarkableReference) ss2Var.h).set(b2, true);
                    ((j23) ((f27) ss2Var.b).c).a(new wub(ss2Var, (byte) 21));
                    return;
                }
            case 6:
                fe1 fe1Var2 = (fe1) this.b;
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                z03 z03Var = (z03) fe1Var2.f;
                Thread currentThread = Thread.currentThread();
                z03Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                i23 i23Var = z03Var.n;
                if (i23Var == null || !i23Var.e.get()) {
                    long j = currentTimeMillis / 1000;
                    String e = z03Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    l74 l74Var = new l74(e, j, map);
                    kha khaVar = z03Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    khaVar.g(th, currentThread, "error", l74Var, false);
                    return;
                }
                return;
            case 7:
                qy0 qy0Var = (qy0) this.b;
                Context context = (Context) this.c;
                qy0Var.dismiss();
                q11.u(context, "https://t.me/BotFather?start=deletebot");
                return;
            case 8:
                hw3 hw3Var = (hw3) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = hw3Var.getText().toString();
                String str9 = (u23.a(charSequence, "bot") || u23.c(charSequence, treeSet) != null) ? "" : "bot";
                gw3 gw3Var = hw3Var.d;
                gw3Var.setRightText(str9);
                gw3Var.setPadding(0, ul.M(15.0f), ul.M(TextUtils.isEmpty(str9) ? 21.0f : 63.0f), ul.M(15.0f));
                return;
            case 9:
                qh7.s1(((l33) this.b).a).Z3((TLRPC.Updates) this.c, false);
                return;
            case 10:
                ((j43) this.b).onResult((w33) this.c);
                return;
            case 11:
                t33 t33Var = (t33) this.b;
                f33 f33Var = (f33) this.c;
                j43 j43Var = t33Var.f;
                if (j43Var != null) {
                    j43Var.onResult(f33Var);
                    return;
                } else {
                    dw5.e("callback");
                    throw null;
                }
            case 12:
                ((j43) this.b).F((x23) this.c);
                return;
            case 13:
                a43 a43Var = (a43) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject == null || !(tLObject instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    return;
                }
                TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject;
                a43Var.S1 = groupcallstreamrtmpurl.url;
                a43Var.T1 = groupcallstreamrtmpurl.key;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a43Var.T1);
                a43Var.U1 = spannableStringBuilder;
                jub jubVar = new jub();
                jubVar.a |= 256;
                jubVar.b = 0;
                jubVar.c = spannableStringBuilder.length();
                a43Var.U1.setSpan(new kub(jubVar, 0), 0, a43Var.U1.length(), 0);
                a43Var.V1.O(false);
                return;
            case 14:
                ((q43) this.b).e().F((vy4) this.c);
                return;
            case 15:
                ((q43) this.b).e().onResult((zy4) this.c);
                return;
            case 16:
                ((q43) this.b).e().F(((of9) this.c).a);
                return;
            case 17:
                ((j43) this.b).F(this.c);
                return;
            case 18:
                x43 x43Var = (x43) this.b;
                w33 w33Var = (w33) this.c;
                j43 j43Var2 = x43Var.f;
                if (j43Var2 != null) {
                    j43Var2.onResult(w33Var);
                    return;
                } else {
                    dw5.e("callback");
                    throw null;
                }
            case 19:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24((j43) this.b, (Exception) this.c);
                return;
            case 20:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12((j43) this.b, (of9) this.c);
                return;
            case 21:
                h73 h73Var = (h73) this.b;
                ib9 ib9Var = (ib9) this.c;
                h73Var.l = true;
                h73Var.a.invalidate();
                ib9Var.d1 = false;
                ib9Var.invalidate();
                h73Var.c(true);
                return;
            case 22:
                p73 p73Var = (p73) this.b;
                sa saVar = (sa) this.c;
                p73Var.getText().delete(p73Var.getText().getSpanStart(saVar), p73Var.getText().getSpanEnd(saVar));
                p73Var.setCursorVisible(true);
                p73Var.setLongClickable(true);
                return;
            case 23:
                t73 t73Var = (t73) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(t73Var.c);
                StrictMode.ThreadPolicy threadPolicy = t73Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 24:
                nb3 nb3Var = (nb3) this.b;
                qm6 qm6Var = (qm6) this.c;
                ob3 ob3Var = nb3Var.Q2;
                h41.x(ob3Var.getParentActivity(), ob3Var.b, qm6Var.m(), qm6Var.m() == 1 ? ((TLRPC.Dialog) qm6Var.n(0)).id : 0L, svb.w0(svb.uj, nb3Var.H0), svb.w0(svb.wj, nb3Var.H0)).j();
                return;
            case 25:
                zc3 zc3Var = (zc3) this.b;
                or4 or4Var = (or4) this.c;
                bd3 bd3Var = zc3Var.d;
                if (bd3Var.F == 0 || zc3Var.c) {
                    return;
                }
                Looper looper = bd3Var.J;
                looper.getClass();
                zc3Var.b = bd3Var.b(looper, zc3Var.a, or4Var, false);
                bd3Var.y.add(zc3Var);
                return;
            case 26:
                pd3 pd3Var = (pd3) this.b;
                Uri uri = (Uri) this.c;
                pd3Var.s = false;
                if (pd3Var.a.equals(pd3Var.y.I) || pd3Var.x) {
                    pd3Var.b(uri);
                    return;
                }
                return;
            case 27:
                df3 df3Var = (df3) this.b;
                e eVar = (e) this.c;
                ff3 ff3Var = (ff3) df3Var.c;
                ff3Var.a();
                ff3Var.c();
                int x0 = svb.x0(null, svb.q6, false);
                d99 d99Var = ff3Var.d;
                d99Var.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
                boolean k1 = svb.k1();
                ksb ksbVar = ff3Var.e;
                if (k1) {
                    ksbVar.p(fg6.M0(2131745139, null), d99Var, true);
                    ksbVar.x += 2;
                } else {
                    ksbVar.p(fg6.M0(2131745140, null), d99Var, true);
                    ksbVar.x += 2;
                }
                svb.M1(eVar);
                return;
            case 28:
                ((vf3) ((fj2) this.b).c).i.b((foc) this.c);
                return;
            default:
                Callable callable = (Callable) this.b;
                ig3 ig3Var = (ig3) ((bu9) this.c).b;
                try {
                    ig3Var.k(callable.call());
                    return;
                } catch (Exception e2) {
                    ig3Var.l(e2);
                    return;
                }
        }
    }

    public /* synthetic */ dx2(nb3 nb3Var, qm6 qm6Var, int i) {
        this.a = (byte) 24;
        this.b = nb3Var;
        this.c = qm6Var;
    }

    public /* synthetic */ dx2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
