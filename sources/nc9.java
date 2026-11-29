// default package

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class nc9 {
    public static final hg6 k = new hg6("RemoteMediaClient", null);
    public final ahd c;
    public final gq9 d;
    public final zv6 e;
    public and f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final tb9 b = new tb9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = ahd.v;
    }

    public nc9(ahd ahdVar) {
        gq9 gq9Var = new gq9(this);
        this.d = gq9Var;
        this.c = ahdVar;
        ahdVar.h = new ha9((Object) this, (byte) 26);
        ahdVar.c = gq9Var;
        this.e = new zv6(this);
    }

    public static y4b t() {
        y4b y4bVar = new y4b(null, (byte) 1);
        y4bVar.a(new xkd(new Status(17, null, null, null), (byte) 0));
        return y4bVar;
    }

    public static final void x(old oldVar) {
        try {
            oldVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            oldVar.a(new xkd(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            hze.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            hze.e("Must be called from the main thread.");
            g27 e = e();
            i = e != null ? e.f : 0;
        }
        return i;
    }

    public final cw6 c() {
        hze.e("Must be called from the main thread.");
        g27 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (cw6) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            hze.e("Must be called from the main thread.");
            g27 g27Var = this.c.f;
            mediaInfo = g27Var == null ? null : g27Var.a;
        }
        return mediaInfo;
    }

    public final g27 e() {
        g27 g27Var;
        synchronized (this.a) {
            hze.e("Must be called from the main thread.");
            g27Var = this.c.f;
        }
        return g27Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            hze.e("Must be called from the main thread.");
            g27 e = e();
            i = e != null ? e.e : 1;
        }
        return i;
    }

    public final long g() {
        long j;
        synchronized (this.a) {
            hze.e("Must be called from the main thread.");
            g27 g27Var = this.c.f;
            MediaInfo mediaInfo = g27Var == null ? null : g27Var.a;
            j = mediaInfo != null ? mediaInfo.e : 0L;
        }
        return j;
    }

    public final boolean h() {
        hze.e("Must be called from the main thread.");
        if (i()) {
            return true;
        }
        hze.e("Must be called from the main thread.");
        g27 e = e();
        return (e != null && e.e == 5) || m() || l() || k();
    }

    public final boolean i() {
        hze.e("Must be called from the main thread.");
        g27 e = e();
        return e != null && e.e == 4;
    }

    public final boolean j() {
        hze.e("Must be called from the main thread.");
        MediaInfo d = d();
        return d != null && d.b == 2;
    }

    public final boolean k() {
        hze.e("Must be called from the main thread.");
        g27 e = e();
        return (e == null || e.x == 0) ? false : true;
    }

    public final boolean l() {
        hze.e("Must be called from the main thread.");
        g27 e = e();
        if (e == null) {
            return false;
        }
        if (e.e != 3) {
            return j() && b() == 2;
        }
        return true;
    }

    public final boolean m() {
        hze.e("Must be called from the main thread.");
        g27 e = e();
        return e != null && e.e == 2;
    }

    public final boolean n() {
        hze.e("Must be called from the main thread.");
        g27 e = e();
        return e != null && e.I;
    }

    public final void o(String str) {
        char c;
        int i;
        g27 g27Var;
        int[] j;
        ahd ahdVar = this.c;
        whd whdVar = ahdVar.o;
        whd whdVar2 = ahdVar.n;
        whd whdVar3 = ahdVar.j;
        List list = ahdVar.d;
        hg6 hg6Var = ahdVar.a;
        hg6Var.b("message received: %s", str);
        String str2 = hg6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(TeXSymbolParser.TYPE_ATTR);
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            whdVar3.b(optLong, 2101, ahd.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            ahdVar.s.b(optLong, 0, null);
                            ahdVar.e("QUEUE_ITEMS", jSONObject);
                            if (ahdVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                cw6[] cw6VarArr = new cw6[jSONArray.length()];
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    cw6VarArr[i2] = new dj4(jSONArray.getJSONObject(i2)).G();
                                }
                                Iterator it = ((nc9) ahdVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((mc9) it.next()).k(cw6VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, hg6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                ((whd) it2.next()).b(optLong, 2001, ahd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            whdVar3.b(optLong, 2100, ahd.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                ((whd) it3.next()).b(optLong, 2100, ahd.c(jSONObject));
                            }
                            if (ahdVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it4 = ((nc9) ahdVar.h.b).i.iterator();
                                while (it4.hasNext()) {
                                    ((mc9) it4.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            ahdVar.t.b(optLong, 0, null);
                            ahdVar.e("QUEUE_CHANGE", jSONObject);
                            if (ahdVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = ahd.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it5 = ((nc9) ahdVar.h.b).i.iterator();
                                                while (it5.hasNext()) {
                                                    ((mc9) it5.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it6 = ((nc9) ahdVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((mc9) it6.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = ahd.j(jSONObject.getJSONArray("itemIds"));
                                                hze.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray == null) {
                                                    Iterator it7 = ((nc9) ahdVar.h.b).i.iterator();
                                                    while (it7.hasNext()) {
                                                        ((mc9) it7.next()).i(j3);
                                                    }
                                                    return;
                                                }
                                                ArrayList c2 = re1.c(j3);
                                                int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                int[] j4 = ahd.j(optJSONArray);
                                                hze.h(j4);
                                                ArrayList c3 = re1.c(j4);
                                                Iterator it8 = ((nc9) ahdVar.h.b).i.iterator();
                                                while (it8.hasNext()) {
                                                    ((mc9) it8.next()).m(c2, c3, optInt2);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it9 = ((nc9) ahdVar.h.b).i.iterator();
                                                while (it9.hasNext()) {
                                                    ((mc9) it9.next()).n(j2);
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
                            Log.w(str2, hg6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            Iterator it10 = list.iterator();
                            while (it10.hasNext()) {
                                ((whd) it10.next()).b(optLong, 2100, ahd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = whdVar3.c(optLong);
                                int i3 = ((!whdVar2.d() || whdVar2.c(optLong)) && (!whdVar.d() || whdVar.c(optLong))) ? 0 : 1;
                                if (c4 || (g27Var = ahdVar.f) == null) {
                                    g27 g27Var2 = new g27(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    g27Var2.b(jSONObject2, 0);
                                    ahdVar.f = g27Var2;
                                    ahdVar.e = SystemClock.elapsedRealtime();
                                    i = op7.K1;
                                } else {
                                    i = g27Var.b(jSONObject2, i3);
                                }
                                if ((i & 1) != 0) {
                                    ahdVar.e = SystemClock.elapsedRealtime();
                                    ahdVar.i = -1;
                                    ahdVar.i();
                                }
                                if ((i & 2) != 0) {
                                    ahdVar.e = SystemClock.elapsedRealtime();
                                    ahdVar.i();
                                }
                                if ((i & 128) != 0) {
                                    ahdVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i & 4) != 0) {
                                    ahdVar.f();
                                }
                                if ((i & 8) != 0) {
                                    ahdVar.h();
                                }
                                if ((i & 16) != 0) {
                                    ahdVar.g();
                                }
                                if ((i & 32) != 0) {
                                    ahdVar.e = SystemClock.elapsedRealtime();
                                    ha9 ha9Var = ahdVar.h;
                                    if (ha9Var != null) {
                                        nc9 nc9Var = (nc9) ha9Var.b;
                                        Iterator it11 = nc9Var.h.iterator();
                                        if (it11.hasNext()) {
                                            throw ow6.l(it11);
                                        }
                                        Iterator it12 = nc9Var.i.iterator();
                                        while (it12.hasNext()) {
                                            ((mc9) it12.next()).a();
                                        }
                                    }
                                }
                                if ((i & 64) != 0) {
                                    ahdVar.e = SystemClock.elapsedRealtime();
                                    ahdVar.i();
                                }
                            } else {
                                ahdVar.f = null;
                                ahdVar.i();
                                ahdVar.f();
                                ahdVar.h();
                                ahdVar.g();
                            }
                            Iterator it13 = list.iterator();
                            while (it13.hasNext()) {
                                ((whd) it13.next()).b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            ahdVar.r.b(optLong, 0, null);
                            ahdVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (ahdVar.h == null || (j = ahd.j(jSONObject.getJSONArray("itemIds"))) == null) {
                                return;
                            }
                            Iterator it14 = ((nc9) ahdVar.h.b).i.iterator();
                            while (it14.hasNext()) {
                                ((mc9) it14.next()).i(j);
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
                Log.w(str2, hg6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(mc9 mc9Var) {
        hze.e("Must be called from the main thread.");
        if (mc9Var != null) {
            this.i.add(mc9Var);
        }
    }

    public final BasePendingResult q(py6 py6Var) {
        hze.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        qhd qhdVar = new qhd(this, py6Var, (byte) 2);
        x(qhdVar);
        return qhdVar;
    }

    public final void r() {
        hze.e("Must be called from the main thread.");
        int f = f();
        if (f == 4 || f == 2) {
            hze.e("Must be called from the main thread.");
            if (w()) {
                x(new zdd(this, (byte) 5));
                return;
            } else {
                t();
                return;
            }
        }
        hze.e("Must be called from the main thread.");
        if (w()) {
            x(new zdd(this, (byte) 6));
        } else {
            t();
        }
    }

    public final int s() {
        cw6 c;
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
        and andVar = this.f;
        if (andVar == null) {
            return;
        }
        hze.e("Must be called from the main thread.");
        String str = this.c.b;
        re1.b(str);
        synchronized (andVar.D) {
            andVar.D.put(str, this);
        }
        xmb b = ymb.b();
        b.a = new akd(andVar, str, this);
        b.d = (char) 8413;
        andVar.e(1, b.a());
        hze.e("Must be called from the main thread.");
        if (w()) {
            x(new zdd(this, (byte) 0));
        } else {
            t();
        }
    }

    public final void v(and andVar) {
        nc9 nc9Var;
        and andVar2 = this.f;
        if (andVar2 != andVar) {
            if (andVar2 != null) {
                this.c.m();
                this.e.b();
                hze.e("Must be called from the main thread.");
                String str = this.c.b;
                if (TextUtils.isEmpty(str)) {
                    no5.i("Channel namespace cannot be null or empty");
                    return;
                }
                synchronized (andVar2.D) {
                    nc9Var = (nc9) andVar2.D.remove(str);
                }
                xmb b = ymb.b();
                b.a = new akd(andVar2, nc9Var, str);
                b.d = (char) 8414;
                andVar2.e(1, b.a());
                this.d.b = null;
                this.b.removeCallbacksAndMessages(null);
            }
            this.f = andVar;
            if (andVar != null) {
                this.d.b = andVar;
            }
        }
    }

    public final boolean w() {
        return this.f != null;
    }
}
