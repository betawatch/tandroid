// default package

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pa9 {
    public static final dg6 k = new dg6("RemoteMediaClient", null);
    public final lmg c;
    public final mlf d;
    public final cu6 e;
    public isg f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final v99 b = new v99(Looper.getMainLooper(), (byte) 3);

    static {
        String str = lmg.v;
    }

    public pa9(lmg lmgVar) {
        mlf mlfVar = new mlf(this);
        this.d = mlfVar;
        this.c = lmgVar;
        lmgVar.h = new pqf((Object) this, (byte) 8);
        lmgVar.c = mlfVar;
        cu6 cu6Var = new cu6();
        cu6Var.m = DesugarCollections.synchronizedSet(new HashSet());
        cu6Var.b = new dg6("MediaQueue", null);
        cu6Var.c = this;
        cu6Var.d = new ArrayList();
        cu6Var.e = new SparseIntArray();
        cu6Var.g = new ArrayList();
        cu6Var.h = new ArrayDeque(20);
        cu6Var.i = new v99(Looper.getMainLooper(), (byte) 3);
        cu6Var.j = new ox3(cu6Var, (byte) 3);
        p(new aoi(cu6Var, (byte) 1));
        cu6Var.f = new boi(cu6Var);
        cu6Var.a = cu6Var.e();
        cu6Var.d();
        this.e = cu6Var;
    }

    public static yza t() {
        yza yzaVar = new yza(null, (byte) 1);
        yzaVar.a(new fqg(new Status(17, null, null, null), (byte) 0));
        return yzaVar;
    }

    public static final void x(wqg wqgVar) {
        try {
            wqgVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            wqgVar.a(new fqg(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            c7i.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            c7i.e("Must be called from the main thread.");
            q17 e = e();
            i = e != null ? e.f : 0;
        }
        return i;
    }

    public final nv6 c() {
        c7i.e("Must be called from the main thread.");
        q17 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.R.get(e.x);
        if (num == null) {
            return null;
        }
        return (nv6) e.K.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            c7i.e("Must be called from the main thread.");
            q17 q17Var = this.c.f;
            mediaInfo = q17Var == null ? null : q17Var.a;
        }
        return mediaInfo;
    }

    public final q17 e() {
        q17 q17Var;
        synchronized (this.a) {
            c7i.e("Must be called from the main thread.");
            q17Var = this.c.f;
        }
        return q17Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            c7i.e("Must be called from the main thread.");
            q17 e = e();
            i = e != null ? e.e : 1;
        }
        return i;
    }

    public final long g() {
        long j;
        synchronized (this.a) {
            c7i.e("Must be called from the main thread.");
            q17 q17Var = this.c.f;
            MediaInfo mediaInfo = q17Var == null ? null : q17Var.a;
            j = mediaInfo != null ? mediaInfo.e : 0L;
        }
        return j;
    }

    public final boolean h() {
        c7i.e("Must be called from the main thread.");
        if (i()) {
            return true;
        }
        c7i.e("Must be called from the main thread.");
        q17 e = e();
        return (e != null && e.e == 5) || m() || l() || k();
    }

    public final boolean i() {
        c7i.e("Must be called from the main thread.");
        q17 e = e();
        return e != null && e.e == 4;
    }

    public final boolean j() {
        c7i.e("Must be called from the main thread.");
        MediaInfo d = d();
        return d != null && d.b == 2;
    }

    public final boolean k() {
        c7i.e("Must be called from the main thread.");
        q17 e = e();
        return (e == null || e.x == 0) ? false : true;
    }

    public final boolean l() {
        c7i.e("Must be called from the main thread.");
        q17 e = e();
        if (e == null) {
            return false;
        }
        if (e.e != 3) {
            return j() && b() == 2;
        }
        return true;
    }

    public final boolean m() {
        c7i.e("Must be called from the main thread.");
        q17 e = e();
        return e != null && e.e == 2;
    }

    public final boolean n() {
        c7i.e("Must be called from the main thread.");
        q17 e = e();
        return e != null && e.L;
    }

    public final void o(String str) {
        char c;
        int i;
        q17 q17Var;
        int[] j;
        lmg lmgVar = this.c;
        hng hngVar = lmgVar.o;
        hng hngVar2 = lmgVar.n;
        hng hngVar3 = lmgVar.j;
        List list = lmgVar.d;
        dg6 dg6Var = lmgVar.a;
        dg6Var.b("message received: %s", str);
        String str2 = dg6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(TeXSymbolParser.TYPE_ATTR);
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            hngVar3.b(optLong, 2101, lmg.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            lmgVar.s.b(optLong, 0, null);
                            lmgVar.e("QUEUE_ITEMS", jSONObject);
                            if (lmgVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                nv6[] nv6VarArr = new nv6[jSONArray.length()];
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    nv6VarArr[i2] = new mq6(jSONArray.getJSONObject(i2)).t();
                                }
                                Iterator it = ((pa9) lmgVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((oa9) it.next()).k(nv6VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, dg6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                ((hng) it2.next()).b(optLong, 2001, lmg.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            hngVar3.b(optLong, 2100, lmg.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                ((hng) it3.next()).b(optLong, 2100, lmg.c(jSONObject));
                            }
                            if (lmgVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it4 = ((pa9) lmgVar.h.b).i.iterator();
                                while (it4.hasNext()) {
                                    ((oa9) it4.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            lmgVar.t.b(optLong, 0, null);
                            lmgVar.e("QUEUE_CHANGE", jSONObject);
                            if (lmgVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = lmg.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it5 = ((pa9) lmgVar.h.b).i.iterator();
                                                while (it5.hasNext()) {
                                                    ((oa9) it5.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it6 = ((pa9) lmgVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((oa9) it6.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = lmg.j(jSONObject.getJSONArray("itemIds"));
                                                c7i.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray == null) {
                                                    Iterator it7 = ((pa9) lmgVar.h.b).i.iterator();
                                                    while (it7.hasNext()) {
                                                        ((oa9) it7.next()).i(j3);
                                                    }
                                                    return;
                                                }
                                                ArrayList c2 = me1.c(j3);
                                                int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                int[] j4 = lmg.j(optJSONArray);
                                                c7i.h(j4);
                                                ArrayList c3 = me1.c(j4);
                                                Iterator it8 = ((pa9) lmgVar.h.b).i.iterator();
                                                while (it8.hasNext()) {
                                                    ((oa9) it8.next()).m(c2, c3, optInt2);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it9 = ((pa9) lmgVar.h.b).i.iterator();
                                                while (it9.hasNext()) {
                                                    ((oa9) it9.next()).n(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 431600379:
                        if (string.equals("INVALID_PLAYER_STATE")) {
                            Log.w(str2, dg6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            Iterator it10 = list.iterator();
                            while (it10.hasNext()) {
                                ((hng) it10.next()).b(optLong, 2100, lmg.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = hngVar3.c(optLong);
                                int i3 = ((!hngVar2.d() || hngVar2.c(optLong)) && (!hngVar.d() || hngVar.c(optLong))) ? 0 : 1;
                                if (c4 || (q17Var = lmgVar.f) == null) {
                                    q17 q17Var2 = new q17(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    q17Var2.b(jSONObject2, 0);
                                    lmgVar.f = q17Var2;
                                    lmgVar.e = SystemClock.elapsedRealtime();
                                    i = jq7.K1;
                                } else {
                                    i = q17Var.b(jSONObject2, i3);
                                }
                                if ((i & 1) != 0) {
                                    lmgVar.e = SystemClock.elapsedRealtime();
                                    lmgVar.i = -1;
                                    lmgVar.i();
                                }
                                if ((i & 2) != 0) {
                                    lmgVar.e = SystemClock.elapsedRealtime();
                                    lmgVar.i();
                                }
                                if ((i & 128) != 0) {
                                    lmgVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i & 4) != 0) {
                                    lmgVar.f();
                                }
                                if ((i & 8) != 0) {
                                    lmgVar.h();
                                }
                                if ((i & 16) != 0) {
                                    lmgVar.g();
                                }
                                if ((i & 32) != 0) {
                                    lmgVar.e = SystemClock.elapsedRealtime();
                                    pqf pqfVar = lmgVar.h;
                                    if (pqfVar != null) {
                                        pa9 pa9Var = (pa9) pqfVar.b;
                                        Iterator it11 = pa9Var.h.iterator();
                                        if (it11.hasNext()) {
                                            throw tm6.m(it11);
                                        }
                                        Iterator it12 = pa9Var.i.iterator();
                                        while (it12.hasNext()) {
                                            ((oa9) it12.next()).a();
                                        }
                                    }
                                }
                                if ((i & 64) != 0) {
                                    lmgVar.e = SystemClock.elapsedRealtime();
                                    lmgVar.i();
                                }
                            } else {
                                lmgVar.f = null;
                                lmgVar.i();
                                lmgVar.f();
                                lmgVar.h();
                                lmgVar.g();
                            }
                            Iterator it13 = list.iterator();
                            while (it13.hasNext()) {
                                ((hng) it13.next()).b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            lmgVar.r.b(optLong, 0, null);
                            lmgVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (lmgVar.h == null || (j = lmg.j(jSONObject.getJSONArray("itemIds"))) == null) {
                                return;
                            }
                            Iterator it14 = ((pa9) lmgVar.h.b).i.iterator();
                            while (it14.hasNext()) {
                                ((oa9) it14.next()).i(j);
                            }
                            return;
                        }
                        return;
                    default:
                        return;
                }
            } catch (JSONException e) {
                e = e;
                Object[] objArr = new Object[2];
                objArr[0] = e.getMessage();
                objArr[c] = str;
                Log.w(str2, dg6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(oa9 oa9Var) {
        c7i.e("Must be called from the main thread.");
        if (oa9Var != null) {
            this.i.add(oa9Var);
        }
    }

    public final BasePendingResult q(zx6 zx6Var) {
        c7i.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        bng bngVar = new bng(this, zx6Var, (byte) 2);
        x(bngVar);
        return bngVar;
    }

    public final void r() {
        c7i.e("Must be called from the main thread.");
        int f = f();
        if (f == 4 || f == 2) {
            c7i.e("Must be called from the main thread.");
            if (w()) {
                x(new mjg(this, (byte) 5));
                return;
            } else {
                t();
                return;
            }
        }
        c7i.e("Must be called from the main thread.");
        if (w()) {
            x(new mjg(this, (byte) 6));
        } else {
            t();
        }
    }

    public final int s() {
        nv6 c;
        if (d() != null && h()) {
            if (i()) {
                return 6;
            }
            if (m()) {
                return 3;
            }
            if (l()) {
                return 2;
            }
            if (k() && (c = c()) != null && c.a != null) {
                return 6;
            }
        }
        return 0;
    }

    public final void u() {
        isg isgVar = this.f;
        if (isgVar == null) {
            return;
        }
        c7i.e("Must be called from the main thread.");
        String str = this.c.b;
        me1.b(str);
        synchronized (isgVar.D) {
            isgVar.D.put(str, this);
        }
        bre b = cre.b();
        b.a = new kpg(isgVar, str, this);
        b.d = (char) 8413;
        isgVar.e(1, b.a());
        c7i.e("Must be called from the main thread.");
        if (w()) {
            x(new mjg(this, (byte) 0));
        } else {
            t();
        }
    }

    public final void v(isg isgVar) {
        pa9 pa9Var;
        isg isgVar2 = this.f;
        if (isgVar2 != isgVar) {
            if (isgVar2 != null) {
                this.c.m();
                this.e.c();
                c7i.e("Must be called from the main thread.");
                String str = this.c.b;
                if (TextUtils.isEmpty(str)) {
                    ld6.l("Channel namespace cannot be null or empty");
                    return;
                }
                synchronized (isgVar2.D) {
                    pa9Var = (pa9) isgVar2.D.remove(str);
                }
                bre b = cre.b();
                b.a = new kpg(isgVar2, pa9Var, str);
                b.d = (char) 8414;
                isgVar2.e(1, b.a());
                this.d.b = null;
                this.b.removeCallbacksAndMessages(null);
            }
            this.f = isgVar;
            if (isgVar != null) {
                this.d.b = isgVar;
            }
        }
    }

    public final boolean w() {
        return this.f != null;
    }
}
