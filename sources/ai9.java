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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ai9 {
    public static final el6 k = new el6("RemoteMediaClient", null);
    public final hbg c;
    public final y7g d;
    public final az6 e;
    public ghg f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final gh9 b = new gh9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = hbg.v;
    }

    public ai9(hbg hbgVar) {
        y7g y7gVar = new y7g(this);
        this.d = y7gVar;
        this.c = hbgVar;
        hbgVar.h = new vrf((Object) this, (byte) 7);
        hbgVar.c = y7gVar;
        az6 az6Var = new az6();
        az6Var.m = DesugarCollections.synchronizedSet(new HashSet());
        az6Var.b = new el6("MediaQueue", null);
        az6Var.c = this;
        az6Var.d = new ArrayList();
        az6Var.e = new SparseIntArray();
        az6Var.g = new ArrayList();
        az6Var.h = new ArrayDeque(20);
        az6Var.i = new gh9(Looper.getMainLooper(), (byte) 3);
        az6Var.j = new r04(az6Var, (byte) 4);
        p(new cdi(az6Var, (byte) 1));
        az6Var.f = new ddi(az6Var);
        az6Var.a = az6Var.e();
        az6Var.d();
        this.e = az6Var;
    }

    public static fab t() {
        fab fabVar = new fab(null, (byte) 1);
        fabVar.a(new bfg(new Status(17, null, null, null), (byte) 0));
        return fabVar;
    }

    public static final void x(sfg sfgVar) {
        try {
            sfgVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            sfgVar.a(new bfg(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            dvh.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            dvh.e("Must be called from the main thread.");
            o67 e = e();
            i = e != null ? e.f : 0;
        }
        return i;
    }

    public final l07 c() {
        dvh.e("Must be called from the main thread.");
        o67 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.R.get(e.x);
        if (num == null) {
            return null;
        }
        return (l07) e.K.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            dvh.e("Must be called from the main thread.");
            o67 o67Var = this.c.f;
            mediaInfo = o67Var == null ? null : o67Var.a;
        }
        return mediaInfo;
    }

    public final o67 e() {
        o67 o67Var;
        synchronized (this.a) {
            dvh.e("Must be called from the main thread.");
            o67Var = this.c.f;
        }
        return o67Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            dvh.e("Must be called from the main thread.");
            o67 e = e();
            i = e != null ? e.e : 1;
        }
        return i;
    }

    public final long g() {
        long j;
        synchronized (this.a) {
            dvh.e("Must be called from the main thread.");
            o67 o67Var = this.c.f;
            MediaInfo mediaInfo = o67Var == null ? null : o67Var.a;
            j = mediaInfo != null ? mediaInfo.e : 0L;
        }
        return j;
    }

    public final boolean h() {
        dvh.e("Must be called from the main thread.");
        if (i()) {
            return true;
        }
        dvh.e("Must be called from the main thread.");
        o67 e = e();
        return (e != null && e.e == 5) || m() || l() || k();
    }

    public final boolean i() {
        dvh.e("Must be called from the main thread.");
        o67 e = e();
        return e != null && e.e == 4;
    }

    public final boolean j() {
        dvh.e("Must be called from the main thread.");
        MediaInfo d = d();
        return d != null && d.b == 2;
    }

    public final boolean k() {
        dvh.e("Must be called from the main thread.");
        o67 e = e();
        return (e == null || e.x == 0) ? false : true;
    }

    public final boolean l() {
        dvh.e("Must be called from the main thread.");
        o67 e = e();
        if (e == null) {
            return false;
        }
        if (e.e != 3) {
            return j() && b() == 2;
        }
        return true;
    }

    public final boolean m() {
        dvh.e("Must be called from the main thread.");
        o67 e = e();
        return e != null && e.e == 2;
    }

    public final boolean n() {
        dvh.e("Must be called from the main thread.");
        o67 e = e();
        return e != null && e.L;
    }

    public final void o(String str) {
        char c;
        int i;
        o67 o67Var;
        int[] j;
        hbg hbgVar = this.c;
        dcg dcgVar = hbgVar.o;
        dcg dcgVar2 = hbgVar.n;
        dcg dcgVar3 = hbgVar.j;
        List list = hbgVar.d;
        el6 el6Var = hbgVar.a;
        el6Var.b("message received: %s", str);
        String str2 = el6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(TeXSymbolParser.TYPE_ATTR);
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            dcgVar3.b(optLong, 2101, hbg.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            hbgVar.s.b(optLong, 0, null);
                            hbgVar.e("QUEUE_ITEMS", jSONObject);
                            if (hbgVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                l07[] l07VarArr = new l07[jSONArray.length()];
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    l07VarArr[i2] = new bf3(jSONArray.getJSONObject(i2)).n();
                                }
                                Iterator it = ((ai9) hbgVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((zh9) it.next()).k(l07VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, el6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                ((dcg) it2.next()).b(optLong, 2001, hbg.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            dcgVar3.b(optLong, 2100, hbg.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                ((dcg) it3.next()).b(optLong, 2100, hbg.c(jSONObject));
                            }
                            if (hbgVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it4 = ((ai9) hbgVar.h.b).i.iterator();
                                while (it4.hasNext()) {
                                    ((zh9) it4.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            hbgVar.t.b(optLong, 0, null);
                            hbgVar.e("QUEUE_CHANGE", jSONObject);
                            if (hbgVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = hbg.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it5 = ((ai9) hbgVar.h.b).i.iterator();
                                                while (it5.hasNext()) {
                                                    ((zh9) it5.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it6 = ((ai9) hbgVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((zh9) it6.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = hbg.j(jSONObject.getJSONArray("itemIds"));
                                                dvh.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray == null) {
                                                    Iterator it7 = ((ai9) hbgVar.h.b).i.iterator();
                                                    while (it7.hasNext()) {
                                                        ((zh9) it7.next()).i(j3);
                                                    }
                                                    return;
                                                }
                                                ArrayList c2 = gf1.c(j3);
                                                int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                int[] j4 = hbg.j(optJSONArray);
                                                dvh.h(j4);
                                                ArrayList c3 = gf1.c(j4);
                                                Iterator it8 = ((ai9) hbgVar.h.b).i.iterator();
                                                while (it8.hasNext()) {
                                                    ((zh9) it8.next()).m(c2, c3, optInt2);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it9 = ((ai9) hbgVar.h.b).i.iterator();
                                                while (it9.hasNext()) {
                                                    ((zh9) it9.next()).n(j2);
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
                            Log.w(str2, el6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            Iterator it10 = list.iterator();
                            while (it10.hasNext()) {
                                ((dcg) it10.next()).b(optLong, 2100, hbg.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = dcgVar3.c(optLong);
                                int i3 = ((!dcgVar2.d() || dcgVar2.c(optLong)) && (!dcgVar.d() || dcgVar.c(optLong))) ? 0 : 1;
                                if (c4 || (o67Var = hbgVar.f) == null) {
                                    o67 o67Var2 = new o67(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    o67Var2.b(jSONObject2, 0);
                                    hbgVar.f = o67Var2;
                                    hbgVar.e = SystemClock.elapsedRealtime();
                                    i = yv7.K1;
                                } else {
                                    i = o67Var.b(jSONObject2, i3);
                                }
                                if ((i & 1) != 0) {
                                    hbgVar.e = SystemClock.elapsedRealtime();
                                    hbgVar.i = -1;
                                    hbgVar.i();
                                }
                                if ((i & 2) != 0) {
                                    hbgVar.e = SystemClock.elapsedRealtime();
                                    hbgVar.i();
                                }
                                if ((i & 128) != 0) {
                                    hbgVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i & 4) != 0) {
                                    hbgVar.f();
                                }
                                if ((i & 8) != 0) {
                                    hbgVar.h();
                                }
                                if ((i & 16) != 0) {
                                    hbgVar.g();
                                }
                                if ((i & 32) != 0) {
                                    hbgVar.e = SystemClock.elapsedRealtime();
                                    vrf vrfVar = hbgVar.h;
                                    if (vrfVar != null) {
                                        ai9 ai9Var = (ai9) vrfVar.b;
                                        Iterator it11 = ai9Var.h.iterator();
                                        if (it11.hasNext()) {
                                            throw ss6.l(it11);
                                        }
                                        Iterator it12 = ai9Var.i.iterator();
                                        while (it12.hasNext()) {
                                            ((zh9) it12.next()).a();
                                        }
                                    }
                                }
                                if ((i & 64) != 0) {
                                    hbgVar.e = SystemClock.elapsedRealtime();
                                    hbgVar.i();
                                }
                            } else {
                                hbgVar.f = null;
                                hbgVar.i();
                                hbgVar.f();
                                hbgVar.h();
                                hbgVar.g();
                            }
                            Iterator it13 = list.iterator();
                            while (it13.hasNext()) {
                                ((dcg) it13.next()).b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            hbgVar.r.b(optLong, 0, null);
                            hbgVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (hbgVar.h == null || (j = hbg.j(jSONObject.getJSONArray("itemIds"))) == null) {
                                return;
                            }
                            Iterator it14 = ((ai9) hbgVar.h.b).i.iterator();
                            while (it14.hasNext()) {
                                ((zh9) it14.next()).i(j);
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
                Log.w(str2, el6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(zh9 zh9Var) {
        dvh.e("Must be called from the main thread.");
        if (zh9Var != null) {
            this.i.add(zh9Var);
        }
    }

    public final BasePendingResult q(x27 x27Var) {
        dvh.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        xbg xbgVar = new xbg(this, x27Var, (byte) 2);
        x(xbgVar);
        return xbgVar;
    }

    public final void r() {
        dvh.e("Must be called from the main thread.");
        int f = f();
        if (f == 4 || f == 2) {
            dvh.e("Must be called from the main thread.");
            if (w()) {
                x(new j8g(this, (byte) 5));
                return;
            } else {
                t();
                return;
            }
        }
        dvh.e("Must be called from the main thread.");
        if (w()) {
            x(new j8g(this, (byte) 6));
        } else {
            t();
        }
    }

    public final int s() {
        l07 c;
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
        ghg ghgVar = this.f;
        if (ghgVar == null) {
            return;
        }
        dvh.e("Must be called from the main thread.");
        String str = this.c.b;
        gf1.b(str);
        synchronized (ghgVar.D) {
            ghgVar.D.put(str, this);
        }
        xee b = yee.b();
        b.a = new geg(ghgVar, str, this);
        b.d = (char) 8413;
        ghgVar.e(1, b.a());
        dvh.e("Must be called from the main thread.");
        if (w()) {
            x(new j8g(this, (byte) 0));
        } else {
            t();
        }
    }

    public final void v(ghg ghgVar) {
        ai9 ai9Var;
        ghg ghgVar2 = this.f;
        if (ghgVar2 != ghgVar) {
            if (ghgVar2 != null) {
                this.c.m();
                this.e.c();
                dvh.e("Must be called from the main thread.");
                String str = this.c.b;
                if (TextUtils.isEmpty(str)) {
                    ji6.l("Channel namespace cannot be null or empty");
                    return;
                }
                synchronized (ghgVar2.D) {
                    ai9Var = (ai9) ghgVar2.D.remove(str);
                }
                xee b = yee.b();
                b.a = new geg(ghgVar2, ai9Var, str);
                b.d = (char) 8414;
                ghgVar2.e(1, b.a());
                this.d.b = null;
                this.b.removeCallbacksAndMessages(null);
            }
            this.f = ghgVar;
            if (ghgVar != null) {
                this.d.b = ghgVar;
            }
        }
    }

    public final boolean w() {
        return this.f != null;
    }
}
