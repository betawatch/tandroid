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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class sk9 {
    public static final ql6 k = new ql6("RemoteMediaClient", null);
    public final esd c;
    public final on9 d;
    public final l17 e;
    public fyd f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final yj9 b = new yj9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = esd.v;
    }

    public sk9(esd esdVar) {
        on9 on9Var = new on9(this);
        this.d = on9Var;
        this.c = esdVar;
        esdVar.h = new k59((Object) this, (byte) 28);
        esdVar.c = on9Var;
        this.e = new l17(this);
    }

    public static xdb t() {
        xdb xdbVar = new xdb(null, (byte) 1);
        xdbVar.a(new cwd(new Status(17, null, null, null), (byte) 0));
        return xdbVar;
    }

    public static final void x(twd twdVar) {
        try {
            twdVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            twdVar.a(new cwd(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            saf.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            saf.e("Must be called from the main thread.");
            t77 e = e();
            i = e != null ? e.f : 0;
        }
        return i;
    }

    public final o17 c() {
        saf.e("Must be called from the main thread.");
        t77 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (o17) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            saf.e("Must be called from the main thread.");
            t77 t77Var = this.c.f;
            mediaInfo = t77Var == null ? null : t77Var.a;
        }
        return mediaInfo;
    }

    public final t77 e() {
        t77 t77Var;
        synchronized (this.a) {
            saf.e("Must be called from the main thread.");
            t77Var = this.c.f;
        }
        return t77Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            saf.e("Must be called from the main thread.");
            t77 e = e();
            i = e != null ? e.e : 1;
        }
        return i;
    }

    public final long g() {
        long j;
        synchronized (this.a) {
            saf.e("Must be called from the main thread.");
            t77 t77Var = this.c.f;
            MediaInfo mediaInfo = t77Var == null ? null : t77Var.a;
            j = mediaInfo != null ? mediaInfo.e : 0L;
        }
        return j;
    }

    public final boolean h() {
        saf.e("Must be called from the main thread.");
        if (i()) {
            return true;
        }
        saf.e("Must be called from the main thread.");
        t77 e = e();
        return (e != null && e.e == 5) || m() || l() || k();
    }

    public final boolean i() {
        saf.e("Must be called from the main thread.");
        t77 e = e();
        return e != null && e.e == 4;
    }

    public final boolean j() {
        saf.e("Must be called from the main thread.");
        MediaInfo d = d();
        return d != null && d.b == 2;
    }

    public final boolean k() {
        saf.e("Must be called from the main thread.");
        t77 e = e();
        return (e == null || e.x == 0) ? false : true;
    }

    public final boolean l() {
        saf.e("Must be called from the main thread.");
        t77 e = e();
        if (e == null) {
            return false;
        }
        if (e.e != 3) {
            return j() && b() == 2;
        }
        return true;
    }

    public final boolean m() {
        saf.e("Must be called from the main thread.");
        t77 e = e();
        return e != null && e.e == 2;
    }

    public final boolean n() {
        saf.e("Must be called from the main thread.");
        t77 e = e();
        return e != null && e.I;
    }

    public final void o(String str) {
        char c;
        int i;
        t77 t77Var;
        int[] j;
        esd esdVar = this.c;
        atd atdVar = esdVar.o;
        atd atdVar2 = esdVar.n;
        atd atdVar3 = esdVar.j;
        List list = esdVar.d;
        ql6 ql6Var = esdVar.a;
        ql6Var.b("message received: %s", str);
        String str2 = ql6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(TeXSymbolParser.TYPE_ATTR);
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            atdVar3.b(optLong, 2101, esd.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            esdVar.s.b(optLong, 0, null);
                            esdVar.e("QUEUE_ITEMS", jSONObject);
                            if (esdVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                o17[] o17VarArr = new o17[jSONArray.length()];
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    o17VarArr[i2] = new pr4(jSONArray.getJSONObject(i2)).p();
                                }
                                Iterator it = ((sk9) esdVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((rk9) it.next()).k(o17VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, ql6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                ((atd) it2.next()).b(optLong, 2001, esd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            atdVar3.b(optLong, 2100, esd.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                ((atd) it3.next()).b(optLong, 2100, esd.c(jSONObject));
                            }
                            if (esdVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it4 = ((sk9) esdVar.h.b).i.iterator();
                                while (it4.hasNext()) {
                                    ((rk9) it4.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            esdVar.t.b(optLong, 0, null);
                            esdVar.e("QUEUE_CHANGE", jSONObject);
                            if (esdVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = esd.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it5 = ((sk9) esdVar.h.b).i.iterator();
                                                while (it5.hasNext()) {
                                                    ((rk9) it5.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it6 = ((sk9) esdVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((rk9) it6.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = esd.j(jSONObject.getJSONArray("itemIds"));
                                                saf.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray == null) {
                                                    Iterator it7 = ((sk9) esdVar.h.b).i.iterator();
                                                    while (it7.hasNext()) {
                                                        ((rk9) it7.next()).i(j3);
                                                    }
                                                    return;
                                                }
                                                ArrayList c2 = af1.c(j3);
                                                int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                int[] j4 = esd.j(optJSONArray);
                                                saf.h(j4);
                                                ArrayList c3 = af1.c(j4);
                                                Iterator it8 = ((sk9) esdVar.h.b).i.iterator();
                                                while (it8.hasNext()) {
                                                    ((rk9) it8.next()).m(c2, c3, optInt2);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it9 = ((sk9) esdVar.h.b).i.iterator();
                                                while (it9.hasNext()) {
                                                    ((rk9) it9.next()).n(j2);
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
                            Log.w(str2, ql6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            Iterator it10 = list.iterator();
                            while (it10.hasNext()) {
                                ((atd) it10.next()).b(optLong, 2100, esd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = atdVar3.c(optLong);
                                int i3 = ((!atdVar2.d() || atdVar2.c(optLong)) && (!atdVar.d() || atdVar.c(optLong))) ? 0 : 1;
                                if (c4 || (t77Var = esdVar.f) == null) {
                                    t77 t77Var2 = new t77(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    t77Var2.b(jSONObject2, 0);
                                    esdVar.f = t77Var2;
                                    esdVar.e = SystemClock.elapsedRealtime();
                                    i = xw7.K1;
                                } else {
                                    i = t77Var.b(jSONObject2, i3);
                                }
                                if ((i & 1) != 0) {
                                    esdVar.e = SystemClock.elapsedRealtime();
                                    esdVar.i = -1;
                                    esdVar.i();
                                }
                                if ((i & 2) != 0) {
                                    esdVar.e = SystemClock.elapsedRealtime();
                                    esdVar.i();
                                }
                                if ((i & 128) != 0) {
                                    esdVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i & 4) != 0) {
                                    esdVar.f();
                                }
                                if ((i & 8) != 0) {
                                    esdVar.h();
                                }
                                if ((i & 16) != 0) {
                                    esdVar.g();
                                }
                                if ((i & 32) != 0) {
                                    esdVar.e = SystemClock.elapsedRealtime();
                                    k59 k59Var = esdVar.h;
                                    if (k59Var != null) {
                                        sk9 sk9Var = (sk9) k59Var.b;
                                        Iterator it11 = sk9Var.h.iterator();
                                        if (it11.hasNext()) {
                                            throw j47.l(it11);
                                        }
                                        Iterator it12 = sk9Var.i.iterator();
                                        while (it12.hasNext()) {
                                            ((rk9) it12.next()).a();
                                        }
                                    }
                                }
                                if ((i & 64) != 0) {
                                    esdVar.e = SystemClock.elapsedRealtime();
                                    esdVar.i();
                                }
                            } else {
                                esdVar.f = null;
                                esdVar.i();
                                esdVar.f();
                                esdVar.h();
                                esdVar.g();
                            }
                            Iterator it13 = list.iterator();
                            while (it13.hasNext()) {
                                ((atd) it13.next()).b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            esdVar.r.b(optLong, 0, null);
                            esdVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (esdVar.h == null || (j = esd.j(jSONObject.getJSONArray("itemIds"))) == null) {
                                return;
                            }
                            Iterator it14 = ((sk9) esdVar.h.b).i.iterator();
                            while (it14.hasNext()) {
                                ((rk9) it14.next()).i(j);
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
                Log.w(str2, ql6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(rk9 rk9Var) {
        saf.e("Must be called from the main thread.");
        if (rk9Var != null) {
            this.i.add(rk9Var);
        }
    }

    public final BasePendingResult q(b47 b47Var) {
        saf.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        usd usdVar = new usd(this, b47Var, (byte) 2);
        x(usdVar);
        return usdVar;
    }

    public final void r() {
        saf.e("Must be called from the main thread.");
        int f = f();
        if (f == 4 || f == 2) {
            saf.e("Must be called from the main thread.");
            if (w()) {
                x(new cpd(this, (byte) 5));
                return;
            } else {
                t();
                return;
            }
        }
        saf.e("Must be called from the main thread.");
        if (w()) {
            x(new cpd(this, (byte) 6));
        } else {
            t();
        }
    }

    public final int s() {
        o17 c;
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
        fyd fydVar = this.f;
        if (fydVar == null) {
            return;
        }
        saf.e("Must be called from the main thread.");
        String str = this.c.b;
        af1.b(str);
        synchronized (fydVar.D) {
            fydVar.D.put(str, this);
        }
        kwb b = lwb.b();
        b.a = new evd(fydVar, str, this);
        b.d = (char) 8413;
        fydVar.e(1, b.a());
        saf.e("Must be called from the main thread.");
        if (w()) {
            x(new cpd(this, (byte) 0));
        } else {
            t();
        }
    }

    public final void v(fyd fydVar) {
        sk9 sk9Var;
        fyd fydVar2 = this.f;
        if (fydVar2 != fydVar) {
            if (fydVar2 != null) {
                this.c.m();
                this.e.b();
                saf.e("Must be called from the main thread.");
                String str = this.c.b;
                if (TextUtils.isEmpty(str)) {
                    vi6.i("Channel namespace cannot be null or empty");
                    return;
                }
                synchronized (fydVar2.D) {
                    sk9Var = (sk9) fydVar2.D.remove(str);
                }
                kwb b = lwb.b();
                b.a = new evd(fydVar2, sk9Var, str);
                b.d = (char) 8414;
                fydVar2.e(1, b.a());
                this.d.b = null;
                this.b.removeCallbacksAndMessages(null);
            }
            this.f = fydVar;
            if (fydVar != null) {
                this.d.b = fydVar;
            }
        }
    }

    public final boolean w() {
        return this.f != null;
    }
}
