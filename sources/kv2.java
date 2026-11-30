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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kv2(bd1 bd1Var, Throwable th) {
        this.a = (byte) 7;
        Map map = Collections.EMPTY_MAP;
        this.b = bd1Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        l99 l99Var;
        int i = 0;
        boolean equals = false;
        switch (this.a) {
            case 0:
                ((uv2) this.b).a((TLRPC.User) this.c);
                return;
            case 1:
                uv2 uv2Var = (uv2) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (uv2Var.s) {
                    return;
                }
                uv2Var.s = true;
                HashMap hashMap = new HashMap();
                HashMap H = uv2Var.H();
                HashMap hashMap2 = new HashMap();
                Iterator it = H.entrySet().iterator();
                while (it.hasNext()) {
                    rv2 rv2Var = (rv2) ((Map.Entry) it.next()).getValue();
                    for (int i2 = 0; i2 < rv2Var.g.size(); i2++) {
                        hashMap2.put((String) rv2Var.g.get(i2), rv2Var.b);
                    }
                }
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    rv2 rv2Var2 = (rv2) sparseArray.valueAt(i3);
                    int i4 = 0;
                    while (true) {
                        if (i4 >= rv2Var2.g.size()) {
                            break;
                        }
                        String str3 = (String) hashMap2.get((String) rv2Var2.g.get(i4));
                        if (str3 != null) {
                            rv2Var2.b = str3;
                            hashMap.put(str3, rv2Var2);
                        } else {
                            i4++;
                        }
                    }
                }
                if (g11.a) {
                    yc4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                }
                uv2Var.getMessagesStorage().a1(hashMap, true, false);
                return;
            case 2:
                l99 l99Var2 = (l99) this.b;
                Object obj = this.c;
                if (l99Var2 != null) {
                    l99Var2.setOnItemClickListener((z89) obj);
                    return;
                }
                return;
            case 3:
                r32 r32Var = (r32) this.b;
                String lowerCase = ((String) this.c).trim().toLowerCase();
                byte b = 4;
                if (lowerCase.length() == 0) {
                    gl.d3(new kv2(r32Var, new ArrayList(), b));
                    return;
                }
                String J3 = gl.J3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = r32Var.f;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    py2 py2Var = (py2) obj2;
                    String str4 = py2Var.a;
                    if (str4 == null) {
                        str4 = str;
                    }
                    String lowerCase2 = str4.toLowerCase();
                    String lowerCase3 = gl.J3(py2Var.a).toLowerCase();
                    String str5 = py2Var.b;
                    if (str5 == null) {
                        str5 = str;
                    }
                    String lowerCase4 = str5.toLowerCase();
                    String lowerCase5 = gl.J3(py2Var.b).toLowerCase();
                    String str6 = py2Var.c;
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
                    arrayList.add(py2Var);
                }
                gl.d3(new kv2((Object) r32Var, (Object) arrayList, (byte) 4));
                return;
            case 4:
                r32 r32Var2 = (r32) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ty2 ty2Var = (ty2) r32Var2.n;
                if (ty2Var.f) {
                    r32Var2.e = arrayList3;
                    if (ty2Var.e && (l99Var = ty2Var.a) != null) {
                        r99 adapter = l99Var.getAdapter();
                        r32 r32Var3 = ty2Var.d;
                        if (adapter != r32Var3) {
                            ty2Var.a.setAdapter(r32Var3);
                            ty2Var.a.setFastScrollVisible(false);
                        }
                    }
                    r32Var2.f();
                    return;
                }
                return;
            case 5:
                ((hz2) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 6:
                bd1 bd1Var = (bd1) this.b;
                String str7 = (String) this.c;
                ce4 ce4Var = ((hz2) bd1Var.f).d;
                String b2 = wy5.b(1024, str7);
                synchronized (((AtomicMarkableReference) ce4Var.g)) {
                    String str8 = (String) ((AtomicMarkableReference) ce4Var.g).getReference();
                    if (b2 != null) {
                        equals = b2.equals(str8);
                    } else if (str8 == null) {
                        equals = true;
                    }
                    if (equals) {
                        return;
                    }
                    ((AtomicMarkableReference) ce4Var.g).set(b2, true);
                    ((r03) ((vy6) ce4Var.c).c).a(new l1c(ce4Var, (byte) 11));
                    return;
                }
            case 7:
                bd1 bd1Var2 = (bd1) this.b;
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                hz2 hz2Var = (hz2) bd1Var2.f;
                Thread currentThread = Thread.currentThread();
                hz2Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                q03 q03Var = hz2Var.n;
                if (q03Var == null || !q03Var.e.get()) {
                    long j = currentTimeMillis / 1000;
                    String e = hz2Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    p54 p54Var = new p54(e, j, map);
                    sca scaVar = hz2Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    scaVar.g(th, currentThread, "error", p54Var, false);
                    return;
                }
                return;
            case 8:
                nx0 nx0Var = (nx0) this.b;
                Context context = (Context) this.c;
                nx0Var.dismiss();
                n01.u(context, "https://t.me/BotFather?start=deletebot");
                return;
            case 9:
                ju3 ju3Var = (ju3) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = ju3Var.getText().toString();
                String str9 = (c13.a(charSequence, "bot") || c13.c(charSequence, treeSet) != null) ? "" : "bot";
                iu3 iu3Var = ju3Var.d;
                iu3Var.setRightText(str9);
                iu3Var.setPadding(0, gl.M(15.0f), gl.M(TextUtils.isEmpty(str9) ? 21.0f : 63.0f), gl.M(15.0f));
                return;
            case 10:
                ce7.s1(((s13) this.b).a).Y3((TLRPC.Updates) this.c, false);
                return;
            case 11:
                ((q23) this.b).onResult((d23) this.c);
                return;
            case 12:
                a23 a23Var = (a23) this.b;
                m13 m13Var = (m13) this.c;
                q23 q23Var = a23Var.f;
                if (q23Var != null) {
                    q23Var.onResult(m13Var);
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
            case 13:
                ((q23) this.b).B((f13) this.c);
                return;
            case 14:
                h23 h23Var = (h23) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject == null || !(tLObject instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    return;
                }
                TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject;
                h23Var.W1 = groupcallstreamrtmpurl.url;
                h23Var.X1 = groupcallstreamrtmpurl.key;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(h23Var.X1);
                h23Var.Y1 = spannableStringBuilder;
                hpb hpbVar = new hpb();
                hpbVar.a |= 256;
                hpbVar.b = 0;
                hpbVar.c = spannableStringBuilder.length();
                h23Var.Y1.setSpan(new ipb(hpbVar, 0), 0, h23Var.Y1.length(), 0);
                h23Var.Z1.O(false);
                return;
            case 15:
                ((x23) this.b).e().B((uv4) this.c);
                return;
            case 16:
                ((x23) this.b).e().onResult((yv4) this.c);
                return;
            case 17:
                ((x23) this.b).e().B(((xa9) this.c).a);
                return;
            case 18:
                ((q23) this.b).B(this.c);
                return;
            case 19:
                e33 e33Var = (e33) this.b;
                d23 d23Var = (d23) this.c;
                q23 q23Var2 = e33Var.f;
                if (q23Var2 != null) {
                    q23Var2.onResult(d23Var);
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
            case 20:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24((q23) this.b, (Exception) this.c);
                return;
            case 21:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12((q23) this.b, (xa9) this.c);
                return;
            case 22:
                n53 n53Var = (n53) this.b;
                q69 q69Var = (q69) this.c;
                n53Var.l = true;
                n53Var.a.invalidate();
                q69Var.d1 = false;
                q69Var.invalidate();
                n53Var.c(true);
                return;
            case 23:
                v53 v53Var = (v53) this.b;
                pa paVar = (pa) this.c;
                v53Var.getText().delete(v53Var.getText().getSpanStart(paVar), v53Var.getText().getSpanEnd(paVar));
                v53Var.setCursorVisible(true);
                v53Var.setLongClickable(true);
                return;
            case 24:
                z53 z53Var = (z53) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(z53Var.c);
                StrictMode.ThreadPolicy threadPolicy = z53Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 25:
                s93 s93Var = (s93) this.b;
                ej6 ej6Var = (ej6) this.c;
                t93 t93Var = s93Var.U2;
                e31.x(t93Var.getParentActivity(), t93Var.b, ej6Var.m(), ej6Var.m() == 1 ? ((TLRPC.Dialog) ej6Var.n(0)).id : 0L, pqb.v0(pqb.wj, s93Var.J0), pqb.v0(pqb.yj, s93Var.J0)).j();
                return;
            case 26:
                eb3 eb3Var = (eb3) this.b;
                ip4 ip4Var = (ip4) this.c;
                fb3 fb3Var = eb3Var.d;
                if (fb3Var.F == 0 || eb3Var.c) {
                    return;
                }
                Looper looper = fb3Var.J;
                looper.getClass();
                eb3Var.b = fb3Var.b(looper, eb3Var.a, ip4Var, false);
                fb3Var.y.add(eb3Var);
                return;
            case 27:
                tb3 tb3Var = (tb3) this.b;
                Uri uri = (Uri) this.c;
                tb3Var.s = false;
                if (tb3Var.a.equals(tb3Var.y.I) || tb3Var.x) {
                    tb3Var.b(uri);
                    return;
                }
                return;
            case 28:
                hd3 hd3Var = (hd3) this.b;
                e eVar = (e) this.c;
                jd3 jd3Var = (jd3) hd3Var.c;
                jd3Var.a();
                jd3Var.c();
                int w0 = pqb.w0(null, pqb.q6, false);
                j49 j49Var = jd3Var.d;
                j49Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                boolean i1 = pqb.i1();
                hnb hnbVar = jd3Var.e;
                if (i1) {
                    hnbVar.p(sc6.M0(2131745186, null), j49Var, true);
                    hnbVar.x += 2;
                } else {
                    hnbVar.p(sc6.M0(2131745187, null), j49Var, true);
                    hnbVar.x += 2;
                }
                pqb.K1(eVar);
                return;
            default:
                ((yd3) ((uy6) this.b).c).i.a((xic) this.c);
                return;
        }
    }

    public /* synthetic */ kv2(s93 s93Var, ej6 ej6Var, int i) {
        this.a = (byte) 25;
        this.b = s93Var;
        this.c = ej6Var;
    }

    public /* synthetic */ kv2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
