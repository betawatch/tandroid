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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class lq9 {
    public static final pr6 k = new pr6("RemoteMediaClient", null);
    public final j0e c;
    public final x3e d;
    public final q57 e;
    public i6e f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final rp9 b = new rp9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = j0e.v;
    }

    public lq9(j0e j0eVar) {
        x3e x3eVar = new x3e(this);
        this.d = x3eVar;
        this.c = j0eVar;
        j0eVar.h = new mkd((Object) this, (byte) 6);
        j0eVar.c = x3eVar;
        q57 q57Var = new q57();
        q57Var.m = DesugarCollections.synchronizedSet(new HashSet());
        q57Var.b = new pr6("MediaQueue", null);
        q57Var.c = this;
        q57Var.d = new ArrayList();
        q57Var.e = new SparseIntArray();
        q57Var.g = new ArrayList();
        q57Var.h = new ArrayDeque(20);
        q57Var.i = new rp9(Looper.getMainLooper(), (byte) 3);
        q57Var.j = new x34(q57Var, (byte) 4);
        p(new f2g(q57Var, (byte) 1));
        q57Var.f = new g2g(q57Var);
        q57Var.a = q57Var.e();
        q57Var.d();
        this.e = q57Var;
    }

    public static vkb t() {
        vkb vkbVar = new vkb(null, (byte) 1);
        vkbVar.a(new f4e(new Status(17, null, null, null), (byte) 0));
        return vkbVar;
    }

    public static final void x(w4e w4eVar) {
        try {
            w4eVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            w4eVar.a(new f4e(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            rjf.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            rjf.e("Must be called from the main thread.");
            ed7 e = e();
            i = e != null ? e.f : 0;
        }
        return i;
    }

    public final a77 c() {
        rjf.e("Must be called from the main thread.");
        ed7 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.R.get(e.x);
        if (num == null) {
            return null;
        }
        return (a77) e.K.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            rjf.e("Must be called from the main thread.");
            ed7 ed7Var = this.c.f;
            mediaInfo = ed7Var == null ? null : ed7Var.a;
        }
        return mediaInfo;
    }

    public final ed7 e() {
        ed7 ed7Var;
        synchronized (this.a) {
            rjf.e("Must be called from the main thread.");
            ed7Var = this.c.f;
        }
        return ed7Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            rjf.e("Must be called from the main thread.");
            ed7 e = e();
            i = e != null ? e.e : 1;
        }
        return i;
    }

    public final long g() {
        long j;
        synchronized (this.a) {
            rjf.e("Must be called from the main thread.");
            ed7 ed7Var = this.c.f;
            MediaInfo mediaInfo = ed7Var == null ? null : ed7Var.a;
            j = mediaInfo != null ? mediaInfo.e : 0L;
        }
        return j;
    }

    public final boolean h() {
        rjf.e("Must be called from the main thread.");
        if (i()) {
            return true;
        }
        rjf.e("Must be called from the main thread.");
        ed7 e = e();
        return (e != null && e.e == 5) || m() || l() || k();
    }

    public final boolean i() {
        rjf.e("Must be called from the main thread.");
        ed7 e = e();
        return e != null && e.e == 4;
    }

    public final boolean j() {
        rjf.e("Must be called from the main thread.");
        MediaInfo d = d();
        return d != null && d.b == 2;
    }

    public final boolean k() {
        rjf.e("Must be called from the main thread.");
        ed7 e = e();
        return (e == null || e.x == 0) ? false : true;
    }

    public final boolean l() {
        rjf.e("Must be called from the main thread.");
        ed7 e = e();
        if (e == null) {
            return false;
        }
        if (e.e != 3) {
            return j() && b() == 2;
        }
        return true;
    }

    public final boolean m() {
        rjf.e("Must be called from the main thread.");
        ed7 e = e();
        return e != null && e.e == 2;
    }

    public final boolean n() {
        rjf.e("Must be called from the main thread.");
        ed7 e = e();
        return e != null && e.L;
    }

    public final void o(String str) {
        char c;
        int i;
        ed7 ed7Var;
        int[] j;
        j0e j0eVar = this.c;
        f1e f1eVar = j0eVar.o;
        f1e f1eVar2 = j0eVar.n;
        f1e f1eVar3 = j0eVar.j;
        List list = j0eVar.d;
        pr6 pr6Var = j0eVar.a;
        pr6Var.b("message received: %s", str);
        String str2 = pr6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(TeXSymbolParser.TYPE_ATTR);
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            f1eVar3.b(optLong, 2101, j0e.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            j0eVar.s.b(optLong, 0, null);
                            j0eVar.e("QUEUE_ITEMS", jSONObject);
                            if (j0eVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                a77[] a77VarArr = new a77[jSONArray.length()];
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    a77VarArr[i2] = new sp4(jSONArray.getJSONObject(i2)).x();
                                }
                                Iterator it = ((lq9) j0eVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((kq9) it.next()).k(a77VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, pr6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                ((f1e) it2.next()).b(optLong, 2001, j0e.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            f1eVar3.b(optLong, 2100, j0e.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                ((f1e) it3.next()).b(optLong, 2100, j0e.c(jSONObject));
                            }
                            if (j0eVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it4 = ((lq9) j0eVar.h.b).i.iterator();
                                while (it4.hasNext()) {
                                    ((kq9) it4.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            j0eVar.t.b(optLong, 0, null);
                            j0eVar.e("QUEUE_CHANGE", jSONObject);
                            if (j0eVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = j0e.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it5 = ((lq9) j0eVar.h.b).i.iterator();
                                                while (it5.hasNext()) {
                                                    ((kq9) it5.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it6 = ((lq9) j0eVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((kq9) it6.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = j0e.j(jSONObject.getJSONArray("itemIds"));
                                                rjf.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray == null) {
                                                    Iterator it7 = ((lq9) j0eVar.h.b).i.iterator();
                                                    while (it7.hasNext()) {
                                                        ((kq9) it7.next()).i(j3);
                                                    }
                                                    return;
                                                }
                                                ArrayList c2 = tg1.c(j3);
                                                int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                int[] j4 = j0e.j(optJSONArray);
                                                rjf.h(j4);
                                                ArrayList c3 = tg1.c(j4);
                                                Iterator it8 = ((lq9) j0eVar.h.b).i.iterator();
                                                while (it8.hasNext()) {
                                                    ((kq9) it8.next()).m(c2, c3, optInt2);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it9 = ((lq9) j0eVar.h.b).i.iterator();
                                                while (it9.hasNext()) {
                                                    ((kq9) it9.next()).n(j2);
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
                            Log.w(str2, pr6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            Iterator it10 = list.iterator();
                            while (it10.hasNext()) {
                                ((f1e) it10.next()).b(optLong, 2100, j0e.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = f1eVar3.c(optLong);
                                int i3 = ((!f1eVar2.d() || f1eVar2.c(optLong)) && (!f1eVar.d() || f1eVar.c(optLong))) ? 0 : 1;
                                if (c4 || (ed7Var = j0eVar.f) == null) {
                                    ed7 ed7Var2 = new ed7(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    ed7Var2.b(jSONObject2, 0);
                                    j0eVar.f = ed7Var2;
                                    j0eVar.e = SystemClock.elapsedRealtime();
                                    i = v28.K1;
                                } else {
                                    i = ed7Var.b(jSONObject2, i3);
                                }
                                if ((i & 1) != 0) {
                                    j0eVar.e = SystemClock.elapsedRealtime();
                                    j0eVar.i = -1;
                                    j0eVar.i();
                                }
                                if ((i & 2) != 0) {
                                    j0eVar.e = SystemClock.elapsedRealtime();
                                    j0eVar.i();
                                }
                                if ((i & 128) != 0) {
                                    j0eVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i & 4) != 0) {
                                    j0eVar.f();
                                }
                                if ((i & 8) != 0) {
                                    j0eVar.h();
                                }
                                if ((i & 16) != 0) {
                                    j0eVar.g();
                                }
                                if ((i & 32) != 0) {
                                    j0eVar.e = SystemClock.elapsedRealtime();
                                    mkd mkdVar = j0eVar.h;
                                    if (mkdVar != null) {
                                        lq9 lq9Var = (lq9) mkdVar.b;
                                        Iterator it11 = lq9Var.h.iterator();
                                        if (it11.hasNext()) {
                                            throw jz6.k(it11);
                                        }
                                        Iterator it12 = lq9Var.i.iterator();
                                        while (it12.hasNext()) {
                                            ((kq9) it12.next()).a();
                                        }
                                    }
                                }
                                if ((i & 64) != 0) {
                                    j0eVar.e = SystemClock.elapsedRealtime();
                                    j0eVar.i();
                                }
                            } else {
                                j0eVar.f = null;
                                j0eVar.i();
                                j0eVar.f();
                                j0eVar.h();
                                j0eVar.g();
                            }
                            Iterator it13 = list.iterator();
                            while (it13.hasNext()) {
                                ((f1e) it13.next()).b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            j0eVar.r.b(optLong, 0, null);
                            j0eVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (j0eVar.h == null || (j = j0e.j(jSONObject.getJSONArray("itemIds"))) == null) {
                                return;
                            }
                            Iterator it14 = ((lq9) j0eVar.h.b).i.iterator();
                            while (it14.hasNext()) {
                                ((kq9) it14.next()).i(j);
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
                Log.w(str2, pr6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(kq9 kq9Var) {
        rjf.e("Must be called from the main thread.");
        if (kq9Var != null) {
            this.i.add(kq9Var);
        }
    }

    public final BasePendingResult q(n97 n97Var) {
        rjf.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        z0e z0eVar = new z0e(this, n97Var, (byte) 2);
        x(z0eVar);
        return z0eVar;
    }

    public final void r() {
        rjf.e("Must be called from the main thread.");
        int f = f();
        if (f == 4 || f == 2) {
            rjf.e("Must be called from the main thread.");
            if (w()) {
                x(new mxd(this, (byte) 5));
                return;
            } else {
                t();
                return;
            }
        }
        rjf.e("Must be called from the main thread.");
        if (w()) {
            x(new mxd(this, (byte) 6));
        } else {
            t();
        }
    }

    public final int s() {
        a77 c;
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
        i6e i6eVar = this.f;
        if (i6eVar == null) {
            return;
        }
        rjf.e("Must be called from the main thread.");
        String str = this.c.b;
        tg1.b(str);
        synchronized (i6eVar.D) {
            i6eVar.D.put(str, this);
        }
        z2c b = a3c.b();
        b.a = new i3e(i6eVar, str, this);
        b.d = (char) 8413;
        i6eVar.e(1, b.a());
        rjf.e("Must be called from the main thread.");
        if (w()) {
            x(new mxd(this, (byte) 0));
        } else {
            t();
        }
    }

    public final void v(i6e i6eVar) {
        lq9 lq9Var;
        i6e i6eVar2 = this.f;
        if (i6eVar2 != i6eVar) {
            if (i6eVar2 != null) {
                this.c.m();
                this.e.c();
                rjf.e("Must be called from the main thread.");
                String str = this.c.b;
                if (TextUtils.isEmpty(str)) {
                    to6.k("Channel namespace cannot be null or empty");
                    return;
                }
                synchronized (i6eVar2.D) {
                    lq9Var = (lq9) i6eVar2.D.remove(str);
                }
                z2c b = a3c.b();
                b.a = new i3e(i6eVar2, lq9Var, str);
                b.d = (char) 8414;
                i6eVar2.e(1, b.a());
                this.d.b = null;
                this.b.removeCallbacksAndMessages(null);
            }
            this.f = i6eVar;
            if (i6eVar != null) {
                this.d.b = i6eVar;
            }
        }
    }

    public final boolean w() {
        return this.f != null;
    }
}
