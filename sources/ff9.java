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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ff9 {
    public static final ji6 k = new ji6("RemoteMediaClient", null);
    public final kkd c;
    public final ys9 d;
    public final yx6 e;
    public lqd f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final le9 b = new le9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = kkd.v;
    }

    public ff9(kkd kkdVar) {
        ys9 ys9Var = new ys9(this);
        this.d = ys9Var;
        this.c = kkdVar;
        kkdVar.h = new gw8((Object) this, (byte) 29);
        kkdVar.c = ys9Var;
        this.e = new yx6(this);
    }

    public static x7b t() {
        x7b x7bVar = new x7b(null, (byte) 1);
        x7bVar.a(new iod(new Status(17, null, null, null), (byte) 0));
        return x7bVar;
    }

    public static final void x(zod zodVar) {
        try {
            zodVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            zodVar.a(new iod(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            v2f.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            v2f.e("Must be called from the main thread.");
            g47 e = e();
            i = e != null ? e.f : 0;
        }
        return i;
    }

    public final by6 c() {
        v2f.e("Must be called from the main thread.");
        g47 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (by6) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            v2f.e("Must be called from the main thread.");
            g47 g47Var = this.c.f;
            mediaInfo = g47Var == null ? null : g47Var.a;
        }
        return mediaInfo;
    }

    public final g47 e() {
        g47 g47Var;
        synchronized (this.a) {
            v2f.e("Must be called from the main thread.");
            g47Var = this.c.f;
        }
        return g47Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            v2f.e("Must be called from the main thread.");
            g47 e = e();
            i = e != null ? e.e : 1;
        }
        return i;
    }

    public final long g() {
        long j;
        synchronized (this.a) {
            v2f.e("Must be called from the main thread.");
            g47 g47Var = this.c.f;
            MediaInfo mediaInfo = g47Var == null ? null : g47Var.a;
            j = mediaInfo != null ? mediaInfo.e : 0L;
        }
        return j;
    }

    public final boolean h() {
        v2f.e("Must be called from the main thread.");
        if (i()) {
            return true;
        }
        v2f.e("Must be called from the main thread.");
        g47 e = e();
        return (e != null && e.e == 5) || m() || l() || k();
    }

    public final boolean i() {
        v2f.e("Must be called from the main thread.");
        g47 e = e();
        return e != null && e.e == 4;
    }

    public final boolean j() {
        v2f.e("Must be called from the main thread.");
        MediaInfo d = d();
        return d != null && d.b == 2;
    }

    public final boolean k() {
        v2f.e("Must be called from the main thread.");
        g47 e = e();
        return (e == null || e.x == 0) ? false : true;
    }

    public final boolean l() {
        v2f.e("Must be called from the main thread.");
        g47 e = e();
        if (e == null) {
            return false;
        }
        if (e.e != 3) {
            return j() && b() == 2;
        }
        return true;
    }

    public final boolean m() {
        v2f.e("Must be called from the main thread.");
        g47 e = e();
        return e != null && e.e == 2;
    }

    public final boolean n() {
        v2f.e("Must be called from the main thread.");
        g47 e = e();
        return e != null && e.I;
    }

    public final void o(String str) {
        char c;
        int i;
        g47 g47Var;
        int[] j;
        kkd kkdVar = this.c;
        gld gldVar = kkdVar.o;
        gld gldVar2 = kkdVar.n;
        gld gldVar3 = kkdVar.j;
        List list = kkdVar.d;
        ji6 ji6Var = kkdVar.a;
        ji6Var.b("message received: %s", str);
        String str2 = ji6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(TeXSymbolParser.TYPE_ATTR);
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            gldVar3.b(optLong, 2101, kkd.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            kkdVar.s.b(optLong, 0, null);
                            kkdVar.e("QUEUE_ITEMS", jSONObject);
                            if (kkdVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                by6[] by6VarArr = new by6[jSONArray.length()];
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    by6VarArr[i2] = new co4(jSONArray.getJSONObject(i2)).c();
                                }
                                Iterator it = ((ff9) kkdVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((ef9) it.next()).k(by6VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, ji6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                ((gld) it2.next()).b(optLong, 2001, kkd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            gldVar3.b(optLong, 2100, kkd.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                ((gld) it3.next()).b(optLong, 2100, kkd.c(jSONObject));
                            }
                            if (kkdVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it4 = ((ff9) kkdVar.h.b).i.iterator();
                                while (it4.hasNext()) {
                                    ((ef9) it4.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            kkdVar.t.b(optLong, 0, null);
                            kkdVar.e("QUEUE_CHANGE", jSONObject);
                            if (kkdVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = kkd.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it5 = ((ff9) kkdVar.h.b).i.iterator();
                                                while (it5.hasNext()) {
                                                    ((ef9) it5.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it6 = ((ff9) kkdVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((ef9) it6.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = kkd.j(jSONObject.getJSONArray("itemIds"));
                                                v2f.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray == null) {
                                                    Iterator it7 = ((ff9) kkdVar.h.b).i.iterator();
                                                    while (it7.hasNext()) {
                                                        ((ef9) it7.next()).i(j3);
                                                    }
                                                    return;
                                                }
                                                ArrayList c2 = qe1.c(j3);
                                                int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                int[] j4 = kkd.j(optJSONArray);
                                                v2f.h(j4);
                                                ArrayList c3 = qe1.c(j4);
                                                Iterator it8 = ((ff9) kkdVar.h.b).i.iterator();
                                                while (it8.hasNext()) {
                                                    ((ef9) it8.next()).m(c2, c3, optInt2);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it9 = ((ff9) kkdVar.h.b).i.iterator();
                                                while (it9.hasNext()) {
                                                    ((ef9) it9.next()).n(j2);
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
                            Log.w(str2, ji6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            Iterator it10 = list.iterator();
                            while (it10.hasNext()) {
                                ((gld) it10.next()).b(optLong, 2100, kkd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = gldVar3.c(optLong);
                                int i3 = ((!gldVar2.d() || gldVar2.c(optLong)) && (!gldVar.d() || gldVar.c(optLong))) ? 0 : 1;
                                if (c4 || (g47Var = kkdVar.f) == null) {
                                    g47 g47Var2 = new g47(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    g47Var2.b(jSONObject2, 0);
                                    kkdVar.f = g47Var2;
                                    kkdVar.e = SystemClock.elapsedRealtime();
                                    i = es7.K1;
                                } else {
                                    i = g47Var.b(jSONObject2, i3);
                                }
                                if ((i & 1) != 0) {
                                    kkdVar.e = SystemClock.elapsedRealtime();
                                    kkdVar.i = -1;
                                    kkdVar.i();
                                }
                                if ((i & 2) != 0) {
                                    kkdVar.e = SystemClock.elapsedRealtime();
                                    kkdVar.i();
                                }
                                if ((i & 128) != 0) {
                                    kkdVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i & 4) != 0) {
                                    kkdVar.f();
                                }
                                if ((i & 8) != 0) {
                                    kkdVar.h();
                                }
                                if ((i & 16) != 0) {
                                    kkdVar.g();
                                }
                                if ((i & 32) != 0) {
                                    kkdVar.e = SystemClock.elapsedRealtime();
                                    gw8 gw8Var = kkdVar.h;
                                    if (gw8Var != null) {
                                        ff9 ff9Var = (ff9) gw8Var.b;
                                        Iterator it11 = ff9Var.h.iterator();
                                        if (it11.hasNext()) {
                                            throw ny6.l(it11);
                                        }
                                        Iterator it12 = ff9Var.i.iterator();
                                        while (it12.hasNext()) {
                                            ((ef9) it12.next()).a();
                                        }
                                    }
                                }
                                if ((i & 64) != 0) {
                                    kkdVar.e = SystemClock.elapsedRealtime();
                                    kkdVar.i();
                                }
                            } else {
                                kkdVar.f = null;
                                kkdVar.i();
                                kkdVar.f();
                                kkdVar.h();
                                kkdVar.g();
                            }
                            Iterator it13 = list.iterator();
                            while (it13.hasNext()) {
                                ((gld) it13.next()).b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            kkdVar.r.b(optLong, 0, null);
                            kkdVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (kkdVar.h == null || (j = kkd.j(jSONObject.getJSONArray("itemIds"))) == null) {
                                return;
                            }
                            Iterator it14 = ((ff9) kkdVar.h.b).i.iterator();
                            while (it14.hasNext()) {
                                ((ef9) it14.next()).i(j);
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
                Log.w(str2, ji6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(ef9 ef9Var) {
        v2f.e("Must be called from the main thread.");
        if (ef9Var != null) {
            this.i.add(ef9Var);
        }
    }

    public final BasePendingResult q(p07 p07Var) {
        v2f.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        ald aldVar = new ald(this, p07Var, (byte) 2);
        x(aldVar);
        return aldVar;
    }

    public final void r() {
        v2f.e("Must be called from the main thread.");
        int f = f();
        if (f == 4 || f == 2) {
            v2f.e("Must be called from the main thread.");
            if (w()) {
                x(new ihd(this, (byte) 5));
                return;
            } else {
                t();
                return;
            }
        }
        v2f.e("Must be called from the main thread.");
        if (w()) {
            x(new ihd(this, (byte) 6));
        } else {
            t();
        }
    }

    public final int s() {
        by6 c;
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
        lqd lqdVar = this.f;
        if (lqdVar == null) {
            return;
        }
        v2f.e("Must be called from the main thread.");
        String str = this.c.b;
        qe1.b(str);
        synchronized (lqdVar.D) {
            lqdVar.D.put(str, this);
        }
        tpb b = upb.b();
        b.a = new knd(lqdVar, str, this);
        b.d = (char) 8413;
        lqdVar.e(1, b.a());
        v2f.e("Must be called from the main thread.");
        if (w()) {
            x(new ihd(this, (byte) 0));
        } else {
            t();
        }
    }

    public final void v(lqd lqdVar) {
        ff9 ff9Var;
        lqd lqdVar2 = this.f;
        if (lqdVar2 != lqdVar) {
            if (lqdVar2 != null) {
                this.c.m();
                this.e.b();
                v2f.e("Must be called from the main thread.");
                String str = this.c.b;
                if (TextUtils.isEmpty(str)) {
                    of6.i("Channel namespace cannot be null or empty");
                    return;
                }
                synchronized (lqdVar2.D) {
                    ff9Var = (ff9) lqdVar2.D.remove(str);
                }
                tpb b = upb.b();
                b.a = new knd(lqdVar2, ff9Var, str);
                b.d = (char) 8414;
                lqdVar2.e(1, b.a());
                this.d.b = null;
                this.b.removeCallbacksAndMessages(null);
            }
            this.f = lqdVar;
            if (lqdVar != null) {
                this.d.b = lqdVar;
            }
        }
    }

    public final boolean w() {
        return this.f != null;
    }
}
