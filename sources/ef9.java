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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ef9 {
    public static final ii6 k = new ii6("RemoteMediaClient", null);
    public final jkd c;
    public final xs9 d;
    public final xx6 e;
    public kqd f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final ke9 b = new ke9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = jkd.v;
    }

    public ef9(jkd jkdVar) {
        xs9 xs9Var = new xs9(this);
        this.d = xs9Var;
        this.c = jkdVar;
        jkdVar.h = new fw8((Object) this, (byte) 29);
        jkdVar.c = xs9Var;
        this.e = new xx6(this);
    }

    public static w7b t() {
        w7b w7bVar = new w7b(null, (byte) 1);
        w7bVar.a(new hod(new Status(17, null, null, null), (byte) 0));
        return w7bVar;
    }

    public static final void x(yod yodVar) {
        try {
            yodVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            yodVar.a(new hod(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            u2f.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            u2f.e("Must be called from the main thread.");
            f47 e = e();
            i = e != null ? e.f : 0;
        }
        return i;
    }

    public final ay6 c() {
        u2f.e("Must be called from the main thread.");
        f47 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (ay6) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            u2f.e("Must be called from the main thread.");
            f47 f47Var = this.c.f;
            mediaInfo = f47Var == null ? null : f47Var.a;
        }
        return mediaInfo;
    }

    public final f47 e() {
        f47 f47Var;
        synchronized (this.a) {
            u2f.e("Must be called from the main thread.");
            f47Var = this.c.f;
        }
        return f47Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            u2f.e("Must be called from the main thread.");
            f47 e = e();
            i = e != null ? e.e : 1;
        }
        return i;
    }

    public final long g() {
        long j;
        synchronized (this.a) {
            u2f.e("Must be called from the main thread.");
            f47 f47Var = this.c.f;
            MediaInfo mediaInfo = f47Var == null ? null : f47Var.a;
            j = mediaInfo != null ? mediaInfo.e : 0L;
        }
        return j;
    }

    public final boolean h() {
        u2f.e("Must be called from the main thread.");
        if (i()) {
            return true;
        }
        u2f.e("Must be called from the main thread.");
        f47 e = e();
        return (e != null && e.e == 5) || m() || l() || k();
    }

    public final boolean i() {
        u2f.e("Must be called from the main thread.");
        f47 e = e();
        return e != null && e.e == 4;
    }

    public final boolean j() {
        u2f.e("Must be called from the main thread.");
        MediaInfo d = d();
        return d != null && d.b == 2;
    }

    public final boolean k() {
        u2f.e("Must be called from the main thread.");
        f47 e = e();
        return (e == null || e.x == 0) ? false : true;
    }

    public final boolean l() {
        u2f.e("Must be called from the main thread.");
        f47 e = e();
        if (e == null) {
            return false;
        }
        if (e.e != 3) {
            return j() && b() == 2;
        }
        return true;
    }

    public final boolean m() {
        u2f.e("Must be called from the main thread.");
        f47 e = e();
        return e != null && e.e == 2;
    }

    public final boolean n() {
        u2f.e("Must be called from the main thread.");
        f47 e = e();
        return e != null && e.I;
    }

    public final void o(String str) {
        char c;
        int i;
        f47 f47Var;
        int[] j;
        jkd jkdVar = this.c;
        fld fldVar = jkdVar.o;
        fld fldVar2 = jkdVar.n;
        fld fldVar3 = jkdVar.j;
        List list = jkdVar.d;
        ii6 ii6Var = jkdVar.a;
        ii6Var.b("message received: %s", str);
        String str2 = ii6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(TeXSymbolParser.TYPE_ATTR);
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            fldVar3.b(optLong, 2101, jkd.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            jkdVar.s.b(optLong, 0, null);
                            jkdVar.e("QUEUE_ITEMS", jSONObject);
                            if (jkdVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                ay6[] ay6VarArr = new ay6[jSONArray.length()];
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    ay6VarArr[i2] = new bo4(jSONArray.getJSONObject(i2)).c();
                                }
                                Iterator it = ((ef9) jkdVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((df9) it.next()).k(ay6VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, ii6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                ((fld) it2.next()).b(optLong, 2001, jkd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            fldVar3.b(optLong, 2100, jkd.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                ((fld) it3.next()).b(optLong, 2100, jkd.c(jSONObject));
                            }
                            if (jkdVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it4 = ((ef9) jkdVar.h.b).i.iterator();
                                while (it4.hasNext()) {
                                    ((df9) it4.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            jkdVar.t.b(optLong, 0, null);
                            jkdVar.e("QUEUE_CHANGE", jSONObject);
                            if (jkdVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = jkd.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it5 = ((ef9) jkdVar.h.b).i.iterator();
                                                while (it5.hasNext()) {
                                                    ((df9) it5.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it6 = ((ef9) jkdVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((df9) it6.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = jkd.j(jSONObject.getJSONArray("itemIds"));
                                                u2f.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray == null) {
                                                    Iterator it7 = ((ef9) jkdVar.h.b).i.iterator();
                                                    while (it7.hasNext()) {
                                                        ((df9) it7.next()).i(j3);
                                                    }
                                                    return;
                                                }
                                                ArrayList c2 = qe1.c(j3);
                                                int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                int[] j4 = jkd.j(optJSONArray);
                                                u2f.h(j4);
                                                ArrayList c3 = qe1.c(j4);
                                                Iterator it8 = ((ef9) jkdVar.h.b).i.iterator();
                                                while (it8.hasNext()) {
                                                    ((df9) it8.next()).m(c2, c3, optInt2);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it9 = ((ef9) jkdVar.h.b).i.iterator();
                                                while (it9.hasNext()) {
                                                    ((df9) it9.next()).n(j2);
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
                            Log.w(str2, ii6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            Iterator it10 = list.iterator();
                            while (it10.hasNext()) {
                                ((fld) it10.next()).b(optLong, 2100, jkd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = fldVar3.c(optLong);
                                int i3 = ((!fldVar2.d() || fldVar2.c(optLong)) && (!fldVar.d() || fldVar.c(optLong))) ? 0 : 1;
                                if (c4 || (f47Var = jkdVar.f) == null) {
                                    f47 f47Var2 = new f47(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    f47Var2.b(jSONObject2, 0);
                                    jkdVar.f = f47Var2;
                                    jkdVar.e = SystemClock.elapsedRealtime();
                                    i = ds7.K1;
                                } else {
                                    i = f47Var.b(jSONObject2, i3);
                                }
                                if ((i & 1) != 0) {
                                    jkdVar.e = SystemClock.elapsedRealtime();
                                    jkdVar.i = -1;
                                    jkdVar.i();
                                }
                                if ((i & 2) != 0) {
                                    jkdVar.e = SystemClock.elapsedRealtime();
                                    jkdVar.i();
                                }
                                if ((i & 128) != 0) {
                                    jkdVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i & 4) != 0) {
                                    jkdVar.f();
                                }
                                if ((i & 8) != 0) {
                                    jkdVar.h();
                                }
                                if ((i & 16) != 0) {
                                    jkdVar.g();
                                }
                                if ((i & 32) != 0) {
                                    jkdVar.e = SystemClock.elapsedRealtime();
                                    fw8 fw8Var = jkdVar.h;
                                    if (fw8Var != null) {
                                        ef9 ef9Var = (ef9) fw8Var.b;
                                        Iterator it11 = ef9Var.h.iterator();
                                        if (it11.hasNext()) {
                                            throw my6.l(it11);
                                        }
                                        Iterator it12 = ef9Var.i.iterator();
                                        while (it12.hasNext()) {
                                            ((df9) it12.next()).a();
                                        }
                                    }
                                }
                                if ((i & 64) != 0) {
                                    jkdVar.e = SystemClock.elapsedRealtime();
                                    jkdVar.i();
                                }
                            } else {
                                jkdVar.f = null;
                                jkdVar.i();
                                jkdVar.f();
                                jkdVar.h();
                                jkdVar.g();
                            }
                            Iterator it13 = list.iterator();
                            while (it13.hasNext()) {
                                ((fld) it13.next()).b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            jkdVar.r.b(optLong, 0, null);
                            jkdVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (jkdVar.h == null || (j = jkd.j(jSONObject.getJSONArray("itemIds"))) == null) {
                                return;
                            }
                            Iterator it14 = ((ef9) jkdVar.h.b).i.iterator();
                            while (it14.hasNext()) {
                                ((df9) it14.next()).i(j);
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
                Log.w(str2, ii6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(df9 df9Var) {
        u2f.e("Must be called from the main thread.");
        if (df9Var != null) {
            this.i.add(df9Var);
        }
    }

    public final BasePendingResult q(o07 o07Var) {
        u2f.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        zkd zkdVar = new zkd(this, o07Var, (byte) 2);
        x(zkdVar);
        return zkdVar;
    }

    public final void r() {
        u2f.e("Must be called from the main thread.");
        int f = f();
        if (f == 4 || f == 2) {
            u2f.e("Must be called from the main thread.");
            if (w()) {
                x(new hhd(this, (byte) 5));
                return;
            } else {
                t();
                return;
            }
        }
        u2f.e("Must be called from the main thread.");
        if (w()) {
            x(new hhd(this, (byte) 6));
        } else {
            t();
        }
    }

    public final int s() {
        ay6 c;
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
        kqd kqdVar = this.f;
        if (kqdVar == null) {
            return;
        }
        u2f.e("Must be called from the main thread.");
        String str = this.c.b;
        qe1.b(str);
        synchronized (kqdVar.D) {
            kqdVar.D.put(str, this);
        }
        spb b = tpb.b();
        b.a = new jnd(kqdVar, str, this);
        b.d = (char) 8413;
        kqdVar.e(1, b.a());
        u2f.e("Must be called from the main thread.");
        if (w()) {
            x(new hhd(this, (byte) 0));
        } else {
            t();
        }
    }

    public final void v(kqd kqdVar) {
        ef9 ef9Var;
        kqd kqdVar2 = this.f;
        if (kqdVar2 != kqdVar) {
            if (kqdVar2 != null) {
                this.c.m();
                this.e.b();
                u2f.e("Must be called from the main thread.");
                String str = this.c.b;
                if (TextUtils.isEmpty(str)) {
                    nf6.i("Channel namespace cannot be null or empty");
                    return;
                }
                synchronized (kqdVar2.D) {
                    ef9Var = (ef9) kqdVar2.D.remove(str);
                }
                spb b = tpb.b();
                b.a = new jnd(kqdVar2, ef9Var, str);
                b.d = (char) 8414;
                kqdVar2.e(1, b.a());
                this.d.b = null;
                this.b.removeCallbacksAndMessages(null);
            }
            this.f = kqdVar;
            if (kqdVar != null) {
                this.d.b = kqdVar;
            }
        }
    }

    public final boolean w() {
        return this.f != null;
    }
}
